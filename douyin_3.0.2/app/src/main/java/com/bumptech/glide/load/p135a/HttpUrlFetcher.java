package com.bumptech.glide.load.p135a;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p137b.GlideUrl;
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
    static final AbstractC1765b f11488a = new C1764a();

    /* renamed from: b */
    private static final String f11489b = "HttpUrlFetcher";

    /* renamed from: c */
    private static final int f11490c = 5;

    /* renamed from: d */
    private static final int f11491d = -1;

    /* renamed from: e */
    private final GlideUrl f11492e;

    /* renamed from: f */
    private final int f11493f;

    /* renamed from: g */
    private final AbstractC1765b f11494g;

    /* renamed from: h */
    private HttpURLConnection f11495h;

    /* renamed from: i */
    private InputStream f11496i;

    /* renamed from: j */
    private volatile boolean f11497j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUrlFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.j$b */
    /* loaded from: classes.dex */
    public interface AbstractC1765b {
        /* renamed from: a */
        HttpURLConnection mo25292a(URL url) throws IOException;
    }

    public HttpUrlFetcher(GlideUrl gVar, int i) {
        this(gVar, i, f11488a);
    }

    @VisibleForTesting
    HttpUrlFetcher(GlideUrl gVar, int i, AbstractC1765b bVar) {
        this.f11492e = gVar;
        this.f11493f = i;
        this.f11494g = bVar;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: a */
    public void mo9396a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC1760a<? super InputStream> aVar) {
        StringBuilder sb;
        String str;
        long a = LogTime.m24208a();
        try {
            try {
                aVar.mo24792a((DataFetcher.AbstractC1760a<? super InputStream>) m25294a(this.f11492e.m25218a(), 0, null, this.f11492e.m25216c()));
            } catch (IOException e) {
                if (Log.isLoggable(f11489b, 3)) {
                    Log.d(f11489b, "Failed to load data for url", e);
                }
                aVar.mo24793a((Exception) e);
                if (Log.isLoggable(f11489b, 2)) {
                    str = f11489b;
                    sb = new StringBuilder();
                } else {
                    return;
                }
            }
            if (Log.isLoggable(f11489b, 2)) {
                str = f11489b;
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(LogTime.m24207a(a));
                Log.v(str, sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable(f11489b, 2)) {
                Log.v(f11489b, "Finished http url fetcher fetch in " + LogTime.m24207a(a));
            }
            throw th;
        }
    }

    /* renamed from: a */
    private InputStream m25294a(URL url, int i, URL url2, Map<String, String> map) throws IOException {
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new HttpException("In re-direct loop");
                    }
                } catch (URISyntaxException unused) {
                }
            }
            this.f11495h = this.f11494g.mo25292a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f11495h.addRequestProperty(entry.getKey(), entry.getValue());
            }
            this.f11495h.setConnectTimeout(this.f11493f);
            this.f11495h.setReadTimeout(this.f11493f);
            this.f11495h.setUseCaches(false);
            this.f11495h.setDoInput(true);
            this.f11495h.setInstanceFollowRedirects(false);
            this.f11495h.connect();
            this.f11496i = this.f11495h.getInputStream();
            if (this.f11497j) {
                return null;
            }
            int responseCode = this.f11495h.getResponseCode();
            if (m25296a(responseCode)) {
                return m25295a(this.f11495h);
            }
            if (m25293b(responseCode)) {
                String headerField = this.f11495h.getHeaderField(HttpHeaders.HEAD_KEY_LOCATION);
                if (!TextUtils.isEmpty(headerField)) {
                    URL url3 = new URL(url, headerField);
                    mo9395b();
                    return m25294a(url3, i + 1, url, map);
                }
                throw new HttpException("Received empty or null redirect url");
            } else if (responseCode == -1) {
                throw new HttpException(responseCode);
            } else {
                throw new HttpException(this.f11495h.getResponseMessage(), responseCode);
            }
        } else {
            throw new HttpException("Too many (> 5) redirects!");
        }
    }

    /* renamed from: a */
    private static boolean m25296a(int i) {
        return i / 100 == 2;
    }

    /* renamed from: b */
    private static boolean m25293b(int i) {
        return i / 100 == 3;
    }

    /* renamed from: a */
    private InputStream m25295a(HttpURLConnection httpURLConnection) throws IOException {
        if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
            this.f11496i = ContentLengthInputStream.m24219a(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
        } else {
            if (Log.isLoggable(f11489b, 3)) {
                Log.d(f11489b, "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
            }
            this.f11496i = httpURLConnection.getInputStream();
        }
        return this.f11496i;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: b */
    public void mo9395b() {
        InputStream inputStream = this.f11496i;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f11495h;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f11495h = null;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: c */
    public void mo9394c() {
        this.f11497j = true;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo9397a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    @NonNull
    /* renamed from: d */
    public DataSource mo9393d() {
        return DataSource.REMOTE;
    }

    /* compiled from: HttpUrlFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.j$a */
    /* loaded from: classes.dex */
    private static class C1764a implements AbstractC1765b {
        C1764a() {
        }

        @Override // com.bumptech.glide.load.p135a.HttpUrlFetcher.AbstractC1765b
        /* renamed from: a */
        public HttpURLConnection mo25292a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }
}
