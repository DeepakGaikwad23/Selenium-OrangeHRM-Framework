pipeline {

    agent any

    tools {
        maven 'maven-3.10.2'
    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/DeepakGaikwad23/Selenium-OrangeHRM-Framework.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean install'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Reports') {
            steps {
                publishHTML(target: [
                    allowMissing: true,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'src/test/resources/ExtentReport',
                    reportFiles: 'ExtentReport.html',
                    reportName: 'Extent Report'
                ])
            }
        }

    } // End stages

    post {

        always {
            archiveArtifacts artifacts: '**/src/test/resources/ExtentReport/*.html',
                             fingerprint: true

            junit 'target/surefire-reports/*.xml'
        }

        success {
            emailext(
                to: 'gaikwad.deepak23@gmail.com',
                subject: "Build Success: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
                <html>
                <body>
                    <p>Hello Team,</p>

                    <p>The latest Jenkins build has completed successfully.</p>

                    <p><b>Project Name:</b> ${env.JOB_NAME}</p>
                    <p><b>Build Number:</b> #${env.BUILD_NUMBER}</p>

                    <p><b>Build Status:</b>
                        <span style="color: green;">
                            <b>SUCCESS</b>
                        </span>
                    </p>

                    <p><b>Build URL:</b>
                        <a href="${env.BUILD_URL}">${env.BUILD_URL}</a>
                    </p>

                    <p><b>Last Commit:</b></p>
                    <p>${env.GIT_COMMIT}</p>

                    <p><b>Branch:</b> ${env.GIT_BRANCH}</p>

                    <p><b>Build log is attached.</b></p>

                    <p><b>Extent Report:</b>
                        <a href="${env.BUILD_URL}Extent_20Report/">
                            Click here
                        </a>
                    </p>

                    <p>Best regards,</p>
                    <p><b>Automation Team</b></p>

                </body>
                </html>
                """,
                mimeType: 'text/html',
                attachLog: true
            )
        }

        failure {
            emailext(
                to: 'gaikwad.deepak23@gmail.com',
                subject: "Build Failed: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
                <html>
                <body>
                    <p>Hello Team,</p>

                    <p>The latest Jenkins build has
                        <b style="color: red;">FAILED</b>.
                    </p>

                    <p><b>Project Name:</b> ${env.JOB_NAME}</p>
                    <p><b>Build Number:</b> #${env.BUILD_NUMBER}</p>

                    <p><b>Build Status:</b>
                        <span style="color: red;">
                            <b>FAILED</b>
                        </span>
                    </p>

                    <p><b>Build URL:</b>
                        <a href="${env.BUILD_URL}">${env.BUILD_URL}</a>
                    </p>

                    <p><b>Last Commit:</b></p>
                    <p>${env.GIT_COMMIT}</p>

                    <p><b>Branch:</b> ${env.GIT_BRANCH}</p>

                    <p><b>Build log is attached.</b></p>

                    <p><b>Please check the logs and take necessary actions.</b></p>

                    <p><b>Extent Report (if available):</b>
                        <a href="${env.BUILD_URL}Extent_20Report/">
                            Click here
                        </a>
                    </p>

                    <p>Best regards,</p>
                    <p><b>Automation Team</b></p>

                </body>
                </html>
                """,
                mimeType: 'text/html',
                attachLog: true
            )
        }

    } // End post

} // End pipeline