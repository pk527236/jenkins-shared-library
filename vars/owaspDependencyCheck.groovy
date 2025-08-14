def call(String projectName) {
    sh """
    docker run --rm \
      -v \$(pwd):/src \
      -v \$(pwd)/dependency-check-data:/usr/share/dependency-check/data \
      owasp/dependency-check:latest \
      --project ${projectName} --scan /src --format HTML --out /src/dependency-check-report
    """
    publishHTML([reportDir: '.', reportFiles: 'dependency-check-report/dependency-check-report.html', reportName: 'OWASP Dependency Check'])
}

// eg how to use it 
// @Library('my-shared-lib') _

// pipeline {
//     agent any

//     stages {
//          stage('OWASP Dependency Check') {
//             steps {
//                 owaspDependencyCheck('my-app')
//             }
//         }
//     }
//     }