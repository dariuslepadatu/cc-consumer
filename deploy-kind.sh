#!/bin/bash
set -euo pipefail

IMAGE_NAME="cc-consumer"
KIND_CLUSTER_NAME="cc"
NAMESPACE="cc"

echo "Building image ${IMAGE_NAME}"
docker build -t "${IMAGE_NAME}" .

echo "Loading image into kind cluster ${KIND_CLUSTER_NAME}"
kind load docker-image "${IMAGE_NAME}" --name "${KIND_CLUSTER_NAME}"

echo "Ensuring namespace ${NAMESPACE}"
kubectl create namespace "${NAMESPACE}" 2>/dev/null || true

echo "Updating ConfigMap ${IMAGE_NAME}-config from .env"
kubectl create configmap "${IMAGE_NAME}-config" --from-env-file=.env \
  -n "${NAMESPACE}" -o yaml --dry-run=client | kubectl apply -f -

echo "Deploying cc-consumer"
kubectl apply -f k8s/cc-consumer-deploy.yaml
kubectl apply -f k8s/cc-consumer-svc.yaml

if kubectl get crd servicemonitors.monitoring.coreos.com >/dev/null 2>&1; then
  echo "Applying ServiceMonitor"
  kubectl apply -f k8s/cc-consumer-servicemonitor.yaml
else
  echo "Skipping ServiceMonitor (CRD not installed)"
fi

kubectl rollout status deploy/cc-consumer -n "${NAMESPACE}"
echo "Done."
