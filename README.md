# spring-k8s-basics(First Kubernetes App)
Deploy Spring Boot  Application that returns wish message based on time is deployed to kubernetes.

### Local Deployment to Embedded Tomcat
Run step 1 and 2 to deploy the application locally in embedded tomcat and see the result.
1. Run the `Spring Boot` application

   ```bash
   mvn spring-boot:run
   ```

2. Send a request to REST endpoint.

   ```bash
   curl --request GET 'http://localhost:8080/api/v1/wish/message'
   ```


### Deployment to Minikube Kubernetes cluster
1. Build the project to create JAR file.

   ```bash
   mvn clean install
   ```

2. Start the Minikube to spin-up a single node Kafka cluster.

   ```bash
   minikube start --driver=vfkit
   ```

3. Build docker file to create docker image and load the image into Minikube's container runtime.

   ```bash
   docker build -t spring-k8s-basic:1.0 .
   minikube image load spring-k8s-basic:1.0
   ```

4. Run deployment.yaml to apply deployment object to kubernetes cluster.

   ```bash
   kubectl apply -f deployment.yml
   ```

   Check the pods created are in running state.

   ```bash
   kubectl get pods -o wide
   ```

5. Run service.yaml to apply service objects to kubernetes cluster.

   ```bash
   kubectl apply -f service.yml
   ```

6. Find node port and node ip to form URL.

   ```bash
   NODE_IP=$(minikube ip)
   NODE_PORT=$(kubectl get svc wish-msg-app-svc -o jsonpath='{.spec.ports[0].nodePort}')
   ```
    
   Invoke the endpoint

   ```bash
   curl --request GET "http://${NODE_IP}:${NODE_PORT}/api/v1/wish/message" 
   ```

7. Open health of your pod in dashboard

   ```bash
   minikube dashboard
   ```

8. Remove kubernetes objects

   ```bash
   kubectl delete -f service.yml
   kubectl delete -f deployment.yml
   ```

9. Stop the Minikube

   ```bash
   minikube stop
   ```
