package com.danikula.videocache;

import android.text.TextUtils;
import com.danikula.videocache.p171a.FileCache;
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
    private static final float f14689a = 0.2f;

    /* renamed from: b */
    private final HttpUrlSource f14690b;

    /* renamed from: c */
    private final FileCache f14691c;

    /* renamed from: d */
    private CacheListener f14692d;

    public HttpProxyCache(HttpUrlSource kVar, FileCache bVar) {
        super(kVar, bVar);
        this.f14691c = bVar;
        this.f14690b = kVar;
    }

    /* renamed from: a */
    public void m26719a(CacheListener dVar) {
        this.f14692d = dVar;
    }

    /* renamed from: a */
    public void m26717a(GetRequest fVar, Socket socket) throws IOException, ProxyCacheException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m26714b(fVar).getBytes("UTF-8"));
        long j = fVar.f14687b;
        if (m26718a(fVar)) {
            m26716a(bufferedOutputStream, j);
        } else {
            m26713b(bufferedOutputStream, j);
        }
    }

    /* renamed from: a */
    private boolean m26718a(GetRequest fVar) throws ProxyCacheException {
        long a = this.f14690b.mo26617a();
        return !((a > 0L ? 1 : (a == 0L ? 0 : -1)) > 0) || !fVar.f14688c || ((float) fVar.f14687b) <= ((float) this.f14691c.mo26736a()) + (((float) a) * f14689a);
    }

    /* renamed from: b */
    private String m26714b(GetRequest fVar) throws IOException, ProxyCacheException {
        String c = this.f14690b.m26657c();
        boolean z = !TextUtils.isEmpty(c);
        long a = this.f14691c.mo26731d() ? this.f14691c.mo26736a() : this.f14690b.mo26617a();
        boolean z2 = a >= 0;
        long j = fVar.f14688c ? a - fVar.f14687b : a;
        boolean z3 = z2 && fVar.f14688c;
        StringBuilder sb = new StringBuilder();
        sb.append(fVar.f14688c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        sb.append(z2 ? m26715a("Content-Length: %d\n", Long.valueOf(j)) : "");
        sb.append(z3 ? m26715a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(fVar.f14687b), Long.valueOf(a - 1), Long.valueOf(a)) : "");
        sb.append(z ? m26715a("Content-Type: %s\n", c) : "");
        sb.append("\n");
        return sb.toString();
    }

    /* renamed from: a */
    private void m26716a(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int a = m26635a(bArr, j, bArr.length);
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
    private void m26713b(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        HttpUrlSource kVar = new HttpUrlSource(this.f14690b);
        try {
            kVar.mo26616a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int a = kVar.mo26615a(bArr);
                if (a != -1) {
                    outputStream.write(bArr, 0, a);
                } else {
                    outputStream.flush();
                    return;
                }
            }
        } finally {
            kVar.mo26614b();
        }
    }

    /* renamed from: a */
    private String m26715a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    @Override // com.danikula.videocache.ProxyCache
    /* renamed from: a */
    protected void mo26639a(int i) {
        CacheListener dVar = this.f14692d;
        if (dVar != null) {
            dVar.mo5642a(this.f14691c.f14661a, this.f14690b.m26656d(), i);
        }
    }
}
