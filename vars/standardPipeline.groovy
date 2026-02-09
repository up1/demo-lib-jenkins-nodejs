import com.workshop.NodeHelper

def call(Map config = [:]) {
    def nodeHelper = new NodeHelper(this)

    pipeline {
        agent any
        stages {
            stage('Initialize') {
                steps {
                    echo "Starting build for ${config.appName}"
                }
            }
            stage('Build & Scan') {
                steps {
                    script {
                        nodeHelper.buildImage(config.appName, config.version)
                        nodeHelper.scanImage(config.appName, config.version)
                    }
                }
            }
        }
    }
}