package com.amazonaws.services.p092s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.internal.ServerSideEncryptionResult;

/* renamed from: com.amazonaws.services.s3.internal.ServerSideEncryptionHeaderHandler */
/* loaded from: classes2.dex */
public class ServerSideEncryptionHeaderHandler<T extends ServerSideEncryptionResult> implements HeaderHandler<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazonaws.services.p092s3.internal.HeaderHandler
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo63236a(Object obj, HttpResponse httpResponse) {
        m63256a((ServerSideEncryptionHeaderHandler<T>) ((ServerSideEncryptionResult) obj), httpResponse);
    }

    /* renamed from: a */
    public void m63256a(T t, HttpResponse httpResponse) {
        t.setSSEAlgorithm(httpResponse.m65963a().get(Headers.f8302z));
        t.setSSECustomerAlgorithm(httpResponse.m65963a().get(Headers.f8236B));
        t.setSSECustomerKeyMd5(httpResponse.m65963a().get(Headers.f8238D));
    }
}
