package p067e.p170j.p171a.p172a.p179m0.p184v;

import android.support.p004v7.widget.RecyclerView;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.video.ColorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p174i0.Ac3Util;
import p067e.p170j.p171a.p172a.p179m0.GaplessInfoHolder;
import p067e.p170j.p171a.p172a.p179m0.p184v.Atom;
import p067e.p170j.p171a.p172a.p179m0.p184v.FixedSampleSizeRechunker;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.CodecSpecificDataUtil;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p220x0.AvcConfig;
import p067e.p170j.p171a.p172a.p220x0.HevcConfig;

/* renamed from: e.j.a.a.m0.v.d */
/* loaded from: classes.dex */
public final class AtomParsers {

    /* renamed from: a */
    public static final int f14195a = C4643i0.m6238b("vide");

    /* renamed from: b */
    public static final int f14196b = C4643i0.m6238b("soun");

    /* renamed from: c */
    public static final int f14197c = C4643i0.m6238b("text");

    /* renamed from: d */
    public static final int f14198d = C4643i0.m6238b("sbtl");

    /* renamed from: e */
    public static final int f14199e = C4643i0.m6238b("subt");

    /* renamed from: f */
    public static final int f14200f = C4643i0.m6238b("clcp");

    /* renamed from: g */
    public static final int f14201g = C4643i0.m6238b("meta");

    /* renamed from: h */
    public static final byte[] f14202h = C4643i0.m6231c("OpusHead");

    /* compiled from: AtomParsers.java */
    /* renamed from: e.j.a.a.m0.v.d$a */
    /* loaded from: classes.dex */
    public static final class C4428a {

        /* renamed from: a */
        public final int f14203a;

        /* renamed from: b */
        public int f14204b;

        /* renamed from: c */
        public int f14205c;

        /* renamed from: d */
        public long f14206d;

        /* renamed from: e */
        public final boolean f14207e;

        /* renamed from: f */
        public final ParsableByteArray f14208f;

        /* renamed from: g */
        public final ParsableByteArray f14209g;

        /* renamed from: h */
        public int f14210h;

        /* renamed from: i */
        public int f14211i;

        public C4428a(ParsableByteArray vVar, ParsableByteArray vVar2, boolean z) {
            this.f14209g = vVar;
            this.f14208f = vVar2;
            this.f14207e = z;
            vVar2.m6115e(12);
            this.f14203a = vVar2.m6094y();
            vVar.m6115e(12);
            this.f14211i = vVar.m6094y();
            Assertions.m6340b(vVar.m6110i() != 1 ? false : true, "first_chunk must be 1");
            this.f14204b = -1;
        }

