package com.liulishuo.filedownloader.h0;

import com.liulishuo.filedownloader.n0.d;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* compiled from: FileDownloadUrlConnection.java */
/* loaded from: classes2.dex */
public class c implements com.liulishuo.filedownloader.h0.b {

    /* renamed from: c  reason: collision with root package name */
    protected URLConnection f7856c;

    /* compiled from: FileDownloadUrlConnection.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private Proxy f7857a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f7858b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f7859c;

        public a a(Proxy proxy) {
            this.f7857a = proxy;
            return this;
        }

        public a b(int i) {
            this.f7858b = Integer.valueOf(i);
            return this;
        }

        public a a(int i) {
            this.f7859c = Integer.valueOf(i);
            return this;
        }
    }

    /* compiled from: FileDownloadUrlConnection.java */
    /* loaded from: classes2.dex */
    public static class b implements d.b {

        /* renamed from: a  reason: collision with root package name */
        private final a f7860a;

        public b() {
            this(null);
        }

        com.liulishuo.filedownloader.h0.b a(URL url) throws IOException {
            return new c(url, this.f7860a);
        }

        public b(a aVar) {
            this.f7860a = aVar;
        }

        @Override // com.liulishuo.filedownloader.n0.d.b
        public com.liulishuo.filedownloader.h0.b a(String str) throws IOException {
            return new c(str, this.f7860a);
        }
    }

    public c(String str, a aVar) throws IOException {
        this(new URL(str), aVar);
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public void a(String str, String str2) {
        this.f7856c.addRequestProperty(str, str2);
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public boolean a(String str, long j) {
        return false;
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public boolean b(String str) throws ProtocolException {
        URLConnection uRLConnection = this.f7856c;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public Map<String, List<String>> c() {
        return this.f7856c.getHeaderFields();
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public int d() throws IOException {
        URLConnection uRLConnection = this.f7856c;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public void e() {
        try {
            this.f7856c.getInputStream().close();
        } catch (IOException unused) {
        }
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public Map<String, List<String>> f() {
        return this.f7856c.getRequestProperties();
    }

    public c(URL url, a aVar) throws IOException {
        if (aVar == null || aVar.f7857a == null) {
            this.f7856c = url.openConnection();
        } else {
            this.f7856c = url.openConnection(aVar.f7857a);
        }
        if (aVar != null) {
            if (aVar.f7858b != null) {
                this.f7856c.setReadTimeout(aVar.f7858b.intValue());
            }
            if (aVar.f7859c != null) {
                this.f7856c.setConnectTimeout(aVar.f7859c.intValue());
            }
        }
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public InputStream a() throws IOException {
        return this.f7856c.getInputStream();
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public String a(String str) {
        return this.f7856c.getHeaderField(str);
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public void b() throws IOException {
        this.f7856c.connect();
    }

    public c(String str) throws IOException {
        this(str, (a) null);
    }
}
