package e.g.a;

import android.text.TextUtils;
import com.danikula.videocache.ProxyCacheException;
import com.tencent.qcloud.core.util.IOUtils;
import e.g.a.r.b;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* compiled from: HttpProxyCache.java */
/* loaded from: classes.dex */
public class e extends m {

    /* renamed from: i  reason: collision with root package name */
    public final i f8795i;
    public final b j;
    public b k;

    public e(i iVar, b bVar) {
        super(iVar, bVar);
        this.j = bVar;
        this.f8795i = iVar;
    }

    public void a(b bVar) {
        this.k = bVar;
    }

    public final String b(d dVar) throws IOException, ProxyCacheException {
        String b2 = this.f8795i.b();
        boolean z = !TextUtils.isEmpty(b2);
        long available = this.j.a() ? this.j.available() : this.f8795i.length();
        boolean z2 = available >= 0;
        long j = dVar.f8794c ? available - dVar.f8793b : available;
        boolean z3 = z2 && dVar.f8794c;
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.f8794c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = "";
        sb.append(z2 ? a("Content-Length: %d\n", Long.valueOf(j)) : str);
        sb.append(z3 ? a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(dVar.f8793b), Long.valueOf(available - 1), Long.valueOf(available)) : str);
        if (z) {
            str = a("Content-Type: %s\n", b2);
        }
        sb.append(str);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        return sb.toString();
    }

    public void a(d dVar, Socket socket) throws IOException, ProxyCacheException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(b(dVar).getBytes("UTF-8"));
        long j = dVar.f8793b;
        if (a(dVar)) {
            a(bufferedOutputStream, j);
        } else {
            b(bufferedOutputStream, j);
        }
    }

    public final boolean a(d dVar) throws ProxyCacheException {
        long length = this.f8795i.length();
        return !((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) || !dVar.f8794c || ((float) dVar.f8793b) <= ((float) this.j.available()) + (((float) length) * 0.2f);
    }

    public final void a(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int a2 = a(bArr, j, bArr.length);
            if (a2 != -1) {
                outputStream.write(bArr, 0, a2);
                j += a2;
            } else {
                outputStream.flush();
                return;
            }
        }
    }

    public final void b(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        i iVar = new i(this.f8795i);
        try {
            iVar.a((int) j);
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

    public final String a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    @Override // e.g.a.m
    public void a(int i2) {
        b bVar = this.k;
        if (bVar != null) {
            bVar.a(this.j.f8848b, this.f8795i.c(), i2);
        }
    }
}
