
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

        stage('Package') {
            steps {
                echo 'Packaging Java application...'
                bat 'mvn package -DskipTests'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Starting SonarQube analysis...'

                withSonarQubeEnv('SonarQube-Local') {

                    withCredentials([
                        string(
                            credentialsId: 'electricity-token',
                            variable: 'SONAR_TOKEN'
                        )
                    ]) {

                        bat '''
                        mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.8.0.7211:sonar ^
                        -Dsonar.projectKey=electricitybill ^
                        -Dsonar.projectName=electricitybill ^
                        -Dsonar.token=%SONAR_TOKEN%
                        '''
                    }
                }
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building Docker image...'

                bat 'docker build -t jayanthi1406/electricitybill:latest .'
            }
        }

        stage('Docker Hub Push') {
            steps {
                echo 'Pushing image to Docker Hub...'

                withCredentials([
                    usernamePassword(
                        credentialsId: 'docker-creds',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_PASS'
                    )
                ]) {

                    bat '''
                    echo %DOCKER_PASS% | docker login -u %DOCKER_USER% --password-stdin
                    docker push jayanthi1406/electricitybill:latest
                    docker logout
                    '''
                }
            }
        }

    }

    post {
        success {
            echo 'Complete DevOps Pipeline Executed Successfully!'
        }

        failure {
            echo 'Pipeline failed. Check console output.'
        }
    }
}
