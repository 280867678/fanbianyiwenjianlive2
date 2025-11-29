package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.a;
import com.google.android.exoplayer2.extractor.ts.p;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.video.ColorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.scheduling.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AtomParsers {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4746a = "AtomParsers";

    /* renamed from: b  reason: collision with root package name */
    private static final int f4747b = b0.d("vide");

    /* renamed from: c  reason: collision with root package name */
    private static final int f4748c = b0.d("soun");

    /* renamed from: d  reason: collision with root package name */
    private static final int f4749d = b0.d("text");
    private static final int e = b0.d("sbtl");
    private static final int f = b0.d("subt");
    private static final int g = b0.d("clcp");
    private static final int h = b0.d("meta");
    private static final int i = 3;

    /* loaded from: classes.dex */
    public static final class UnhandledEditListException extends ParserException {
    }

    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f4750a;

        /* renamed from: b  reason: collision with root package name */
        public int f4751b;

        /* renamed from: c  reason: collision with root package name */
        public int f4752c;

        /* renamed from: d  reason: collision with root package name */
        public long f4753d;
        private final boolean e;
        private final q f;
        private final q g;
        private int h;
        private int i;

        public a(q qVar, q qVar2, boolean z) {
            this.g = qVar;
            this.f = qVar2;
            this.e = z;
            qVar2.e(12);
            this.f4750a = qVar2.B();
            qVar.e(12);
            this.i = qVar.B();
            com.google.android.exoplayer2.util.a.b(qVar.i() != 1 ? false : true, "first_chunk must be 1");
            this.f4751b = -1;
        }

        public boolean a() {
            int i = this.f4751b + 1;
            this.f4751b = i;
            if (i == this.f4750a) {
                return false;
            }
            this.f4753d = this.e ? this.f.C() : this.f.z();
            if (this.f4751b == this.h) {
                this.f4752c = this.g.B();
                this.g.f(4);
                int i2 = this.i - 1;
                this.i = i2;
                this.h = i2 > 0 ? this.g.B() - 1 : -1;
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    private interface b {
        boolean a();

        int b();

        int c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {
        public static final int e = 8;

        /* renamed from: a  reason: collision with root package name */
        public final g[] f4754a;

        /* renamed from: b  reason: collision with root package name */
        public Format f4755b;

        /* renamed from: c  reason: collision with root package name */
        public int f4756c;

        /* renamed from: d  reason: collision with root package name */
        public int f4757d = 0;

        public c(int i) {
            this.f4754a = new g[i];
        }
    }

    /* loaded from: classes.dex */
    static final class d implements b {

        /* renamed from: a  reason: collision with root package name */
        private final int f4758a;

        /* renamed from: b  reason: collision with root package name */
        private final int f4759b;

        /* renamed from: c  reason: collision with root package name */
        private final q f4760c;

        public d(a.b bVar) {
            this.f4760c = bVar.V0;
            this.f4760c.e(12);
            this.f4758a = this.f4760c.B();
            this.f4759b = this.f4760c.B();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.b
        public boolean a() {
            return this.f4758a != 0;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.b
        public int b() {
            return this.f4759b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.b
        public int c() {
            int i = this.f4758a;
            return i == 0 ? this.f4760c.B() : i;
        }
    }

    /* loaded from: classes.dex */
    static final class e implements b {

        /* renamed from: a  reason: collision with root package name */
        private final q f4761a;

        /* renamed from: b  reason: collision with root package name */
        private final int f4762b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4763c;

        /* renamed from: d  reason: collision with root package name */
        private int f4764d;
        private int e;

        public e(a.b bVar) {
            this.f4761a = bVar.V0;
            this.f4761a.e(12);
            this.f4763c = this.f4761a.B() & 255;
            this.f4762b = this.f4761a.B();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.b
        public boolean a() {
            return false;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.b
        public int b() {
            return this.f4762b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.b
        public int c() {
            int i = this.f4763c;
            if (i == 8) {
                return this.f4761a.x();
            }
            if (i == 16) {
                return this.f4761a.D();
            }
            int i2 = this.f4764d;
            this.f4764d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.e & 15;
            }
            this.e = this.f4761a.x();
            return (this.e & p.x) >> 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        private final int f4765a;

        /* renamed from: b  reason: collision with root package name */
        private final long f4766b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4767c;

        public f(int i, long j, int i2) {
            this.f4765a = i;
            this.f4766b = j;
            this.f4767c = i2;
        }
    }

    private AtomParsers() {
    }

    public static Track a(a.C0189a aVar, a.b bVar, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long j2;
        a.b bVar2;
        long[] jArr;
        long[] jArr2;
        a.C0189a e2 = aVar.e(com.google.android.exoplayer2.extractor.mp4.a.K);
        int b2 = b(e2.f(com.google.android.exoplayer2.extractor.mp4.a.Y).V0);
        if (b2 == -1) {
            return null;
        }
        f e3 = e(aVar.f(com.google.android.exoplayer2.extractor.mp4.a.U).V0);
        long j3 = C.f4435b;
        if (j == C.f4435b) {
            j2 = e3.f4766b;
            bVar2 = bVar;
        } else {
            bVar2 = bVar;
            j2 = j;
        }
        long d2 = d(bVar2.V0);
        if (j2 != C.f4435b) {
            j3 = b0.c(j2, 1000000L, d2);
        }
        a.C0189a e4 = e2.e(com.google.android.exoplayer2.extractor.mp4.a.L).e(com.google.android.exoplayer2.extractor.mp4.a.M);
        Pair<Long, String> c2 = c(e2.f(com.google.android.exoplayer2.extractor.mp4.a.X).V0);
        c a2 = a(e4.f(com.google.android.exoplayer2.extractor.mp4.a.Z).V0, e3.f4765a, e3.f4767c, (String) c2.second, drmInitData, z2);
        if (!z) {
            Pair<long[], long[]> a3 = a(aVar.e(com.google.android.exoplayer2.extractor.mp4.a.V));
            jArr2 = (long[]) a3.first;
            jArr = (long[]) a3.second;
        } else {
            jArr2 = null;
            jArr = null;
        }
        if (a2.f4755b == null) {
            return null;
        }
        return new Track(e3.f4765a, b2, ((Long) c2.first).longValue(), d2, j3, a2.f4755b, a2.f4757d, a2.f4754a, a2.f4756c, jArr2, jArr);
    }

    private static Metadata b(q qVar, int i2) {
        qVar.f(8);
        ArrayList arrayList = new ArrayList();
        while (qVar.c() < i2) {
            Metadata.Entry b2 = com.google.android.exoplayer2.extractor.mp4.d.b(qVar);
            if (b2 != null) {
                arrayList.add(b2);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Metadata c(q qVar, int i2) {
        qVar.f(12);
        while (qVar.c() < i2) {
            int c2 = qVar.c();
            int i3 = qVar.i();
            if (qVar.i() == com.google.android.exoplayer2.extractor.mp4.a.I0) {
                qVar.e(c2);
                return b(qVar, c2 + i3);
            }
            qVar.f(i3 - 8);
        }
        return null;
    }

    private static long d(q qVar) {
        int i2 = 8;
        qVar.e(8);
        if (com.google.android.exoplayer2.extractor.mp4.a.c(qVar.i()) != 0) {
            i2 = 16;
        }
        qVar.f(i2);
        return qVar.z();
    }

    private static f e(q qVar) {
        boolean z;
        int i2 = 8;
        qVar.e(8);
        int c2 = com.google.android.exoplayer2.extractor.mp4.a.c(qVar.i());
        qVar.f(c2 == 0 ? 8 : 16);
        int i3 = qVar.i();
        qVar.f(4);
        int c3 = qVar.c();
        if (c2 == 0) {
            i2 = 4;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i5 >= i2) {
                z = true;
                break;
            } else if (qVar.f5683a[c3 + i5] != -1) {
                z = false;
                break;
            } else {
                i5++;
            }
        }
        long j = C.f4435b;
        if (z) {
            qVar.f(i2);
        } else {
            long z2 = c2 == 0 ? qVar.z() : qVar.C();
            if (z2 != 0) {
                j = z2;
            }
        }
        qVar.f(16);
        int i6 = qVar.i();
        int i7 = qVar.i();
        qVar.f(4);
        int i8 = qVar.i();
        int i9 = qVar.i();
        if (i6 == 0 && i7 == 65536 && i8 == -65536 && i9 == 0) {
            i4 = 90;
        } else if (i6 == 0 && i7 == -65536 && i8 == 65536 && i9 == 0) {
            i4 = 270;
        } else if (i6 == -65536 && i7 == 0 && i8 == 0 && i9 == -65536) {
            i4 = 180;
        }
        return new f(i3, j, i4);
    }

    private static float d(q qVar, int i2) {
        qVar.e(i2 + 8);
        return qVar.B() / qVar.B();
    }

    private static int b(q qVar) {
        qVar.e(16);
        int i2 = qVar.i();
        if (i2 == f4748c) {
            return 1;
        }
        if (i2 == f4747b) {
            return 2;
        }
        if (i2 == f4749d || i2 == e || i2 == f || i2 == g) {
            return 3;
        }
        return i2 == h ? 4 : -1;
    }

    private static Pair<Integer, g> d(q qVar, int i2, int i3) {
        Pair<Integer, g> b2;
        int c2 = qVar.c();
        while (c2 - i2 < i3) {
            qVar.e(c2);
            int i4 = qVar.i();
            com.google.android.exoplayer2.util.a.a(i4 > 0, "childAtomSize should be positive");
            if (qVar.i() == com.google.android.exoplayer2.extractor.mp4.a.b0 && (b2 = b(qVar, c2, i4)) != null) {
                return b2;
            }
            c2 += i4;
        }
        return null;
    }

    private static Pair<Long, String> c(q qVar) {
        int i2 = 8;
        qVar.e(8);
        int c2 = com.google.android.exoplayer2.extractor.mp4.a.c(qVar.i());
        qVar.f(c2 == 0 ? 8 : 16);
        long z = qVar.z();
        if (c2 == 0) {
            i2 = 4;
        }
        qVar.f(i2);
        int D = qVar.D();
        return Pair.create(Long.valueOf(z), "" + ((char) (((D >> 10) & 31) + 96)) + ((char) (((D >> 5) & 31) + 96)) + ((char) ((D & 31) + 96)));
    }

    static Pair<Integer, g> b(q qVar, int i2, int i3) {
        int i4 = i2 + 8;
        String str = null;
        Integer num = null;
        int i5 = -1;
        int i6 = 0;
        while (i4 - i2 < i3) {
            qVar.e(i4);
            int i7 = qVar.i();
            int i8 = qVar.i();
            if (i8 == com.google.android.exoplayer2.extractor.mp4.a.h0) {
                num = Integer.valueOf(qVar.i());
            } else if (i8 == com.google.android.exoplayer2.extractor.mp4.a.c0) {
                qVar.f(4);
                str = qVar.b(4);
            } else if (i8 == com.google.android.exoplayer2.extractor.mp4.a.d0) {
                i5 = i4;
                i6 = i7;
            }
            i4 += i7;
        }
        if (!C.d1.equals(str) && !C.e1.equals(str) && !C.f1.equals(str) && !C.g1.equals(str)) {
            return null;
        }
        boolean z = true;
        com.google.android.exoplayer2.util.a.a(num != null, "frma atom is mandatory");
        com.google.android.exoplayer2.util.a.a(i5 != -1, "schi atom is mandatory");
        g a2 = a(qVar, i5, i6, str);
        if (a2 == null) {
            z = false;
        }
        com.google.android.exoplayer2.util.a.a(z, "tenc atom is mandatory");
        return Pair.create(num, a2);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x037f A[EDGE_INSN: B:208:0x037f->B:148:0x037f ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0462 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.extractor.mp4.i a(com.google.android.exoplayer2.extractor.mp4.Track r41, com.google.android.exoplayer2.extractor.mp4.a.C0189a r42, com.google.android.exoplayer2.e0.i r43) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 1189
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.AtomParsers.a(com.google.android.exoplayer2.extractor.mp4.Track, com.google.android.exoplayer2.extractor.mp4.a$a, com.google.android.exoplayer2.e0.i):com.google.android.exoplayer2.extractor.mp4.i");
    }

    private static byte[] c(q qVar, int i2, int i3) {
        int i4 = i2 + 8;
        while (i4 - i2 < i3) {
            qVar.e(i4);
            int i5 = qVar.i();
            if (qVar.i() == com.google.android.exoplayer2.extractor.mp4.a.P0) {
                return Arrays.copyOfRange(qVar.f5683a, i4, i5 + i4);
            }
            i4 += i5;
        }
        return null;
    }

    public static Metadata a(a.b bVar, boolean z) {
        if (z) {
            return null;
        }
        q qVar = bVar.V0;
        qVar.e(8);
        while (qVar.a() >= 8) {
            int c2 = qVar.c();
            int i2 = qVar.i();
            if (qVar.i() == com.google.android.exoplayer2.extractor.mp4.a.H0) {
                qVar.e(c2);
                return c(qVar, c2 + i2);
            }
            qVar.f(i2 - 8);
        }
        return null;
    }

    private static c a(q qVar, int i2, int i3, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        qVar.e(12);
        int i4 = qVar.i();
        c cVar = new c(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            int c2 = qVar.c();
            int i6 = qVar.i();
            com.google.android.exoplayer2.util.a.a(i6 > 0, "childAtomSize should be positive");
            int i7 = qVar.i();
            if (i7 == com.google.android.exoplayer2.extractor.mp4.a.h || i7 == com.google.android.exoplayer2.extractor.mp4.a.i || i7 == com.google.android.exoplayer2.extractor.mp4.a.f0 || i7 == com.google.android.exoplayer2.extractor.mp4.a.r0 || i7 == com.google.android.exoplayer2.extractor.mp4.a.j || i7 == com.google.android.exoplayer2.extractor.mp4.a.k || i7 == com.google.android.exoplayer2.extractor.mp4.a.l || i7 == com.google.android.exoplayer2.extractor.mp4.a.Q0 || i7 == com.google.android.exoplayer2.extractor.mp4.a.R0) {
                a(qVar, i7, c2, i6, i2, i3, drmInitData, cVar, i5);
            } else if (i7 == com.google.android.exoplayer2.extractor.mp4.a.o || i7 == com.google.android.exoplayer2.extractor.mp4.a.g0 || i7 == com.google.android.exoplayer2.extractor.mp4.a.t || i7 == com.google.android.exoplayer2.extractor.mp4.a.v || i7 == com.google.android.exoplayer2.extractor.mp4.a.x || i7 == com.google.android.exoplayer2.extractor.mp4.a.A || i7 == com.google.android.exoplayer2.extractor.mp4.a.y || i7 == com.google.android.exoplayer2.extractor.mp4.a.z || i7 == com.google.android.exoplayer2.extractor.mp4.a.E0 || i7 == com.google.android.exoplayer2.extractor.mp4.a.F0 || i7 == com.google.android.exoplayer2.extractor.mp4.a.r || i7 == com.google.android.exoplayer2.extractor.mp4.a.s || i7 == com.google.android.exoplayer2.extractor.mp4.a.p || i7 == com.google.android.exoplayer2.extractor.mp4.a.U0) {
                a(qVar, i7, c2, i6, i2, str, z, drmInitData, cVar, i5);
            } else if (i7 == com.google.android.exoplayer2.extractor.mp4.a.p0 || i7 == com.google.android.exoplayer2.extractor.mp4.a.A0 || i7 == com.google.android.exoplayer2.extractor.mp4.a.B0 || i7 == com.google.android.exoplayer2.extractor.mp4.a.C0 || i7 == com.google.android.exoplayer2.extractor.mp4.a.D0) {
                a(qVar, i7, c2, i6, i2, str, cVar);
            } else if (i7 == com.google.android.exoplayer2.extractor.mp4.a.T0) {
                cVar.f4755b = Format.a(Integer.toString(i2), n.h0, (String) null, -1, (DrmInitData) null);
            }
            qVar.e(c2 + i6);
        }
        return cVar;
    }

    private static void a(q qVar, int i2, int i3, int i4, int i5, String str, c cVar) throws ParserException {
        qVar.e(i3 + 8 + 8);
        int i6 = com.google.android.exoplayer2.extractor.mp4.a.p0;
        String str2 = n.Z;
        List list = null;
        long j = Long.MAX_VALUE;
        if (i2 != i6) {
            if (i2 == com.google.android.exoplayer2.extractor.mp4.a.A0) {
                int i7 = (i4 - 8) - 8;
                byte[] bArr = new byte[i7];
                qVar.a(bArr, 0, i7);
                list = Collections.singletonList(bArr);
                str2 = n.a0;
            } else if (i2 == com.google.android.exoplayer2.extractor.mp4.a.B0) {
                str2 = n.b0;
            } else if (i2 == com.google.android.exoplayer2.extractor.mp4.a.C0) {
                j = 0;
            } else if (i2 == com.google.android.exoplayer2.extractor.mp4.a.D0) {
                cVar.f4757d = 1;
                str2 = n.c0;
            } else {
                throw new IllegalStateException();
            }
        }
        cVar.f4755b = Format.a(Integer.toString(i5), str2, (String) null, -1, 0, str, -1, (DrmInitData) null, j, list);
    }

    private static void a(q qVar, int i2, int i3, int i4, int i5, int i6, DrmInitData drmInitData, c cVar, int i7) throws ParserException {
        DrmInitData drmInitData2 = drmInitData;
        qVar.e(i3 + 8 + 8);
        qVar.f(16);
        int D = qVar.D();
        int D2 = qVar.D();
        qVar.f(50);
        int c2 = qVar.c();
        String str = null;
        int i8 = i2;
        if (i8 == com.google.android.exoplayer2.extractor.mp4.a.f0) {
            Pair<Integer, g> d2 = d(qVar, i3, i4);
            if (d2 != null) {
                i8 = ((Integer) d2.first).intValue();
                drmInitData2 = drmInitData2 == null ? null : drmInitData2.a(((g) d2.second).f4808b);
                cVar.f4754a[i7] = (g) d2.second;
            }
            qVar.e(c2);
        }
        List<byte[]> list = null;
        byte[] bArr = null;
        boolean z = false;
        float f2 = 1.0f;
        int i9 = -1;
        while (c2 - i3 < i4) {
            qVar.e(c2);
            int c3 = qVar.c();
            int i10 = qVar.i();
            if (i10 == 0 && qVar.c() - i3 == i4) {
                break;
            }
            com.google.android.exoplayer2.util.a.a(i10 > 0, "childAtomSize should be positive");
            int i11 = qVar.i();
            if (i11 == com.google.android.exoplayer2.extractor.mp4.a.N) {
                com.google.android.exoplayer2.util.a.b(str == null);
                qVar.e(c3 + 8);
                com.google.android.exoplayer2.video.a b2 = com.google.android.exoplayer2.video.a.b(qVar);
                list = b2.f5702a;
                cVar.f4756c = b2.f5703b;
                if (!z) {
                    f2 = b2.e;
                }
                str = n.h;
            } else if (i11 == com.google.android.exoplayer2.extractor.mp4.a.O) {
                com.google.android.exoplayer2.util.a.b(str == null);
                qVar.e(c3 + 8);
                com.google.android.exoplayer2.video.b a2 = com.google.android.exoplayer2.video.b.a(qVar);
                list = a2.f5706a;
                cVar.f4756c = a2.f5707b;
                str = n.i;
            } else if (i11 == com.google.android.exoplayer2.extractor.mp4.a.S0) {
                com.google.android.exoplayer2.util.a.b(str == null);
                str = i8 == com.google.android.exoplayer2.extractor.mp4.a.Q0 ? n.j : n.k;
            } else if (i11 == com.google.android.exoplayer2.extractor.mp4.a.m) {
                com.google.android.exoplayer2.util.a.b(str == null);
                str = n.g;
            } else if (i11 == com.google.android.exoplayer2.extractor.mp4.a.P) {
                com.google.android.exoplayer2.util.a.b(str == null);
                Pair<String, byte[]> a3 = a(qVar, c3);
                str = (String) a3.first;
                list = Collections.singletonList(a3.second);
            } else if (i11 == com.google.android.exoplayer2.extractor.mp4.a.o0) {
                f2 = d(qVar, c3);
                z = true;
            } else if (i11 == com.google.android.exoplayer2.extractor.mp4.a.O0) {
                bArr = c(qVar, c3, i10);
            } else if (i11 == com.google.android.exoplayer2.extractor.mp4.a.N0) {
                int x = qVar.x();
                qVar.f(3);
                if (x == 0) {
                    int x2 = qVar.x();
                    if (x2 == 0) {
                        i9 = 0;
                    } else if (x2 == 1) {
                        i9 = 1;
                    } else if (x2 == 2) {
                        i9 = 2;
                    } else if (x2 == 3) {
                        i9 = 3;
                    }
                }
            }
            c2 += i10;
        }
        if (str != null) {
            cVar.f4755b = Format.a(Integer.toString(i5), str, (String) null, -1, -1, D, D2, -1.0f, list, i6, f2, bArr, i9, (ColorInfo) null, drmInitData2);
        }
    }

    private static Pair<long[], long[]> a(a.C0189a aVar) {
        a.b f2;
        if (aVar == null || (f2 = aVar.f(com.google.android.exoplayer2.extractor.mp4.a.W)) == null) {
            return Pair.create(null, null);
        }
        q qVar = f2.V0;
        qVar.e(8);
        int c2 = com.google.android.exoplayer2.extractor.mp4.a.c(qVar.i());
        int B = qVar.B();
        long[] jArr = new long[B];
        long[] jArr2 = new long[B];
        for (int i2 = 0; i2 < B; i2++) {
            jArr[i2] = c2 == 1 ? qVar.C() : qVar.z();
            jArr2[i2] = c2 == 1 ? qVar.t() : qVar.i();
            if (qVar.v() == 1) {
                qVar.f(2);
            } else {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
        }
        return Pair.create(jArr, jArr2);
    }

    private static void a(q qVar, int i2, int i3, int i4, int i5, String str, boolean z, DrmInitData drmInitData, c cVar, int i6) throws ParserException {
        int i7;
        int i8;
        int i9;
        String str2;
        int i10;
        int i11;
        int i12 = i3;
        DrmInitData drmInitData2 = drmInitData;
        qVar.e(i12 + 8 + 8);
        if (z) {
            i7 = qVar.D();
            qVar.f(6);
        } else {
            qVar.f(8);
            i7 = 0;
        }
        if (i7 == 0 || i7 == 1) {
            i9 = qVar.D();
            qVar.f(6);
            i8 = qVar.y();
            if (i7 == 1) {
                qVar.f(16);
            }
        } else if (i7 == 2) {
            qVar.f(16);
            i8 = (int) Math.round(qVar.g());
            int B = qVar.B();
            qVar.f(20);
            i9 = B;
        } else {
            return;
        }
        int c2 = qVar.c();
        int i13 = i2;
        if (i13 == com.google.android.exoplayer2.extractor.mp4.a.g0) {
            Pair<Integer, g> d2 = d(qVar, i12, i4);
            if (d2 != null) {
                i13 = ((Integer) d2.first).intValue();
                drmInitData2 = drmInitData2 == null ? null : drmInitData2.a(((g) d2.second).f4808b);
                cVar.f4754a[i6] = (g) d2.second;
            }
            qVar.e(c2);
        }
        int i14 = com.google.android.exoplayer2.extractor.mp4.a.t;
        String str3 = n.w;
        if (i13 == i14) {
            str2 = n.z;
        } else if (i13 == com.google.android.exoplayer2.extractor.mp4.a.v) {
            str2 = n.A;
        } else if (i13 == com.google.android.exoplayer2.extractor.mp4.a.x) {
            str2 = n.D;
        } else if (i13 == com.google.android.exoplayer2.extractor.mp4.a.y || i13 == com.google.android.exoplayer2.extractor.mp4.a.z) {
            str2 = n.E;
        } else if (i13 == com.google.android.exoplayer2.extractor.mp4.a.A) {
            str2 = n.F;
        } else if (i13 == com.google.android.exoplayer2.extractor.mp4.a.E0) {
            str2 = n.I;
        } else if (i13 == com.google.android.exoplayer2.extractor.mp4.a.F0) {
            str2 = n.J;
        } else if (i13 == com.google.android.exoplayer2.extractor.mp4.a.r || i13 == com.google.android.exoplayer2.extractor.mp4.a.s) {
            str2 = str3;
        } else if (i13 == com.google.android.exoplayer2.extractor.mp4.a.p) {
            str2 = n.t;
        } else {
            str2 = i13 == com.google.android.exoplayer2.extractor.mp4.a.U0 ? n.L : null;
        }
        int i15 = c2;
        byte[] bArr = null;
        while (i15 - i12 < i4) {
            qVar.e(i15);
            int i16 = qVar.i();
            com.google.android.exoplayer2.util.a.a(i16 > 0, "childAtomSize should be positive");
            int i17 = qVar.i();
            if (i17 == com.google.android.exoplayer2.extractor.mp4.a.P || (z && i17 == com.google.android.exoplayer2.extractor.mp4.a.q)) {
                i11 = i16;
                str2 = str2;
                i10 = i15;
                str3 = str3;
                drmInitData2 = drmInitData2;
                int a2 = i17 == com.google.android.exoplayer2.extractor.mp4.a.P ? i10 : a(qVar, i10, i11);
                if (a2 != -1) {
                    Pair<String, byte[]> a3 = a(qVar, a2);
                    str2 = (String) a3.first;
                    bArr = (byte[]) a3.second;
                    if (n.r.equals(str2)) {
                        Pair<Integer, Integer> a4 = com.google.android.exoplayer2.util.d.a(bArr);
                        i8 = ((Integer) a4.first).intValue();
                        i9 = ((Integer) a4.second).intValue();
                    }
                    i15 = i10 + i11;
                    i12 = i3;
                }
            } else {
                if (i17 == com.google.android.exoplayer2.extractor.mp4.a.u) {
                    qVar.e(i15 + 8);
                    cVar.f4755b = Ac3Util.a(qVar, Integer.toString(i5), str, drmInitData2);
                } else if (i17 == com.google.android.exoplayer2.extractor.mp4.a.w) {
                    qVar.e(i15 + 8);
                    cVar.f4755b = Ac3Util.b(qVar, Integer.toString(i5), str, drmInitData2);
                } else if (i17 == com.google.android.exoplayer2.extractor.mp4.a.B) {
                    str2 = str2;
                    i10 = i15;
                    str3 = str3;
                    drmInitData2 = drmInitData2;
                    cVar.f4755b = Format.a(Integer.toString(i5), str2, null, -1, -1, i9, i8, null, drmInitData2, 0, str);
                    i11 = i16;
                } else {
                    str2 = str2;
                    i10 = i15;
                    str3 = str3;
                    drmInitData2 = drmInitData2;
                    i11 = i16;
                    if (i17 == com.google.android.exoplayer2.extractor.mp4.a.U0) {
                        byte[] bArr2 = new byte[i11];
                        i10 = i10;
                        qVar.e(i10);
                        qVar.a(bArr2, 0, i11);
                        bArr = bArr2;
                    }
                }
                i11 = i16;
                str2 = str2;
                i10 = i15;
                str3 = str3;
                drmInitData2 = drmInitData2;
            }
            i15 = i10 + i11;
            i12 = i3;
        }
        int i18 = 2;
        if (cVar.f4755b == null && str2 != null) {
            if (!str3.equals(str2)) {
                i18 = -1;
            }
            cVar.f4755b = Format.a(Integer.toString(i5), str2, (String) null, -1, -1, i9, i8, i18, bArr == null ? null : Collections.singletonList(bArr), drmInitData2, 0, str);
        }
    }

    private static int a(q qVar, int i2, int i3) {
        int c2 = qVar.c();
        while (c2 - i2 < i3) {
            qVar.e(c2);
            int i4 = qVar.i();
            com.google.android.exoplayer2.util.a.a(i4 > 0, "childAtomSize should be positive");
            if (qVar.i() == com.google.android.exoplayer2.extractor.mp4.a.P) {
                return c2;
            }
            c2 += i4;
        }
        return -1;
    }

    private static Pair<String, byte[]> a(q qVar, int i2) {
        qVar.e(i2 + 8 + 4);
        qVar.f(1);
        a(qVar);
        qVar.f(2);
        int x = qVar.x();
        if ((x & 128) != 0) {
            qVar.f(2);
        }
        if ((x & 64) != 0) {
            qVar.f(qVar.D());
        }
        if ((x & 32) != 0) {
            qVar.f(2);
        }
        qVar.f(1);
        a(qVar);
        String a2 = n.a(qVar.x());
        if (n.t.equals(a2) || n.D.equals(a2) || n.E.equals(a2)) {
            return Pair.create(a2, null);
        }
        qVar.f(12);
        qVar.f(1);
        int a3 = a(qVar);
        byte[] bArr = new byte[a3];
        qVar.a(bArr, 0, a3);
        return Pair.create(a2, bArr);
    }

    private static g a(q qVar, int i2, int i3, String str) {
        int i4;
        int i5;
        int i6 = i2 + 8;
        while (true) {
            byte[] bArr = null;
            if (i6 - i2 >= i3) {
                return null;
            }
            qVar.e(i6);
            int i7 = qVar.i();
            if (qVar.i() == com.google.android.exoplayer2.extractor.mp4.a.e0) {
                int c2 = com.google.android.exoplayer2.extractor.mp4.a.c(qVar.i());
                qVar.f(1);
                if (c2 == 0) {
                    qVar.f(1);
                    i5 = 0;
                    i4 = 0;
                } else {
                    int x = qVar.x();
                    i5 = (x & p.x) >> 4;
                    i4 = x & 15;
                }
                boolean z = qVar.x() == 1;
                int x2 = qVar.x();
                byte[] bArr2 = new byte[16];
                qVar.a(bArr2, 0, bArr2.length);
                if (z && x2 == 0) {
                    int x3 = qVar.x();
                    bArr = new byte[x3];
                    qVar.a(bArr, 0, x3);
                }
                return new g(z, str, x2, bArr2, i5, i4, bArr);
            }
            i6 += i7;
        }
    }

    private static int a(q qVar) {
        int x = qVar.x();
        int i2 = x & m.f10251c;
        while ((x & 128) == 128) {
            x = qVar.x();
            i2 = (i2 << 7) | (x & m.f10251c);
        }
        return i2;
    }

    private static boolean a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[b0.a(3, 0, length)] && jArr[b0.a(jArr.length - 3, 0, length)] < j3 && j3 <= j;
    }
}
