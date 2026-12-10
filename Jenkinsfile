pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main' , url: 'https://github.com/bettertester21/SwagLabsJava.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean install'  
            }
        }

        stage('Run Tests') {
            steps {
                sh 'mvn test'  
            }
        }

        stage('reports') {
    steps {
    script {
            allure([
                    includeProperties: false,
                    jdk: '',
                    properties: [],
                    reportBuildPolicy: 'ALWAYS',
                    results: [[path: 'target/allure-results']]
            ])
    }
    }
}
        }
    }
