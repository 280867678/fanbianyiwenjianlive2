package com;

import java.util.zip.Inflater;

/* compiled from: ۖۖۢۖۢۖۢۢۢۖۖۖۖۖۖۖۖۖۖۖۖۖۢۢۖۖۢۖۖۖ */
/* renamed from: com.eD */
/* loaded from: classes6.dex */
public final class C4550eD implements AbstractC2608ak {

    /* renamed from: a */
    public final AbstractC2609al f13252a;

    /* renamed from: b */
    public final Inflater f13253b;

    /* renamed from: c */
    public int f13254c;

    /* renamed from: d */
    public boolean f13255d;

    public C4550eD(AbstractC2609al alVar, Inflater inflater) {
        if (alVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (inflater != null) {
            this.f13252a = alVar;
            this.f13253b = inflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
        m55440j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
        if (r6.f26007b != r6.f26008c) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
        r5.f47022a = r6.m43707a();
        com.C7721jN.m44008a(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0093, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
        return -1;
     */
    @Override // com.AbstractC2608ak
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo26140b(com.C13445tf r5, long r6) {
        /*
            r4 = this;
            r0 = 0
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 < 0) goto Lad
            boolean r2 = r4.f13255d
            if (r2 != 0) goto La5
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 != 0) goto Lf
            return r0
        Lf:
            java.util.zip.Inflater r6 = r4.f13253b
            boolean r6 = r6.needsInput()
            r7 = 0
            r0 = 1
            if (r6 != 0) goto L1a
            goto L45
        L1a:
            r4.m55440j()
            java.util.zip.Inflater r6 = r4.f13253b
            int r6 = r6.getRemaining()
            if (r6 != 0) goto L9d
            com.al r6 = r4.f13252a
            boolean r6 = r6.mo26130g()
            if (r6 == 0) goto L2f
            r7 = 1
            goto L45
        L2f:
            com.al r6 = r4.f13252a
            com.tf r6 = r6.mo26155a()
            com.jg r6 = r6.f47022a
            int r1 = r6.f26008c
            int r2 = r6.f26007b
            int r1 = r1 - r2
            r4.f13254c = r1
            java.util.zip.Inflater r3 = r4.f13253b
            byte[] r6 = r6.f26006a
            r3.setInput(r6, r2, r1)
        L45:
            com.jg r6 = r5.m26152a(r0)     // Catch: java.util.zip.DataFormatException -> L96
            java.util.zip.Inflater r0 = r4.f13253b     // Catch: java.util.zip.DataFormatException -> L96
            byte[] r1 = r6.f26006a     // Catch: java.util.zip.DataFormatException -> L96
            int r2 = r6.f26008c     // Catch: java.util.zip.DataFormatException -> L96
            int r3 = r6.f26008c     // Catch: java.util.zip.DataFormatException -> L96
            int r3 = 8192 - r3
            int r0 = r0.inflate(r1, r2, r3)     // Catch: java.util.zip.DataFormatException -> L96
            if (r0 <= 0) goto L65
            int r7 = r6.f26008c     // Catch: java.util.zip.DataFormatException -> L96
            int r7 = r7 + r0
            r6.f26008c = r7     // Catch: java.util.zip.DataFormatException -> L96
            long r6 = r5.f47023b     // Catch: java.util.zip.DataFormatException -> L96
            long r0 = (long) r0     // Catch: java.util.zip.DataFormatException -> L96
            long r6 = r6 + r0
            r5.f47023b = r6     // Catch: java.util.zip.DataFormatException -> L96
            return r0
        L65:
            java.util.zip.Inflater r0 = r4.f13253b     // Catch: java.util.zip.DataFormatException -> L96
            boolean r0 = r0.finished()     // Catch: java.util.zip.DataFormatException -> L96
            if (r0 != 0) goto L81
            java.util.zip.Inflater r0 = r4.f13253b     // Catch: java.util.zip.DataFormatException -> L96
            boolean r0 = r0.needsDictionary()     // Catch: java.util.zip.DataFormatException -> L96
            if (r0 == 0) goto L76
            goto L81
        L76:
            if (r7 != 0) goto L79
            goto Lf
        L79:
            java.io.EOFException r5 = new java.io.EOFException     // Catch: java.util.zip.DataFormatException -> L96
            java.lang.String r6 = "source exhausted prematurely"
            r5.<init>(r6)     // Catch: java.util.zip.DataFormatException -> L96
            throw r5     // Catch: java.util.zip.DataFormatException -> L96
        L81:
            r4.m55440j()     // Catch: java.util.zip.DataFormatException -> L96
            int r7 = r6.f26007b     // Catch: java.util.zip.DataFormatException -> L96
            int r0 = r6.f26008c     // Catch: java.util.zip.DataFormatException -> L96
            if (r7 != r0) goto L93
            com.jg r7 = r6.m43707a()     // Catch: java.util.zip.DataFormatException -> L96
            r5.f47022a = r7     // Catch: java.util.zip.DataFormatException -> L96
            com.C7721jN.m44008a(r6)     // Catch: java.util.zip.DataFormatException -> L96
        L93:
            r5 = -1
            return r5
        L96:
            r5 = move-exception
            java.io.IOException r6 = new java.io.IOException
            r6.<init>(r5)
            throw r6
        L9d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "?"
            r5.<init>(r6)
            throw r5
        La5:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "closed"
            r5.<init>(r6)
            throw r5
        Lad:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "byteCount < 0: "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.<init>(r6)
            goto Lc5
        Lc4:
            throw r5
        Lc5:
            goto Lc4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C4550eD.mo26140b(com.tf, long):long");
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public C3991cl mo26143b() {
        return this.f13252a.mo26143b();
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f13255d) {
            this.f13253b.end();
            this.f13255d = true;
            this.f13252a.close();
        }
    }

    /* renamed from: j */
    public final void m55440j() {
        int i = this.f13254c;
        if (i != 0) {
            int remaining = i - this.f13253b.getRemaining();
            this.f13254c -= remaining;
            this.f13252a.skip(remaining);
        }
    }
}
