package h;

import java.io.IOException;
import java.util.zip.Inflater;

/* compiled from: InflaterSource.java */
/* loaded from: classes.dex */
public final class o implements y {

    /* renamed from: a  reason: collision with root package name */
    private final e f12509a;

    /* renamed from: b  reason: collision with root package name */
    private final Inflater f12510b;

    /* renamed from: c  reason: collision with root package name */
    private int f12511c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f12512d;

    public o(y yVar, Inflater inflater) {
        this(p.a(yVar), inflater);
    }

    @Override // h.y
    public z U() {
        return this.f12509a.U();
    }

    public final boolean b() throws IOException {
        if (!this.f12510b.needsInput()) {
            return false;
        }
        c();
        if (this.f12510b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        } else if (this.f12509a.f()) {
            return true;
        } else {
            u uVar = this.f12509a.a().f12467a;
            int i2 = uVar.f12543c;
            int i3 = uVar.f12542b;
            this.f12511c = i2 - i3;
            this.f12510b.setInput(uVar.f12541a, i3, this.f12511c);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
        c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
        if (r1.f12542b != r1.f12543c) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
        r7.f12467a = r1.b();
        h.v.a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
        return -1;
     */
    @Override // h.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long c(h.c r7, long r8) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 < 0) goto L_0x007a
            boolean r2 = r6.f12512d
            if (r2 != 0) goto L_0x0072
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 != 0) goto L_0x000f
            return r0
        L_0x000f:
            boolean r0 = r6.b()
            r1 = 1
            h.u r1 = r7.e(r1)     // Catch: DataFormatException -> 0x006b
            int r2 = r1.f12543c     // Catch: DataFormatException -> 0x006b
            int r2 = 8192 - r2
            long r2 = (long) r2     // Catch: DataFormatException -> 0x006b
            long r2 = java.lang.Math.min(r8, r2)     // Catch: DataFormatException -> 0x006b
            int r3 = (int) r2     // Catch: DataFormatException -> 0x006b
            java.util.zip.Inflater r2 = r6.f12510b     // Catch: DataFormatException -> 0x006b
            byte[] r4 = r1.f12541a     // Catch: DataFormatException -> 0x006b
            int r5 = r1.f12543c     // Catch: DataFormatException -> 0x006b
            int r2 = r2.inflate(r4, r5, r3)     // Catch: DataFormatException -> 0x006b
            if (r2 <= 0) goto L_0x003a
            int r8 = r1.f12543c     // Catch: DataFormatException -> 0x006b
            int r8 = r8 + r2
            r1.f12543c = r8     // Catch: DataFormatException -> 0x006b
            long r8 = r7.f12468b     // Catch: DataFormatException -> 0x006b
            long r0 = (long) r2     // Catch: DataFormatException -> 0x006b
            long r8 = r8 + r0
            r7.f12468b = r8     // Catch: DataFormatException -> 0x006b
            return r0
        L_0x003a:
            java.util.zip.Inflater r2 = r6.f12510b     // Catch: DataFormatException -> 0x006b
            boolean r2 = r2.finished()     // Catch: DataFormatException -> 0x006b
            if (r2 != 0) goto L_0x0056
            java.util.zip.Inflater r2 = r6.f12510b     // Catch: DataFormatException -> 0x006b
            boolean r2 = r2.needsDictionary()     // Catch: DataFormatException -> 0x006b
            if (r2 == 0) goto L_0x004b
            goto L_0x0056
        L_0x004b:
            if (r0 != 0) goto L_0x004e
            goto L_0x000f
        L_0x004e:
            java.io.EOFException r7 = new java.io.EOFException     // Catch: DataFormatException -> 0x006b
            java.lang.String r8 = "source exhausted prematurely"
            r7.<init>(r8)     // Catch: DataFormatException -> 0x006b
            throw r7     // Catch: DataFormatException -> 0x006b
        L_0x0056:
            r6.c()     // Catch: DataFormatException -> 0x006b
            int r8 = r1.f12542b     // Catch: DataFormatException -> 0x006b
            int r9 = r1.f12543c     // Catch: DataFormatException -> 0x006b
            if (r8 != r9) goto L_0x0068
            h.u r8 = r1.b()     // Catch: DataFormatException -> 0x006b
            r7.f12467a = r8     // Catch: DataFormatException -> 0x006b
            h.v.a(r1)     // Catch: DataFormatException -> 0x006b
        L_0x0068:
            r7 = -1
            return r7
        L_0x006b:
            r7 = move-exception
            java.io.IOException r8 = new java.io.IOException
            r8.<init>(r7)
            throw r8
        L_0x0072:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "closed"
            r7.<init>(r8)
            throw r7
        L_0x007a:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "byteCount < 0: "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            goto L_0x0092
        L_0x0091:
            throw r7
        L_0x0092:
            goto L_0x0091
        */
        throw new UnsupportedOperationException("Method not decompiled: h.o.c(h.c, long):long");
    }

    @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f12512d) {
            this.f12510b.end();
            this.f12512d = true;
            this.f12509a.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(e eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (inflater != null) {
            this.f12509a = eVar;
            this.f12510b = inflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    private void c() throws IOException {
        int i2 = this.f12511c;
        if (i2 != 0) {
            int remaining = i2 - this.f12510b.getRemaining();
            this.f12511c -= remaining;
            this.f12509a.skip(remaining);
        }
    }
}
