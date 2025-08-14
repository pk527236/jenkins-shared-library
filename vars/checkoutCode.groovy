def call(String repoUrl, String branch, String credentialsId) {
    checkout([
        $class: 'GitSCM',
        branches: [[name: "*/${branch}"]],
        userRemoteConfigs: [[url: repoUrl, credentialsId: credentialsId]]
    ])
}


// eg how to use it 

// @Library('my-shared-lib') _

// pipeline {
//     agent any

//     stages {
//         stage('Checkout') {
//             steps {
//                 checkoutCode('https://github.com/user/repo.git', 'main', 'git-credentials')
                    //credentials is required for private repo
//             }
//         }