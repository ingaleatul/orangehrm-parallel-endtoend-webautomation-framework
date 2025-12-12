pipeline {
  agent any
  stages {
    stage('Checkout') { steps { checkout scm } }
    stage('Build') { steps { sh 'mvn -B -DskipTests clean package' } }
    stage('Run Tests') { steps { sh 'mvn test' } }
    stage('Archive') { steps { archiveArtifacts artifacts: 'reports/**', fingerprint: true } }
  }
}
