package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler.JsonErrorResponse;
import com.amazonaws.services.cognitosync.model.InvalidLambdaFunctionOutputException;
import com.amazonaws.transform.JsonErrorUnmarshaller;

public class InvalidLambdaFunctionOutputExceptionUnmarshaller extends JsonErrorUnmarshaller {
    public InvalidLambdaFunctionOutputExceptionUnmarshaller() {
        super(InvalidLambdaFunctionOutputException.class);
    }

    public boolean match(JsonErrorResponse jsonErrorResponse) throws Exception {
        return jsonErrorResponse.getErrorCode().equals("InvalidLambdaFunctionOutputException");
    }

    public AmazonServiceException unmarshall(JsonErrorResponse jsonErrorResponse) throws Exception {
        InvalidLambdaFunctionOutputException invalidLambdaFunctionOutputException = (InvalidLambdaFunctionOutputException) super.unmarshall(jsonErrorResponse);
        invalidLambdaFunctionOutputException.setErrorCode("InvalidLambdaFunctionOutputException");
        return invalidLambdaFunctionOutputException;
    }
}
