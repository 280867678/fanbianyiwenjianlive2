package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.C3601e;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.p283p.C3766g;
import com.bumptech.glide.p300t.C4019c;
import com.bumptech.glide.p300t.C4024f;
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
public class C3586j implements AbstractC3576d<InputStream> {

    /* renamed from: a */
    static final AbstractC3588b f14225a = new C3587a();

    /* renamed from: b */
    private final C3766g f14226b;

    /* renamed from: c */
    private final int f14227c;

    /* renamed from: d */
    private final AbstractC3588b f14228d;

    /* renamed from: e */
    private HttpURLConnection f14229e;

    /* renamed from: f */
    private InputStream f14230f;

    /* renamed from: g */
    private volatile boolean f14231g;

    /* renamed from: com.bumptech.glide.load.data.j$a */
    /* loaded from: classes.dex */
    private static class C3587a implements AbstractC3588b {
        C3587a() {
        }

        @Override // com.bumptech.glide.load.data.C3586j.AbstractC3588b
        /* renamed from: a */
        public HttpURLConnection mo14884a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.data.j$b */
    /* loaded from: classes.dex */
    public interface AbstractC3588b {
        /* renamed from: a */
        HttpURLConnection mo14884a(URL url);
    }

    public C3586j(C3766g c3766g, int i) {
        this(c3766g, i, f14225a);
    }

    C3586j(C3766g c3766g, int i, AbstractC3588b abstractC3588b) {
        this.f14226b = c3766g;
        this.f14227c = i;
        this.f14228d = abstractC3588b;
    }

    /* renamed from: c */
    private HttpURLConnection m14890c(URL url, Map<String, String> map) {
        try {
            HttpURLConnection mo14884a = this.f14228d.mo14884a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mo14884a.addRequestProperty(entry.getKey(), entry.getValue());
            }
            mo14884a.setConnectTimeout(this.f14227c);
            mo14884a.setReadTimeout(this.f14227c);
            mo14884a.setUseCaches(false);
            mo14884a.setDoInput(true);
            mo14884a.setInstanceFollowRedirects(false);
            return mo14884a;
        } catch (IOException e) {
            throw new C3601e("URL.openConnection threw", 0, e);
        }
    }

    /* renamed from: d */
    private static int m14889d(HttpURLConnection httpURLConnection) {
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
    private InputStream m14888f(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                inputStream = C4019c.m13896d(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                inputStream = httpURLConnection.getInputStream();
            }
            this.f14230f = inputStream;
            return this.f14230f;
        } catch (IOException e) {
            throw new C3601e("Failed to obtain InputStream", m14889d(httpURLConnection), e);
        }
    }

    /* renamed from: g */
    private static boolean m14887g(int i) {
        return i / 100 == 2;
    }

    /* renamed from: h */
    private static boolean m14886h(int i) {
        return i / 100 == 3;
    }

    /* renamed from: i */
    private InputStream m14885i(URL url, int i, URL url2, Map<String, String> map) {
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new C3601e("In re-direct loop", -1);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            HttpURLConnection m14890c = m14890c(url, map);
            this.f14229e = m14890c;
            try {
                m14890c.connect();
                this.f14230f = this.f14229e.getInputStream();
                if (this.f14231g) {
                    return null;
                }
                int m14889d = m14889d(this.f14229e);
                if (m14887g(m14889d)) {
                    return m14888f(this.f14229e);
                }
                if (!m14886h(m14889d)) {
                    if (m14889d == -1) {
                        throw new C3601e(m14889d);
                    }
                    try {
                        throw new C3601e(this.f14229e.getResponseMessage(), m14889d);
                    } catch (IOException e) {
                        throw new C3601e("Failed to get a response message", m14889d, e);
                    }
                }
                String headerField = this.f14229e.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
                if (TextUtils.isEmpty(headerField)) {
                    throw new C3601e("Received empty or null redirect url", m14889d);
                }
                try {
                    URL url3 = new URL(url, headerField);
                    mo8355b();
                    return m14885i(url3, i + 1, url, map);
                } catch (MalformedURLException e2) {
                    throw new C3601e("Bad redirect url: " + headerField, m14889d, e2);
                }
            } catch (IOException e3) {
                throw new C3601e("Failed to connect or obtain data", m14889d(this.f14229e), e3);
            }
        }
        throw new C3601e("Too many (> 5) redirects!", -1);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: a */
    public Class<InputStream> mo8356a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: b */
    public void mo8355b() {
        InputStream inputStream = this.f14230f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f14229e;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f14229e = null;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    public void cancel() {
        this.f14231g = true;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: e */
    public void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super InputStream> abstractC3577a) {
        StringBuilder sb;
        long m13888b = C4024f.m13888b();
        try {
            try {
                abstractC3577a.mo14502d(m14885i(this.f14226b.toURL(), 0, null, this.f14226b.getHeaders()));
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                abstractC3577a.mo14503c(e);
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
            sb.append(C4024f.m13889a(m13888b));
            Log.v("HttpUrlFetcher", sb.toString());
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + C4024f.m13889a(m13888b));
            }
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    public EnumC3568a getDataSource() {
        return EnumC3568a.REMOTE;
    }
}
