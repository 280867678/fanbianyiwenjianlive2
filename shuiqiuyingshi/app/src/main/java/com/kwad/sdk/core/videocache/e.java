package com.kwad.sdk.core.videocache;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class e extends j {

    /* renamed from: a  reason: collision with root package name */
    private final h f3474a;

    /* renamed from: b  reason: collision with root package name */
    private final com.kwad.sdk.core.videocache.kwai.b f3475b;
    private b c;

    public e(h hVar, com.kwad.sdk.core.videocache.kwai.b bVar) {
        super(hVar, bVar);
        this.f3475b = bVar;
        this.f3474a = hVar;
    }

    private static String a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    private void a(OutputStream outputStream, long j) {
        byte[] bArr = new byte[8192];
        while (true) {
            int a2 = a(bArr, j, 8192);
            if (a2 == -1) {
                outputStream.flush();
                return;
            } else {
                outputStream.write(bArr, 0, a2);
                j += a2;
            }
        }
    }

    private boolean a(d dVar) {
        long a2 = this.f3474a.a();
        return !((a2 > 0L ? 1 : (a2 == 0L ? 0 : -1)) > 0) || !dVar.c || ((float) dVar.f3473b) <= ((float) this.f3475b.a()) + (((float) a2) * 0.2f);
    }

    private String b(d dVar) {
        String c = this.f3474a.c();
        boolean z = !TextUtils.isEmpty(c);
        long a2 = this.f3475b.d() ? this.f3475b.a() : this.f3474a.a();
        boolean z2 = a2 >= 0;
        long j = dVar.c ? a2 - dVar.f3473b : a2;
        boolean z3 = z2 && dVar.c;
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = "";
        sb.append(z2 ? a("Content-Length: %d\n", Long.valueOf(j)) : str);
        sb.append(z3 ? a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(dVar.f3473b), Long.valueOf(a2 - 1), Long.valueOf(a2)) : str);
        if (z) {
            str = a("Content-Type: %s\n", c);
        }
        sb.append(str);
        sb.append("\n");
        return sb.toString();
    }

    private void b(OutputStream outputStream, long j) {
        h hVar = new h(this.f3474a);
        try {
            hVar.a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int a2 = hVar.a(bArr);
                if (a2 == -1) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr, 0, a2);
            }
        } finally {
            hVar.b();
        }
    }

    @Override // com.kwad.sdk.core.videocache.j
    protected final void a(int i) {
        b bVar = this.c;
        if (bVar != null) {
            bVar.a(this.f3475b.f3495a, i);
        }
    }

    public final void a(b bVar) {
        this.c = bVar;
    }

    public final void a(d dVar, Socket socket) {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(b(dVar).getBytes("UTF-8"));
        long j = dVar.f3473b;
        if (a(dVar)) {
            a(bufferedOutputStream, j);
        } else {
            b(bufferedOutputStream, j);
        }
    }
}
