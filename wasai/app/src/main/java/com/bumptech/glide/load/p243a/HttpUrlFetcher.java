package com.bumptech.glide.load.p243a;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p250c.GlideUrl;
import com.bumptech.glide.p241g.ContentLengthInputStream;
import com.bumptech.glide.p241g.LogTime;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.a.j */
/* loaded from: classes.dex */
public class HttpUrlFetcher implements DataFetcher<InputStream> {

    /* renamed from: a */
    static final AbstractC2744b f13744a = new C2743a();

    /* renamed from: b */
    private final GlideUrl f13745b;

    /* renamed from: c */
    private final int f13746c;

    /* renamed from: d */
    private final AbstractC2744b f13747d;

    /* renamed from: e */
    private HttpURLConnection f13748e;

    /* renamed from: f */
    private InputStream f13749f;

    /* renamed from: g */
    private volatile boolean f13750g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUrlFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.j$b */
    /* loaded from: classes.dex */
    public interface AbstractC2744b {
        /* renamed from: a */
        HttpURLConnection mo11085a(URL url) throws IOException;
    }

    public HttpUrlFetcher(GlideUrl gVar, int i) {
        this(gVar, i, f13744a);
    }

    HttpUrlFetcher(GlideUrl gVar, int i, AbstractC2744b bVar) {
        this.f13745b = gVar;
        this.f13746c = i;
        this.f13747d = bVar;
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: a */
    public void mo10703a(Priority gVar, DataFetcher.AbstractC2739a<? super InputStream> aVar) {
        StringBuilder sb;
        String str;
        long a = LogTime.m11226a();
        try {
            try {
                aVar.mo10726a((DataFetcher.AbstractC2739a<? super InputStream>) m11087a(this.f13745b.m10757a(), 0, null, this.f13745b.m10756b()));
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                aVar.mo10727a((Exception) e);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    str = "HttpUrlFetcher";
                    sb = new StringBuilder();
                } else {
                    return;
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                str = "HttpUrlFetcher";
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(LogTime.m11225a(a));
                Log.v(str, sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + LogTime.m11225a(a));
            }
            throw th;
        }
    }

    /* renamed from: a */
    private InputStream m11087a(URL url, int i, URL url2, Map<String, String> map) throws IOException {
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new HttpException("In re-direct loop");
                    }
                } catch (URISyntaxException unused) {
                }
            }
            this.f13748e = this.f13747d.mo11085a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f13748e.addRequestProperty(entry.getKey(), entry.getValue());
            }
            this.f13748e.setConnectTimeout(this.f13746c);
            this.f13748e.setReadTimeout(this.f13746c);
            this.f13748e.setUseCaches(false);
            this.f13748e.setDoInput(true);
            this.f13748e.setInstanceFollowRedirects(false);
            this.f13748e.connect();
            this.f13749f = this.f13748e.getInputStream();
            if (this.f13750g) {
                return null;
            }
            int responseCode = this.f13748e.getResponseCode();
            if (m11089a(responseCode)) {
                return m11088a(this.f13748e);
            }
            if (m11086b(responseCode)) {
                String headerField = this.f13748e.getHeaderField("Location");
                if (!TextUtils.isEmpty(headerField)) {
                    URL url3 = new URL(url, headerField);
                    mo10702b();
                    return m11087a(url3, i + 1, url, map);
                }
                throw new HttpException("Received empty or null redirect url");
            } else if (responseCode == -1) {
                throw new HttpException(responseCode);
            } else {
                throw new HttpException(this.f13748e.getResponseMessage(), responseCode);
            }
        } else {
            throw new HttpException("Too many (> 5) redirects!");
        }
    }

    /* renamed from: a */
    private static boolean m11089a(int i) {
        return i / 100 == 2;
    }

    /* renamed from: b */
    private static boolean m11086b(int i) {
        return i / 100 == 3;
    }

    /* renamed from: a */
    private InputStream m11088a(HttpURLConnection httpURLConnection) throws IOException {
        if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
            this.f13749f = ContentLengthInputStream.m11233a(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
        } else {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
            }
            this.f13749f = httpURLConnection.getInputStream();
        }
        return this.f13749f;
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: b */
    public void mo10702b() {
        InputStream inputStream = this.f13749f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f13748e;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f13748e = null;
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: c */
    public void mo10701c() {
        this.f13750g = true;
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: a */
    public Class<InputStream> mo10704a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: d */
    public DataSource mo10700d() {
        return DataSource.REMOTE;
    }

    /* compiled from: HttpUrlFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.j$a */
    /* loaded from: classes.dex */
    private static class C2743a implements AbstractC2744b {
        C2743a() {
        }

        @Override // com.bumptech.glide.load.p243a.HttpUrlFetcher.AbstractC2744b
        /* renamed from: a */
        public HttpURLConnection mo11085a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }
}
