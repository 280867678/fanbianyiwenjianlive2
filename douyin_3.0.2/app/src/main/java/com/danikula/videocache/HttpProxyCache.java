package com.danikula.videocache;

import android.text.TextUtils;
import com.danikula.videocache.p152a.FileCache;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.danikula.videocache.g */
/* loaded from: classes.dex */
public class HttpProxyCache extends ProxyCache {

    /* renamed from: a */
    private static final float f12751a = 0.2f;

    /* renamed from: b */
    private final HttpUrlSource f12752b;

    /* renamed from: c */
    private final FileCache f12753c;

    /* renamed from: d */
    private CacheListener f12754d;

    public HttpProxyCache(HttpUrlSource kVar, FileCache bVar) {
        super(kVar, bVar);
        this.f12753c = bVar;
        this.f12752b = kVar;
    }

    /* renamed from: a */
    public void m24036a(CacheListener dVar) {
        this.f12754d = dVar;
    }

    /* renamed from: a */
    public void m24034a(GetRequest fVar, Socket socket) throws IOException, ProxyCacheException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m24031b(fVar).getBytes("UTF-8"));
        long j = fVar.f12749b;
        if (m24035a(fVar)) {
            m24033a(bufferedOutputStream, j);
        } else {
            m24030b(bufferedOutputStream, j);
        }
    }

    /* renamed from: a */
    private boolean m24035a(GetRequest fVar) throws ProxyCacheException {
        long a = this.f12752b.mo23934a();
        return !((a > 0L ? 1 : (a == 0L ? 0 : -1)) > 0) || !fVar.f12750c || ((float) fVar.f12749b) <= ((float) this.f12753c.mo24053a()) + (((float) a) * f12751a);
    }

    /* renamed from: b */
    private String m24031b(GetRequest fVar) throws IOException, ProxyCacheException {
        String c = this.f12752b.m23974c();
        boolean z = !TextUtils.isEmpty(c);
        long a = this.f12753c.mo24048d() ? this.f12753c.mo24053a() : this.f12752b.mo23934a();
        boolean z2 = a >= 0;
        long j = fVar.f12750c ? a - fVar.f12749b : a;
        boolean z3 = z2 && fVar.f12750c;
        StringBuilder sb = new StringBuilder();
        sb.append(fVar.f12750c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        sb.append(z2 ? m24032a("Content-Length: %d\n", Long.valueOf(j)) : "");
        sb.append(z3 ? m24032a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(fVar.f12749b), Long.valueOf(a - 1), Long.valueOf(a)) : "");
        sb.append(z ? m24032a("Content-Type: %s\n", c) : "");
        sb.append("\n");
        return sb.toString();
    }

    /* renamed from: a */
    private void m24033a(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int a = m23952a(bArr, j, bArr.length);
            if (a != -1) {
                outputStream.write(bArr, 0, a);
                j += a;
            } else {
                outputStream.flush();
                return;
            }
        }
    }

    /* renamed from: b */
    private void m24030b(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        HttpUrlSource kVar = new HttpUrlSource(this.f12752b);
        try {
            kVar.mo23933a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int a = kVar.mo23932a(bArr);
                if (a != -1) {
                    outputStream.write(bArr, 0, a);
                } else {
                    outputStream.flush();
                    return;
                }
            }
        } finally {
            kVar.mo23931b();
        }
    }

    /* renamed from: a */
    private String m24032a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    @Override // com.danikula.videocache.ProxyCache
    /* renamed from: a */
    protected void mo23956a(int i) {
        CacheListener dVar = this.f12754d;
        if (dVar != null) {
            dVar.mo5721a(this.f12753c.f12723a, this.f12752b.m23973d(), i);
        }
    }
}
