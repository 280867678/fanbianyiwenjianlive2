package com.google.firebase.crashlytics.internal.network;

import java.io.IOException;
import okhttp3.Headers;
import okhttp3.Response;

/* loaded from: classes2.dex */
public class HttpResponse {

    /* renamed from: a */
    public int f27308a;

    /* renamed from: b */
    public String f27309b;

    /* renamed from: c */
    public Headers f27310c;

    public HttpResponse(int i, String str, Headers headers) {
        this.f27308a = i;
        this.f27309b = str;
        this.f27310c = headers;
    }

    /* renamed from: a */
    public static HttpResponse m15870a(Response response) throws IOException {
        return new HttpResponse(response.m3130c(), response.m3134a() == null ? null : response.m3134a().m3096h(), response.m3128e());
    }

    /* renamed from: b */
    public int m15869b() {
        return this.f27308a;
    }

    /* renamed from: a */
    public String m15872a() {
        return this.f27309b;
    }

    /* renamed from: a */
    public String m15871a(String str) {
        return this.f27310c.m3298b(str);
    }
}
