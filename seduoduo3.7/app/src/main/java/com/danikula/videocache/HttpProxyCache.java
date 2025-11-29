package com.danikula.videocache;

import android.text.TextUtils;
import com.danikula.videocache.file.FileCache;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/* loaded from: classes.dex */
public class HttpProxyCache extends ProxyCache {

    /* renamed from: i */
    public final HttpUrlSource f12553i;

    /* renamed from: j */
    public final FileCache f12554j;

    /* renamed from: k */
    public CacheListener f12555k;

    public HttpProxyCache(HttpUrlSource httpUrlSource, FileCache fileCache) {
        super(httpUrlSource, fileCache);
        this.f12554j = fileCache;
        this.f12553i = httpUrlSource;
    }

    /* renamed from: a */
    public void m31782a(CacheListener cacheListener) {
        this.f12555k = cacheListener;
    }

    /* renamed from: b */
    public final String m31777b(GetRequest getRequest) throws IOException, ProxyCacheException {
        String b = this.f12553i.m31724b();
        boolean z = !TextUtils.isEmpty(b);
        long available = this.f12554j.mo31683a() ? this.f12554j.available() : this.f12553i.length();
        boolean z2 = available >= 0;
        long j = getRequest.f12552e ? available - getRequest.f12551d : available;
        boolean z3 = z2 && getRequest.f12552e;
        StringBuilder sb = new StringBuilder();
        sb.append(getRequest.f12552e ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = "";
        sb.append(z2 ? m31778a("Content-Length: %d\n", Long.valueOf(j)) : str);
        sb.append(z3 ? m31778a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(getRequest.f12551d), Long.valueOf(available - 1), Long.valueOf(available)) : str);
        if (z) {
            str = m31778a("Content-Type: %s\n", b);
        }
        sb.append(str);
        sb.append("\n");
        return sb.toString();
    }

    /* renamed from: a */
    public void m31780a(GetRequest getRequest, Socket socket) throws IOException, ProxyCacheException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m31777b(getRequest).getBytes(StandardCharsets.UTF_8));
        long j = getRequest.f12551d;
        if (m31781a(getRequest)) {
            m31779a(bufferedOutputStream, j);
        } else {
            m31776b(bufferedOutputStream, j);
        }
    }

    /* renamed from: a */
    public final boolean m31781a(GetRequest getRequest) throws ProxyCacheException {
        long length = this.f12553i.length();
        return !((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) || !getRequest.f12552e || ((float) getRequest.f12551d) <= ((float) this.f12554j.available()) + (((float) length) * 0.2f);
    }

    /* renamed from: b */
    public final void m31776b(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        HttpUrlSource httpUrlSource = new HttpUrlSource(this.f12553i);
        try {
            httpUrlSource.mo31687a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int read = httpUrlSource.read(bArr);
                if (read != -1) {
                    outputStream.write(bArr, 0, read);
                } else {
                    outputStream.flush();
                    return;
                }
            }
        } finally {
            httpUrlSource.close();
        }
    }

    /* renamed from: a */
    public final void m31779a(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int a = m31704a(bArr, j, bArr.length);
            if (a != -1) {
                outputStream.write(bArr, 0, a);
                j += a;
            } else {
                outputStream.flush();
                return;
            }
        }
    }

    /* renamed from: a */
    public final String m31778a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    @Override // com.danikula.videocache.ProxyCache
    /* renamed from: a */
    public void mo31708a(int i) {
        CacheListener cacheListener = this.f12555k;
        if (cacheListener != null) {
            cacheListener.mo8428a(this.f12554j.f12608b, this.f12553i.m31723c(), i);
        }
    }
}
