#!/bin/bash


echo imageName - $1
echo imageTag - $2
echo severity - $3
echo exit-code - $4


trivy image $1:$2 \
    --severity $3 \
    --exit-code $4 \
    --format json \
    --quiet \
    -o trivy-image-$3-report.json