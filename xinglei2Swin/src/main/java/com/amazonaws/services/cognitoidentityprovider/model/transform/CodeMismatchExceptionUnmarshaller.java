package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler.JsonErrorResponse;
import com.amazonaws.services.cognitoidentityprovider.model.CodeMismatchException;
import com.amazonaws.transform.JsonErrorUnmarshaller;

public class CodeMismatchExceptionUnmarshaller extends JsonErrorUnmarshaller {
    public CodeMismatchExceptionUnmarshaller() {
        super(CodeMismatchException.class);
    }

    public boolean match(JsonErrorResponse jsonErrorResponse) throws Exception {
        return jsonErrorResponse.getErrorCode().equals("CodeMismatchException");
    }

    public AmazonServiceException unmarshall(JsonErrorResponse jsonErrorResponse) throws Exception {
        CodeMismatchException codeMismatchException = (CodeMismatchException) super.unmarshall(jsonErrorResponse);
        codeMismatchException.setErrorCode("CodeMismatchException");
        return codeMismatchException;
    }
}
