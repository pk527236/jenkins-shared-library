def call(String region) {
    sh """
    aws ecr get-login-password --region ${region} \
    | docker login --username AWS --password-stdin \$(aws sts get-caller-identity --query Account --output text).dkr.ecr.${region}.amazonaws.com
    """
}
