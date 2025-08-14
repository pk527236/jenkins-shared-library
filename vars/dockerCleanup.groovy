def call() {
    sh "docker container prune -f"
    sh "docker image prune -af"
}
