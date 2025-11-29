package com.p271e.p272a;

import android.content.Context;
import android.net.Uri;
import android.net.http.HttpResponseCache;
import android.os.Build;
import com.p271e.p272a.Downloader;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* renamed from: com.e.a.ad */
/* loaded from: classes.dex */
public class UrlConnectionDownloader implements Downloader {

    /* renamed from: a */
    static volatile Object f14613a;

    /* renamed from: b */
    private static final Object f14614b = new Object();

    /* renamed from: c */
    private static final ThreadLocal<StringBuilder> f14615c = new ThreadLocal<StringBuilder>() { // from class: com.e.a.ad.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    /* renamed from: d */
    private final Context f14616d;

    public UrlConnectionDownloader(Context context) {
        this.f14616d = context.getApplicationContext();
    }

    /* renamed from: a */
    protected HttpURLConnection m10212a(Uri uri) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri.toString()).openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(20000);
        return httpURLConnection;
    }

    @Override // com.p271e.p272a.Downloader
    /* renamed from: a */
    public Downloader.C2984a mo10102a(Uri uri, int i) throws IOException {
        String str;
        if (Build.VERSION.SDK_INT >= 14) {
            m10213a(this.f14616d);
        }
        HttpURLConnection a = m10212a(uri);
        a.setUseCaches(true);
        if (i != 0) {
            if (NetworkPolicy.m10104c(i)) {
                str = "only-if-cached,max-age=2147483647";
            } else {
                StringBuilder sb = f14615c.get();
                sb.setLength(0);
                if (!NetworkPolicy.m10106a(i)) {
                    sb.append("no-cache");
                }
                if (!NetworkPolicy.m10105b(i)) {
                    if (sb.length() > 0) {
                        sb.append(',');
                    }
                    sb.append("no-store");
                }
                str = sb.toString();
            }
            a.setRequestProperty(COSRequestHeaderKey.CACHE_CONTROL, str);
        }
        int responseCode = a.getResponseCode();
        if (responseCode < 300) {
            return new Downloader.C2984a(a.getInputStream(), C2962ae.m10195a(a.getHeaderField("X-Android-Response-Source")), a.getHeaderFieldInt(HttpConstants.Header.CONTENT_LENGTH, -1));
        }
        a.disconnect();
        throw new Downloader.C2985b(responseCode + " " + a.getResponseMessage(), i, responseCode);
    }

    /* renamed from: a */
    private static void m10213a(Context context) {
        if (f14613a == null) {
            try {
                synchronized (f14614b) {
                    if (f14613a == null) {
                        f14613a = C2961a.m10210a(context);
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UrlConnectionDownloader.java */
    /* renamed from: com.e.a.ad$a */
    /* loaded from: classes.dex */
    public static class C2961a {
        /* renamed from: a */
        static Object m10210a(Context context) throws IOException {
            File b = C2962ae.m10191b(context);
            HttpResponseCache installed = HttpResponseCache.getInstalled();
            return installed == null ? HttpResponseCache.install(b, C2962ae.m10198a(b)) : installed;
        }
    }
}
