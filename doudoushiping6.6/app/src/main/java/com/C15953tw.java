package com;

import android.text.TextUtils;
import android.util.Log;
import arm.q6;
import arm.t7;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* compiled from: ۖۖۖۢۢۖۖۖۖۖۢۢۖۢۢۢۢۢۖۢۢۖۢۢۖۢۖۖۖۖ */
/* renamed from: com.tw */
/* loaded from: classes6.dex */
public class C15953tw implements t7<InputStream> {

    /* renamed from: g */
    public static final AbstractC15951tu f49475g = new C15952tv();

    /* renamed from: a */
    public final C8504mr f49476a;

    /* renamed from: b */
    public final int f49477b;

    /* renamed from: c */
    public final AbstractC15951tu f49478c;

    /* renamed from: d */
    public HttpURLConnection f49479d;

    /* renamed from: e */
    public InputStream f49480e;

    /* renamed from: f */
    public volatile boolean f49481f;

    public C15953tw(C8504mr mrVar, int i) {
        AbstractC15951tu tuVar = f49475g;
        this.f49476a = mrVar;
        this.f49477b = i;
        this.f49478c = tuVar;
    }

    /* renamed from: a */
    public Class<InputStream> m24770a() {
        return InputStream.class;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public void m24769a(q6 q6Var, t7.a<? super InputStream> aVar) {
        long a = C11371qD.m33717a();
        try {
            try {
                aVar.m68462a(m24768a(this.f49476a.m42221b(), 0, null, this.f49476a.f27478b.mo42116a()));
                if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                    return;
                }
            } catch (IOException e) {
                Log.isLoggable("HttpUrlFetcher", 3);
                aVar.m68463a(e);
                if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                    return;
                }
            }
            C11371qD.m33716a(a);
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                C11371qD.m33716a(a);
            }
            throw th;
        }
    }

    /* renamed from: b */
    public void m24767b() {
        InputStream inputStream = this.f49480e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f49479d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f49479d = null;
    }

    /* renamed from: c */
    public void m24766c() {
        this.f49481f = true;
    }

    /* renamed from: d */
    public EnumC4534do m24765d() {
        return EnumC4534do.REMOTE;
    }

    /* renamed from: a */
    public final InputStream m24768a(URL url, int i, URL url2, Map<String, String> map) {
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new C5906gn("In re-direct loop");
                    }
                } catch (URISyntaxException unused) {
                }
            }
            if (((C15952tv) this.f49478c) != null) {
                this.f49479d = (HttpURLConnection) url.openConnection();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    this.f49479d.addRequestProperty(entry.getKey(), entry.getValue());
                }
                this.f49479d.setConnectTimeout(this.f49477b);
                this.f49479d.setReadTimeout(this.f49477b);
                boolean z = false;
                this.f49479d.setUseCaches(false);
                this.f49479d.setDoInput(true);
                this.f49479d.setInstanceFollowRedirects(false);
                this.f49479d.connect();
                this.f49480e = this.f49479d.getInputStream();
                if (this.f49481f) {
                    return null;
                }
                int responseCode = this.f49479d.getResponseCode();
                int i2 = responseCode / 100;
                if (i2 == 2) {
                    HttpURLConnection httpURLConnection = this.f49479d;
                    if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                        this.f49480e = new C8538nY(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
                    } else {
                        if (Log.isLoggable("HttpUrlFetcher", 3)) {
                            httpURLConnection.getContentEncoding();
                        }
                        this.f49480e = httpURLConnection.getInputStream();
                    }
                    return this.f49480e;
                }
                if (i2 == 3) {
                    z = true;
                }
                if (z) {
                    String headerField = this.f49479d.getHeaderField("Location");
                    if (!TextUtils.isEmpty(headerField)) {
                        URL url3 = new URL(url, headerField);
                        m24767b();
                        return m24768a(url3, i + 1, url, map);
                    }
                    throw new C5906gn("Received empty or null redirect url");
                } else if (responseCode == -1) {
                    throw new C5906gn(responseCode);
                } else {
                    throw new C5906gn(this.f49479d.getResponseMessage(), responseCode);
                }
            } else {
                throw null;
            }
        } else {
            throw new C5906gn("Too many (> 5) redirects!");
        }
    }
}
