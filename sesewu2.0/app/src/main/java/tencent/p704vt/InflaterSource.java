package tencent.p704vt;

import java.util.zip.Inflater;

/* renamed from: tencent.vt.n */
/* loaded from: classes.dex */
public final class InflaterSource implements AbstractC5977y {

    /* renamed from: a */
    public final BufferedSource f22804a;

    /* renamed from: b */
    public final Inflater f22805b;

    /* renamed from: c */
    public int f22806c;

    /* renamed from: d */
    public boolean f22807d;

    public InflaterSource(BufferedSource hVar, Inflater inflater) {
        this.f22804a = hVar;
        this.f22805b = inflater;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
        m2102b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
        if (r0.f22824b != r0.f22825c) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008e, code lost:
        r7.f22790a = r0.m2062a();
        tencent.p704vt.SegmentPool.m2058a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0097, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:?, code lost:
        return -1;
     */
    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo2041L(tencent.p704vt.C5969f r7, long r8) {
        /*
            r6 = this;
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 < 0) goto Lb1
            boolean r3 = r6.f22807d
            if (r3 != 0) goto La9
            if (r2 != 0) goto Ld
            return r0
        Ld:
            java.util.zip.Inflater r0 = r6.f22805b
            boolean r0 = r0.needsInput()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L18
            goto L43
        L18:
            r6.m2102b()
            java.util.zip.Inflater r0 = r6.f22805b
            int r0 = r0.getRemaining()
            if (r0 != 0) goto La1
            tencent.vt.h r0 = r6.f22804a
            boolean r0 = r0.mo2084A()
            if (r0 == 0) goto L2d
            r1 = r2
            goto L43
        L2d:
            tencent.vt.h r0 = r6.f22804a
            tencent.vt.f r0 = r0.mo2075c()
            tencent.vt.u r0 = r0.f22790a
            int r3 = r0.f22825c
            int r4 = r0.f22824b
            int r3 = r3 - r4
            r6.f22806c = r3
            java.util.zip.Inflater r5 = r6.f22805b
            byte[] r0 = r0.f22823a
            r5.setInput(r0, r4, r3)
        L43:
            tencent.vt.u r0 = r7.m2116u0(r2)     // Catch: java.util.zip.DataFormatException -> L9a
            int r2 = r0.f22825c     // Catch: java.util.zip.DataFormatException -> L9a
            int r2 = 8192 - r2
            long r2 = (long) r2     // Catch: java.util.zip.DataFormatException -> L9a
            long r2 = java.lang.Math.min(r8, r2)     // Catch: java.util.zip.DataFormatException -> L9a
            int r2 = (int) r2     // Catch: java.util.zip.DataFormatException -> L9a
            java.util.zip.Inflater r3 = r6.f22805b     // Catch: java.util.zip.DataFormatException -> L9a
            byte[] r4 = r0.f22823a     // Catch: java.util.zip.DataFormatException -> L9a
            int r5 = r0.f22825c     // Catch: java.util.zip.DataFormatException -> L9a
            int r2 = r3.inflate(r4, r5, r2)     // Catch: java.util.zip.DataFormatException -> L9a
            if (r2 <= 0) goto L69
            int r8 = r0.f22825c     // Catch: java.util.zip.DataFormatException -> L9a
            int r8 = r8 + r2
            r0.f22825c = r8     // Catch: java.util.zip.DataFormatException -> L9a
            long r8 = r7.f22791b     // Catch: java.util.zip.DataFormatException -> L9a
            long r0 = (long) r2     // Catch: java.util.zip.DataFormatException -> L9a
            long r8 = r8 + r0
            r7.f22791b = r8     // Catch: java.util.zip.DataFormatException -> L9a
            return r0
        L69:
            java.util.zip.Inflater r2 = r6.f22805b     // Catch: java.util.zip.DataFormatException -> L9a
            boolean r2 = r2.finished()     // Catch: java.util.zip.DataFormatException -> L9a
            if (r2 != 0) goto L85
            java.util.zip.Inflater r2 = r6.f22805b     // Catch: java.util.zip.DataFormatException -> L9a
            boolean r2 = r2.needsDictionary()     // Catch: java.util.zip.DataFormatException -> L9a
            if (r2 == 0) goto L7a
            goto L85
        L7a:
            if (r1 != 0) goto L7d
            goto Ld
        L7d:
            java.io.EOFException r7 = new java.io.EOFException     // Catch: java.util.zip.DataFormatException -> L9a
            java.lang.String r8 = "source exhausted prematurely"
            r7.<init>(r8)     // Catch: java.util.zip.DataFormatException -> L9a
            throw r7     // Catch: java.util.zip.DataFormatException -> L9a
        L85:
            r6.m2102b()     // Catch: java.util.zip.DataFormatException -> L9a
            int r8 = r0.f22824b     // Catch: java.util.zip.DataFormatException -> L9a
            int r9 = r0.f22825c     // Catch: java.util.zip.DataFormatException -> L9a
            if (r8 != r9) goto L97
            tencent.vt.u r8 = r0.m2062a()     // Catch: java.util.zip.DataFormatException -> L9a
            r7.f22790a = r8     // Catch: java.util.zip.DataFormatException -> L9a
            tencent.p704vt.SegmentPool.m2058a(r0)     // Catch: java.util.zip.DataFormatException -> L9a
        L97:
            r7 = -1
            return r7
        L9a:
            r7 = move-exception
            java.io.IOException r8 = new java.io.IOException
            r8.<init>(r7)
            throw r8
        La1:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "?"
            r7.<init>(r8)
            throw r7
        La9:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "closed"
            r7.<init>(r8)
            throw r7
        Lb1:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "byteCount < 0: "
            java.lang.String r8 = tencent.p583s1.outline.m3665A(r0, r8)
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p704vt.InflaterSource.mo2041L(tencent.vt.f, long):long");
    }

    /* renamed from: b */
    public final void m2102b() {
        int i = this.f22806c;
        if (i != 0) {
            int remaining = i - this.f22805b.getRemaining();
            this.f22806c -= remaining;
            this.f22804a.mo2077a(remaining);
        }
    }

    @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f22807d) {
            this.f22805b.end();
            this.f22807d = true;
            this.f22804a.close();
        }
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: d */
    public Timeout mo2040d() {
        return this.f22804a.mo2040d();
    }
}
