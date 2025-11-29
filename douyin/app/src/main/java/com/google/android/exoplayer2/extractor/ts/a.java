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

/* compiled from: Ac3Extractor.java */
/* loaded from: classes.dex */
public final class a implements e {
    private static final int i = 8192;
    private static final int j = 2935;
    private static final int k = 2786;

    /* renamed from: d  reason: collision with root package name */
    private final long f4830d;
    private final b e;
    private final q f;
    private boolean g;
    public static final h h = new C0190a();
    private static final int l = b0.d("ID3");

    /* compiled from: Ac3Extractor.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0190a implements h {
        C0190a() {
        }

        @Override // com.google.android.exoplayer2.e0.h
        public e[] a() {
            return new e[]{new a()};
        }
    }

    public a() {
        this(0L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
        if ((r4 - r3) < 8192) goto L_0x003e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
        r8.c();
        r4 = r4 + 1;
     */
    @Override // com.google.android.exoplayer2.e0.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.google.android.exoplayer2.e0.f r8) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r7 = this;
            com.google.android.exoplayer2.util.q r0 = new com.google.android.exoplayer2.util.q
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L_0x0009:
            byte[] r4 = r0.f5683a
            r8.a(r4, r2, r1)
            r0.e(r2)
            int r4 = r0.A()
            int r5 = com.google.android.exoplayer2.extractor.ts.a.l
            if (r4 == r5) goto L_0x0058
            r8.c()
            r8.a(r3)
            r4 = r3
        L_0x0020:
            r1 = 0
        L_0x0021:
            byte[] r5 = r0.f5683a
            r6 = 5
            r8.a(r5, r2, r6)
            r0.e(r2)
            int r5 = r0.D()
            r6 = 2935(0xb77, float:4.113E-42)
            if (r5 == r6) goto L_0x0042
            r8.c()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r5) goto L_0x003e
            return r2
        L_0x003e:
            r8.a(r4)
            goto L_0x0020
        L_0x0042:
            r5 = 1
            int r1 = r1 + r5
            r6 = 4
            if (r1 < r6) goto L_0x0048
            return r5
        L_0x0048:
            byte[] r5 = r0.f5683a
            int r5 = com.google.android.exoplayer2.audio.Ac3Util.a(r5)
            r6 = -1
            if (r5 != r6) goto L_0x0052
            return r2
        L_0x0052:
            int r5 = r5 + (-5)
            r8.a(r5)
            goto L_0x0021
        L_0x0058:
            r4 = 3
            r0.f(r4)
            int r4 = r0.w()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r8.a(r4)
            goto L_0x0009
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.a.a(com.google.android.exoplayer2.e0.f):boolean");
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    public a(long j2) {
        this.f4830d = j2;
        this.e = new b();
        this.f = new q((int) k);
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
        int read = fVar.read(this.f.f5683a, 0, k);
        if (read == -1) {
            return -1;
        }
        this.f.e(0);
        this.f.d(read);
        if (!this.g) {
            this.e.a(this.f4830d, true);
            this.g = true;
        }
        this.e.a(this.f);
        return 0;
    }
}
