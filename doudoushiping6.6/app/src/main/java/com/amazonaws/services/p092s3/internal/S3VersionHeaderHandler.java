package com.amazonaws.services.p092s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.internal.S3VersionResult;

/* renamed from: com.amazonaws.services.s3.internal.S3VersionHeaderHandler */
/* loaded from: classes2.dex */
public class S3VersionHeaderHandler<T extends S3VersionResult> implements HeaderHandler<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazonaws.services.p092s3.internal.HeaderHandler
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo63236a(Object obj, HttpResponse httpResponse) {
        m63259a((S3VersionHeaderHandler<T>) ((S3VersionResult) obj), httpResponse);
    }

    /* renamed from: a */
    public void m63259a(T t, HttpResponse httpResponse) {
        t.setVersionId(httpResponse.m65963a().get(Headers.f8294r));
    }
}
