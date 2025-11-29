package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.h;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;

/* compiled from: AdtsExtractor.java */
/* loaded from: classes.dex */
public final class c implements e {
    private static final int i = 200;
    private static final int k = 8192;

    /* renamed from: d  reason: collision with root package name */
    private final long f4835d;
    private final d e;
    private final q f;
    private boolean g;
    public static final h h = new a();
    private static final int j = b0.d("ID3");

    /* compiled from: AdtsExtractor.java */
    /* loaded from: classes.dex */
    static class a implements h {
        a() {
        }

        @Override // com.google.android.exoplayer2.e0.h
        public e[] a() {
            return new e[]{new c()};
        }
    }

    public c() {
        this(0L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0048, code lost:
        if ((r5 - r4) < 8192) goto L_0x004b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004a, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003f, code lost:
        r11.c();
        r5 = r5 + 1;
     */
    @Override // com.google.android.exoplayer2.e0.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.google.android.exoplayer2.e0.f r11) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r10 = this;
            com.google.android.exoplayer2.util.q r0 = new com.google.android.exoplayer2.util.q
            r1 = 10
            r0.<init>(r1)
            com.google.android.exoplayer2.util.p r2 = new com.google.android.exoplayer2.util.p
            byte[] r3 = r0.f5683a
            r2.<init>(r3)
            r3 = 0
            r4 = 0
        L_0x0010:
            byte[] r5 = r0.f5683a
            r11.a(r5, r3, r1)
            r0.e(r3)
            int r5 = r0.A()
            int r6 = com.google.android.exoplayer2.extractor.ts.c.j
            if (r5 == r6) goto L_0x0074
            r11.c()
            r11.a(r4)
            r5 = r4
        L_0x0027:
            r1 = 0
            r6 = 0
        L_0x0029:
            byte[] r7 = r0.f5683a
            r8 = 2
            r11.a(r7, r3, r8)
            r0.e(r3)
            int r7 = r0.D()
            r8 = 65526(0xfff6, float:9.1821E-41)
            r7 = r7 & r8
            r8 = 65520(0xfff0, float:9.1813E-41)
            if (r7 == r8) goto L_0x004f
            r11.c()
            int r5 = r5 + 1
            int r1 = r5 - r4
            r6 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r6) goto L_0x004b
            return r3
        L_0x004b:
            r11.a(r5)
            goto L_0x0027
        L_0x004f:
            r7 = 1
            int r1 = r1 + r7
            r8 = 4
            if (r1 < r8) goto L_0x0059
            r9 = 188(0xbc, float:2.63E-43)
            if (r6 <= r9) goto L_0x0059
            return r7
        L_0x0059:
            byte[] r7 = r0.f5683a
            r11.a(r7, r3, r8)
            r7 = 14
            r2.b(r7)
            r7 = 13
            int r7 = r2.a(r7)
            r8 = 6
            if (r7 > r8) goto L_0x006d
            return r3
        L_0x006d:
            int r8 = r7 + (-6)
            r11.a(r8)
            int r6 = r6 + r7
            goto L_0x0029
        L_0x0074:
            r5 = 3
            r0.f(r5)
            int r5 = r0.w()
            int r6 = r5 + 10
            int r4 = r4 + r6
            r11.a(r5)
            goto L_0x0010
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.c.a(com.google.android.exoplayer2.e0.f):boolean");
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    public c(long j2) {
        this.f4835d = j2;
        this.e = new d(true);
        this.f = new q(200);
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        this.e.a(gVar, new u.d(0, 1));
        gVar.a();
        gVar.a(new m.b(C.f4435b));
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j2, long j3) {
        this.g = false;
        this.e.a();
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, l lVar) throws IOException, InterruptedException {
        int read = fVar.read(this.f.f5683a, 0, 200);
        if (read == -1) {
            return -1;
        }
        this.f.e(0);
        this.f.d(read);
        if (!this.g) {
            this.e.a(this.f4835d, true);
            this.g = true;
        }
        this.e.a(this.f);
        return 0;
    }
}
