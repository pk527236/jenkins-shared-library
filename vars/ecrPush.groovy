def call(String imageName, String tag, String region, String repository) {
    def accountId = sh(script: "aws sts get-caller-identity --query Account --output text", returnStdout: true).trim()
    def ecrUri = "${accountId}.dkr.ecr.${region}.amazonaws.com/${repository}:${tag}"
    sh "docker tag ${imageName}:${tag} ${ecrUri}"
    sh "docker push ${ecrUri}"
}
