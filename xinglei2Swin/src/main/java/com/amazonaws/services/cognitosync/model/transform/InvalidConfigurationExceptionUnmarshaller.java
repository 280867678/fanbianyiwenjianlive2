package com.amazonaws.services.cognitosync.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler.JsonErrorResponse;
import com.amazonaws.services.cognitosync.model.InvalidConfigurationException;
import com.amazonaws.transform.JsonErrorUnmarshaller;

public class InvalidConfigurationExceptionUnmarshaller extends JsonErrorUnmarshaller {
    public InvalidConfigurationExceptionUnmarshaller() {
        super(InvalidConfigurationException.class);
    }

    public boolean match(JsonErrorResponse jsonErrorResponse) throws Exception {
        return jsonErrorResponse.getErrorCode().equals("InvalidConfigurationException");
    }

    public AmazonServiceException unmarshall(JsonErrorResponse jsonErrorResponse) throws Exception {
        InvalidConfigurationException invalidConfigurationException = (InvalidConfigurationException) super.unmarshall(jsonErrorResponse);
        invalidConfigurationException.setErrorCode("InvalidConfigurationException");
        return invalidConfigurationException;
    }
}
