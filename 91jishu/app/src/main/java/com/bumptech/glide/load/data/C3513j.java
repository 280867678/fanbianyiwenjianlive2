package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.C3528e;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.p278p.C3693g;
import com.bumptech.glide.p295t.C3946c;
import com.bumptech.glide.p295t.C3951f;
import com.just.agentweb.AgentWebPermissions;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.data.j */
/* loaded from: classes.dex */
public class C3513j implements AbstractC3503d<InputStream> {

    /* renamed from: a */
    static final AbstractC3515b f14052a = new C3514a();

    /* renamed from: b */
    private final C3693g f14053b;

    /* renamed from: c */
    private final int f14054c;

    /* renamed from: d */
    private final AbstractC3515b f14055d;

    /* renamed from: e */
    private HttpURLConnection f14056e;

    /* renamed from: f */
    private InputStream f14057f;

    /* renamed from: g */
    private volatile boolean f14058g;

    /* renamed from: com.bumptech.glide.load.data.j$a */
    /* loaded from: classes.dex */
    private static class C3514a implements AbstractC3515b {
        C3514a() {
        }

        @Override // com.bumptech.glide.load.data.C3513j.AbstractC3515b
        /* renamed from: a */
        public HttpURLConnection mo13973a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.data.j$b */
    /* loaded from: classes.dex */
    public interface AbstractC3515b {
        /* renamed from: a */
        HttpURLConnection mo13973a(URL url);
    }

    public C3513j(C3693g c3693g, int i) {
        this(c3693g, i, f14052a);
    }

    C3513j(C3693g c3693g, int i, AbstractC3515b abstractC3515b) {
        this.f14053b = c3693g;
        this.f14054c = i;
        this.f14055d = abstractC3515b;
    }

    /* renamed from: c */
    private HttpURLConnection m13979c(URL url, Map<String, String> map) {
        try {
            HttpURLConnection mo13973a = this.f14055d.mo13973a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mo13973a.addRequestProperty(entry.getKey(), entry.getValue());
            }
            mo13973a.setConnectTimeout(this.f14054c);
            mo13973a.setReadTimeout(this.f14054c);
            mo13973a.setUseCaches(false);
            mo13973a.setDoInput(true);
            mo13973a.setInstanceFollowRedirects(false);
            return mo13973a;
        } catch (IOException e) {
            throw new C3528e("URL.openConnection threw", 0, e);
        }
    }

    /* renamed from: d */
    private static int m13978d(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    /* renamed from: f */
    private InputStream m13977f(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                inputStream = C3946c.m12985d(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                inputStream = httpURLConnection.getInputStream();
            }
            this.f14057f = inputStream;
            return this.f14057f;
        } catch (IOException e) {
            throw new C3528e("Failed to obtain InputStream", m13978d(httpURLConnection), e);
        }
    }

    /* renamed from: g */
    private static boolean m13976g(int i) {
        return i / 100 == 2;
    }

    /* renamed from: h */
    private static boolean m13975h(int i) {
        return i / 100 == 3;
    }

    /* renamed from: i */
    private InputStream m13974i(URL url, int i, URL url2, Map<String, String> map) {
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new C3528e("In re-direct loop", -1);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            HttpURLConnection m13979c = m13979c(url, map);
            this.f14056e = m13979c;
            try {
                m13979c.connect();
                this.f14057f = this.f14056e.getInputStream();
                if (this.f14058g) {
                    return null;
                }
                int m13978d = m13978d(this.f14056e);
                if (m13976g(m13978d)) {
                    return m13977f(this.f14056e);
                }
                if (!m13975h(m13978d)) {
                    if (m13978d == -1) {
                        throw new C3528e(m13978d);
                    }
                    try {
                        throw new C3528e(this.f14056e.getResponseMessage(), m13978d);
                    } catch (IOException e) {
                        throw new C3528e("Failed to get a response message", m13978d, e);
                    }
                }
                String headerField = this.f14056e.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
                if (TextUtils.isEmpty(headerField)) {
                    throw new C3528e("Received empty or null redirect url", m13978d);
                }
                try {
                    URL url3 = new URL(url, headerField);
                    mo7546b();
                    return m13974i(url3, i + 1, url, map);
                } catch (MalformedURLException e2) {
                    throw new C3528e("Bad redirect url: " + headerField, m13978d, e2);
                }
            } catch (IOException e3) {
                throw new C3528e("Failed to connect or obtain data", m13978d(this.f14056e), e3);
            }
        }
        throw new C3528e("Too many (> 5) redirects!", -1);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: a */
    public Class<InputStream> mo7547a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: b */
    public void mo7546b() {
        InputStream inputStream = this.f14057f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f14056e;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f14056e = null;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    public void cancel() {
        this.f14058g = true;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: e */
    public void mo7545e(EnumC3448h enumC3448h, AbstractC3503d.AbstractC3504a<? super InputStream> abstractC3504a) {
        StringBuilder sb;
        long m12977b = C3951f.m12977b();
        try {
            try {
                abstractC3504a.mo13591d(m13974i(this.f14053b.toURL(), 0, null, this.f14053b.getHeaders()));
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                abstractC3504a.mo13592c(e);
                if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                    return;
                }
                sb = new StringBuilder();
            }
            if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                return;
            }
            sb = new StringBuilder();
            sb.append("Finished http url fetcher fetch in ");
            sb.append(C3951f.m12978a(m12977b));
            Log.v("HttpUrlFetcher", sb.toString());
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + C3951f.m12978a(m12977b));
            }
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    public EnumC3495a getDataSource() {
        return EnumC3495a.REMOTE;
    }
}
