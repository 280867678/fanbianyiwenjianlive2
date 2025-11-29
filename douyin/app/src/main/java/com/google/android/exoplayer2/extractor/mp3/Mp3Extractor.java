package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.h;
import com.google.android.exoplayer2.e0.i;
import com.google.android.exoplayer2.e0.j;
import com.google.android.exoplayer2.e0.k;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* loaded from: classes.dex */
public final class Mp3Extractor implements e {
    private static final int B = 0;
    public static final int s = 1;
    public static final int t = 2;
    private static final int u = 131072;
    private static final int v = 16384;
    private static final int w = 10;
    private static final int x = -128000;

    /* renamed from: d  reason: collision with root package name */
    private final int f4742d;
    private final long e;
    private final q f;
    private final k g;
    private final i h;
    private final j i;
    private g j;
    private o k;
    private int l;
    private Metadata m;
    private b n;
    private long o;
    private long p;
    private int q;
    public static final h r = new a();
    private static final int y = b0.d("Xing");
    private static final int z = b0.d("Info");
    private static final int A = b0.d("VBRI");

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    /* loaded from: classes.dex */
    static class a implements h {
        a() {
        }

        @Override // com.google.android.exoplayer2.e0.h
        public e[] a() {
            return new e[]{new Mp3Extractor()};
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b extends m {
        long a(long j);
    }

    public Mp3Extractor() {
        this(0);
    }

    private static boolean a(int i, long j) {
        return ((long) (i & x)) == (j & (-128000));
    }

    private b b(f fVar) throws IOException, InterruptedException {
        fVar.a(this.f.f5683a, 0, 4);
        this.f.e(0);
        k.a(this.f.i(), this.g);
        return new com.google.android.exoplayer2.extractor.mp3.a(fVar.a(), fVar.getPosition(), this.g);
    }

    private b c(f fVar) throws IOException, InterruptedException {
        int i;
        q qVar = new q(this.g.f4638c);
        fVar.a(qVar.f5683a, 0, this.g.f4638c);
        k kVar = this.g;
        int i2 = kVar.f4636a & 1;
        int i3 = kVar.e;
        if (i2 != 0) {
            if (i3 != 1) {
                i = 36;
            }
            i = 21;
        } else {
            if (i3 == 1) {
                i = 13;
            }
            i = 21;
        }
        int a2 = a(qVar, i);
        if (a2 == y || a2 == z) {
            c a3 = c.a(fVar.a(), fVar.getPosition(), this.g, qVar);
            if (a3 != null && !this.h.a()) {
                fVar.c();
                fVar.a(i + 141);
                fVar.a(this.f.f5683a, 0, 3);
                this.f.e(0);
                this.h.a(this.f.A());
            }
            fVar.c(this.g.f4638c);
            return (a3 == null || a3.a() || a2 != z) ? a3 : b(fVar);
        } else if (a2 == A) {
            com.google.android.exoplayer2.extractor.mp3.b a4 = com.google.android.exoplayer2.extractor.mp3.b.a(fVar.a(), fVar.getPosition(), this.g, qVar);
            fVar.c(this.g.f4638c);
            return a4;
        } else {
            fVar.c();
            return null;
        }
    }

    private int d(f fVar) throws IOException, InterruptedException {
        k kVar;
        if (this.q == 0) {
            fVar.c();
            if (!fVar.b(this.f.f5683a, 0, 4, true)) {
                return -1;
            }
            this.f.e(0);
            int i = this.f.i();
            if (!a(i, this.l) || k.a(i) == -1) {
                fVar.c(1);
                this.l = 0;
                return 0;
            }
            k.a(i, this.g);
            if (this.o == C.f4435b) {
                this.o = this.n.a(fVar.getPosition());
                if (this.e != C.f4435b) {
                    this.o += this.e - this.n.a(0L);
                }
            }
            this.q = this.g.f4638c;
        }
        int a2 = this.k.a(fVar, this.q, true);
        if (a2 == -1) {
            return -1;
        }
        this.q -= a2;
        if (this.q > 0) {
            return 0;
        }
        this.k.a(this.o + ((this.p * 1000000) / kVar.f4639d), 1, this.g.f4638c, 0, null);
        this.p += this.g.g;
        this.q = 0;
        return 0;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public boolean a(f fVar) throws IOException, InterruptedException {
        return a(fVar, true);
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    public Mp3Extractor(int i) {
        this(i, C.f4435b);
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        this.j = gVar;
        this.k = this.j.a(0, 1);
        this.j.a();
    }

    public Mp3Extractor(int i, long j) {
        this.f4742d = i;
        this.e = j;
        this.f = new q(10);
        this.g = new k();
        this.h = new i();
        this.o = C.f4435b;
        this.i = new j();
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j, long j2) {
        this.l = 0;
        this.o = C.f4435b;
        this.p = 0L;
        this.q = 0;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, l lVar) throws IOException, InterruptedException {
        if (this.l == 0) {
            try {
                a(fVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.n == null) {
            this.n = c(fVar);
            b bVar = this.n;
            if (bVar == null || (!bVar.a() && (this.f4742d & 1) != 0)) {
                this.n = b(fVar);
            }
            this.j.a(this.n);
            o oVar = this.k;
            k kVar = this.g;
            String str = kVar.f4637b;
            int i = kVar.e;
            int i2 = kVar.f4639d;
            i iVar = this.h;
            oVar.a(Format.a((String) null, str, (String) null, -1, 4096, i, i2, -1, iVar.f4633a, iVar.f4634b, (List<byte[]>) null, (DrmInitData) null, 0, (String) null, (this.f4742d & 2) != 0 ? null : this.m));
        }
        return d(fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a3, code lost:
        if (r14 == false) goto L_0x00aa;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a5, code lost:
        r13.c(r4 + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00aa, code lost:
        r13.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ad, code lost:
        r12.l = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00af, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(com.google.android.exoplayer2.e0.f r13, boolean r14) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r12 = this;
            if (r14 == 0) goto L_0x0005
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0007
        L_0x0005:
            r0 = 131072(0x20000, float:1.83671E-40)
        L_0x0007:
            r13.c()
            long r1 = r13.getPosition()
            r3 = 0
            r5 = 1
            r6 = 0
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 != 0) goto L_0x0045
            int r1 = r12.f4742d
            r1 = r1 & 2
            if (r1 == 0) goto L_0x001e
            r1 = 1
            goto L_0x001f
        L_0x001e:
            r1 = 0
        L_0x001f:
            if (r1 == 0) goto L_0x0024
            com.google.android.exoplayer2.metadata.id3.a$b r1 = com.google.android.exoplayer2.e0.i.f4631c
            goto L_0x0025
        L_0x0024:
            r1 = 0
        L_0x0025:
            com.google.android.exoplayer2.e0.j r2 = r12.i
            com.google.android.exoplayer2.metadata.Metadata r1 = r2.a(r13, r1)
            r12.m = r1
            com.google.android.exoplayer2.metadata.Metadata r1 = r12.m
            if (r1 == 0) goto L_0x0036
            com.google.android.exoplayer2.e0.i r2 = r12.h
            r2.a(r1)
        L_0x0036:
            long r1 = r13.b()
            int r2 = (int) r1
            if (r14 != 0) goto L_0x0040
            r13.c(r2)
        L_0x0040:
            r4 = r2
            r1 = 0
            r2 = 0
            r3 = 0
            goto L_0x0049
        L_0x0045:
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
        L_0x0049:
            com.google.android.exoplayer2.util.q r7 = r12.f
            byte[] r7 = r7.f5683a
            if (r1 <= 0) goto L_0x0051
            r8 = 1
            goto L_0x0052
        L_0x0051:
            r8 = 0
        L_0x0052:
            r9 = 4
            boolean r7 = r13.b(r7, r6, r9, r8)
            if (r7 != 0) goto L_0x005a
            goto L_0x00a3
        L_0x005a:
            com.google.android.exoplayer2.util.q r7 = r12.f
            r7.e(r6)
            com.google.android.exoplayer2.util.q r7 = r12.f
            int r7 = r7.i()
            if (r2 == 0) goto L_0x006e
            long r10 = (long) r2
            boolean r8 = a(r7, r10)
            if (r8 == 0) goto L_0x0075
        L_0x006e:
            int r8 = com.google.android.exoplayer2.e0.k.a(r7)
            r10 = -1
            if (r8 != r10) goto L_0x0096
        L_0x0075:
            int r1 = r3 + 1
            if (r3 != r0) goto L_0x0084
            if (r14 == 0) goto L_0x007c
            return r6
        L_0x007c:
            com.google.android.exoplayer2.ParserException r13 = new com.google.android.exoplayer2.ParserException
            java.lang.String r14 = "Searched too many bytes."
            r13.<init>(r14)
            throw r13
        L_0x0084:
            if (r14 == 0) goto L_0x008f
            r13.c()
            int r2 = r4 + r1
            r13.a(r2)
            goto L_0x0092
        L_0x008f:
            r13.c(r5)
        L_0x0092:
            r3 = r1
            r1 = 0
            r2 = 0
            goto L_0x0049
        L_0x0096:
            int r1 = r1 + 1
            if (r1 != r5) goto L_0x00a1
            com.google.android.exoplayer2.e0.k r2 = r12.g
            com.google.android.exoplayer2.e0.k.a(r7, r2)
            r2 = r7
            goto L_0x00b0
        L_0x00a1:
            if (r1 != r9) goto L_0x00b0
        L_0x00a3:
            if (r14 == 0) goto L_0x00aa
            int r4 = r4 + r3
            r13.c(r4)
            goto L_0x00ad
        L_0x00aa:
            r13.c()
        L_0x00ad:
            r12.l = r2
            return r5
        L_0x00b0:
            int r8 = r8 + (-4)
            r13.a(r8)
            goto L_0x0049
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.a(com.google.android.exoplayer2.e0.f, boolean):boolean");
    }

    private static int a(q qVar, int i) {
        if (qVar.d() >= i + 4) {
            qVar.e(i);
            int i2 = qVar.i();
            if (i2 == y || i2 == z) {
                return i2;
            }
        }
        if (qVar.d() < 40) {
            return 0;
        }
        qVar.e(36);
        int i3 = qVar.i();
        int i4 = A;
        if (i3 == i4) {
            return i4;
        }
        return 0;
    }
}
