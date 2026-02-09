package com.workshop

class NodeHelper implements Serializable {
    def steps
    
    NodeHelper(steps) {
        this.steps = steps
    }

    def buildImage(String imageName, String tag) {
        steps.echo "Building ${imageName}..."
        steps.sh "echo Building Docker image ${imageName}:${tag}"
    }

    def scanImage(String imageName, String tag) {
        steps.echo "Scanning ${imageName}..."
    }

    def pushImage(String imageName, String tag) {
        steps.echo "Pushing ${imageName}..."
    }
}