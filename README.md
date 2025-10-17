# Usage 

# Welcome

``
This is a simple lambda function which demos the lambda layer availability in the runtime.

To try this out to, please run clean build and copy the zip manually to your personal AWS account as a lambda function

Pre-requisities
Make sure you have imported both lambda-layer and lambda-function repos in your local. In order to compile lambda-function, you should have local build compiled for lambda-layer first. I have the dependency of the layer for compile only so its a must for the local build

Step 1: run Gradle clean build on both lambda-layer (first) and then lambda-function
Step 2: validate the zip inside, /build/distributions

# Additional clarity

The lambda layer is required in local only for successful compile of lambda-fuction in local. As you can see and validate yourself, the unzipped file of lambda function build doesn't contain the layer zip as the dependencies are  compileOnly files("../lambda-layer/build/libs/lambda-layer-1.0.0.jar")

However the lambda layer will be available during the runtime


# Lambda function implementation

Step 1: login to AWS console -> lambda -> Create function
Step 2: Add name 'lambda-function', choose runtime java21 -> create function
Step 3: Once the lambda function is created, click on the function to add the layer you created from the other repo
Step 4: Add a layer -> specify a arn -> copy the arn of the sample you created and paste it here -> click on Add
Step 5: Go ahead and test your lambda by click on test 
Step 6: Navigate to logs and you should see the message from the lambday layer getting printed along side with the lambda function as below
Step 6: If you test and see an error, validate the handler settings and point it to this project path as 'org.example.handler.LambdaHandler::handleRequest'

The successful log should say '


Timestamp
	
Message

Lambda Layer: Starting hello() method
2025-10-17T22:26:41.914Z Lambda Layer: Processing request from function
2025-10-17T22:26:41.914Z Lambda Layer: Generated message: Hello from Lambda Layer!
2025-10-17T22:26:41.914Z Lambda Layer: Returning to function
2025-10-17T22:26:41.914Z Message from Lambda Layer: Hello from Lambda Layer!
2025-10-17T22:26:41.936Z END RequestId: 75db0adb-0a36-4f51-9c68-a935b3c9bbdb


'



``

