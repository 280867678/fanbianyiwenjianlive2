package p067e.p157g.p158a;

import android.text.TextUtils;
import com.danikula.videocache.ProxyCacheException;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;
import p067e.p157g.p158a.p159r.FileCache;

/* renamed from: e.g.a.e */
/* loaded from: classes.dex */
public class HttpProxyCache extends ProxyCache {

    /* renamed from: i */
    public final HttpUrlSource f13274i;

    /* renamed from: j */
    public final FileCache f13275j;

    /* renamed from: k */
    public CacheListener f13276k;

    public HttpProxyCache(HttpUrlSource iVar, FileCache bVar) {
        super(iVar, bVar);
        this.f13275j = bVar;
        this.f13274i = iVar;
    }

    /* renamed from: a */
    public void m8968a(CacheListener bVar) {
        this.f13276k = bVar;
    }

    /* renamed from: b */
    public final String m8963b(GetRequest dVar) throws IOException, ProxyCacheException {
        String b = this.f13274i.m8915b();
        boolean z = !TextUtils.isEmpty(b);
        long available = this.f13275j.mo8874a() ? this.f13275j.available() : this.f13274i.length();
        boolean z2 = available >= 0;
        long j = dVar.f13273c ? available - dVar.f13272b : available;
        boolean z3 = z2 && dVar.f13273c;
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.f13273c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = "";
        sb.append(z2 ? m8964a("Content-Length: %d\n", Long.valueOf(j)) : str);
        sb.append(z3 ? m8964a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(dVar.f13272b), Long.valueOf(available - 1), Long.valueOf(available)) : str);
        if (z) {
            str = m8964a("Content-Type: %s\n", b);
        }
        sb.append(str);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        return sb.toString();
    }

    /* renamed from: a */
    public void m8966a(GetRequest dVar, Socket socket) throws IOException, ProxyCacheException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m8963b(dVar).getBytes("UTF-8"));
        long j = dVar.f13272b;
        if (m8967a(dVar)) {
            m8965a(bufferedOutputStream, j);
        } else {
            m8962b(bufferedOutputStream, j);
        }
    }

    /* renamed from: a */
    public final boolean m8967a(GetRequest dVar) throws ProxyCacheException {
        long length = this.f13274i.length();
        return !((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) || !dVar.f13273c || ((float) dVar.f13272b) <= ((float) this.f13275j.available()) + (((float) length) * 0.2f);
    }

    /* renamed from: a */
    public final void m8965a(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int a = m8895a(bArr, j, bArr.length);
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
    public final void m8962b(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        HttpUrlSource iVar = new HttpUrlSource(this.f13274i);
        try {
            iVar.mo8878a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int read = iVar.read(bArr);
                if (read != -1) {
                    outputStream.write(bArr, 0, read);
                } else {
                    outputStream.flush();
                    return;
                }
            }
        } finally {
            iVar.close();
        }
    }

    /* renamed from: a */
    public final String m8964a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    @Override // p067e.p157g.p158a.ProxyCache
    /* renamed from: a */
    public void mo8899a(int i) {
        CacheListener bVar = this.f13276k;
        if (bVar != null) {
            bVar.mo4678a(this.f13275j.f13329b, this.f13274i.m8914c(), i);
        }
    }
}
