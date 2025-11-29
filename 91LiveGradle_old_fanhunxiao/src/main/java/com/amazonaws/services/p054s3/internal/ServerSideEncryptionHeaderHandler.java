package com.amazonaws.services.p054s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p054s3.internal.ServerSideEncryptionResult;

/* renamed from: com.amazonaws.services.s3.internal.ServerSideEncryptionHeaderHandler */
public class ServerSideEncryptionHeaderHandler<T extends ServerSideEncryptionResult> implements HeaderHandler<T> {
    public void handle(T t, HttpResponse httpResponse) {
        t.setSSEAlgorithm(httpResponse.getHeaders().get("x-amz-server-side-encryption"));
        t.setSSECustomerAlgorithm(httpResponse.getHeaders().get("x-amz-server-side-encryption-customer-algorithm"));
        t.setSSECustomerKeyMd5(httpResponse.getHeaders().get("x-amz-server-side-encryption-customer-key-MD5"));
    }
}
