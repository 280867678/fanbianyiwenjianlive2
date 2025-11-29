package mtopsdk.network.domain;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: ResponseBody.java */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: b  reason: collision with root package name */
    private static final String f12969b = "mtopsdk.ResponseBody";

    /* renamed from: a  reason: collision with root package name */
    private byte[] f12970a = null;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private byte[] e() throws java.io.IOException {
        /*
            r8 = this;
            long r0 = r8.b()
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 > 0) goto L_0x0076
            java.io.InputStream r2 = r8.a()
            r3 = 0
            java.io.DataInputStream r4 = new java.io.DataInputStream     // Catch: all -> 0x0040, Exception -> 0x0044
            r4.<init>(r2)     // Catch: all -> 0x0040, Exception -> 0x0044
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x003a, Exception -> 0x003d
            r2.<init>()     // Catch: all -> 0x003a, Exception -> 0x003d
            r5 = 1024(0x400, float:1.435E-42)
            byte[] r5 = new byte[r5]     // Catch: Exception -> 0x0038, all -> 0x006e
        L_0x001e:
            int r6 = r4.read(r5)     // Catch: Exception -> 0x0038, all -> 0x006e
            r7 = -1
            if (r6 == r7) goto L_0x002a
            r7 = 0
            r2.write(r5, r7, r6)     // Catch: Exception -> 0x0038, all -> 0x006e
            goto L_0x001e
        L_0x002a:
            r2.flush()     // Catch: Exception -> 0x0038, all -> 0x006e
            byte[] r5 = r2.toByteArray()     // Catch: Exception -> 0x0038, all -> 0x006e
            f.d.h.b.a(r4)
            f.d.h.b.a(r2)
            goto L_0x0055
        L_0x0038:
            r5 = move-exception
            goto L_0x0047
        L_0x003a:
            r0 = move-exception
            r2 = r3
            goto L_0x006f
        L_0x003d:
            r5 = move-exception
            r2 = r3
            goto L_0x0047
        L_0x0040:
            r0 = move-exception
            r2 = r3
            r4 = r2
            goto L_0x006f
        L_0x0044:
            r5 = move-exception
            r2 = r3
            r4 = r2
        L_0x0047:
            java.lang.String r6 = "mtopsdk.ResponseBody"
            java.lang.String r7 = "[readBytes] read bytes from byteStream error."
            f.b.c.e.a(r6, r7, r5)     // Catch: all -> 0x006e
            f.d.h.b.a(r4)
            f.d.h.b.a(r2)
            r5 = r3
        L_0x0055:
            if (r5 != 0) goto L_0x0058
            return r3
        L_0x0058:
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x006d
            int r2 = r5.length
            long r2 = (long) r2
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x0065
            goto L_0x006d
        L_0x0065:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Content-Length and stream length disagree"
            r0.<init>(r1)
            throw r0
        L_0x006d:
            return r5
        L_0x006e:
            r0 = move-exception
        L_0x006f:
            f.d.h.b.a(r4)
            f.d.h.b.a(r2)
            throw r0
        L_0x0076:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Cannot buffer entire body for content length: "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            goto L_0x008b
        L_0x008a:
            throw r2
        L_0x008b:
            goto L_0x008a
        */
        throw new UnsupportedOperationException("Method not decompiled: mtopsdk.network.domain.i.e():byte[]");
    }

    public abstract InputStream a();

    public abstract long b() throws IOException;

    public abstract String c();

    public byte[] d() throws IOException {
        if (this.f12970a == null) {
            this.f12970a = e();
        }
        return this.f12970a;
    }
}
