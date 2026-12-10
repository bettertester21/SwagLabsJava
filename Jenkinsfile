pipeline {
    agent any
    tools { maven 'Maven3' }   // name from Global Tool Configuration
    stages {
        stage('Build') {
            steps { sh 'mvn -B -DskipTests clean package' }
        }
        stage('Test') {
            steps { junit 'target/surefire-reports/*.xml' }
        }
    }
}   
