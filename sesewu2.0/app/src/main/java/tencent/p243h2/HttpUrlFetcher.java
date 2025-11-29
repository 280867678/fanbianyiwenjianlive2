package tencent.p243h2;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import tencent.p085c2.Priority;
import tencent.p118d3.ContentLengthInputStream;
import tencent.p118d3.LogTime;
import tencent.p212g2.C2087e;
import tencent.p212g2.DataSource;
import tencent.p243h2.DataFetcher;
import tencent.p429n2.GlideUrl;
import tencent.p583s1.outline;

/* renamed from: tencent.h2.j */
/* loaded from: classes.dex */
public class HttpUrlFetcher implements DataFetcher<InputStream> {

    /* renamed from: f */
    public static final AbstractC2227b f10065f = new C2226a();

    /* renamed from: a */
    public final GlideUrl f10066a;

    /* renamed from: b */
    public final int f10067b;

    /* renamed from: c */
    public HttpURLConnection f10068c;

    /* renamed from: d */
    public InputStream f10069d;

    /* renamed from: e */
    public volatile boolean f10070e;

    /* compiled from: HttpUrlFetcher.java */
    /* renamed from: tencent.h2.j$a */
    /* loaded from: classes.dex */
    public static class C2226a implements AbstractC2227b {
    }

    /* compiled from: HttpUrlFetcher.java */
    /* renamed from: tencent.h2.j$b */
    /* loaded from: classes.dex */
    public interface AbstractC2227b {
    }

    public HttpUrlFetcher(GlideUrl gVar, int i) {
        this.f10066a = gVar;
        this.f10067b = i;
    }

    /* renamed from: c */
    public static int m8358c(HttpURLConnection httpURLConnection) {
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

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: a */
    public Class<InputStream> mo102a() {
        return InputStream.class;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: b */
    public void mo101b() {
        InputStream inputStream = this.f10069d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f10068c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f10068c = null;
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        this.f10070e = true;
    }

    /* renamed from: d */
    public final InputStream m8357d(URL url, int i, URL url2, Map<String, String> map) {
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new C2087e("In re-direct loop", -1, null);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            boolean z = false;
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                }
                httpURLConnection.setConnectTimeout(this.f10067b);
                httpURLConnection.setReadTimeout(this.f10067b);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setInstanceFollowRedirects(false);
                this.f10068c = httpURLConnection;
                try {
                    httpURLConnection.connect();
                    this.f10069d = this.f10068c.getInputStream();
                    if (this.f10070e) {
                        return null;
                    }
                    int c = m8358c(this.f10068c);
                    int i2 = c / 100;
                    if (i2 == 2) {
                        HttpURLConnection httpURLConnection2 = this.f10068c;
                        try {
                            if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                                this.f10069d = new ContentLengthInputStream(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                            } else {
                                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                                }
                                this.f10069d = httpURLConnection2.getInputStream();
                            }
                            return this.f10069d;
                        } catch (IOException e) {
                            throw new C2087e("Failed to obtain InputStream", m8358c(httpURLConnection2), e);
                        }
                    } else {
                        if (i2 == 3) {
                            z = true;
                        }
                        if (z) {
                            String headerField = this.f10068c.getHeaderField("Location");
                            if (!TextUtils.isEmpty(headerField)) {
                                try {
                                    URL url3 = new URL(url, headerField);
                                    mo101b();
                                    return m8357d(url3, i + 1, url, map);
                                } catch (MalformedURLException e2) {
                                    throw new C2087e(outline.m3662D("Bad redirect url: ", headerField), c, e2);
                                }
                            } else {
                                throw new C2087e("Received empty or null redirect url", c, null);
                            }
                        } else if (c == -1) {
                            throw new C2087e("Http request failed", c, null);
                        } else {
                            try {
                                throw new C2087e(this.f10068c.getResponseMessage(), c, null);
                            } catch (IOException e3) {
                                throw new C2087e("Failed to get a response message", c, e3);
                            }
                        }
                    }
                } catch (IOException e4) {
                    throw new C2087e("Failed to connect or obtain data", m8358c(this.f10068c), e4);
                }
            } catch (IOException e5) {
                throw new C2087e("URL.openConnection threw", 0, e5);
            }
        } else {
            throw new C2087e("Too many (> 5) redirects!", -1, null);
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super InputStream> aVar) {
        StringBuilder sb;
        int i = LogTime.f7202b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                GlideUrl gVar2 = this.f10066a;
                if (gVar2.f14202f == null) {
                    gVar2.f14202f = new URL(gVar2.m6894e());
                }
                aVar.mo6886d(m8357d(gVar2.f14202f, 0, null, this.f10066a.m6895d()));
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                aVar.mo6887c(e);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    sb = new StringBuilder();
                } else {
                    return;
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(LogTime.m9262a(elapsedRealtimeNanos));
                Log.v("HttpUrlFetcher", sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                StringBuilder T = outline.m3646T("Finished http url fetcher fetch in ");
                T.append(LogTime.m9262a(elapsedRealtimeNanos));
                Log.v("HttpUrlFetcher", T.toString());
            }
            throw th;
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
