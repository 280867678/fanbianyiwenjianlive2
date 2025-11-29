package com.bumptech.glide.load.p142a;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p144b.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.LogTime;
import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.a.j */
/* loaded from: classes.dex */
public class HttpUrlFetcher implements DataFetcher<InputStream> {
    @VisibleForTesting

    /* renamed from: a */
    static final AbstractC2049b f13232a = new C2048a();

    /* renamed from: b */
    private static final String f13233b = "HttpUrlFetcher";

    /* renamed from: c */
    private static final int f13234c = 5;

    /* renamed from: d */
    private static final int f13235d = -1;

    /* renamed from: e */
    private final GlideUrl f13236e;

    /* renamed from: f */
    private final int f13237f;

    /* renamed from: g */
    private final AbstractC2049b f13238g;

    /* renamed from: h */
    private HttpURLConnection f13239h;

    /* renamed from: i */
    private InputStream f13240i;

    /* renamed from: j */
    private volatile boolean f13241j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUrlFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.j$b */
    /* loaded from: classes.dex */
    public interface AbstractC2049b {
        /* renamed from: a */
        HttpURLConnection mo28425a(URL url) throws IOException;
    }

    public HttpUrlFetcher(GlideUrl gVar, int i) {
        this(gVar, i, f13232a);
    }

    @VisibleForTesting
    HttpUrlFetcher(GlideUrl gVar, int i, AbstractC2049b bVar) {
        this.f13236e = gVar;
        this.f13237f = i;
        this.f13238g = bVar;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: a */
    public void mo11776a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC2044a<? super InputStream> aVar) {
        StringBuilder sb;
        String str;
        long a = LogTime.m27341a();
        try {
            try {
                aVar.mo27925a((DataFetcher.AbstractC2044a<? super InputStream>) m28427a(this.f13236e.m28351a(), 0, null, this.f13236e.m28349c()));
            } catch (IOException e) {
                if (Log.isLoggable(f13233b, 3)) {
                    Log.d(f13233b, "Failed to load data for url", e);
                }
                aVar.mo27926a((Exception) e);
                if (Log.isLoggable(f13233b, 2)) {
                    str = f13233b;
                    sb = new StringBuilder();
                } else {
                    return;
                }
            }
            if (Log.isLoggable(f13233b, 2)) {
                str = f13233b;
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(LogTime.m27340a(a));
                Log.v(str, sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable(f13233b, 2)) {
                Log.v(f13233b, "Finished http url fetcher fetch in " + LogTime.m27340a(a));
            }
            throw th;
        }
    }

    /* renamed from: a */
    private InputStream m28427a(URL url, int i, URL url2, Map<String, String> map) throws IOException {
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new HttpException("In re-direct loop");
                    }
                } catch (URISyntaxException unused) {
                }
            }
            this.f13239h = this.f13238g.mo28425a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f13239h.addRequestProperty(entry.getKey(), entry.getValue());
            }
            this.f13239h.setConnectTimeout(this.f13237f);
            this.f13239h.setReadTimeout(this.f13237f);
            this.f13239h.setUseCaches(false);
            this.f13239h.setDoInput(true);
            this.f13239h.setInstanceFollowRedirects(false);
            this.f13239h.connect();
            this.f13240i = this.f13239h.getInputStream();
            if (this.f13241j) {
                return null;
            }
            int responseCode = this.f13239h.getResponseCode();
            if (m28429a(responseCode)) {
                return m28428a(this.f13239h);
            }
            if (m28426b(responseCode)) {
                String headerField = this.f13239h.getHeaderField(HttpHeaders.HEAD_KEY_LOCATION);
                if (!TextUtils.isEmpty(headerField)) {
                    URL url3 = new URL(url, headerField);
                    mo11775b();
                    return m28427a(url3, i + 1, url, map);
                }
                throw new HttpException("Received empty or null redirect url");
            } else if (responseCode == -1) {
                throw new HttpException(responseCode);
            } else {
                throw new HttpException(this.f13239h.getResponseMessage(), responseCode);
            }
        } else {
            throw new HttpException("Too many (> 5) redirects!");
        }
    }

    /* renamed from: a */
    private static boolean m28429a(int i) {
        return i / 100 == 2;
    }

    /* renamed from: b */
    private static boolean m28426b(int i) {
        return i / 100 == 3;
    }

    /* renamed from: a */
    private InputStream m28428a(HttpURLConnection httpURLConnection) throws IOException {
        if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
            this.f13240i = ContentLengthInputStream.m27352a(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
        } else {
            if (Log.isLoggable(f13233b, 3)) {
                Log.d(f13233b, "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
            }
            this.f13240i = httpURLConnection.getInputStream();
        }
        return this.f13240i;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: b */
    public void mo11775b() {
        InputStream inputStream = this.f13240i;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f13239h;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f13239h = null;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: c */
    public void mo11774c() {
        this.f13241j = true;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo11777a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    @NonNull
    /* renamed from: d */
    public DataSource mo11773d() {
        return DataSource.REMOTE;
    }

    /* compiled from: HttpUrlFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.j$a */
    /* loaded from: classes.dex */
    private static class C2048a implements AbstractC2049b {
        C2048a() {
        }

        @Override // com.bumptech.glide.load.p142a.HttpUrlFetcher.AbstractC2049b
        /* renamed from: a */
        public HttpURLConnection mo28425a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }
}
