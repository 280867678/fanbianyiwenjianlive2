package com.danikula.videocache;

import android.text.TextUtils;
import com.danikula.videocache.t.b;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HttpProxyCache.java */
/* loaded from: classes.dex */
public class g extends o {
    private static final float m = 0.2f;
    private final k j;
    private final b k;
    private d l;

    public g(k kVar, b bVar) {
        super(kVar, bVar);
        this.k = bVar;
        this.j = kVar;
    }

    private String b(f fVar) throws IOException, ProxyCacheException {
        String a2 = this.j.a();
        boolean z = !TextUtils.isEmpty(a2);
        long available = this.k.Q() ? this.k.available() : this.j.length();
        boolean z2 = available >= 0;
        long j = fVar.f4337c ? available - fVar.f4336b : available;
        boolean z3 = z2 && fVar.f4337c;
        StringBuilder sb = new StringBuilder();
        sb.append(fVar.f4337c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = "";
        sb.append(z2 ? a("Content-Length: %d\n", Long.valueOf(j)) : str);
        sb.append(z3 ? a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(fVar.f4336b), Long.valueOf(available - 1), Long.valueOf(available)) : str);
        if (z) {
            str = a("Content-Type: %s\n", a2);
        }
        sb.append(str);
        sb.append("\n");
        return sb.toString();
    }

    public void a(d dVar) {
        this.l = dVar;
    }

    public void a(f fVar, Socket socket) throws IOException, ProxyCacheException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(b(fVar).getBytes("UTF-8"));
        long j = fVar.f4336b;
        if (a(fVar)) {
            a(bufferedOutputStream, j);
        } else {
            b(bufferedOutputStream, j);
        }
    }

    private boolean a(f fVar) throws ProxyCacheException {
        long length = this.j.length();
        return !((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) || !fVar.f4337c || ((float) fVar.f4336b) <= ((float) this.k.available()) + (((float) length) * m);
    }

    private void a(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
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

    private void b(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        k kVar = new k(this.j);
        try {
            kVar.a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int read = kVar.read(bArr);
                if (read != -1) {
                    outputStream.write(bArr, 0, read);
                } else {
                    outputStream.flush();
                    return;
                }
            }
        } finally {
            kVar.close();
        }
    }

    private String a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    @Override // com.danikula.videocache.o
    protected void a(int i) {
        d dVar = this.l;
        if (dVar != null) {
            dVar.a(this.k.f4377b, this.j.b(), i);
        }
    }
}
