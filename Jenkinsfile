pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git 'https://github.com/bettertester21/SwagLabsJava.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'  // Compiles the project
            }
        }

        stage('Run Tests') {
            steps {
                sh 'mvn test'  // Runs TestNG test scripts
            }
        }

        stage('Post-Processing') {
            steps {

                    allure includeProperties: false,
                           jdk: '',
                           results: [[path: 'build/allure-results']]
                }
          
            }
        }
    }
