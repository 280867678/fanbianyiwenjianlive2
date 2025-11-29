package okio;

import java.io.IOException;
import java.util.zip.Inflater;

/* renamed from: okio.n */
/* loaded from: classes.dex */
public final class C20187n implements AbstractC20204w {

    /* renamed from: a */
    private final AbstractC20178e f62430a;

    /* renamed from: b */
    private final Inflater f62431b;

    /* renamed from: c */
    private int f62432c;

    /* renamed from: d */
    private boolean f62433d;

    public C20187n(AbstractC20204w wVar, Inflater inflater) {
        this(C20188o.m7401a(wVar), inflater);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20187n(AbstractC20178e eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (inflater != null) {
            this.f62430a = eVar;
            this.f62431b = inflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
        m7412b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
        if (r1.f62463d != r1.f62464e) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
        r7.f62392b = r1.m7318c();
        okio.C20202u.m7315a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
        return -1;
     */
    @Override // okio.AbstractC20204w
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo345b(okio.C20173c r7, long r8) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 < 0) goto L7a
            boolean r2 = r6.f62433d
            if (r2 != 0) goto L72
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 != 0) goto Lf
            return r0
        Lf:
            boolean r0 = r6.m7413a()
            r1 = 1
            okio.t r1 = r7.m7455g(r1)     // Catch: java.util.zip.DataFormatException -> L6b
            int r2 = r1.f62464e     // Catch: java.util.zip.DataFormatException -> L6b
            int r2 = 8192 - r2
            long r2 = (long) r2     // Catch: java.util.zip.DataFormatException -> L6b
            long r2 = java.lang.Math.min(r8, r2)     // Catch: java.util.zip.DataFormatException -> L6b
            int r3 = (int) r2     // Catch: java.util.zip.DataFormatException -> L6b
            java.util.zip.Inflater r2 = r6.f62431b     // Catch: java.util.zip.DataFormatException -> L6b
            byte[] r4 = r1.f62462c     // Catch: java.util.zip.DataFormatException -> L6b
            int r5 = r1.f62464e     // Catch: java.util.zip.DataFormatException -> L6b
            int r2 = r2.inflate(r4, r5, r3)     // Catch: java.util.zip.DataFormatException -> L6b
            if (r2 <= 0) goto L3a
            int r8 = r1.f62464e     // Catch: java.util.zip.DataFormatException -> L6b
            int r8 = r8 + r2
            r1.f62464e = r8     // Catch: java.util.zip.DataFormatException -> L6b
            long r8 = r7.f62393c     // Catch: java.util.zip.DataFormatException -> L6b
            long r0 = (long) r2     // Catch: java.util.zip.DataFormatException -> L6b
            long r8 = r8 + r0
            r7.f62393c = r8     // Catch: java.util.zip.DataFormatException -> L6b
            return r0
        L3a:
            java.util.zip.Inflater r2 = r6.f62431b     // Catch: java.util.zip.DataFormatException -> L6b
            boolean r2 = r2.finished()     // Catch: java.util.zip.DataFormatException -> L6b
            if (r2 != 0) goto L56
            java.util.zip.Inflater r2 = r6.f62431b     // Catch: java.util.zip.DataFormatException -> L6b
            boolean r2 = r2.needsDictionary()     // Catch: java.util.zip.DataFormatException -> L6b
            if (r2 == 0) goto L4b
            goto L56
        L4b:
            if (r0 != 0) goto L4e
            goto Lf
        L4e:
            java.io.EOFException r7 = new java.io.EOFException     // Catch: java.util.zip.DataFormatException -> L6b
            java.lang.String r8 = "source exhausted prematurely"
            r7.<init>(r8)     // Catch: java.util.zip.DataFormatException -> L6b
            throw r7     // Catch: java.util.zip.DataFormatException -> L6b
        L56:
            r6.m7412b()     // Catch: java.util.zip.DataFormatException -> L6b
            int r8 = r1.f62463d     // Catch: java.util.zip.DataFormatException -> L6b
            int r9 = r1.f62464e     // Catch: java.util.zip.DataFormatException -> L6b
            if (r8 != r9) goto L68
            okio.t r8 = r1.m7318c()     // Catch: java.util.zip.DataFormatException -> L6b
            r7.f62392b = r8     // Catch: java.util.zip.DataFormatException -> L6b
            okio.C20202u.m7315a(r1)     // Catch: java.util.zip.DataFormatException -> L6b
        L68:
            r7 = -1
            return r7
        L6b:
            r7 = move-exception
            java.io.IOException r8 = new java.io.IOException
            r8.<init>(r7)
            throw r8
        L72:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "closed"
            r7.<init>(r8)
            throw r7
        L7a:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "byteCount < 0: "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            goto L92
        L91:
            throw r7
        L92:
            goto L91
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C20187n.mo345b(okio.c, long):long");
    }

    /* renamed from: a */
    public final boolean m7413a() throws IOException {
        if (!this.f62431b.needsInput()) {
            return false;
        }
        m7412b();
        if (this.f62431b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        } else if (this.f62430a.mo7343f()) {
            return true;
        } else {
            C20201t tVar = this.f62430a.mo7351b().f62392b;
            this.f62432c = tVar.f62464e - tVar.f62463d;
            this.f62431b.setInput(tVar.f62462c, tVar.f62463d, this.f62432c);
            return false;
        }
    }

    /* renamed from: b */
    private void m7412b() throws IOException {
        int i = this.f62432c;
        if (i != 0) {
            int remaining = i - this.f62431b.getRemaining();
            this.f62432c -= remaining;
            this.f62430a.mo7338i(remaining);
        }
    }

    @Override // okio.AbstractC20204w
    public C20205x timeout() {
        return this.f62430a.timeout();
    }

    @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f62433d) {
            this.f62431b.end();
            this.f62433d = true;
            this.f62430a.close();
        }
    }
}
