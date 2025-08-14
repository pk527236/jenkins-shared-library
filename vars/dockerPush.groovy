def call(String registryUrl, String imageName, String tag = 'latest', String credentialsId) {
    echo "Pushing Docker image to ${registryUrl}"

    withCredentials([usernamePassword(credentialsId: credentialsId, usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
        sh """
            echo "$DOCKER_PASS" | docker login ${registryUrl} -u "$DOCKER_USER" --password-stdin
            docker push ${registryUrl}/${imageName}:${tag}
            docker logout ${registryUrl}
        """
    }
}

// eg-how to use it 

// @Library('my-shared-lib') _

// pipeline {
//     agent any

//         stage('Push Docker Image') {
//             steps {
//                 dockerPush('piyushkr07', 'my-app', 'v1.0.0', 'docker-creds')
//             }
//         }
//     }

