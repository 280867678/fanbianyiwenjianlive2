package d.b.a.q.o;

import a.b.a.g0;
import a.b.a.w0;
import android.text.TextUtils;
import android.util.Log;
import d.b.a.i;
import d.b.a.q.e;
import d.b.a.q.o.d;
import d.b.a.q.q.g;
import d.b.a.w.c;
import d.b.a.w.f;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* compiled from: HttpUrlFetcher.java */
/* loaded from: classes.dex */
public class j implements d<InputStream> {

    /* renamed from: g  reason: collision with root package name */
    private static final String f6436g = "HttpUrlFetcher";

    /* renamed from: h  reason: collision with root package name */
    private static final int f6437h = 5;
    @w0

    /* renamed from: i  reason: collision with root package name */
    static final b f6438i = new a();

    /* renamed from: j  reason: collision with root package name */
    private static final int f6439j = -1;

    /* renamed from: a  reason: collision with root package name */
    private final g f6440a;

    /* renamed from: b  reason: collision with root package name */
    private final int f6441b;

    /* renamed from: c  reason: collision with root package name */
    private final b f6442c;

    /* renamed from: d  reason: collision with root package name */
    private HttpURLConnection f6443d;

    /* renamed from: e  reason: collision with root package name */
    private InputStream f6444e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f6445f;

    /* compiled from: HttpUrlFetcher.java */
    /* loaded from: classes.dex */
    private static class a implements b {
        a() {
        }

        @Override // d.b.a.q.o.j.b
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

    public j(g gVar, int i2) {
        this(gVar, i2, f6438i);
    }

    private static boolean b(int i2) {
        return i2 / 100 == 3;
    }

    @Override // d.b.a.q.o.d
    public void a(@g0 i iVar, @g0 d.a<? super InputStream> aVar) {
        StringBuilder sb;
        long a2 = f.a();
        try {
            try {
                aVar.a((d.a<? super InputStream>) a(this.f6440a.d(), 0, null, this.f6440a.b()));
            } catch (IOException e2) {
                if (Log.isLoggable(f6436g, 3)) {
                    Log.d(f6436g, "Failed to load data for url", e2);
                }
                aVar.a((Exception) e2);
                if (Log.isLoggable(f6436g, 2)) {
                    sb = new StringBuilder();
                } else {
                    return;
                }
            }
            if (Log.isLoggable(f6436g, 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(f.a(a2));
                Log.v(f6436g, sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable(f6436g, 2)) {
                Log.v(f6436g, "Finished http url fetcher fetch in " + f.a(a2));
            }
            throw th;
        }
    }

    @Override // d.b.a.q.o.d
    @g0
    public d.b.a.q.a c() {
        return d.b.a.q.a.REMOTE;
    }

    @Override // d.b.a.q.o.d
    public void cancel() {
        this.f6445f = true;
    }

    @w0
    j(g gVar, int i2, b bVar) {
        this.f6440a = gVar;
        this.f6441b = i2;
        this.f6442c = bVar;
    }

    @Override // d.b.a.q.o.d
    public void b() {
        InputStream inputStream = this.f6444e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f6443d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f6443d = null;
    }

    private InputStream a(URL url, int i2, URL url2, Map<String, String> map) throws IOException {
        if (i2 < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new e("In re-direct loop");
                    }
                } catch (URISyntaxException unused) {
                }
            }
            this.f6443d = this.f6442c.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f6443d.addRequestProperty(entry.getKey(), entry.getValue());
            }
            this.f6443d.setConnectTimeout(this.f6441b);
            this.f6443d.setReadTimeout(this.f6441b);
            this.f6443d.setUseCaches(false);
            this.f6443d.setDoInput(true);
            this.f6443d.setInstanceFollowRedirects(false);
            this.f6443d.connect();
            this.f6444e = this.f6443d.getInputStream();
            if (this.f6445f) {
                return null;
            }
            int responseCode = this.f6443d.getResponseCode();
            if (a(responseCode)) {
                return a(this.f6443d);
            }
            if (b(responseCode)) {
                String headerField = this.f6443d.getHeaderField("Location");
                if (!TextUtils.isEmpty(headerField)) {
                    URL url3 = new URL(url, headerField);
                    b();
                    return a(url3, i2 + 1, url, map);
                }
                throw new e("Received empty or null redirect url");
            } else if (responseCode == -1) {
                throw new e(responseCode);
            } else {
                throw new e(this.f6443d.getResponseMessage(), responseCode);
            }
        } else {
            throw new e("Too many (> 5) redirects!");
        }
    }

    private static boolean a(int i2) {
        return i2 / 100 == 2;
    }

    private InputStream a(HttpURLConnection httpURLConnection) throws IOException {
        if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
            this.f6444e = c.a(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
        } else {
            if (Log.isLoggable(f6436g, 3)) {
                Log.d(f6436g, "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
            }
            this.f6444e = httpURLConnection.getInputStream();
        }
        return this.f6444e;
    }

    @Override // d.b.a.q.o.d
    @g0
    public Class<InputStream> a() {
        return InputStream.class;
    }
}
