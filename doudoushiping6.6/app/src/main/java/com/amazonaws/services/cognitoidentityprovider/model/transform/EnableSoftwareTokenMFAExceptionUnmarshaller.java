package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler;
import com.amazonaws.services.cognitoidentityprovider.model.EnableSoftwareTokenMFAException;
import com.amazonaws.transform.JsonErrorUnmarshaller;

/* loaded from: classes2.dex */
public class EnableSoftwareTokenMFAExceptionUnmarshaller extends JsonErrorUnmarshaller {
    public EnableSoftwareTokenMFAExceptionUnmarshaller() {
        super(EnableSoftwareTokenMFAException.class);
    }

    @Override // com.amazonaws.transform.JsonErrorUnmarshaller
    /* renamed from: a */
    public boolean mo62090a(JsonErrorResponseHandler.JsonErrorResponse jsonErrorResponse) throws Exception {
        return jsonErrorResponse.m65942b().equals("EnableSoftwareTokenMFAException");
    }

    @Override // com.amazonaws.transform.JsonErrorUnmarshaller
    /* renamed from: b */
    public AmazonServiceException mo62018a(JsonErrorResponseHandler.JsonErrorResponse jsonErrorResponse) throws Exception {
        EnableSoftwareTokenMFAException enableSoftwareTokenMFAException = (EnableSoftwareTokenMFAException) super.mo62018a(jsonErrorResponse);
        enableSoftwareTokenMFAException.setErrorCode("EnableSoftwareTokenMFAException");
        return enableSoftwareTokenMFAException;
    }
}
