package com.liulishuo.okdownload.p380a.p383c;

import com.liulishuo.okdownload.IRedirectHandler;
import com.liulishuo.okdownload.RedirectUtil;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p383c.DownloadConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* renamed from: com.liulishuo.okdownload.a.c.b */
/* loaded from: classes.dex */
public class DownloadUrlConnection implements DownloadConnection, DownloadConnection.AbstractC3613a {

    /* renamed from: a */
    protected URLConnection f16736a;

    /* renamed from: b */
    private C3615a f16737b;

    /* renamed from: c */
    private URL f16738c;

    /* renamed from: d */
    private IRedirectHandler f16739d;

    public DownloadUrlConnection(String str, C3615a aVar) throws IOException {
        this(new URL(str), aVar);
    }

    public DownloadUrlConnection(URL url, C3615a aVar) throws IOException {
        this(url, aVar, new C3617c());
    }

    public DownloadUrlConnection(URL url, C3615a aVar, IRedirectHandler dVar) throws IOException {
        this.f16737b = aVar;
        this.f16738c = url;
        this.f16739d = dVar;
        m7241h();
    }

    /* renamed from: h */
    void m7241h() throws IOException {
        C3609c.m7258b("DownloadUrlConnection", "config connection for " + this.f16738c);
        C3615a aVar = this.f16737b;
        if (aVar == null || aVar.f16740a == null) {
            this.f16736a = this.f16738c.openConnection();
        } else {
            this.f16736a = this.f16738c.openConnection(this.f16737b.f16740a);
        }
        C3615a aVar2 = this.f16737b;
        if (aVar2 != null) {
            if (aVar2.f16741b != null) {
                this.f16736a.setReadTimeout(this.f16737b.f16741b.intValue());
            }
            if (this.f16737b.f16742c != null) {
                this.f16736a.setConnectTimeout(this.f16737b.f16742c.intValue());
            }
        }
    }

    @Override // com.liulishuo.okdownload.p380a.p383c.DownloadConnection
    public void a(String str, String str2) {
        this.f16736a.addRequestProperty(str, str2);
    }

    @Override // com.liulishuo.okdownload.p380a.p383c.DownloadConnection
    /* renamed from: a */
    public DownloadConnection.AbstractC3613a mo7253a() throws IOException {
        Map<String, List<String>> c = mo7246c();
        this.f16736a.connect();
        this.f16739d.mo7028a(this, this, c);
        return this;
    }

    @Override // com.liulishuo.okdownload.p380a.p383c.DownloadConnection.AbstractC3613a
    /* renamed from: d */
    public int mo7245d() throws IOException {
        URLConnection uRLConnection = this.f16736a;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // com.liulishuo.okdownload.p380a.p383c.DownloadConnection.AbstractC3613a
    /* renamed from: e */
    public InputStream mo7244e() throws IOException {
        return this.f16736a.getInputStream();
    }

    @Override // com.liulishuo.okdownload.p380a.p383c.DownloadConnection
    /* renamed from: a */
    public boolean mo7251a(String str) throws ProtocolException {
        URLConnection uRLConnection = this.f16736a;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }

    @Override // com.liulishuo.okdownload.p380a.p383c.DownloadConnection.AbstractC3613a
    /* renamed from: f */
    public Map<String, List<String>> mo7243f() {
        return this.f16736a.getHeaderFields();
    }

    @Override // com.liulishuo.okdownload.p380a.p383c.DownloadConnection.AbstractC3613a
    /* renamed from: b */
    public String mo7248b(String str) {
        return this.f16736a.getHeaderField(str);
    }

    @Override // com.liulishuo.okdownload.p380a.p383c.DownloadConnection.AbstractC3613a
    /* renamed from: g */
    public String mo7242g() {
        return this.f16739d.mo7029a();
    }

    @Override // com.liulishuo.okdownload.p380a.p383c.DownloadConnection
    /* renamed from: b */
    public void mo7249b() {
        try {
            InputStream inputStream = this.f16736a.getInputStream();
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
    }

    @Override // com.liulishuo.okdownload.p380a.p383c.DownloadConnection
    /* renamed from: c */
    public Map<String, List<String>> mo7246c() {
        return this.f16736a.getRequestProperties();
    }

    /* compiled from: DownloadUrlConnection.java */
    /* renamed from: com.liulishuo.okdownload.a.c.b$b */
    /* loaded from: classes.dex */
    public static class C3616b implements DownloadConnection.AbstractC3614b {

        /* renamed from: a */
        private final C3615a f16743a;

        public C3616b() {
            this(null);
        }

        public C3616b(C3615a aVar) {
            this.f16743a = aVar;
        }

        @Override // com.liulishuo.okdownload.p380a.p383c.DownloadConnection.AbstractC3614b
        /* renamed from: a */
        public DownloadConnection mo7237a(String str) throws IOException {
            return new DownloadUrlConnection(str, this.f16743a);
        }
    }

    /* compiled from: DownloadUrlConnection.java */
    /* renamed from: com.liulishuo.okdownload.a.c.b$a */
    /* loaded from: classes.dex */
    public static class C3615a {

        /* renamed from: a */
        private Proxy f16740a;

        /* renamed from: b */
        private Integer f16741b;

        /* renamed from: c */
        private Integer f16742c;
    }

    /* compiled from: DownloadUrlConnection.java */
    /* renamed from: com.liulishuo.okdownload.a.c.b$c */
    /* loaded from: classes.dex */
    static final class C3617c implements IRedirectHandler {

        /* renamed from: a */
        String f16744a;

        C3617c() {
        }

        @Override // com.liulishuo.okdownload.IRedirectHandler
        /* renamed from: a */
        public void mo7028a(DownloadConnection aVar, DownloadConnection.AbstractC3613a aVar2, Map<String, List<String>> map) throws IOException {
            DownloadUrlConnection bVar = (DownloadUrlConnection) aVar;
            int i = 0;
            for (int d = aVar2.mo7245d(); RedirectUtil.m7015a(d); d = bVar.mo7245d()) {
                bVar.mo7249b();
                i++;
                if (i <= 10) {
                    this.f16744a = RedirectUtil.m7014a(aVar2, d);
                    bVar.f16738c = new URL(this.f16744a);
                    bVar.m7241h();
                    C3609c.m7257b(map, bVar);
                    bVar.f16736a.connect();
                } else {
                    throw new ProtocolException("Too many redirect requests: " + i);
                }
            }
        }

        @Override // com.liulishuo.okdownload.IRedirectHandler
        /* renamed from: a */
        public String mo7029a() {
            return this.f16744a;
        }
    }
}
