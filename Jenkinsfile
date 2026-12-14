
pipeline {

    agent any

    tools {
        maven 'maven3'
    }

    triggers {
        githubPush()
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Pulling code from GitHub...'
                checkout scm
            }
        }

        stage('Validate') {
            steps {
                echo 'Validating Maven project...'
                bat 'mvn validate'
            }
        }

        stage('Build') {
            steps {
                echo 'Building Electricity Bill Calculator...'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running JUnit test cases...'
                bat 'mvn test'
            }

            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Starting SonarQube analysis...'

                withSonarQubeEnv('SonarQube') {

                    withCredentials([
                        string(
                            credentialsId: 'electricity-token',
                            variable: 'SONAR_TOKEN'
                        )
                    ]) {

                        bat '''
                        mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.8.0.7211:sonar ^
                        -Dsonar.projectKey=elictricitybill ^
                        -Dsonar.projectName=ElectricityBill ^
                        -Dsonar.token=%SONAR_TOKEN%
                        '''

                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    script {
                        def qg = waitForQualityGate()
                        echo "SonarQube Quality Gate: ${qg.status}"

                        if (qg.status != 'OK') {
                            error "Pipeline failed because SonarQube Quality Gate is ${qg.status}"
                        }
                    }
                }
            }
        }

    }

    post {
        success {
            echo 'Build, Tests and SonarQube Analysis completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Check Jenkins console output.'
        }
    }
}
