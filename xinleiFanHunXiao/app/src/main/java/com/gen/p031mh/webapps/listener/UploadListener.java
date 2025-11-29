package com.gen.p031mh.webapps.listener;

import okhttp3.Response;

/* renamed from: com.gen.mh.webapps.listener.UploadListener */
/* loaded from: classes6.dex */
public interface UploadListener {
    void onProgress(long j, long j2);

    void onResponse(Response response);
}
