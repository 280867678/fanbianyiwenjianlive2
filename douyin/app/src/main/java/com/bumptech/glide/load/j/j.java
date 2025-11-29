package com.bumptech.glide.load.j;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.j.d;
import com.bumptech.glide.load.k.g;
import com.bumptech.glide.util.c;
import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* compiled from: HttpUrlFetcher.java */
/* loaded from: classes.dex */
public class j implements d<InputStream> {
    private static final String u0 = "HttpUrlFetcher";
    private static final int v0 = 5;
    @VisibleForTesting
    static final b w0 = new a();
    private static final int x0 = -1;
    private final g o0;
    private final int p0;
    private final b q0;
    private HttpURLConnection r0;
    private InputStream s0;
    private volatile boolean t0;

    /* compiled from: HttpUrlFetcher.java */
    /* loaded from: classes.dex */
    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.j.j.b
        public HttpURLConnection a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUrlFetcher.java */
    /* loaded from: classes.dex */
    public interface b {
        HttpURLConnection a(URL url) throws IOException;
    }

    public j(g gVar, int i) {
        this(gVar, i, w0);
    }

    private static boolean b(int i) {
        return i / 100 == 3;
    }

    @Override // com.bumptech.glide.load.j.d
    public void a(@NonNull Priority priority, @NonNull d.a<? super InputStream> aVar) {
        StringBuilder sb;
        long a2 = com.bumptech.glide.util.g.a();
        try {
            try {
                aVar.a((d.a<? super InputStream>) a(this.o0.d(), 0, null, this.o0.b()));
            } catch (IOException e) {
                if (Log.isLoggable(u0, 3)) {
                    Log.d(u0, "Failed to load data for url", e);
                }
                aVar.a((Exception) e);
                if (Log.isLoggable(u0, 2)) {
                    sb = new StringBuilder();
                } else {
                    return;
                }
            }
            if (Log.isLoggable(u0, 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(com.bumptech.glide.util.g.a(a2));
                Log.v(u0, sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable(u0, 2)) {
                Log.v(u0, "Finished http url fetcher fetch in " + com.bumptech.glide.util.g.a(a2));
            }
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.j.d
    @NonNull
    public DataSource c() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.j.d
    public void cancel() {
        this.t0 = true;
    }

    @VisibleForTesting
    j(g gVar, int i, b bVar) {
        this.o0 = gVar;
        this.p0 = i;
        this.q0 = bVar;
    }

    @Override // com.bumptech.glide.load.j.d
    public void b() {
        InputStream inputStream = this.s0;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.r0;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.r0 = null;
    }

    private InputStream a(URL url, int i, URL url2, Map<String, String> map) throws IOException {
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new HttpException("In re-direct loop");
                    }
                } catch (URISyntaxException unused) {
                }
            }
            this.r0 = this.q0.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.r0.addRequestProperty(entry.getKey(), entry.getValue());
            }
            this.r0.setConnectTimeout(this.p0);
            this.r0.setReadTimeout(this.p0);
            this.r0.setUseCaches(false);
            this.r0.setDoInput(true);
            this.r0.setInstanceFollowRedirects(false);
            this.r0.connect();
            this.s0 = this.r0.getInputStream();
            if (this.t0) {
                return null;
            }
            int responseCode = this.r0.getResponseCode();
            if (a(responseCode)) {
                return a(this.r0);
            }
            if (b(responseCode)) {
                String headerField = this.r0.getHeaderField(HttpHeaders.HEAD_KEY_LOCATION);
                if (!TextUtils.isEmpty(headerField)) {
                    URL url3 = new URL(url, headerField);
                    b();
                    return a(url3, i + 1, url, map);
                }
                throw new HttpException("Received empty or null redirect url");
            } else if (responseCode == -1) {
                throw new HttpException(responseCode);
            } else {
                throw new HttpException(this.r0.getResponseMessage(), responseCode);
            }
        } else {
            throw new HttpException("Too many (> 5) redirects!");
        }
    }

    private static boolean a(int i) {
        return i / 100 == 2;
    }

    private InputStream a(HttpURLConnection httpURLConnection) throws IOException {
        if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
            this.s0 = c.a(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
        } else {
            if (Log.isLoggable(u0, 3)) {
                Log.d(u0, "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
            }
            this.s0 = httpURLConnection.getInputStream();
        }
        return this.s0;
    }

    @Override // com.bumptech.glide.load.j.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }
}
