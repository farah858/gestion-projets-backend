pipeline {

    agent any

    tools {
        jdk   'JDK17'
        maven 'M2_HOME'
    }

    environment {
        IMAGE_LOCAL  = 'backend-app:latest'
        IMAGE_REMOTE = 'farrrraaaahhh/backend-app:latest'
    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/farah858/gestion-projets-backend.git'
            }
        }

        stage('Build & Test Maven') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker build -t %IMAGE_LOCAL% .'
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub',
                                                  usernameVariable: 'DOCKER_USER',
                                                  passwordVariable: 'DOCKER_PASS')]) {
                    bat 'echo %DOCKER_PASS%| docker login -u %DOCKER_USER% --password-stdin'
                    bat 'docker tag %IMAGE_LOCAL% %IMAGE_REMOTE%'
                    bat 'docker push %IMAGE_REMOTE%'
                }
            }
        }

        stage('Deploy with Docker Compose') {
            steps {
                // supprimer les anciens conteneurs (lances avant avec docker run)
                bat 'docker rm -f mysql backend-app || exit /b 0'
                // lancer MySQL + backend avec Docker Compose
                bat 'docker compose up -d'
            }
        }

        stage('Verification') {
            steps {
                bat 'docker ps'
                retry(12) {
                    sleep 5
                    bat 'docker logs backend-app 2>&1 | findstr /C:"Started BackendApplication"'
                }
                bat 'docker logs backend-app'
                bat 'docker logs --tail 20 mysql'
            }
        }
    }

    post {
        success {
            echo 'Pipeline CD termine : backend-app et mysql sont deployes.'
        }
        failure {
            echo 'Le pipeline a echoue, voir la Console Output.'
        }
        always {
            bat 'docker logout || echo logout'
        }
    }
}
