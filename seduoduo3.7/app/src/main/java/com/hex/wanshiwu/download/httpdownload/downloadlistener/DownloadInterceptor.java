package com.hex.wanshiwu.download.httpdownload.downloadlistener;

import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* loaded from: classes2.dex */
public class DownloadInterceptor implements Interceptor {

    /* renamed from: a */
    public DownloadProgressListener f28601a;

    public DownloadInterceptor(DownloadProgressListener downloadProgressListener) {
        this.f28601a = downloadProgressListener;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Response a = chain.mo2863a(chain.mo2856y());
        return a.m3124i().m3111a(new DownloadResponseBody(a.m3134a(), this.f28601a)).m3122a();
    }
}