        /* renamed from: a */
        public boolean m8143a() {
            int i = this.f14204b + 1;
            this.f14204b = i;
            if (i == this.f14203a) {
                return false;
            }
            this.f14206d = this.f14207e ? this.f14208f.m6093z() : this.f14208f.m6096w();
            if (this.f14204b == this.f14210h) {
                this.f14205c = this.f14209g.m6094y();
                this.f14209g.m6113f(4);
                int i2 = this.f14211i - 1;
                this.f14211i = i2;
                this.f14210h = i2 > 0 ? this.f14209g.m6094y() - 1 : -1;
            }
            return true;
        }
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: e.j.a.a.m0.v.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC4429b {
        /* renamed from: a */
        boolean mo8142a();

        /* renamed from: b */
        int mo8141b();

        /* renamed from: c */
        int mo8140c();
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: e.j.a.a.m0.v.d$c */
    /* loaded from: classes.dex */
    public static final class C4430c {

        /* renamed from: a */
        public final TrackEncryptionBox[] f14212a;

        /* renamed from: b */
        public Format f14213b;

        /* renamed from: c */
        public int f14214c;

        /* renamed from: d */
        public int f14215d = 0;

        public C4430c(int i) {
            this.f14212a = new TrackEncryptionBox[i];
        }
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: e.j.a.a.m0.v.d$d */
    /* loaded from: classes.dex */
    public static final class C4431d implements AbstractC4429b {

        /* renamed from: a */
        public final int f14216a;

        /* renamed from: b */
        public final int f14217b;

        /* renamed from: c */
        public final ParsableByteArray f14218c;

        public C4431d(Atom.C4427b bVar) {
            this.f14218c = bVar.f14194V0;
            this.f14218c.m6115e(12);
            this.f14216a = this.f14218c.m6094y();
            this.f14217b = this.f14218c.m6094y();
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p184v.AtomParsers.AbstractC4429b
        /* renamed from: a */
        public boolean mo8142a() {
            return this.f14216a != 0;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p184v.AtomParsers.AbstractC4429b
        /* renamed from: b */
        public int mo8141b() {
            return this.f14217b;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p184v.AtomParsers.AbstractC4429b
        /* renamed from: c */
        public int mo8140c() {
            int i = this.f14216a;
            return i == 0 ? this.f14218c.m6094y() : i;
        }
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: e.j.a.a.m0.v.d$e */
    /* loaded from: classes.dex */
    public static final class C4432e implements AbstractC4429b {

        /* renamed from: a */
        public final ParsableByteArray f14219a;

        /* renamed from: b */
        public final int f14220b;

        /* renamed from: c */
        public final int f14221c;

        /* renamed from: d */
        public int f14222d;

        /* renamed from: e */
        public int f14223e;

        public C4432e(Atom.C4427b bVar) {
            this.f14219a = bVar.f14194V0;
            this.f14219a.m6115e(12);
            this.f14221c = this.f14219a.m6094y() & 255;
            this.f14220b = this.f14219a.m6094y();
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p184v.AtomParsers.AbstractC4429b
        /* renamed from: a */
        public boolean mo8142a() {
            return false;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p184v.AtomParsers.AbstractC4429b
        /* renamed from: b */
        public int mo8141b() {
            return this.f14220b;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p184v.AtomParsers.AbstractC4429b
        /* renamed from: c */
        public int mo8140c() {
            int i = this.f14221c;
            if (i == 8) {
                return this.f14219a.m6098u();
            }
            if (i == 16) {
                return this.f14219a.m6132A();
            }
            int i2 = this.f14222d;
            this.f14222d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.f14223e & 15;
            }
            this.f14223e = this.f14219a.m6098u();
            return (this.f14223e & 240) >> 4;
        }
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: e.j.a.a.m0.v.d$f */
    /* loaded from: classes.dex */
    public static final class C4433f {

        /* renamed from: a */
        public final int f14224a;

        /* renamed from: b */
        public final long f14225b;

        /* renamed from: c */
        public final int f14226c;

        public C4433f(int i, long j, int i2) {
            this.f14224a = i;
            this.f14225b = j;
            this.f14226c = i2;
        }
    }

    /* renamed from: a */
    public static Track m8165a(Atom.C4426a aVar, Atom.C4427b bVar, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long j2;
        Atom.C4427b bVar2;
        long[] jArr;
        long[] jArr2;
        Atom.C4426a d = aVar.m8168d(Atom.f14102F);
        int b = m8153b(d.m8167e(Atom.f14130T).f14194V0);
        if (b == -1) {
            return null;
        }
        C4433f e = m8144e(aVar.m8167e(Atom.f14122P).f14194V0);
        long j3 = -9223372036854775807L;
        if (j == -9223372036854775807L) {
            j2 = e.f14225b;
            bVar2 = bVar;
        } else {
            bVar2 = bVar;
            j2 = j;
        }
        long d2 = m8147d(bVar2.f14194V0);
        if (j2 != -9223372036854775807L) {
            j3 = C4643i0.m6232c(j2, 1000000L, d2);
        }
        Atom.C4426a d3 = d.m8168d(Atom.f14104G).m8168d(Atom.f14106H);
        Pair<Long, String> c = m8150c(d.m8167e(Atom.f14128S).f14194V0);
        C4430c a = m8155a(d3.m8167e(Atom.f14132U).f14194V0, e.f14224a, e.f14226c, (String) c.second, drmInitData, z2);
        if (!z) {
            Pair<long[], long[]> a2 = m8166a(aVar.m8168d(Atom.f14124Q));
            jArr2 = (long[]) a2.first;
            jArr = (long[]) a2.second;
        } else {
            jArr2 = null;
            jArr = null;
        }
        if (a.f14213b == null) {
            return null;
        }
        return new Track(e.f14224a, b, ((Long) c.first).longValue(), d2, j3, a.f14213b, a.f14215d, a.f14212a, a.f14214c, jArr2, jArr);
    }

    /* renamed from: b */
    public static Metadata m8152b(ParsableByteArray vVar, int i) {
        vVar.m6113f(8);
        ArrayList arrayList = new ArrayList();
        while (vVar.m6120c() < i) {
            Metadata.Entry b = MetadataUtil.m8084b(vVar);
            if (b != null) {
                arrayList.add(b);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* renamed from: c */
    public static Metadata m8149c(ParsableByteArray vVar, int i) {
        vVar.m6113f(12);
        while (vVar.m6120c() < i) {
            int c = vVar.m6120c();
            int i2 = vVar.m6110i();
            if (vVar.m6110i() == Atom.f14097C0) {
                vVar.m6115e(c);
                return m8152b(vVar, c + i2);
            }
            vVar.m6113f(i2 - 8);
        }
        return null;
    }

    /* renamed from: d */
    public static long m8147d(ParsableByteArray vVar) {
        int i = 8;
        vVar.m6115e(8);
        if (Atom.m8171c(vVar.m6110i()) != 0) {
            i = 16;
        }
        vVar.m6113f(i);
        return vVar.m6096w();
    }

    /* renamed from: e */
    public static C4433f m8144e(ParsableByteArray vVar) {
        boolean z;
        int i = 8;
        vVar.m6115e(8);
        int c = Atom.m8171c(vVar.m6110i());
        vVar.m6113f(c == 0 ? 8 : 16);
        int i2 = vVar.m6110i();
        vVar.m6113f(4);
        int c2 = vVar.m6120c();
        if (c == 0) {
            i = 4;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= i) {
                z = true;
                break;
            } else if (vVar.f16474a[c2 + i4] != -1) {
                z = false;
                break;
            } else {
                i4++;
            }
        }
        long j = -9223372036854775807L;
        if (z) {
            vVar.m6113f(i);
        } else {
            long w = c == 0 ? vVar.m6096w() : vVar.m6093z();
            if (w != 0) {
                j = w;
            }
        }
        vVar.m6113f(16);
        int i5 = vVar.m6110i();
        int i6 = vVar.m6110i();
        vVar.m6113f(4);
        int i7 = vVar.m6110i();
        int i8 = vVar.m6110i();
        if (i5 == 0 && i6 == 65536 && i7 == -65536 && i8 == 0) {
            i3 = 90;
        } else if (i5 == 0 && i6 == -65536 && i7 == 65536 && i8 == 0) {
            i3 = 270;
        } else if (i5 == -65536 && i6 == 0 && i7 == 0 && i8 == -65536) {
            i3 = 180;
        }
        return new C4433f(i2, j, i3);
    }

    /* renamed from: d */
    public static float m8146d(ParsableByteArray vVar, int i) {
        vVar.m6115e(i + 8);
        return vVar.m6094y() / vVar.m6094y();
    }

    /* renamed from: b */
    public static int m8153b(ParsableByteArray vVar) {
        vVar.m6115e(16);
        int i = vVar.m6110i();
        if (i == f14196b) {
            return 1;
        }
        if (i == f14195a) {
            return 2;
        }
        if (i == f14197c || i == f14198d || i == f14199e || i == f14200f) {
            return 3;
        }
        return i == f14201g ? 4 : -1;
    }

    /* renamed from: d */
    public static Pair<Integer, TrackEncryptionBox> m8145d(ParsableByteArray vVar, int i, int i2) {
        Pair<Integer, TrackEncryptionBox> b;
        int c = vVar.m6120c();
        while (c - i < i2) {
            vVar.m6115e(c);
            int i3 = vVar.m6110i();
            Assertions.m6342a(i3 > 0, "childAtomSize should be positive");
            if (vVar.m6110i() == Atom.f14135W && (b = m8151b(vVar, c, i3)) != null) {
                return b;
            }
            c += i3;
        }
        return null;
    }

    /* renamed from: c */
    public static Pair<Long, String> m8150c(ParsableByteArray vVar) {
        int i = 8;
        vVar.m6115e(8);
        int c = Atom.m8171c(vVar.m6110i());
        vVar.m6113f(c == 0 ? 8 : 16);
        long w = vVar.m6096w();
        if (c == 0) {
            i = 4;
        }
        vVar.m6113f(i);
        int A = vVar.m6132A();
        return Pair.create(Long.valueOf(w), "" + ((char) (((A >> 10) & 31) + 96)) + ((char) (((A >> 5) & 31) + 96)) + ((char) ((A & 31) + 96)));
    }

    /* renamed from: b */
    public static Pair<Integer, TrackEncryptionBox> m8151b(ParsableByteArray vVar, int i, int i2) {
        int i3 = i + 8;
        String str = null;
        Integer num = null;
        int i4 = -1;
        int i5 = 0;
        while (i3 - i < i2) {
            vVar.m6115e(i3);
            int i6 = vVar.m6110i();
            int i7 = vVar.m6110i();
            if (i7 == Atom.f14143c0) {
                num = Integer.valueOf(vVar.m6110i());
            } else if (i7 == Atom.f14136X) {
                vVar.m6113f(4);
                str = vVar.m6121b(4);
            } else if (i7 == Atom.f14137Y) {
                i4 = i3;
                i5 = i6;
            }
            i3 += i6;
        }
        if (!"cenc".equals(str) && !"cbc1".equals(str) && !"cens".equals(str) && !"cbcs".equals(str)) {
            return null;
        }
        boolean z = true;
        Assertions.m6342a(num != null, "frma atom is mandatory");
        Assertions.m6342a(i4 != -1, "schi atom is mandatory");
        TrackEncryptionBox a = m8156a(vVar, i4, i5, str);
        if (a == null) {
            z = false;
        }
        Assertions.m6342a(z, "tenc atom is mandatory");
        return Pair.create(num, a);
    }

    /* renamed from: a */
    public static TrackSampleTable m8163a(Track lVar, Atom.C4426a aVar, GaplessInfoHolder kVar) throws ParserException {
        AbstractC4429b bVar;
        boolean z;
        int i;
        int i2;
        int i3;
        long j;
        int[] iArr;
        long[] jArr;
        int i4;
        int[] iArr2;
        long[] jArr2;
        int i5;
        int[] iArr3;
        int[] iArr4;
        int i6;
        int i7;
        boolean z2;
        int i8;
        Track lVar2 = lVar;
        Atom.C4427b e = aVar.m8167e(Atom.f14171q0);
        if (e != null) {
            bVar = new C4431d(e);
        } else {
            Atom.C4427b e2 = aVar.m8167e(Atom.f14173r0);
            if (e2 != null) {
                bVar = new C4432e(e2);
            } else {
                throw new ParserException("Track has no sample table size information");
            }
        }
        int b = bVar.mo8141b();
        if (b == 0) {
            return new TrackSampleTable(lVar, new long[0], new int[0], 0, new long[0], new int[0], -9223372036854775807L);
        }
        Atom.C4427b e3 = aVar.m8167e(Atom.f14175s0);
        if (e3 == null) {
            e3 = aVar.m8167e(Atom.f14177t0);
            z = true;
        } else {
            z = false;
        }
        ParsableByteArray vVar = e3.f14194V0;
        ParsableByteArray vVar2 = aVar.m8167e(Atom.f14169p0).f14194V0;
        ParsableByteArray vVar3 = aVar.m8167e(Atom.f14163m0).f14194V0;
        Atom.C4427b e4 = aVar.m8167e(Atom.f14165n0);
        ParsableByteArray vVar4 = e4 != null ? e4.f14194V0 : null;
        Atom.C4427b e5 = aVar.m8167e(Atom.f14167o0);
        ParsableByteArray vVar5 = e5 != null ? e5.f14194V0 : null;
        C4428a aVar2 = new C4428a(vVar2, vVar, z);
        vVar3.m6115e(12);
        int y = vVar3.m6094y() - 1;
        int y2 = vVar3.m6094y();
        int y3 = vVar3.m6094y();
        if (vVar5 != null) {
            vVar5.m6115e(12);
            i = vVar5.m6094y();
        } else {
            i = 0;
        }
        int i9 = -1;
        if (vVar4 != null) {
            vVar4.m6115e(12);
            i2 = vVar4.m6094y();
            if (i2 > 0) {
                i9 = vVar4.m6094y() - 1;
            } else {
                vVar4 = null;
            }
        } else {
            i2 = 0;
        }
        if (!(bVar.mo8142a() && "audio/raw".equals(lVar2.f14346f.f3250h) && y == 0 && i == 0 && i2 == 0)) {
            jArr2 = new long[b];
            iArr2 = new int[b];
            jArr = new long[b];
            iArr = new int[b];
            int i10 = y;
            int i11 = y3;
            long j2 = 0;
            long j3 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            int i16 = i2;
            int i17 = i;
            int i18 = y2;
            int i19 = 0;
            while (true) {
                if (i13 >= b) {
                    i3 = b;
                    i6 = i16;
                    i7 = i18;
                    break;
                }
                boolean z3 = true;
                while (i19 == 0) {
                    z3 = aVar2.m8143a();
                    if (!z3) {
                        break;
                    }
                    long j4 = aVar2.f14206d;
                    i19 = aVar2.f14205c;
                    j3 = j4;
                    i16 = i16;
                    i18 = i18;
                    b = b;
                }
                i6 = i16;
                i7 = i18;
                if (!z3) {
                    C4646o.m6182d("AtomParsers", "Unexpected end of chunk data");
                    jArr2 = Arrays.copyOf(jArr2, i13);
                    iArr2 = Arrays.copyOf(iArr2, i13);
                    jArr = Arrays.copyOf(jArr, i13);
                    iArr = Arrays.copyOf(iArr, i13);
                    i3 = i13;
                    break;
                }
                if (vVar5 != null) {
                    int i20 = i17;
                    while (i14 == 0 && i20 > 0) {
                        i14 = vVar5.m6094y();
                        i15 = vVar5.m6110i();
                        i20--;
                    }
                    i14--;
                    i17 = i20;
                } else {
                    i17 = i17;
                }
                jArr2[i13] = j3;
                iArr2[i13] = bVar.mo8140c();
                if (iArr2[i13] > i12) {
                    i12 = iArr2[i13];
                }
                jArr[i13] = j2 + i15;
                iArr[i13] = vVar4 == null ? 1 : 0;
                if (i13 == i9) {
                    iArr[i13] = 1;
                    int i21 = i6 - 1;
                    if (i21 > 0) {
                        i9 = vVar4.m6094y() - 1;
                    }
                    i12 = i12;
                    i16 = i21;
                    i15 = i15;
                } else {
                    i12 = i12;
                    i15 = i15;
                    i16 = i6;
                }
                j2 += i11;
                i18 = i7 - 1;
                if (i18 == 0 && i10 > 0) {
                    i18 = vVar3.m6094y();
                    i10--;
                    i11 = vVar3.m6110i();
                }
                j3 += iArr2[i13];
                i19--;
                i13++;
                b = b;
            }
            j = j2 + i15;
            int i22 = i17;
            while (true) {
                if (i22 <= 0) {
                    z2 = true;
                    break;
                } else if (vVar5.m6094y() != 0) {
                    z2 = false;
                    break;
                } else {
                    vVar5.m6110i();
                    i22--;
                }
            }
            if (i6 == 0 && i7 == 0 && i19 == 0 && i10 == 0) {
                i8 = i14;
                if (i8 == 0 && z2) {
                    i4 = i12;
                    lVar2 = lVar;
                }
            } else {
                i8 = i14;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Inconsistent stbl box for track ");
            i4 = i12;
            lVar2 = lVar;
            sb.append(lVar2.f14341a);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i6);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(i7);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i19);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i10);
            sb.append(", remainingSamplesAtTimestampOffset ");
            sb.append(i8);
            sb.append(!z2 ? ", ctts invalid" : "");
            C4646o.m6182d("AtomParsers", sb.toString());
        } else {
            i3 = b;
            int i23 = aVar2.f14203a;
            long[] jArr3 = new long[i23];
            int[] iArr5 = new int[i23];
            while (aVar2.m8143a()) {
                int i24 = aVar2.f14204b;
                jArr3[i24] = aVar2.f14206d;
                iArr5[i24] = aVar2.f14205c;
            }
            Format format = lVar2.f14346f;
            FixedSampleSizeRechunker.C4435b a = FixedSampleSizeRechunker.m8136a(C4643i0.m6244b(format.f3265w, format.f3263u), jArr3, iArr5, y3);
            jArr2 = a.f14231a;
            iArr2 = a.f14232b;
            i4 = a.f14233c;
            jArr = a.f14234d;
            iArr = a.f14235e;
            j = a.f14236f;
        }
        long c = C4643i0.m6232c(j, 1000000L, lVar2.f14343c);
        if (lVar2.f14348h == null || kVar.m8288a()) {
            C4643i0.m6249a(jArr, 1000000L, lVar2.f14343c);
            return new TrackSampleTable(lVar, jArr2, iArr2, i4, jArr, iArr, c);
        }
        long[] jArr4 = lVar2.f14348h;
        if (jArr4.length == 1 && lVar2.f14342b == 1 && jArr.length >= 2) {
            long j5 = lVar2.f14349i[0];
            long c2 = j5 + C4643i0.m6232c(jArr4[0], lVar2.f14343c, lVar2.f14344d);
            iArr3 = iArr2;
            i5 = i4;
            if (m8154a(jArr, j, j5, c2)) {
                long j6 = j - c2;
                long c3 = C4643i0.m6232c(j5 - jArr[0], lVar2.f14346f.f3264v, lVar2.f14343c);
                long c4 = C4643i0.m6232c(j6, lVar2.f14346f.f3264v, lVar2.f14343c);
                if (!(c3 == 0 && c4 == 0) && c3 <= 2147483647L && c4 <= 2147483647L) {
                    kVar.f13856a = (int) c3;
                    kVar.f13857b = (int) c4;
                    C4643i0.m6249a(jArr, 1000000L, lVar2.f14343c);
                    return new TrackSampleTable(lVar, jArr2, iArr3, i5, jArr, iArr, C4643i0.m6232c(lVar2.f14348h[0], 1000000L, lVar2.f14344d));
                }
            }
        } else {
            iArr3 = iArr2;
            i5 = i4;
        }
        long[] jArr5 = lVar2.f14348h;
        if (jArr5.length == 1 && jArr5[0] == 0) {
            long j7 = lVar2.f14349i[0];
            for (int i25 = 0; i25 < jArr.length; i25++) {
                jArr[i25] = C4643i0.m6232c(jArr[i25] - j7, 1000000L, lVar2.f14343c);
            }
            return new TrackSampleTable(lVar, jArr2, iArr3, i5, jArr, iArr, C4643i0.m6232c(j - j7, 1000000L, lVar2.f14343c));
        }
        boolean z4 = lVar2.f14342b == 1;
        long[] jArr6 = lVar2.f14348h;
        int[] iArr6 = new int[jArr6.length];
        int[] iArr7 = new int[jArr6.length];
        int i26 = 0;
        boolean z5 = false;
        int i27 = 0;
        int i28 = 0;
        while (true) {
            long[] jArr7 = lVar2.f14348h;
            if (i26 >= jArr7.length) {
                break;
            }
            long j8 = lVar2.f14349i[i26];
            if (j8 != -1) {
                long c5 = C4643i0.m6232c(jArr7[i26], lVar2.f14343c, lVar2.f14344d);
                iArr6[i26] = C4643i0.m6248a(jArr, j8, true, true);
                iArr7[i26] = C4643i0.m6248a(jArr, j8 + c5, z4, false);
                while (iArr6[i26] < iArr7[i26] && (iArr[iArr6[i26]] & 1) == 0) {
                    iArr6[i26] = iArr6[i26] + 1;
                }
                i27 += iArr7[i26] - iArr6[i26];
                z5 |= i28 != iArr6[i26];
                i28 = iArr7[i26];
            } else {
                i28 = i28;
                z5 = z5;
            }
            i26++;
        }
        int i29 = 0;
        boolean z6 = true;
        if (i27 == i3) {
            z6 = false;
        }
        boolean z7 = z5 | z6;
        long[] jArr8 = z7 ? new long[i27] : jArr2;
        int[] iArr8 = z7 ? new int[i27] : iArr3;
        int i30 = z7 ? 0 : i5;
        int[] iArr9 = z7 ? new int[i27] : iArr;
        long[] jArr9 = new long[i27];
        long j9 = 0;
        int i31 = 0;
        while (i29 < lVar2.f14348h.length) {
            long j10 = lVar2.f14349i[i29];
            int i32 = iArr6[i29];
            int i33 = iArr7[i29];
            if (z7) {
                iArr7 = iArr7;
                int i34 = i33 - i32;
                System.arraycopy(jArr2, i32, jArr8, i31, i34);
                jArr2 = jArr2;
                iArr4 = iArr3;
                System.arraycopy(iArr4, i32, iArr8, i31, i34);
                System.arraycopy(iArr, i32, iArr9, i31, i34);
            } else {
                jArr2 = jArr2;
                iArr7 = iArr7;
                iArr4 = iArr3;
            }
            int i35 = i30;
            while (i32 < i33) {
                jArr9[i31] = C4643i0.m6232c(j9, 1000000L, lVar2.f14344d) + C4643i0.m6232c(jArr[i32] - j10, 1000000L, lVar2.f14343c);
                if (z7 && iArr8[i31] > i35) {
                    i35 = iArr4[i32];
                }
                i31++;
                i32++;
                i33 = i33;
                iArr = iArr;
                j9 = j9;
                iArr9 = iArr9;
            }
            j9 += lVar2.f14348h[i29];
            i29++;
            i30 = i35;
            iArr = iArr;
            iArr6 = iArr6;
            iArr9 = iArr9;
            iArr3 = iArr4;
        }
        return new TrackSampleTable(lVar, jArr8, iArr8, i30, jArr9, iArr9, C4643i0.m6232c(j9, 1000000L, lVar2.f14344d));
    }

    /* renamed from: c */
    public static byte[] m8148c(ParsableByteArray vVar, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            vVar.m6115e(i3);
            int i4 = vVar.m6110i();
            if (vVar.m6110i() == Atom.f14111J0) {
                return Arrays.copyOfRange(vVar.f16474a, i3, i4 + i3);
            }
            i3 += i4;
        }
        return null;
    }

    /* renamed from: a */
    public static Metadata m8164a(Atom.C4427b bVar, boolean z) {
        if (z) {
            return null;
        }
        ParsableByteArray vVar = bVar.f14194V0;
        vVar.m6115e(8);
        while (vVar.m6129a() >= 8) {
            int c = vVar.m6120c();
            int i = vVar.m6110i();
            if (vVar.m6110i() == Atom.f14095B0) {
                vVar.m6115e(c);
                return m8149c(vVar, c + i);
            }
            vVar.m6113f(i - 8);
        }
        return null;
    }

    /* renamed from: a */
    public static C4430c m8155a(ParsableByteArray vVar, int i, int i2, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        vVar.m6115e(12);
        int i3 = vVar.m6110i();
        C4430c cVar = new C4430c(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            int c = vVar.m6120c();
            int i5 = vVar.m6110i();
            Assertions.m6342a(i5 > 0, "childAtomSize should be positive");
            int i6 = vVar.m6110i();
            if (i6 == Atom.f14142c || i6 == Atom.f14144d || i6 == Atom.f14139a0 || i6 == Atom.f14161l0 || i6 == Atom.f14146e || i6 == Atom.f14148f || i6 == Atom.f14150g || i6 == Atom.f14113K0 || i6 == Atom.f14115L0) {
                m8159a(vVar, i6, c, i5, i, i2, drmInitData, cVar, i4);
            } else if (i6 == Atom.f14156j || i6 == Atom.f14141b0 || i6 == Atom.f14166o || i6 == Atom.f14170q || i6 == Atom.f14174s || i6 == Atom.f14180v || i6 == Atom.f14176t || i6 == Atom.f14178u || i6 == Atom.f14187y0 || i6 == Atom.f14189z0 || i6 == Atom.f14162m || i6 == Atom.f14164n || i6 == Atom.f14158k || i6 == Atom.f14121O0 || i6 == Atom.f14123P0 || i6 == Atom.f14125Q0 || i6 == Atom.f14127R0 || i6 == Atom.f14131T0) {
                m8157a(vVar, i6, c, i5, i, str, z, drmInitData, cVar, i4);
            } else if (i6 == Atom.f14159k0 || i6 == Atom.f14179u0 || i6 == Atom.f14181v0 || i6 == Atom.f14183w0 || i6 == Atom.f14185x0) {
                m8158a(vVar, i6, c, i5, i, str, cVar);
            } else if (i6 == Atom.f14119N0) {
                cVar.f14213b = Format.m19257a(Integer.toString(i), "application/x-camera-motion", (String) null, -1, (DrmInitData) null);
            }
            vVar.m6115e(c + i5);
        }
        return cVar;
    }

    /* renamed from: a */
    public static void m8158a(ParsableByteArray vVar, int i, int i2, int i3, int i4, String str, C4430c cVar) throws ParserException {
        vVar.m6115e(i2 + 8 + 8);
        int i5 = Atom.f14159k0;
        String str2 = "application/ttml+xml";
        List list = null;
        long j = RecyclerView.FOREVER_NS;
        if (i != i5) {
            if (i == Atom.f14179u0) {
                int i6 = (i3 - 8) - 8;
                byte[] bArr = new byte[i6];
                vVar.m6123a(bArr, 0, i6);
                list = Collections.singletonList(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == Atom.f14181v0) {
                str2 = "application/x-mp4-vtt";
            } else if (i == Atom.f14183w0) {
                j = 0;
            } else if (i == Atom.f14185x0) {
                cVar.f14215d = 1;
                str2 = "application/x-mp4-cea-608";
            } else {
                throw new IllegalStateException();
            }
        }
        cVar.f14213b = Format.m19260a(Integer.toString(i4), str2, null, -1, 0, str, -1, null, j, list);
    }

    /* renamed from: a */
    public static void m8159a(ParsableByteArray vVar, int i, int i2, int i3, int i4, int i5, DrmInitData drmInitData, C4430c cVar, int i6) throws ParserException {
        DrmInitData drmInitData2 = drmInitData;
        vVar.m6115e(i2 + 8 + 8);
        vVar.m6113f(16);
        int A = vVar.m6132A();
        int A2 = vVar.m6132A();
        vVar.m6113f(50);
        int c = vVar.m6120c();
        String str = null;
        int i7 = i;
        if (i7 == Atom.f14139a0) {
            Pair<Integer, TrackEncryptionBox> d = m8145d(vVar, i2, i3);
            if (d != null) {
                i7 = ((Integer) d.first).intValue();
                drmInitData2 = drmInitData2 == null ? null : drmInitData2.m19184a(((TrackEncryptionBox) d.second).f14353b);
                cVar.f14212a[i6] = (TrackEncryptionBox) d.second;
            }
            vVar.m6115e(c);
        }
        List<byte[]> list = null;
        byte[] bArr = null;
        boolean z = false;
        float f = 1.0f;
        int i8 = -1;
        while (c - i2 < i3) {
            vVar.m6115e(c);
            int c2 = vVar.m6120c();
            int i9 = vVar.m6110i();
            if (i9 == 0 && vVar.m6120c() - i2 == i3) {
                break;
            }
            Assertions.m6342a(i9 > 0, "childAtomSize should be positive");
            int i10 = vVar.m6110i();
            if (i10 == Atom.f14108I) {
                Assertions.m6341b(str == null);
                vVar.m6115e(c2 + 8);
                AvcConfig b = AvcConfig.m6067b(vVar);
                list = b.f16502a;
                cVar.f14214c = b.f16503b;
                if (!z) {
                    f = b.f16506e;
                }
                str = "video/avc";
            } else if (i10 == Atom.f14110J) {
                Assertions.m6341b(str == null);
                vVar.m6115e(c2 + 8);
                HevcConfig a = HevcConfig.m6066a(vVar);
                list = a.f16507a;
                cVar.f14214c = a.f16508b;
                str = "video/hevc";
            } else if (i10 == Atom.f14117M0) {
                Assertions.m6341b(str == null);
                str = i7 == Atom.f14113K0 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
            } else if (i10 == Atom.f14152h) {
                Assertions.m6341b(str == null);
                str = "video/3gpp";
            } else if (i10 == Atom.f14112K) {
                Assertions.m6341b(str == null);
                Pair<String, byte[]> a2 = m8161a(vVar, c2);
                str = (String) a2.first;
                list = Collections.singletonList(a2.second);
            } else if (i10 == Atom.f14157j0) {
                f = m8146d(vVar, c2);
                z = true;
            } else if (i10 == Atom.f14109I0) {
                bArr = m8148c(vVar, c2, i9);
            } else if (i10 == Atom.f14107H0) {
                int u = vVar.m6098u();
                vVar.m6113f(3);
                if (u == 0) {
                    int u2 = vVar.m6098u();
                    if (u2 == 0) {
                        i8 = 0;
                    } else if (u2 == 1) {
                        i8 = 1;
                    } else if (u2 == 2) {
                        i8 = 2;
                    } else if (u2 == 3) {
                        i8 = 3;
                    }
                }
            }
            c += i9;
        }
        if (str != null) {
            cVar.f14213b = Format.m19264a(Integer.toString(i4), str, (String) null, -1, -1, A, A2, -1.0f, list, i5, f, bArr, i8, (ColorInfo) null, drmInitData2);
        }
    }

    /* renamed from: a */
    public static Pair<long[], long[]> m8166a(Atom.C4426a aVar) {
        Atom.C4427b e;
        if (aVar == null || (e = aVar.m8167e(Atom.f14126R)) == null) {
            return Pair.create(null, null);
        }
        ParsableByteArray vVar = e.f14194V0;
        vVar.m6115e(8);
        int c = Atom.m8171c(vVar.m6110i());
        int y = vVar.m6094y();
        long[] jArr = new long[y];
        long[] jArr2 = new long[y];
        for (int i = 0; i < y; i++) {
            jArr[i] = c == 1 ? vVar.m6093z() : vVar.m6096w();
            jArr2[i] = c == 1 ? vVar.m6102q() : vVar.m6110i();
            if (vVar.m6100s() == 1) {
                vVar.m6113f(2);
            } else {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
        }
        return Pair.create(jArr, jArr2);
    }

    /* renamed from: a */
    public static void m8157a(ParsableByteArray vVar, int i, int i2, int i3, int i4, String str, boolean z, DrmInitData drmInitData, C4430c cVar, int i5) throws ParserException {
        int i6;
        int i7;
        int i8;
        String str2;
        int i9;
        int i10;
        int i11 = i2;
        DrmInitData drmInitData2 = drmInitData;
        vVar.m6115e(i11 + 8 + 8);
        if (z) {
            i6 = vVar.m6132A();
            vVar.m6113f(6);
        } else {
            vVar.m6113f(8);
            i6 = 0;
        }
        if (i6 == 0 || i6 == 1) {
            i8 = vVar.m6132A();
            vVar.m6113f(6);
            i7 = vVar.m6097v();
            if (i6 == 1) {
                vVar.m6113f(16);
            }
        } else if (i6 == 2) {
            vVar.m6113f(16);
            i7 = (int) Math.round(vVar.m6112g());
            int y = vVar.m6094y();
            vVar.m6113f(20);
            i8 = y;
        } else {
            return;
        }
        int c = vVar.m6120c();
        int i12 = i;
        if (i12 == Atom.f14141b0) {
            Pair<Integer, TrackEncryptionBox> d = m8145d(vVar, i11, i3);
            if (d != null) {
                i12 = ((Integer) d.first).intValue();
                drmInitData2 = drmInitData2 == null ? null : drmInitData2.m19184a(((TrackEncryptionBox) d.second).f14353b);
                cVar.f14212a[i5] = (TrackEncryptionBox) d.second;
            }
            vVar.m6115e(c);
        }
        String str3 = "audio/raw";
        if (i12 == Atom.f14166o) {
            str2 = "audio/ac3";
        } else if (i12 == Atom.f14170q) {
            str2 = "audio/eac3";
        } else if (i12 == Atom.f14174s) {
            str2 = "audio/vnd.dts";
        } else if (i12 == Atom.f14176t || i12 == Atom.f14178u) {
            str2 = "audio/vnd.dts.hd";
        } else if (i12 == Atom.f14180v) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (i12 == Atom.f14187y0) {
            str2 = "audio/3gpp";
        } else if (i12 == Atom.f14189z0) {
            str2 = "audio/amr-wb";
        } else if (i12 == Atom.f14162m || i12 == Atom.f14164n) {
            str2 = str3;
        } else if (i12 == Atom.f14158k) {
            str2 = "audio/mpeg";
        } else if (i12 == Atom.f14121O0) {
            str2 = "audio/alac";
        } else if (i12 == Atom.f14123P0) {
            str2 = "audio/g711-alaw";
        } else if (i12 == Atom.f14125Q0) {
            str2 = "audio/g711-mlaw";
        } else if (i12 == Atom.f14127R0) {
            str2 = "audio/opus";
        } else {
            str2 = i12 == Atom.f14131T0 ? "audio/flac" : null;
        }
        int i13 = c;
        byte[] bArr = null;
        while (i13 - i11 < i3) {
            vVar.m6115e(i13);
            int i14 = vVar.m6110i();
            Assertions.m6342a(i14 > 0, "childAtomSize should be positive");
            int i15 = vVar.m6110i();
            if (i15 == Atom.f14112K || (z && i15 == Atom.f14160l)) {
                i10 = i14;
                str2 = str2;
                i9 = i13;
                str3 = str3;
                drmInitData2 = drmInitData2;
                int a = i15 == Atom.f14112K ? i9 : m8160a(vVar, i9, i10);
                if (a != -1) {
                    Pair<String, byte[]> a2 = m8161a(vVar, a);
                    str2 = (String) a2.first;
                    bArr = (byte[]) a2.second;
                    if ("audio/mp4a-latm".equals(str2)) {
                        Pair<Integer, Integer> a3 = CodecSpecificDataUtil.m6303a(bArr);
                        i7 = ((Integer) a3.first).intValue();
                        i8 = ((Integer) a3.second).intValue();
                    }
                    i13 = i9 + i10;
                    i11 = i2;
                }
            } else {
                if (i15 == Atom.f14168p) {
                    vVar.m6115e(i13 + 8);
                    cVar.f14213b = Ac3Util.m8683a(vVar, Integer.toString(i4), str, drmInitData2);
                } else if (i15 == Atom.f14172r) {
                    vVar.m6115e(i13 + 8);
                    cVar.f14213b = Ac3Util.m8679b(vVar, Integer.toString(i4), str, drmInitData2);
                } else if (i15 == Atom.f14182w) {
                    str2 = str2;
                    str3 = str3;
                    drmInitData2 = drmInitData2;
                    cVar.f14213b = Format.m19261a(Integer.toString(i4), str2, (String) null, -1, -1, i8, i7, (List<byte[]>) null, drmInitData2, 0, str);
                    i10 = i14;
                    i9 = i13;
                } else {
                    str2 = str2;
                    str3 = str3;
                    drmInitData2 = drmInitData2;
                    if (i15 == Atom.f14121O0) {
                        i10 = i14;
                        byte[] bArr2 = new byte[i10];
                        i9 = i13;
                        vVar.m6115e(i9);
                        vVar.m6123a(bArr2, 0, i10);
                        bArr = bArr2;
                    } else {
                        i10 = i14;
                        i9 = i13;
                        if (i15 == Atom.f14129S0) {
                            int i16 = i10 - 8;
                            byte[] bArr3 = f14202h;
                            byte[] bArr4 = new byte[bArr3.length + i16];
                            System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                            vVar.m6115e(i9 + 8);
                            vVar.m6123a(bArr4, f14202h.length, i16);
                            bArr = bArr4;
                        } else if (i10 == Atom.f14133U0) {
                            int i17 = i10 - 12;
                            byte[] bArr5 = new byte[i17];
                            vVar.m6115e(i9 + 12);
                            vVar.m6123a(bArr5, 0, i17);
                            bArr = bArr5;
                        }
                    }
                }
                i10 = i14;
                str2 = str2;
                i9 = i13;
                str3 = str3;
                drmInitData2 = drmInitData2;
            }
            i13 = i9 + i10;
            i11 = i2;
        }
        int i18 = 2;
        if (cVar.f14213b == null && str2 != null) {
            if (!str3.equals(str2)) {
                i18 = -1;
            }
            cVar.f14213b = Format.m19262a(Integer.toString(i4), str2, (String) null, -1, -1, i8, i7, i18, bArr == null ? null : Collections.singletonList(bArr), drmInitData2, 0, str);
        }
    }

    /* renamed from: a */
    public static int m8160a(ParsableByteArray vVar, int i, int i2) {
        int c = vVar.m6120c();
        while (c - i < i2) {
            vVar.m6115e(c);
            int i3 = vVar.m6110i();
            Assertions.m6342a(i3 > 0, "childAtomSize should be positive");
            if (vVar.m6110i() == Atom.f14112K) {
                return c;
            }
            c += i3;
        }
        return -1;
    }

    /* renamed from: a */
    public static Pair<String, byte[]> m8161a(ParsableByteArray vVar, int i) {
        vVar.m6115e(i + 8 + 4);
        vVar.m6113f(1);
        m8162a(vVar);
        vVar.m6113f(2);
        int u = vVar.m6098u();
        if ((u & 128) != 0) {
            vVar.m6113f(2);
        }
        if ((u & 64) != 0) {
            vVar.m6113f(vVar.m6132A());
        }
        if ((u & 32) != 0) {
            vVar.m6113f(2);
        }
        vVar.m6113f(1);
        m8162a(vVar);
        String a = MimeTypes.m6174a(vVar.m6098u());
        if ("audio/mpeg".equals(a) || "audio/vnd.dts".equals(a) || "audio/vnd.dts.hd".equals(a)) {
            return Pair.create(a, null);
        }
        vVar.m6113f(12);
        vVar.m6113f(1);
        int a2 = m8162a(vVar);
        byte[] bArr = new byte[a2];
        vVar.m6123a(bArr, 0, a2);
        return Pair.create(a, bArr);
    }

    /* renamed from: a */
    public static TrackEncryptionBox m8156a(ParsableByteArray vVar, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            vVar.m6115e(i5);
            int i6 = vVar.m6110i();
            if (vVar.m6110i() == Atom.f14138Z) {
                int c = Atom.m8171c(vVar.m6110i());
                vVar.m6113f(1);
                if (c == 0) {
                    vVar.m6113f(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int u = vVar.m6098u();
                    i4 = (u & 240) >> 4;
                    i3 = u & 15;
                }
                boolean z = vVar.m6098u() == 1;
                int u2 = vVar.m6098u();
                byte[] bArr2 = new byte[16];
                vVar.m6123a(bArr2, 0, bArr2.length);
                if (z && u2 == 0) {
                    int u3 = vVar.m6098u();
                    bArr = new byte[u3];
                    vVar.m6123a(bArr, 0, u3);
                }
                return new TrackEncryptionBox(z, str, u2, bArr2, i4, i3, bArr);
            }
            i5 += i6;
        }
    }

    /* renamed from: a */
    public static int m8162a(ParsableByteArray vVar) {
        int u = vVar.m6098u();
        int i = u & 127;
        while ((u & 128) == 128) {
            u = vVar.m6098u();
            i = (i << 7) | (u & 127);
        }
        return i;
    }

    /* renamed from: a */
    public static boolean m8154a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[C4643i0.m6283a(3, 0, length)] && jArr[C4643i0.m6283a(jArr.length - 3, 0, length)] < j3 && j3 <= j;
    }
}
