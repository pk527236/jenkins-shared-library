def call(String imageName, String tag, String dockerfile = 'Dockerfile') {
    sh "docker build -t ${imageName}:${tag} -f ${dockerfile} ."
}




// eg how to use it 

// pipeline {
//     agent any

//     stages {

//         stage('Docker Build') {
//             steps {
//                 dockerBuild('my-app', 'latest')
//             }
//         }
//     }
// }