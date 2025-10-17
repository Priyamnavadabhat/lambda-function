package org.example.handler;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.lambda_layer.LambdaLayer;
import java.util.Map;

public class LambdaHandler implements RequestHandler<Map<String, Object>, String> {
    public String handleRequest(Map<String, Object> input, Context context) {
        context.getLogger().log("Input: " + input);
        
        // Use the Lambda Layer (available at runtime via AWS Layer)
        try {
            LambdaLayer layer = new LambdaLayer();
            String layerMessage = layer.hello();
            context.getLogger().log("Message from Lambda Layer: " + layerMessage);
            return "Hello from Lambda Function! Layer says: " + layerMessage;
        } catch (Exception e) {
            context.getLogger().log("Error using Lambda Layer: " + e.getMessage());
            return "Error accessing Lambda Layer: " + e.getMessage();
        }
    }
}