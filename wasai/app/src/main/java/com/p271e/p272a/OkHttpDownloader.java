package com.p271e.p272a;

import android.content.Context;
import android.net.Uri;
import com.p271e.p272a.Downloader;
import com.squareup.okhttp.Cache;
import com.squareup.okhttp.CacheControl;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* renamed from: com.e.a.s */
/* loaded from: classes.dex */
public class OkHttpDownloader implements Downloader {

    /* renamed from: a */
    private final OkHttpClient f14713a;

    /* renamed from: a */
    private static OkHttpClient m10103a() {
        OkHttpClient okHttpClient = new OkHttpClient();
        okHttpClient.setConnectTimeout(15000L, TimeUnit.MILLISECONDS);
        okHttpClient.setReadTimeout(20000L, TimeUnit.MILLISECONDS);
        okHttpClient.setWriteTimeout(20000L, TimeUnit.MILLISECONDS);
        return okHttpClient;
    }

    public OkHttpDownloader(Context context) {
        this(C2962ae.m10191b(context));
    }

    public OkHttpDownloader(File file) {
        this(file, C2962ae.m10198a(file));
    }

    public OkHttpDownloader(File file, long j) {
        this(m10103a());
        try {
            this.f14713a.setCache(new Cache(file, j));
        } catch (IOException unused) {
        }
    }

    public OkHttpDownloader(OkHttpClient okHttpClient) {
        this.f14713a = okHttpClient;
    }

    @Override // com.p271e.p272a.Downloader
    /* renamed from: a */
    public Downloader.C2984a mo10102a(Uri uri, int i) throws IOException {
        CacheControl cacheControl;
        if (i == 0) {
            cacheControl = null;
        } else if (NetworkPolicy.m10104c(i)) {
            cacheControl = CacheControl.FORCE_CACHE;
        } else {
            CacheControl.Builder builder = new CacheControl.Builder();
            if (!NetworkPolicy.m10106a(i)) {
                builder.noCache();
            }
            if (!NetworkPolicy.m10105b(i)) {
                builder.noStore();
            }
            cacheControl = builder.build();
        }
        Request.Builder url = new Request.Builder().url(uri.toString());
        if (cacheControl != null) {
            url.cacheControl(cacheControl);
        }
        Response execute = this.f14713a.newCall(url.build()).execute();
        int code = execute.code();
        if (code < 300) {
            boolean z = execute.cacheResponse() != null;
            ResponseBody body = execute.body();
            return new Downloader.C2984a(body.byteStream(), z, body.contentLength());
        }
        execute.body().close();
        throw new Downloader.C2985b(code + " " + execute.message(), i, code);
    }
}
