package com.taobao.sophix.p376d.p377a;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* renamed from: com.taobao.sophix.d.a.b */
/* loaded from: classes.dex */
public class C6370b implements AbstractC6371c {

    /* renamed from: a */
    private HttpURLConnection f23553a;

    @Override // com.taobao.sophix.p376d.p377a.AbstractC6371c
    /* renamed from: a */
    public void mo23340a() {
        this.f23553a.connect();
    }

    @Override // com.taobao.sophix.p376d.p377a.AbstractC6371c
    /* renamed from: a */
    public void mo23341a(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        this.f23553a = httpURLConnection;
        httpURLConnection.setConnectTimeout(5000);
        this.f23553a.setReadTimeout(5000);
        this.f23553a.setUseCaches(false);
        this.f23553a.setDoInput(true);
        this.f23553a.setInstanceFollowRedirects(false);
    }

    @Override // com.taobao.sophix.p376d.p377a.AbstractC6371c
    /* renamed from: a */
    public void mo23342a(String str, String str2) {
        HttpURLConnection httpURLConnection = this.f23553a;
        if (httpURLConnection != null) {
            httpURLConnection.addRequestProperty(str, str2);
        }
    }

    @Override // com.taobao.sophix.p376d.p377a.AbstractC6371c
    /* renamed from: b */
    public int mo23343b() {
        return this.f23553a.getResponseCode();
    }

    @Override // com.taobao.sophix.p376d.p377a.AbstractC6371c
    /* renamed from: c */
    public Map<String, List<String>> mo23344c() {
        return this.f23553a.getHeaderFields();
    }

    @Override // com.taobao.sophix.p376d.p377a.AbstractC6371c
    /* renamed from: d */
    public InputStream mo23345d() {
        return this.f23553a.getInputStream();
    }

    @Override // com.taobao.sophix.p376d.p377a.AbstractC6371c
    /* renamed from: e */
    public void mo23346e() {
        HttpURLConnection httpURLConnection = this.f23553a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
