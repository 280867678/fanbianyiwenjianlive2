package com.amazonaws.services.s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.s3.internal.S3RequesterChargedResult;

/* loaded from: classes.dex */
public class S3RequesterChargedHeaderHandler<T extends S3RequesterChargedResult> implements HeaderHandler<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazonaws.services.s3.internal.HeaderHandler
    public /* bridge */ /* synthetic */ void a(Object obj, HttpResponse httpResponse) {
        a((S3RequesterChargedHeaderHandler<T>) ((S3RequesterChargedResult) obj), httpResponse);
    }

    public void a(T t, HttpResponse httpResponse) {
        t.setRequesterCharged(httpResponse.b().get("x-amz-request-charged") != null);
    }
}
