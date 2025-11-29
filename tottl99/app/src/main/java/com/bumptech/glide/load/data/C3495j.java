package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.C3510e;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.p279p.C3675g;
import com.bumptech.glide.p296t.C3928c;
import com.bumptech.glide.p296t.C3933f;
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
public class C3495j implements AbstractC3485d<InputStream> {

    /* renamed from: a */
    static final AbstractC3497b f14046a = new C3496a();

    /* renamed from: b */
    private final C3675g f14047b;

    /* renamed from: c */
    private final int f14048c;

    /* renamed from: d */
    private final AbstractC3497b f14049d;

    /* renamed from: e */
    private HttpURLConnection f14050e;

    /* renamed from: f */
    private InputStream f14051f;

    /* renamed from: g */
    private volatile boolean f14052g;

    /* renamed from: com.bumptech.glide.load.data.j$a */
    /* loaded from: classes.dex */
    private static class C3496a implements AbstractC3497b {
        C3496a() {
        }

        @Override // com.bumptech.glide.load.data.C3495j.AbstractC3497b
        /* renamed from: a */
        public HttpURLConnection mo12979a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.data.j$b */
    /* loaded from: classes.dex */
    public interface AbstractC3497b {
        /* renamed from: a */
        HttpURLConnection mo12979a(URL url);
    }

    public C3495j(C3675g c3675g, int i) {
        this(c3675g, i, f14046a);
    }

    C3495j(C3675g c3675g, int i, AbstractC3497b abstractC3497b) {
        this.f14047b = c3675g;
        this.f14048c = i;
        this.f14049d = abstractC3497b;
    }

    /* renamed from: c */
    private HttpURLConnection m15951c(URL url, Map<String, String> map) {
        try {
            HttpURLConnection mo12979a = this.f14049d.mo12979a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mo12979a.addRequestProperty(entry.getKey(), entry.getValue());
            }
            mo12979a.setConnectTimeout(this.f14048c);
            mo12979a.setReadTimeout(this.f14048c);
            mo12979a.setUseCaches(false);
            mo12979a.setDoInput(true);
            mo12979a.setInstanceFollowRedirects(false);
            return mo12979a;
        } catch (IOException e) {
            throw new C3510e("URL.openConnection threw", 0, e);
        }
    }

    /* renamed from: d */
    private static int m15952d(HttpURLConnection httpURLConnection) {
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
    private InputStream m15953f(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                inputStream = C3928c.m17415d(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                inputStream = httpURLConnection.getInputStream();
            }
            this.f14051f = inputStream;
            return this.f14051f;
        } catch (IOException e) {
            throw new C3510e("Failed to obtain InputStream", m15952d(httpURLConnection), e);
        }
    }

    /* renamed from: g */
    private static boolean m15954g(int i) {
        return i / 100 == 2;
    }

    /* renamed from: h */
    private static boolean m15955h(int i) {
        return i / 100 == 3;
    }

    /* renamed from: i */
    private InputStream m15956i(URL url, int i, URL url2, Map<String, String> map) {
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new C3510e("In re-direct loop", -1);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            HttpURLConnection m15951c = m15951c(url, map);
            this.f14050e = m15951c;
            try {
                m15951c.connect();
                this.f14051f = this.f14050e.getInputStream();
                if (this.f14052g) {
                    return null;
                }
                int m15952d = m15952d(this.f14050e);
                if (m15954g(m15952d)) {
                    return m15953f(this.f14050e);
                }
                if (!m15955h(m15952d)) {
                    if (m15952d == -1) {
                        throw new C3510e(m15952d);
                    }
                    try {
                        throw new C3510e(this.f14050e.getResponseMessage(), m15952d);
                    } catch (IOException e) {
                        throw new C3510e("Failed to get a response message", m15952d, e);
                    }
                }
                String headerField = this.f14050e.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
                if (TextUtils.isEmpty(headerField)) {
                    throw new C3510e("Received empty or null redirect url", m15952d);
                }
                try {
                    URL url3 = new URL(url, headerField);
                    mo12954b();
                    return m15956i(url3, i + 1, url, map);
                } catch (MalformedURLException e2) {
                    throw new C3510e("Bad redirect url: " + headerField, m15952d, e2);
                }
            } catch (IOException e3) {
                throw new C3510e("Failed to connect or obtain data", m15952d(this.f14050e), e3);
            }
        }
        throw new C3510e("Too many (> 5) redirects!", -1);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: a */
    public Class<InputStream> mo12949a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: b */
    public void mo12954b() {
        InputStream inputStream = this.f14051f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f14050e;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f14050e = null;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    public void cancel() {
        this.f14052g = true;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: e */
    public void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super InputStream> abstractC3486a) {
        StringBuilder sb;
        long m17423b = C3933f.m17423b();
        try {
            try {
                abstractC3486a.mo12966d(m15956i(this.f14047b.toURL(), 0, null, this.f14047b.getHeaders()));
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                abstractC3486a.mo12965c(e);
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
            sb.append(C3933f.m17422a(m17423b));
            Log.v("HttpUrlFetcher", sb.toString());
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + C3933f.m17422a(m17423b));
            }
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    public EnumC3477a getDataSource() {
        return EnumC3477a.REMOTE;
    }
}
