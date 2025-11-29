package com.tencent.qcloud.core.http;

import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes2.dex */
public abstract class QCloudHttpRetryHandler {
    public static QCloudHttpRetryHandler DEFAULT = new C3443a();

    /* renamed from: com.tencent.qcloud.core.http.QCloudHttpRetryHandler$a */
    /* loaded from: classes2.dex */
    public static class C3443a extends QCloudHttpRetryHandler {
        @Override // com.tencent.qcloud.core.http.QCloudHttpRetryHandler
        public boolean shouldRetry(Request request, Response response, Exception exc) {
            return true;
        }
    }

    public abstract boolean shouldRetry(Request request, Response response, Exception exc);
}
