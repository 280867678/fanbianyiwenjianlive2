package com.amazonaws.services.p092s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.internal.S3RequesterChargedResult;

/* renamed from: com.amazonaws.services.s3.internal.S3RequesterChargedHeaderHandler */
/* loaded from: classes2.dex */
public class S3RequesterChargedHeaderHandler<T extends S3RequesterChargedResult> implements HeaderHandler<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazonaws.services.p092s3.internal.HeaderHandler
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo63236a(Object obj, HttpResponse httpResponse) {
        m63264a((S3RequesterChargedHeaderHandler<T>) ((S3RequesterChargedResult) obj), httpResponse);
    }

    /* renamed from: a */
    public void m63264a(T t, HttpResponse httpResponse) {
        t.setRequesterCharged(httpResponse.m65963a().get(Headers.f8268ag) != null);
    }
}
