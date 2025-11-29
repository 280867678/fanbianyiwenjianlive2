package com.google.firebase.crashlytics.internal.network;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.CacheControl;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* loaded from: classes2.dex */
public class HttpRequest {

    /* renamed from: a */
    public static final OkHttpClient f27302a = new OkHttpClient().m3195r().m3187a(10000, TimeUnit.MILLISECONDS).m3188a();

    /* renamed from: b */
    public final HttpMethod f27303b;

    /* renamed from: c */
    public final String f27304c;

    /* renamed from: d */
    public final Map<String, String> f27305d;

    /* renamed from: f */
    public MultipartBody.Builder f27307f = null;

    /* renamed from: e */
    public final Map<String, String> f27306e = new HashMap();

    public HttpRequest(HttpMethod httpMethod, String str, Map<String, String> map) {
        this.f27303b = httpMethod;
        this.f27304c = str;
        this.f27305d = map;
    }

    /* renamed from: a */
    public HttpRequest m15880a(String str, String str2) {
        this.f27306e.put(str, str2);
        return this;
    }

    /* renamed from: b */
    public HttpRequest m15876b(String str, String str2) {
        this.f27307f = m15875c().m3225a(str, str2);
        return this;
    }

    /* renamed from: c */
    public final MultipartBody.Builder m15875c() {
        if (this.f27307f == null) {
            this.f27307f = new MultipartBody.Builder().m3222a(MultipartBody.f41539e);
        }
        return this.f27307f;
    }

    /* renamed from: d */
    public String m15874d() {
        return this.f27303b.name();
    }

    /* renamed from: a */
    public HttpRequest m15878a(Map.Entry<String, String> entry) {
        return m15880a(entry.getKey(), entry.getValue());
    }

    /* renamed from: b */
    public HttpResponse m15877b() throws IOException {
        return HttpResponse.m15870a(f27302a.mo3211a(m15881a()).execute());
    }

    /* renamed from: a */
    public HttpRequest m15879a(String str, String str2, String str3, File file) {
        this.f27307f = m15875c().m3224a(str, str2, RequestBody.m3145a(MediaType.m3229b(str3), file));
        return this;
    }

    /* renamed from: a */
    public final Request m15881a() {
        Request.Builder a = new Request.Builder().m3150a(new CacheControl.Builder().m3396b().m3398a());
        HttpUrl.Builder i = HttpUrl.m3269d(this.f27304c).m3262i();
        for (Map.Entry<String, String> entry : this.f27305d.entrySet()) {
            i = i.m3250a(entry.getKey(), entry.getValue());
        }
        Request.Builder a2 = a.m3148a(i.m3255a());
        for (Map.Entry<String, String> entry2 : this.f27306e.entrySet()) {
            a2 = a2.m3146b(entry2.getKey(), entry2.getValue());
        }
        MultipartBody.Builder builder = this.f27307f;
        return a2.m3151a(this.f27303b.name(), builder == null ? null : builder.m3226a()).m3155a();
    }
}
