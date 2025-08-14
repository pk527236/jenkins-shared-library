def call(String image) {
    sh """
    docker run --rm -v /var/run/docker.sock:/var/run/docker.sock aquasec/trivy:latest image ${image}
    """
}
