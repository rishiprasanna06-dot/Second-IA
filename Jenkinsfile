pipeline {
    agent any

    stages {
        stage('Build & Test') {
            steps {
                bat 'mvn clean package'
            }
        }
        stage('Docker Build') {
            steps {
                bat 'docker build -t area-calculator .'
            }
        }
        stage('Docker Run') {
            steps {
                bat 'docker run --rm area-calculator'
            }
        }
    }
}
