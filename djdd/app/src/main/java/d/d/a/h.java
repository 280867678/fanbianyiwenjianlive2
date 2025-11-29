package d.d.a;

import android.text.TextUtils;
import d.d.a.w.b;
import d.g.a.a.a;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* compiled from: HttpProxyCache.java */
/* loaded from: classes.dex */
class h extends p {
    private static final float n = 0.2f;

    /* renamed from: k  reason: collision with root package name */
    private final k f7675k;
    private final b l;
    private e m;

    public h(k kVar, b bVar) {
        super(kVar, bVar);
        this.l = bVar;
        this.f7675k = kVar;
    }

    private String b(g gVar) throws IOException, q {
        String a2 = this.f7675k.a();
        boolean z = !TextUtils.isEmpty(a2);
        long available = this.l.b() ? this.l.available() : this.f7675k.length();
        boolean z2 = available >= 0;
        long j2 = gVar.f7674c ? available - gVar.f7673b : available;
        boolean z3 = z2 && gVar.f7674c;
        StringBuilder sb = new StringBuilder();
        sb.append(gVar.f7674c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = "";
        sb.append(z2 ? a("Content-Length: %d\n", Long.valueOf(j2)) : str);
        sb.append(z3 ? a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(gVar.f7673b), Long.valueOf(available - 1), Long.valueOf(available)) : str);
        if (z) {
            str = a("Content-Type: %s\n", a2);
        }
        sb.append(str);
        sb.append("\n");
        return sb.toString();
    }

    public void a(e eVar) {
        this.m = eVar;
    }

    public void a(g gVar, Socket socket) throws IOException, q {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(b(gVar).getBytes("UTF-8"));
        long j2 = gVar.f7673b;
        if (a(gVar)) {
            a(bufferedOutputStream, j2);
        } else {
            b(bufferedOutputStream, j2);
        }
    }

    private boolean a(g gVar) throws q {
        long length = this.f7675k.length();
        return !((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) || !gVar.f7674c || ((float) gVar.f7673b) <= ((float) this.l.available()) + (((float) length) * n);
    }

    private void a(OutputStream outputStream, long j2) throws q, IOException {
        byte[] bArr = new byte[a.DEFAULT_SOCKET_BUFFER_SIZE];
        while (true) {
            int a2 = a(bArr, j2, bArr.length);
            if (a2 != -1) {
                outputStream.write(bArr, 0, a2);
                j2 += a2;
            } else {
                outputStream.flush();
                return;
            }
        }
    }

    private void b(OutputStream outputStream, long j2) throws q, IOException {
        k kVar = new k(this.f7675k);
        try {
            kVar.a((int) j2);
            byte[] bArr = new byte[a.DEFAULT_SOCKET_BUFFER_SIZE];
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

    @Override // d.d.a.p
    protected void a(int i2) {
        e eVar = this.m;
        if (eVar != null) {
            eVar.a(this.l.f7744b, this.f7675k.b(), i2);
        }
    }
}
