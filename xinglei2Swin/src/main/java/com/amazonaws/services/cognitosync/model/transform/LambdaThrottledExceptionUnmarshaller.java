package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler.JsonErrorResponse;
import com.amazonaws.services.cognitosync.model.LambdaThrottledException;
import com.amazonaws.transform.JsonErrorUnmarshaller;

public class LambdaThrottledExceptionUnmarshaller extends JsonErrorUnmarshaller {
    public LambdaThrottledExceptionUnmarshaller() {
        super(LambdaThrottledException.class);
    }

    public boolean match(JsonErrorResponse jsonErrorResponse) throws Exception {
        return jsonErrorResponse.getErrorCode().equals("LambdaThrottledException");
    }

    public AmazonServiceException unmarshall(JsonErrorResponse jsonErrorResponse) throws Exception {
        LambdaThrottledException lambdaThrottledException = (LambdaThrottledException) super.unmarshall(jsonErrorResponse);
        lambdaThrottledException.setErrorCode("LambdaThrottledException");
        return lambdaThrottledException;
    }
}
