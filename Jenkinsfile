pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
    }

    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }

    triggers {
        githubPush()
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Recuperation du projet depuis GitHub'
                checkout scm
            }
        }

        stage('Build Maven') {
            steps {
                echo 'Generation du livrable'
                dir('backend') {
                    sh 'mvn clean package -DskipTests'
                }
            }
        }

        stage('Creation image Docker') {
            steps {
                echo 'Construction de l image Docker'
                dir('backend') {
                    sh 'docker build -t mohamedsaidi2113/studentmang-app:1.0.0 .'
                }
            }
        }

        stage('Push image Docker Hub') {
            steps {
                echo 'Publication de l image sur Docker Hub'
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS')]) {
                    sh 'echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin'
                    sh 'docker push mohamedsaidi2113/studentmang-app:1.0.0'
                    sh 'docker logout'
                }
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'backend/target/*.jar', fingerprint: true
            echo 'Pipeline executee avec succes !'
        }
        failure {
            echo 'Echec du pipeline.'
        }
    }
}
