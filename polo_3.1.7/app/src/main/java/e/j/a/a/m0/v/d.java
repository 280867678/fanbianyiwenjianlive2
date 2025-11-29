package e.j.a.a.m0.v;

import android.support.v7.widget.RecyclerView;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.video.ColorInfo;
import e.j.a.a.i0.g;
import e.j.a.a.m0.k;
import e.j.a.a.m0.v.c;
import e.j.a.a.m0.v.f;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.r;
import e.j.a.a.w0.v;
import e.j.a.a.x0.h;
import e.j.a.a.x0.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: AtomParsers.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final int f9357a = i0.b("vide");

    /* renamed from: b  reason: collision with root package name */
    public static final int f9358b = i0.b("soun");

    /* renamed from: c  reason: collision with root package name */
    public static final int f9359c = i0.b("text");

    /* renamed from: d  reason: collision with root package name */
    public static final int f9360d = i0.b("sbtl");

    /* renamed from: e  reason: collision with root package name */
    public static final int f9361e = i0.b("subt");

    /* renamed from: f  reason: collision with root package name */
    public static final int f9362f = i0.b("clcp");

    /* renamed from: g  reason: collision with root package name */
    public static final int f9363g = i0.b("meta");

    /* renamed from: h  reason: collision with root package name */
    public static final byte[] f9364h = i0.c("OpusHead");

    /* compiled from: AtomParsers.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f9365a;

        /* renamed from: b  reason: collision with root package name */
        public int f9366b;

        /* renamed from: c  reason: collision with root package name */
        public int f9367c;

        /* renamed from: d  reason: collision with root package name */
        public long f9368d;

        /* renamed from: e  reason: collision with root package name */
        public final boolean f9369e;

        /* renamed from: f  reason: collision with root package name */
        public final v f9370f;

        /* renamed from: g  reason: collision with root package name */
        public final v f9371g;

        /* renamed from: h  reason: collision with root package name */
        public int f9372h;

        /* renamed from: i  reason: collision with root package name */
        public int f9373i;

        public a(v vVar, v vVar2, boolean z) {
            this.f9371g = vVar;
            this.f9370f = vVar2;
            this.f9369e = z;
            vVar2.e(12);
            this.f9365a = vVar2.y();
            vVar.e(12);
            this.f9373i = vVar.y();
            e.j.a.a.w0.e.b(vVar.i() != 1 ? false : true, "first_chunk must be 1");
            this.f9366b = -1;
        }

        public boolean a() {
            int i2 = this.f9366b + 1;
            this.f9366b = i2;
            if (i2 == this.f9365a) {
                return false;
            }
            this.f9368d = this.f9369e ? this.f9370f.z() : this.f9370f.w();
            if (this.f9366b == this.f9372h) {
                this.f9367c = this.f9371g.y();
                this.f9371g.f(4);
                int i3 = this.f9373i - 1;
                this.f9373i = i3;
                this.f9372h = i3 > 0 ? this.f9371g.y() - 1 : -1;
            }
            return true;
        }
    }

    /* compiled from: AtomParsers.java */
    /* loaded from: classes.dex */
    public interface b {
        boolean a();

        int b();

        int c();
    }

    /* compiled from: AtomParsers.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final m[] f9374a;

        /* renamed from: b  reason: collision with root package name */
        public Format f9375b;

        /* renamed from: c  reason: collision with root package name */
        public int f9376c;

        /* renamed from: d  reason: collision with root package name */
        public int f9377d = 0;

        public c(int i2) {
            this.f9374a = new m[i2];
        }
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: e.j.a.a.m0.v.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0093d implements b {

        /* renamed from: a  reason: collision with root package name */
        public final int f9378a;

        /* renamed from: b  reason: collision with root package name */
        public final int f9379b;

        /* renamed from: c  reason: collision with root package name */
        public final v f9380c;

        public C0093d(c.b bVar) {
            this.f9380c = bVar.V0;
            this.f9380c.e(12);
            this.f9378a = this.f9380c.y();
            this.f9379b = this.f9380c.y();
        }

        @Override // e.j.a.a.m0.v.d.b
        public boolean a() {
            return this.f9378a != 0;
        }

        @Override // e.j.a.a.m0.v.d.b
        public int b() {
            return this.f9379b;
        }

        @Override // e.j.a.a.m0.v.d.b
        public int c() {
            int i2 = this.f9378a;
            return i2 == 0 ? this.f9380c.y() : i2;
        }
    }

    /* compiled from: AtomParsers.java */
    /* loaded from: classes.dex */
    public static final class e implements b {

        /* renamed from: a  reason: collision with root package name */
        public final v f9381a;

        /* renamed from: b  reason: collision with root package name */
        public final int f9382b;

        /* renamed from: c  reason: collision with root package name */
        public final int f9383c;

        /* renamed from: d  reason: collision with root package name */
        public int f9384d;

        /* renamed from: e  reason: collision with root package name */
        public int f9385e;

        public e(c.b bVar) {
            this.f9381a = bVar.V0;
            this.f9381a.e(12);
            this.f9383c = this.f9381a.y() & 255;
            this.f9382b = this.f9381a.y();
        }

        @Override // e.j.a.a.m0.v.d.b
        public boolean a() {
            return false;
        }

        @Override // e.j.a.a.m0.v.d.b
        public int b() {
            return this.f9382b;
        }

        @Override // e.j.a.a.m0.v.d.b
        public int c() {
            int i2 = this.f9383c;
            if (i2 == 8) {
                return this.f9381a.u();
            }
            if (i2 == 16) {
                return this.f9381a.A();
            }
            int i3 = this.f9384d;
            this.f9384d = i3 + 1;
            if (i3 % 2 != 0) {
                return this.f9385e & 15;
            }
            this.f9385e = this.f9381a.u();
            return (this.f9385e & 240) >> 4;
        }
    }

    /* compiled from: AtomParsers.java */
    /* loaded from: classes.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        public final int f9386a;

        /* renamed from: b  reason: collision with root package name */
        public final long f9387b;

        /* renamed from: c  reason: collision with root package name */
        public final int f9388c;

        public f(int i2, long j, int i3) {
            this.f9386a = i2;
            this.f9387b = j;
            this.f9388c = i3;
        }
    }

    public static l a(c.a aVar, c.b bVar, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long j2;
        c.b bVar2;
        long[] jArr;
        long[] jArr2;
        c.a d2 = aVar.d(e.j.a.a.m0.v.c.F);
        int b2 = b(d2.e(e.j.a.a.m0.v.c.T).V0);
        if (b2 == -1) {
            return null;
        }
        f e2 = e(aVar.e(e.j.a.a.m0.v.c.P).V0);
        long j3 = -9223372036854775807L;
        if (j == -9223372036854775807L) {
            j2 = e2.f9387b;
            bVar2 = bVar;
        } else {
            bVar2 = bVar;
            j2 = j;
        }
        long d3 = d(bVar2.V0);
        if (j2 != -9223372036854775807L) {
            j3 = i0.c(j2, 1000000L, d3);
        }
        c.a d4 = d2.d(e.j.a.a.m0.v.c.G).d(e.j.a.a.m0.v.c.H);
        Pair<Long, String> c2 = c(d2.e(e.j.a.a.m0.v.c.S).V0);
        c a2 = a(d4.e(e.j.a.a.m0.v.c.U).V0, e2.f9386a, e2.f9388c, (String) c2.second, drmInitData, z2);
        if (!z) {
            Pair<long[], long[]> a3 = a(aVar.d(e.j.a.a.m0.v.c.Q));
            jArr2 = (long[]) a3.first;
            jArr = (long[]) a3.second;
        } else {
            jArr2 = null;
            jArr = null;
        }
        if (a2.f9375b == null) {
            return null;
        }
        return new l(e2.f9386a, b2, ((Long) c2.first).longValue(), d3, j3, a2.f9375b, a2.f9377d, a2.f9374a, a2.f9376c, jArr2, jArr);
    }

    public static Metadata b(v vVar, int i2) {
        vVar.f(8);
        ArrayList arrayList = new ArrayList();
        while (vVar.c() < i2) {
            Metadata.Entry b2 = h.b(vVar);
            if (b2 != null) {
                arrayList.add(b2);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static Metadata c(v vVar, int i2) {
        vVar.f(12);
        while (vVar.c() < i2) {
            int c2 = vVar.c();
            int i3 = vVar.i();
            if (vVar.i() == e.j.a.a.m0.v.c.C0) {
                vVar.e(c2);
                return b(vVar, c2 + i3);
            }
            vVar.f(i3 - 8);
        }
        return null;
    }

    public static long d(v vVar) {
        int i2 = 8;
        vVar.e(8);
        if (e.j.a.a.m0.v.c.c(vVar.i()) != 0) {
            i2 = 16;
        }
        vVar.f(i2);
        return vVar.w();
    }

    public static f e(v vVar) {
        boolean z;
        int i2 = 8;
        vVar.e(8);
        int c2 = e.j.a.a.m0.v.c.c(vVar.i());
        vVar.f(c2 == 0 ? 8 : 16);
        int i3 = vVar.i();
        vVar.f(4);
        int c3 = vVar.c();
        if (c2 == 0) {
            i2 = 4;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i5 >= i2) {
                z = true;
                break;
            } else if (vVar.f10906a[c3 + i5] != -1) {
                z = false;
                break;
            } else {
                i5++;
            }
        }
        long j = -9223372036854775807L;
        if (z) {
            vVar.f(i2);
        } else {
            long w = c2 == 0 ? vVar.w() : vVar.z();
            if (w != 0) {
                j = w;
            }
        }
        vVar.f(16);
        int i6 = vVar.i();
        int i7 = vVar.i();
        vVar.f(4);
        int i8 = vVar.i();
        int i9 = vVar.i();
        if (i6 == 0 && i7 == 65536 && i8 == -65536 && i9 == 0) {
            i4 = 90;
        } else if (i6 == 0 && i7 == -65536 && i8 == 65536 && i9 == 0) {
            i4 = 270;
        } else if (i6 == -65536 && i7 == 0 && i8 == 0 && i9 == -65536) {
            i4 = 180;
        }
        return new f(i3, j, i4);
    }

    public static float d(v vVar, int i2) {
        vVar.e(i2 + 8);
        return vVar.y() / vVar.y();
    }

    public static int b(v vVar) {
        vVar.e(16);
        int i2 = vVar.i();
        if (i2 == f9358b) {
            return 1;
        }
        if (i2 == f9357a) {
            return 2;
        }
        if (i2 == f9359c || i2 == f9360d || i2 == f9361e || i2 == f9362f) {
            return 3;
        }
        return i2 == f9363g ? 4 : -1;
    }

    public static Pair<Integer, m> d(v vVar, int i2, int i3) {
        Pair<Integer, m> b2;
        int c2 = vVar.c();
        while (c2 - i2 < i3) {
            vVar.e(c2);
            int i4 = vVar.i();
            e.j.a.a.w0.e.a(i4 > 0, "childAtomSize should be positive");
            if (vVar.i() == e.j.a.a.m0.v.c.W && (b2 = b(vVar, c2, i4)) != null) {
                return b2;
            }
            c2 += i4;
        }
        return null;
    }

    public static Pair<Long, String> c(v vVar) {
        int i2 = 8;
        vVar.e(8);
        int c2 = e.j.a.a.m0.v.c.c(vVar.i());
        vVar.f(c2 == 0 ? 8 : 16);
        long w = vVar.w();
        if (c2 == 0) {
            i2 = 4;
        }
        vVar.f(i2);
        int A = vVar.A();
        return Pair.create(Long.valueOf(w), "" + ((char) (((A >> 10) & 31) + 96)) + ((char) (((A >> 5) & 31) + 96)) + ((char) ((A & 31) + 96)));
    }

    public static Pair<Integer, m> b(v vVar, int i2, int i3) {
        int i4 = i2 + 8;
        String str = null;
        Integer num = null;
        int i5 = -1;
        int i6 = 0;
        while (i4 - i2 < i3) {
            vVar.e(i4);
            int i7 = vVar.i();
            int i8 = vVar.i();
            if (i8 == e.j.a.a.m0.v.c.c0) {
                num = Integer.valueOf(vVar.i());
            } else if (i8 == e.j.a.a.m0.v.c.X) {
                vVar.f(4);
                str = vVar.b(4);
            } else if (i8 == e.j.a.a.m0.v.c.Y) {
                i5 = i4;
                i6 = i7;
            }
            i4 += i7;
        }
        if (!"cenc".equals(str) && !"cbc1".equals(str) && !"cens".equals(str) && !"cbcs".equals(str)) {
            return null;
        }
        boolean z = true;
        e.j.a.a.w0.e.a(num != null, "frma atom is mandatory");
        e.j.a.a.w0.e.a(i5 != -1, "schi atom is mandatory");
        m a2 = a(vVar, i5, i6, str);
        if (a2 == null) {
            z = false;
        }
        e.j.a.a.w0.e.a(z, "tenc atom is mandatory");
        return Pair.create(num, a2);
    }

    public static o a(l lVar, c.a aVar, k kVar) throws ParserException {
        b bVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        long j;
        int[] iArr;
        long[] jArr;
        int i5;
        int[] iArr2;
        long[] jArr2;
        int i6;
        int[] iArr3;
        int[] iArr4;
        int i7;
        int i8;
        boolean z2;
        int i9;
        l lVar2 = lVar;
        c.b e2 = aVar.e(e.j.a.a.m0.v.c.q0);
        if (e2 != null) {
            bVar = new C0093d(e2);
        } else {
            c.b e3 = aVar.e(e.j.a.a.m0.v.c.r0);
            if (e3 != null) {
                bVar = new e(e3);
            } else {
                throw new ParserException("Track has no sample table size information");
            }
        }
        int b2 = bVar.b();
        if (b2 == 0) {
            return new o(lVar, new long[0], new int[0], 0, new long[0], new int[0], -9223372036854775807L);
        }
        c.b e4 = aVar.e(e.j.a.a.m0.v.c.s0);
        if (e4 == null) {
            e4 = aVar.e(e.j.a.a.m0.v.c.t0);
            z = true;
        } else {
            z = false;
        }
        v vVar = e4.V0;
        v vVar2 = aVar.e(e.j.a.a.m0.v.c.p0).V0;
        v vVar3 = aVar.e(e.j.a.a.m0.v.c.m0).V0;
        c.b e5 = aVar.e(e.j.a.a.m0.v.c.n0);
        v vVar4 = e5 != null ? e5.V0 : null;
        c.b e6 = aVar.e(e.j.a.a.m0.v.c.o0);
        v vVar5 = e6 != null ? e6.V0 : null;
        a aVar2 = new a(vVar2, vVar, z);
        vVar3.e(12);
        int y = vVar3.y() - 1;
        int y2 = vVar3.y();
        int y3 = vVar3.y();
        if (vVar5 != null) {
            vVar5.e(12);
            i2 = vVar5.y();
        } else {
            i2 = 0;
        }
        int i10 = -1;
        if (vVar4 != null) {
            vVar4.e(12);
            i3 = vVar4.y();
            if (i3 > 0) {
                i10 = vVar4.y() - 1;
            } else {
                vVar4 = null;
            }
        } else {
            i3 = 0;
        }
        if (!(bVar.a() && "audio/raw".equals(lVar2.f9448f.f2379h) && y == 0 && i2 == 0 && i3 == 0)) {
            jArr2 = new long[b2];
            iArr2 = new int[b2];
            jArr = new long[b2];
            iArr = new int[b2];
            int i11 = y;
            int i12 = y3;
            long j2 = 0;
            long j3 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            int i17 = i3;
            int i18 = i2;
            int i19 = y2;
            int i20 = 0;
            while (true) {
                if (i14 >= b2) {
                    i4 = b2;
                    i7 = i17;
                    i8 = i19;
                    break;
                }
                boolean z3 = true;
                while (i20 == 0) {
                    z3 = aVar2.a();
                    if (!z3) {
                        break;
                    }
                    long j4 = aVar2.f9368d;
                    i20 = aVar2.f9367c;
                    j3 = j4;
                    i17 = i17;
                    i19 = i19;
                    b2 = b2;
                }
                i7 = i17;
                i8 = i19;
                if (!z3) {
                    o.d("AtomParsers", "Unexpected end of chunk data");
                    jArr2 = Arrays.copyOf(jArr2, i14);
                    iArr2 = Arrays.copyOf(iArr2, i14);
                    jArr = Arrays.copyOf(jArr, i14);
                    iArr = Arrays.copyOf(iArr, i14);
                    i4 = i14;
                    break;
                }
                if (vVar5 != null) {
                    int i21 = i18;
                    while (i15 == 0 && i21 > 0) {
                        i15 = vVar5.y();
                        i16 = vVar5.i();
                        i21--;
                    }
                    i15--;
                    i18 = i21;
                } else {
                    i18 = i18;
                }
                jArr2[i14] = j3;
                iArr2[i14] = bVar.c();
                if (iArr2[i14] > i13) {
                    i13 = iArr2[i14];
                }
                jArr[i14] = j2 + i16;
                iArr[i14] = vVar4 == null ? 1 : 0;
                if (i14 == i10) {
                    iArr[i14] = 1;
                    int i22 = i7 - 1;
                    if (i22 > 0) {
                        i10 = vVar4.y() - 1;
                    }
                    i13 = i13;
                    i17 = i22;
                    i16 = i16;
                } else {
                    i13 = i13;
                    i16 = i16;
                    i17 = i7;
                }
                j2 += i12;
                i19 = i8 - 1;
                if (i19 == 0 && i11 > 0) {
                    i19 = vVar3.y();
                    i11--;
                    i12 = vVar3.i();
                }
                j3 += iArr2[i14];
                i20--;
                i14++;
                b2 = b2;
            }
            j = j2 + i16;
            int i23 = i18;
            while (true) {
                if (i23 <= 0) {
                    z2 = true;
                    break;
                } else if (vVar5.y() != 0) {
                    z2 = false;
                    break;
                } else {
                    vVar5.i();
                    i23--;
                }
            }
            if (i7 == 0 && i8 == 0 && i20 == 0 && i11 == 0) {
                i9 = i15;
                if (i9 == 0 && z2) {
                    i5 = i13;
                    lVar2 = lVar;
                }
            } else {
                i9 = i15;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Inconsistent stbl box for track ");
            i5 = i13;
            lVar2 = lVar;
            sb.append(lVar2.f9443a);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i7);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(i8);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i20);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i11);
            sb.append(", remainingSamplesAtTimestampOffset ");
            sb.append(i9);
            sb.append(!z2 ? ", ctts invalid" : "");
            o.d("AtomParsers", sb.toString());
        } else {
            i4 = b2;
            int i24 = aVar2.f9365a;
            long[] jArr3 = new long[i24];
            int[] iArr5 = new int[i24];
            while (aVar2.a()) {
                int i25 = aVar2.f9366b;
                jArr3[i25] = aVar2.f9368d;
                iArr5[i25] = aVar2.f9367c;
            }
            Format format = lVar2.f9448f;
            f.b a2 = e.j.a.a.m0.v.f.a(i0.b(format.w, format.u), jArr3, iArr5, y3);
            jArr2 = a2.f9393a;
            iArr2 = a2.f9394b;
            i5 = a2.f9395c;
            jArr = a2.f9396d;
            iArr = a2.f9397e;
            j = a2.f9398f;
        }
        long c2 = i0.c(j, 1000000L, lVar2.f9445c);
        if (lVar2.f9450h == null || kVar.a()) {
            i0.a(jArr, 1000000L, lVar2.f9445c);
            return new o(lVar, jArr2, iArr2, i5, jArr, iArr, c2);
        }
        long[] jArr4 = lVar2.f9450h;
        if (jArr4.length == 1 && lVar2.f9444b == 1 && jArr.length >= 2) {
            long j5 = lVar2.f9451i[0];
            long c3 = j5 + i0.c(jArr4[0], lVar2.f9445c, lVar2.f9446d);
            iArr3 = iArr2;
            i6 = i5;
            if (a(jArr, j, j5, c3)) {
                long j6 = j - c3;
                long c4 = i0.c(j5 - jArr[0], lVar2.f9448f.v, lVar2.f9445c);
                long c5 = i0.c(j6, lVar2.f9448f.v, lVar2.f9445c);
                if (!(c4 == 0 && c5 == 0) && c4 <= 2147483647L && c5 <= 2147483647L) {
                    kVar.f9227a = (int) c4;
                    kVar.f9228b = (int) c5;
                    i0.a(jArr, 1000000L, lVar2.f9445c);
                    return new o(lVar, jArr2, iArr3, i6, jArr, iArr, i0.c(lVar2.f9450h[0], 1000000L, lVar2.f9446d));
                }
            }
        } else {
            iArr3 = iArr2;
            i6 = i5;
        }
        long[] jArr5 = lVar2.f9450h;
        if (jArr5.length == 1 && jArr5[0] == 0) {
            long j7 = lVar2.f9451i[0];
            for (int i26 = 0; i26 < jArr.length; i26++) {
                jArr[i26] = i0.c(jArr[i26] - j7, 1000000L, lVar2.f9445c);
            }
            return new o(lVar, jArr2, iArr3, i6, jArr, iArr, i0.c(j - j7, 1000000L, lVar2.f9445c));
        }
        boolean z4 = lVar2.f9444b == 1;
        long[] jArr6 = lVar2.f9450h;
        int[] iArr6 = new int[jArr6.length];
        int[] iArr7 = new int[jArr6.length];
        int i27 = 0;
        boolean z5 = false;
        int i28 = 0;
        int i29 = 0;
        while (true) {
            long[] jArr7 = lVar2.f9450h;
            if (i27 >= jArr7.length) {
                break;
            }
            long j8 = lVar2.f9451i[i27];
            if (j8 != -1) {
                long c6 = i0.c(jArr7[i27], lVar2.f9445c, lVar2.f9446d);
                iArr6[i27] = i0.a(jArr, j8, true, true);
                iArr7[i27] = i0.a(jArr, j8 + c6, z4, false);
                while (iArr6[i27] < iArr7[i27] && (iArr[iArr6[i27]] & 1) == 0) {
                    iArr6[i27] = iArr6[i27] + 1;
                }
                i28 += iArr7[i27] - iArr6[i27];
                z5 |= i29 != iArr6[i27];
                i29 = iArr7[i27];
            } else {
                i29 = i29;
                z5 = z5;
            }
            i27++;
        }
        int i30 = 0;
        boolean z6 = true;
        if (i28 == i4) {
            z6 = false;
        }
        boolean z7 = z5 | z6;
        long[] jArr8 = z7 ? new long[i28] : jArr2;
        int[] iArr8 = z7 ? new int[i28] : iArr3;
        int i31 = z7 ? 0 : i6;
        int[] iArr9 = z7 ? new int[i28] : iArr;
        long[] jArr9 = new long[i28];
        long j9 = 0;
        int i32 = 0;
        while (i30 < lVar2.f9450h.length) {
            long j10 = lVar2.f9451i[i30];
            int i33 = iArr6[i30];
            int i34 = iArr7[i30];
            if (z7) {
                iArr7 = iArr7;
                int i35 = i34 - i33;
                System.arraycopy(jArr2, i33, jArr8, i32, i35);
                jArr2 = jArr2;
                iArr4 = iArr3;
                System.arraycopy(iArr4, i33, iArr8, i32, i35);
                System.arraycopy(iArr, i33, iArr9, i32, i35);
            } else {
                jArr2 = jArr2;
                iArr7 = iArr7;
                iArr4 = iArr3;
            }
            int i36 = i31;
            while (i33 < i34) {
                jArr9[i32] = i0.c(j9, 1000000L, lVar2.f9446d) + i0.c(jArr[i33] - j10, 1000000L, lVar2.f9445c);
                if (z7 && iArr8[i32] > i36) {
                    i36 = iArr4[i33];
                }
                i32++;
                i33++;
                i34 = i34;
                iArr = iArr;
                j9 = j9;
                iArr9 = iArr9;
            }
            j9 += lVar2.f9450h[i30];
            i30++;
            i31 = i36;
            iArr = iArr;
            iArr6 = iArr6;
            iArr9 = iArr9;
            iArr3 = iArr4;
        }
        return new o(lVar, jArr8, iArr8, i31, jArr9, iArr9, i0.c(j9, 1000000L, lVar2.f9446d));
    }

    public static byte[] c(v vVar, int i2, int i3) {
        int i4 = i2 + 8;
        while (i4 - i2 < i3) {
            vVar.e(i4);
            int i5 = vVar.i();
            if (vVar.i() == e.j.a.a.m0.v.c.J0) {
                return Arrays.copyOfRange(vVar.f10906a, i4, i5 + i4);
            }
            i4 += i5;
        }
        return null;
    }

    public static Metadata a(c.b bVar, boolean z) {
        if (z) {
            return null;
        }
        v vVar = bVar.V0;
        vVar.e(8);
        while (vVar.a() >= 8) {
            int c2 = vVar.c();
            int i2 = vVar.i();
            if (vVar.i() == e.j.a.a.m0.v.c.B0) {
                vVar.e(c2);
                return c(vVar, c2 + i2);
            }
            vVar.f(i2 - 8);
        }
        return null;
    }

    public static c a(v vVar, int i2, int i3, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        vVar.e(12);
        int i4 = vVar.i();
        c cVar = new c(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            int c2 = vVar.c();
            int i6 = vVar.i();
            e.j.a.a.w0.e.a(i6 > 0, "childAtomSize should be positive");
            int i7 = vVar.i();
            if (i7 == e.j.a.a.m0.v.c.f9349c || i7 == e.j.a.a.m0.v.c.f9350d || i7 == e.j.a.a.m0.v.c.a0 || i7 == e.j.a.a.m0.v.c.l0 || i7 == e.j.a.a.m0.v.c.f9351e || i7 == e.j.a.a.m0.v.c.f9352f || i7 == e.j.a.a.m0.v.c.f9353g || i7 == e.j.a.a.m0.v.c.K0 || i7 == e.j.a.a.m0.v.c.L0) {
                a(vVar, i7, c2, i6, i2, i3, drmInitData, cVar, i5);
            } else if (i7 == e.j.a.a.m0.v.c.j || i7 == e.j.a.a.m0.v.c.b0 || i7 == e.j.a.a.m0.v.c.o || i7 == e.j.a.a.m0.v.c.q || i7 == e.j.a.a.m0.v.c.s || i7 == e.j.a.a.m0.v.c.v || i7 == e.j.a.a.m0.v.c.t || i7 == e.j.a.a.m0.v.c.u || i7 == e.j.a.a.m0.v.c.y0 || i7 == e.j.a.a.m0.v.c.z0 || i7 == e.j.a.a.m0.v.c.m || i7 == e.j.a.a.m0.v.c.n || i7 == e.j.a.a.m0.v.c.k || i7 == e.j.a.a.m0.v.c.O0 || i7 == e.j.a.a.m0.v.c.P0 || i7 == e.j.a.a.m0.v.c.Q0 || i7 == e.j.a.a.m0.v.c.R0 || i7 == e.j.a.a.m0.v.c.T0) {
                a(vVar, i7, c2, i6, i2, str, z, drmInitData, cVar, i5);
            } else if (i7 == e.j.a.a.m0.v.c.k0 || i7 == e.j.a.a.m0.v.c.u0 || i7 == e.j.a.a.m0.v.c.v0 || i7 == e.j.a.a.m0.v.c.w0 || i7 == e.j.a.a.m0.v.c.x0) {
                a(vVar, i7, c2, i6, i2, str, cVar);
            } else if (i7 == e.j.a.a.m0.v.c.N0) {
                cVar.f9375b = Format.a(Integer.toString(i2), "application/x-camera-motion", (String) null, -1, (DrmInitData) null);
            }
            vVar.e(c2 + i6);
        }
        return cVar;
    }

    public static void a(v vVar, int i2, int i3, int i4, int i5, String str, c cVar) throws ParserException {
        vVar.e(i3 + 8 + 8);
        int i6 = e.j.a.a.m0.v.c.k0;
        String str2 = "application/ttml+xml";
        List list = null;
        long j = RecyclerView.FOREVER_NS;
        if (i2 != i6) {
            if (i2 == e.j.a.a.m0.v.c.u0) {
                int i7 = (i4 - 8) - 8;
                byte[] bArr = new byte[i7];
                vVar.a(bArr, 0, i7);
                list = Collections.singletonList(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i2 == e.j.a.a.m0.v.c.v0) {
                str2 = "application/x-mp4-vtt";
            } else if (i2 == e.j.a.a.m0.v.c.w0) {
                j = 0;
            } else if (i2 == e.j.a.a.m0.v.c.x0) {
                cVar.f9377d = 1;
                str2 = "application/x-mp4-cea-608";
            } else {
                throw new IllegalStateException();
            }
        }
        cVar.f9375b = Format.a(Integer.toString(i5), str2, null, -1, 0, str, -1, null, j, list);
    }

    public static void a(v vVar, int i2, int i3, int i4, int i5, int i6, DrmInitData drmInitData, c cVar, int i7) throws ParserException {
        DrmInitData drmInitData2 = drmInitData;
        vVar.e(i3 + 8 + 8);
        vVar.f(16);
        int A = vVar.A();
        int A2 = vVar.A();
        vVar.f(50);
        int c2 = vVar.c();
        String str = null;
        int i8 = i2;
        if (i8 == e.j.a.a.m0.v.c.a0) {
            Pair<Integer, m> d2 = d(vVar, i3, i4);
            if (d2 != null) {
                i8 = ((Integer) d2.first).intValue();
                drmInitData2 = drmInitData2 == null ? null : drmInitData2.a(((m) d2.second).f9453b);
                cVar.f9374a[i7] = (m) d2.second;
            }
            vVar.e(c2);
        }
        List<byte[]> list = null;
        byte[] bArr = null;
        boolean z = false;
        float f2 = 1.0f;
        int i9 = -1;
        while (c2 - i3 < i4) {
            vVar.e(c2);
            int c3 = vVar.c();
            int i10 = vVar.i();
            if (i10 == 0 && vVar.c() - i3 == i4) {
                break;
            }
            e.j.a.a.w0.e.a(i10 > 0, "childAtomSize should be positive");
            int i11 = vVar.i();
            if (i11 == e.j.a.a.m0.v.c.I) {
                e.j.a.a.w0.e.b(str == null);
                vVar.e(c3 + 8);
                h b2 = h.b(vVar);
                list = b2.f10934a;
                cVar.f9376c = b2.f10935b;
                if (!z) {
                    f2 = b2.f10938e;
                }
                str = "video/avc";
            } else if (i11 == e.j.a.a.m0.v.c.J) {
                e.j.a.a.w0.e.b(str == null);
                vVar.e(c3 + 8);
                i a2 = i.a(vVar);
                list = a2.f10939a;
                cVar.f9376c = a2.f10940b;
                str = "video/hevc";
            } else if (i11 == e.j.a.a.m0.v.c.M0) {
                e.j.a.a.w0.e.b(str == null);
                str = i8 == e.j.a.a.m0.v.c.K0 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
            } else if (i11 == e.j.a.a.m0.v.c.f9354h) {
                e.j.a.a.w0.e.b(str == null);
                str = "video/3gpp";
            } else if (i11 == e.j.a.a.m0.v.c.K) {
                e.j.a.a.w0.e.b(str == null);
                Pair<String, byte[]> a3 = a(vVar, c3);
                str = (String) a3.first;
                list = Collections.singletonList(a3.second);
            } else if (i11 == e.j.a.a.m0.v.c.j0) {
                f2 = d(vVar, c3);
                z = true;
            } else if (i11 == e.j.a.a.m0.v.c.I0) {
                bArr = c(vVar, c3, i10);
            } else if (i11 == e.j.a.a.m0.v.c.H0) {
                int u = vVar.u();
                vVar.f(3);
                if (u == 0) {
                    int u2 = vVar.u();
                    if (u2 == 0) {
                        i9 = 0;
                    } else if (u2 == 1) {
                        i9 = 1;
                    } else if (u2 == 2) {
                        i9 = 2;
                    } else if (u2 == 3) {
                        i9 = 3;
                    }
                }
            }
            c2 += i10;
        }
        if (str != null) {
            cVar.f9375b = Format.a(Integer.toString(i5), str, (String) null, -1, -1, A, A2, -1.0f, list, i6, f2, bArr, i9, (ColorInfo) null, drmInitData2);
        }
    }

    public static Pair<long[], long[]> a(c.a aVar) {
        c.b e2;
        if (aVar == null || (e2 = aVar.e(e.j.a.a.m0.v.c.R)) == null) {
            return Pair.create(null, null);
        }
        v vVar = e2.V0;
        vVar.e(8);
        int c2 = e.j.a.a.m0.v.c.c(vVar.i());
        int y = vVar.y();
        long[] jArr = new long[y];
        long[] jArr2 = new long[y];
        for (int i2 = 0; i2 < y; i2++) {
            jArr[i2] = c2 == 1 ? vVar.z() : vVar.w();
            jArr2[i2] = c2 == 1 ? vVar.q() : vVar.i();
            if (vVar.s() == 1) {
                vVar.f(2);
            } else {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
        }
        return Pair.create(jArr, jArr2);
    }

    public static void a(v vVar, int i2, int i3, int i4, int i5, String str, boolean z, DrmInitData drmInitData, c cVar, int i6) throws ParserException {
        int i7;
        int i8;
        int i9;
        String str2;
        int i10;
        int i11;
        int i12 = i3;
        DrmInitData drmInitData2 = drmInitData;
        vVar.e(i12 + 8 + 8);
        if (z) {
            i7 = vVar.A();
            vVar.f(6);
        } else {
            vVar.f(8);
            i7 = 0;
        }
        if (i7 == 0 || i7 == 1) {
            i9 = vVar.A();
            vVar.f(6);
            i8 = vVar.v();
            if (i7 == 1) {
                vVar.f(16);
            }
        } else if (i7 == 2) {
            vVar.f(16);
            i8 = (int) Math.round(vVar.g());
            int y = vVar.y();
            vVar.f(20);
            i9 = y;
        } else {
            return;
        }
        int c2 = vVar.c();
        int i13 = i2;
        if (i13 == e.j.a.a.m0.v.c.b0) {
            Pair<Integer, m> d2 = d(vVar, i12, i4);
            if (d2 != null) {
                i13 = ((Integer) d2.first).intValue();
                drmInitData2 = drmInitData2 == null ? null : drmInitData2.a(((m) d2.second).f9453b);
                cVar.f9374a[i6] = (m) d2.second;
            }
            vVar.e(c2);
        }
        String str3 = "audio/raw";
        if (i13 == e.j.a.a.m0.v.c.o) {
            str2 = "audio/ac3";
        } else if (i13 == e.j.a.a.m0.v.c.q) {
            str2 = "audio/eac3";
        } else if (i13 == e.j.a.a.m0.v.c.s) {
            str2 = "audio/vnd.dts";
        } else if (i13 == e.j.a.a.m0.v.c.t || i13 == e.j.a.a.m0.v.c.u) {
            str2 = "audio/vnd.dts.hd";
        } else if (i13 == e.j.a.a.m0.v.c.v) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (i13 == e.j.a.a.m0.v.c.y0) {
            str2 = "audio/3gpp";
        } else if (i13 == e.j.a.a.m0.v.c.z0) {
            str2 = "audio/amr-wb";
        } else if (i13 == e.j.a.a.m0.v.c.m || i13 == e.j.a.a.m0.v.c.n) {
            str2 = str3;
        } else if (i13 == e.j.a.a.m0.v.c.k) {
            str2 = "audio/mpeg";
        } else if (i13 == e.j.a.a.m0.v.c.O0) {
            str2 = "audio/alac";
        } else if (i13 == e.j.a.a.m0.v.c.P0) {
            str2 = "audio/g711-alaw";
        } else if (i13 == e.j.a.a.m0.v.c.Q0) {
            str2 = "audio/g711-mlaw";
        } else if (i13 == e.j.a.a.m0.v.c.R0) {
            str2 = "audio/opus";
        } else {
            str2 = i13 == e.j.a.a.m0.v.c.T0 ? "audio/flac" : null;
        }
        int i14 = c2;
        byte[] bArr = null;
        while (i14 - i12 < i4) {
            vVar.e(i14);
            int i15 = vVar.i();
            e.j.a.a.w0.e.a(i15 > 0, "childAtomSize should be positive");
            int i16 = vVar.i();
            if (i16 == e.j.a.a.m0.v.c.K || (z && i16 == e.j.a.a.m0.v.c.l)) {
                i11 = i15;
                str2 = str2;
                i10 = i14;
                str3 = str3;
                drmInitData2 = drmInitData2;
                int a2 = i16 == e.j.a.a.m0.v.c.K ? i10 : a(vVar, i10, i11);
                if (a2 != -1) {
                    Pair<String, byte[]> a3 = a(vVar, a2);
                    str2 = (String) a3.first;
                    bArr = (byte[]) a3.second;
                    if ("audio/mp4a-latm".equals(str2)) {
                        Pair<Integer, Integer> a4 = e.j.a.a.w0.h.a(bArr);
                        i8 = ((Integer) a4.first).intValue();
                        i9 = ((Integer) a4.second).intValue();
                    }
                    i14 = i10 + i11;
                    i12 = i3;
                }
            } else {
                if (i16 == e.j.a.a.m0.v.c.p) {
                    vVar.e(i14 + 8);
                    cVar.f9375b = g.a(vVar, Integer.toString(i5), str, drmInitData2);
                } else if (i16 == e.j.a.a.m0.v.c.r) {
                    vVar.e(i14 + 8);
                    cVar.f9375b = g.b(vVar, Integer.toString(i5), str, drmInitData2);
                } else if (i16 == e.j.a.a.m0.v.c.w) {
                    str2 = str2;
                    str3 = str3;
                    drmInitData2 = drmInitData2;
                    cVar.f9375b = Format.a(Integer.toString(i5), str2, (String) null, -1, -1, i9, i8, (List<byte[]>) null, drmInitData2, 0, str);
                    i11 = i15;
                    i10 = i14;
                } else {
                    str2 = str2;
                    str3 = str3;
                    drmInitData2 = drmInitData2;
                    if (i16 == e.j.a.a.m0.v.c.O0) {
                        i11 = i15;
                        byte[] bArr2 = new byte[i11];
                        i10 = i14;
                        vVar.e(i10);
                        vVar.a(bArr2, 0, i11);
                        bArr = bArr2;
                    } else {
                        i11 = i15;
                        i10 = i14;
                        if (i16 == e.j.a.a.m0.v.c.S0) {
                            int i17 = i11 - 8;
                            byte[] bArr3 = f9364h;
                            byte[] bArr4 = new byte[bArr3.length + i17];
                            System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                            vVar.e(i10 + 8);
                            vVar.a(bArr4, f9364h.length, i17);
                            bArr = bArr4;
                        } else if (i11 == e.j.a.a.m0.v.c.U0) {
                            int i18 = i11 - 12;
                            byte[] bArr5 = new byte[i18];
                            vVar.e(i10 + 12);
                            vVar.a(bArr5, 0, i18);
                            bArr = bArr5;
                        }
                    }
                }
                i11 = i15;
                str2 = str2;
                i10 = i14;
                str3 = str3;
                drmInitData2 = drmInitData2;
            }
            i14 = i10 + i11;
            i12 = i3;
        }
        int i19 = 2;
        if (cVar.f9375b == null && str2 != null) {
            if (!str3.equals(str2)) {
                i19 = -1;
            }
            cVar.f9375b = Format.a(Integer.toString(i5), str2, (String) null, -1, -1, i9, i8, i19, bArr == null ? null : Collections.singletonList(bArr), drmInitData2, 0, str);
        }
    }

    public static int a(v vVar, int i2, int i3) {
        int c2 = vVar.c();
        while (c2 - i2 < i3) {
            vVar.e(c2);
            int i4 = vVar.i();
            e.j.a.a.w0.e.a(i4 > 0, "childAtomSize should be positive");
            if (vVar.i() == e.j.a.a.m0.v.c.K) {
                return c2;
            }
            c2 += i4;
        }
        return -1;
    }

    public static Pair<String, byte[]> a(v vVar, int i2) {
        vVar.e(i2 + 8 + 4);
        vVar.f(1);
        a(vVar);
        vVar.f(2);
        int u = vVar.u();
        if ((u & 128) != 0) {
            vVar.f(2);
        }
        if ((u & 64) != 0) {
            vVar.f(vVar.A());
        }
        if ((u & 32) != 0) {
            vVar.f(2);
        }
        vVar.f(1);
        a(vVar);
        String a2 = r.a(vVar.u());
        if ("audio/mpeg".equals(a2) || "audio/vnd.dts".equals(a2) || "audio/vnd.dts.hd".equals(a2)) {
            return Pair.create(a2, null);
        }
        vVar.f(12);
        vVar.f(1);
        int a3 = a(vVar);
        byte[] bArr = new byte[a3];
        vVar.a(bArr, 0, a3);
        return Pair.create(a2, bArr);
    }

    public static m a(v vVar, int i2, int i3, String str) {
        int i4;
        int i5;
        int i6 = i2 + 8;
        while (true) {
            byte[] bArr = null;
            if (i6 - i2 >= i3) {
                return null;
            }
            vVar.e(i6);
            int i7 = vVar.i();
            if (vVar.i() == e.j.a.a.m0.v.c.Z) {
                int c2 = e.j.a.a.m0.v.c.c(vVar.i());
                vVar.f(1);
                if (c2 == 0) {
                    vVar.f(1);
                    i5 = 0;
                    i4 = 0;
                } else {
                    int u = vVar.u();
                    i5 = (u & 240) >> 4;
                    i4 = u & 15;
                }
                boolean z = vVar.u() == 1;
                int u2 = vVar.u();
                byte[] bArr2 = new byte[16];
                vVar.a(bArr2, 0, bArr2.length);
                if (z && u2 == 0) {
                    int u3 = vVar.u();
                    bArr = new byte[u3];
                    vVar.a(bArr, 0, u3);
                }
                return new m(z, str, u2, bArr2, i5, i4, bArr);
            }
            i6 += i7;
        }
    }

    public static int a(v vVar) {
        int u = vVar.u();
        int i2 = u & 127;
        while ((u & 128) == 128) {
            u = vVar.u();
            i2 = (i2 << 7) | (u & 127);
        }
        return i2;
    }

    public static boolean a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[i0.a(3, 0, length)] && jArr[i0.a(jArr.length - 3, 0, length)] < j3 && j3 <= j;
    }
}
