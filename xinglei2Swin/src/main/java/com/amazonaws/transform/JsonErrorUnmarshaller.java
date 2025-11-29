package com.amazonaws.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler.JsonErrorResponse;

public class JsonErrorUnmarshaller extends AbstractErrorUnmarshaller<JsonErrorResponse> {
    public boolean match(JsonErrorResponse jsonErrorResponse) throws Exception {
        return true;
    }

    protected JsonErrorUnmarshaller(Class<? extends AmazonServiceException> cls) {
        super(cls);
    }

    public AmazonServiceException unmarshall(JsonErrorResponse jsonErrorResponse) throws Exception {
        String message = jsonErrorResponse.getMessage();
        jsonErrorResponse = jsonErrorResponse.getErrorCode();
        if ((message == null || message.isEmpty()) && (jsonErrorResponse == null || jsonErrorResponse.isEmpty())) {
            throw new AmazonClientException("Neither error message nor error code is found in the error response payload.");
        }
        AmazonServiceException newException = newException(message);
        newException.setErrorCode(jsonErrorResponse);
        return newException;
    }
}
