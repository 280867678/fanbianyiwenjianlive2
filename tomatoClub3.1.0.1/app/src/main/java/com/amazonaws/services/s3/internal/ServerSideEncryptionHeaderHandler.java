package com.amazonaws.services.s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.s3.internal.ServerSideEncryptionResult;

/* loaded from: classes.dex */
public class ServerSideEncryptionHeaderHandler<T extends ServerSideEncryptionResult> implements HeaderHandler<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazonaws.services.s3.internal.HeaderHandler
    public /* bridge */ /* synthetic */ void a(Object obj, HttpResponse httpResponse) {
        a((ServerSideEncryptionHeaderHandler<T>) ((ServerSideEncryptionResult) obj), httpResponse);
    }

    public void a(T t, HttpResponse httpResponse) {
        t.setSSEAlgorithm(httpResponse.b().get("x-amz-server-side-encryption"));
        t.setSSECustomerAlgorithm(httpResponse.b().get("x-amz-server-side-encryption-customer-algorithm"));
        t.setSSECustomerKeyMd5(httpResponse.b().get("x-amz-server-side-encryption-customer-key-MD5"));
    }
}
