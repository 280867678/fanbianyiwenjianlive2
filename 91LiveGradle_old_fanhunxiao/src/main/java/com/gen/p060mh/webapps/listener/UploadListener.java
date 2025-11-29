package com.gen.p060mh.webapps.listener;

import okhttp3.Response;

/* renamed from: com.gen.mh.webapps.listener.UploadListener */
public interface UploadListener {
    void onProgress(long j, long j2);

    void onResponse(Response response);
}
