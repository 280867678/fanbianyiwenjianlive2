package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.LogTime;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* loaded from: classes.dex */
public class HttpUrlFetcher implements DataFetcher<InputStream> {
    @VisibleForTesting

    /* renamed from: a */
    public static final HttpUrlConnectionFactory f11430a = new DefaultHttpUrlConnectionFactory();

    /* renamed from: b */
    public final GlideUrl f11431b;

    /* renamed from: c */
    public final int f11432c;

    /* renamed from: d */
    public final HttpUrlConnectionFactory f11433d;

    /* renamed from: e */
    public HttpURLConnection f11434e;

    /* renamed from: f */
    public InputStream f11435f;

    /* renamed from: g */
    public volatile boolean f11436g;

    /* loaded from: classes.dex */
    private static class DefaultHttpUrlConnectionFactory implements HttpUrlConnectionFactory {
        @Override // com.bumptech.glide.load.data.HttpUrlFetcher.HttpUrlConnectionFactory
        /* renamed from: a */
        public HttpURLConnection mo33001a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface HttpUrlConnectionFactory {
        /* renamed from: a */
        HttpURLConnection mo33001a(URL url) throws IOException;
    }

    public HttpUrlFetcher(GlideUrl glideUrl, int i) {
        this(glideUrl, i, f11430a);
    }

    /* renamed from: b */
    public static boolean m33003b(int i) {
        return i / 100 == 3;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super InputStream> dataCallback) {
        StringBuilder sb;
        long a = LogTime.m32096a();
        try {
            try {
                dataCallback.mo32635a((DataFetcher.DataCallback<? super InputStream>) m33005a(this.f11431b.m32663g(), 0, null, this.f11431b.m32667c()));
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                dataCallback.mo32636a((Exception) e);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    sb = new StringBuilder();
                } else {
                    return;
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(LogTime.m32095a(a));
                Log.v("HttpUrlFetcher", sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + LogTime.m32095a(a));
            }
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        this.f11436g = true;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @NonNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    @VisibleForTesting
    public HttpUrlFetcher(GlideUrl glideUrl, int i, HttpUrlConnectionFactory httpUrlConnectionFactory) {
        this.f11431b = glideUrl;
        this.f11432c = i;
        this.f11433d = httpUrlConnectionFactory;
    }

    /* renamed from: b */
    public final InputStream m33002b(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f11435f = ContentLengthInputStream.m32103a(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f11435f = httpURLConnection.getInputStream();
            }
            return this.f11435f;
        } catch (IOException e) {
            throw new HttpException("Failed to obtain InputStream", m33006a(httpURLConnection), e);
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: b */
    public void mo14517b() {
        InputStream inputStream = this.f11435f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f11434e;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f11434e = null;
    }

    /* renamed from: a */
    public final InputStream m33005a(URL url, int i, URL url2, Map<String, String> map) throws HttpException {
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new HttpException("In re-direct loop", -1);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            this.f11434e = m33004a(url, map);
            try {
                this.f11434e.connect();
                this.f11435f = this.f11434e.getInputStream();
                if (this.f11436g) {
                    return null;
                }
                int a = m33006a(this.f11434e);
                if (m33007a(a)) {
                    return m33002b(this.f11434e);
                }
                if (m33003b(a)) {
                    String headerField = this.f11434e.getHeaderField("Location");
                    if (!TextUtils.isEmpty(headerField)) {
                        try {
                            URL url3 = new URL(url, headerField);
                            mo14517b();
                            return m33005a(url3, i + 1, url, map);
                        } catch (MalformedURLException e) {
                            throw new HttpException("Bad redirect url: " + headerField, a, e);
                        }
                    } else {
                        throw new HttpException("Received empty or null redirect url", a);
                    }
                } else if (a == -1) {
                    throw new HttpException(a);
                } else {
                    try {
                        throw new HttpException(this.f11434e.getResponseMessage(), a);
                    } catch (IOException e2) {
                        throw new HttpException("Failed to get a response message", a, e2);
                    }
                }
            } catch (IOException e3) {
                throw new HttpException("Failed to connect or obtain data", m33006a(this.f11434e), e3);
            }
        } else {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
    }

    /* renamed from: a */
    public static int m33006a(HttpURLConnection httpURLConnection) {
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

    /* renamed from: a */
    public final HttpURLConnection m33004a(URL url, Map<String, String> map) throws HttpException {
        try {
            HttpURLConnection a = this.f11433d.mo33001a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                a.addRequestProperty(entry.getKey(), entry.getValue());
            }
            a.setConnectTimeout(this.f11432c);
            a.setReadTimeout(this.f11432c);
            a.setUseCaches(false);
            a.setDoInput(true);
            a.setInstanceFollowRedirects(false);
            return a;
        } catch (IOException e) {
            throw new HttpException("URL.openConnection threw", 0, e);
        }
    }

    /* renamed from: a */
    public static boolean m33007a(int i) {
        return i / 100 == 2;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo14519a() {
        return InputStream.class;
    }
}
