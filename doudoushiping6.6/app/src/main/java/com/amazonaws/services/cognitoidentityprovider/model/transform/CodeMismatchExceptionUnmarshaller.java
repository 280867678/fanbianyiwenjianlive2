package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler;
import com.amazonaws.services.cognitoidentityprovider.model.CodeMismatchException;
import com.amazonaws.transform.JsonErrorUnmarshaller;

/* loaded from: classes2.dex */
public class CodeMismatchExceptionUnmarshaller extends JsonErrorUnmarshaller {
    public CodeMismatchExceptionUnmarshaller() {
        super(CodeMismatchException.class);
    }

    @Override // com.amazonaws.transform.JsonErrorUnmarshaller
    /* renamed from: a */
    public boolean mo62090a(JsonErrorResponseHandler.JsonErrorResponse jsonErrorResponse) throws Exception {
        return jsonErrorResponse.m65942b().equals("CodeMismatchException");
    }

    @Override // com.amazonaws.transform.JsonErrorUnmarshaller
    /* renamed from: b */
    public AmazonServiceException mo62018a(JsonErrorResponseHandler.JsonErrorResponse jsonErrorResponse) throws Exception {
        CodeMismatchException codeMismatchException = (CodeMismatchException) super.mo62018a(jsonErrorResponse);
        codeMismatchException.setErrorCode("CodeMismatchException");
        return codeMismatchException;
    }
}
