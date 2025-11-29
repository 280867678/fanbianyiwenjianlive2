package com.taobao.sophix.p375d.p376a;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* renamed from: com.taobao.sophix.d.a.b */
/* loaded from: classes.dex */
public class C6397b implements AbstractC6398c {

    /* renamed from: a */
    private HttpURLConnection f25710a;

    @Override // com.taobao.sophix.p375d.p376a.AbstractC6398c
    /* renamed from: a */
    public void mo4663a() {
        this.f25710a.connect();
    }

    @Override // com.taobao.sophix.p375d.p376a.AbstractC6398c
    /* renamed from: a */
    public void mo4662a(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        this.f25710a = httpURLConnection;
        httpURLConnection.setConnectTimeout(5000);
        this.f25710a.setReadTimeout(5000);
        this.f25710a.setUseCaches(false);
        this.f25710a.setDoInput(true);
        this.f25710a.setInstanceFollowRedirects(false);
    }

    @Override // com.taobao.sophix.p375d.p376a.AbstractC6398c
    /* renamed from: a */
    public void mo4661a(String str, String str2) {
        HttpURLConnection httpURLConnection = this.f25710a;
        if (httpURLConnection != null) {
            httpURLConnection.addRequestProperty(str, str2);
        }
    }

    @Override // com.taobao.sophix.p375d.p376a.AbstractC6398c
    /* renamed from: b */
    public int mo4660b() {
        return this.f25710a.getResponseCode();
    }

    @Override // com.taobao.sophix.p375d.p376a.AbstractC6398c
    /* renamed from: c */
    public Map<String, List<String>> mo4659c() {
        return this.f25710a.getHeaderFields();
    }

    @Override // com.taobao.sophix.p375d.p376a.AbstractC6398c
    /* renamed from: d */
    public InputStream mo4658d() {
        return this.f25710a.getInputStream();
    }

    @Override // com.taobao.sophix.p375d.p376a.AbstractC6398c
    /* renamed from: e */
    public void mo4657e() {
        HttpURLConnection httpURLConnection = this.f25710a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
