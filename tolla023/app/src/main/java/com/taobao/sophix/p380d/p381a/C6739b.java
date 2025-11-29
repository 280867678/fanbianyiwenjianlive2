package com.taobao.sophix.p380d.p381a;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* renamed from: com.taobao.sophix.d.a.b */
/* loaded from: classes.dex */
public class C6739b implements AbstractC6740c {

    /* renamed from: a */
    private HttpURLConnection f26468a;

    @Override // com.taobao.sophix.p380d.p381a.AbstractC6740c
    /* renamed from: a */
    public void mo4792a() {
        this.f26468a.connect();
    }

    @Override // com.taobao.sophix.p380d.p381a.AbstractC6740c
    /* renamed from: a */
    public void mo4791a(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        this.f26468a = httpURLConnection;
        httpURLConnection.setConnectTimeout(5000);
        this.f26468a.setReadTimeout(5000);
        this.f26468a.setUseCaches(false);
        this.f26468a.setDoInput(true);
        this.f26468a.setInstanceFollowRedirects(false);
    }

    @Override // com.taobao.sophix.p380d.p381a.AbstractC6740c
    /* renamed from: a */
    public void mo4790a(String str, String str2) {
        HttpURLConnection httpURLConnection = this.f26468a;
        if (httpURLConnection != null) {
            httpURLConnection.addRequestProperty(str, str2);
        }
    }

    @Override // com.taobao.sophix.p380d.p381a.AbstractC6740c
    /* renamed from: b */
    public int mo4789b() {
        return this.f26468a.getResponseCode();
    }

    @Override // com.taobao.sophix.p380d.p381a.AbstractC6740c
    /* renamed from: c */
    public Map<String, List<String>> mo4788c() {
        return this.f26468a.getHeaderFields();
    }

    @Override // com.taobao.sophix.p380d.p381a.AbstractC6740c
    /* renamed from: d */
    public InputStream mo4787d() {
        return this.f26468a.getInputStream();
    }

    @Override // com.taobao.sophix.p380d.p381a.AbstractC6740c
    /* renamed from: e */
    public void mo4786e() {
        HttpURLConnection httpURLConnection = this.f26468a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
