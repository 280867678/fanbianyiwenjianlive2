package tencent.p432n5;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.PositionHolder;
import tencent.p120d5.SeekMap;
import tencent.p432n5.TsPayloadReader;
import tencent.p676v1.C5708a;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.n5.h0 */
/* loaded from: classes.dex */
public final class TsExtractor implements Extractor {

    /* renamed from: a */
    public final int f14368a;

    /* renamed from: b */
    public final int f14369b;

    /* renamed from: c */
    public final List<TimestampAdjuster> f14370c;

    /* renamed from: d */
    public final ParsableByteArray f14371d;

    /* renamed from: e */
    public final SparseIntArray f14372e;

    /* renamed from: f */
    public final TsPayloadReader.AbstractC3399c f14373f;

    /* renamed from: g */
    public final SparseArray<TsPayloadReader> f14374g;

    /* renamed from: h */
    public final SparseBooleanArray f14375h;

    /* renamed from: i */
    public final SparseBooleanArray f14376i;

    /* renamed from: j */
    public final TsDurationReader f14377j;

    /* renamed from: k */
    public TsBinarySearchSeeker f14378k;

    /* renamed from: l */
    public ExtractorOutput f14379l;

    /* renamed from: m */
    public int f14380m;

    /* renamed from: n */
    public boolean f14381n;

    /* renamed from: o */
    public boolean f14382o;

    /* renamed from: p */
    public boolean f14383p;

    /* renamed from: q */
    public TsPayloadReader f14384q;

    /* renamed from: r */
    public int f14385r;

    /* renamed from: s */
    public int f14386s;

    /* compiled from: TsExtractor.java */
    /* renamed from: tencent.n5.h0$a */
    /* loaded from: classes.dex */
    public class C3395a implements SectionPayloadReader {

        /* renamed from: a */
        public final ParsableBitArray f14387a = new ParsableBitArray(new byte[4]);

        public C3395a() {
        }

        @Override // tencent.p432n5.SectionPayloadReader
        /* renamed from: b */
        public void mo6837b(TimestampAdjuster l0Var, ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        }

        @Override // tencent.p432n5.SectionPayloadReader
        /* renamed from: c */
        public void mo6836c(ParsableByteArray b0Var) {
            if (b0Var.m711t() == 0 && (b0Var.m711t() & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0) {
                b0Var.m731F(6);
                int a = b0Var.m730a() / 4;
                for (int i = 0; i < a; i++) {
                    b0Var.m727d(this.f14387a, 4);
                    int g = this.f14387a.m745g(16);
                    this.f14387a.m738n(3);
                    if (g == 0) {
                        this.f14387a.m738n(13);
                    } else {
                        int g2 = this.f14387a.m745g(13);
                        if (TsExtractor.this.f14374g.get(g2) == null) {
                            TsExtractor h0Var = TsExtractor.this;
                            h0Var.f14374g.put(g2, new SectionReader(new C3396b(g2)));
                            TsExtractor.this.f14380m++;
                        }
                    }
                }
                TsExtractor h0Var2 = TsExtractor.this;
                if (h0Var2.f14368a != 2) {
                    h0Var2.f14374g.remove(0);
                }
            }
        }
    }

    /* compiled from: TsExtractor.java */
    /* renamed from: tencent.n5.h0$b */
    /* loaded from: classes.dex */
    public class C3396b implements SectionPayloadReader {

        /* renamed from: a */
        public final ParsableBitArray f14388a = new ParsableBitArray(new byte[5]);

        /* renamed from: b */
        public final SparseArray<TsPayloadReader> f14389b = new SparseArray<>();

        /* renamed from: c */
        public final SparseIntArray f14390c = new SparseIntArray();

        /* renamed from: d */
        public final int f14391d;

        public C3396b(int i) {
            this.f14391d = i;
        }

        @Override // tencent.p432n5.SectionPayloadReader
        /* renamed from: b */
        public void mo6837b(TimestampAdjuster l0Var, ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x0159, code lost:
            if (r26.m711t() == r13) goto L49;
         */
        /* JADX WARN: Removed duplicated region for block: B:92:0x0242  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x024f  */
        @Override // tencent.p432n5.SectionPayloadReader
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo6836c(tencent.p774y6.ParsableByteArray r26) {
            /*
                Method dump skipped, instructions count: 782
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p432n5.TsExtractor.C3396b.mo6836c(tencent.y6.b0):void");
        }
    }

    static {
        C3393e eVar = C3393e.f14334a;
    }

    public TsExtractor(int i, TimestampAdjuster l0Var, TsPayloadReader.AbstractC3399c cVar, int i2) {
        Objects.requireNonNull(cVar);
        this.f14373f = cVar;
        this.f14369b = i2;
        this.f14368a = i;
        if (i == 1 || i == 2) {
            this.f14370c = Collections.singletonList(l0Var);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f14370c = arrayList;
            arrayList.add(l0Var);
        }
        this.f14371d = new ParsableByteArray(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f14375h = sparseBooleanArray;
        this.f14376i = new SparseBooleanArray();
        SparseArray<TsPayloadReader> sparseArray = new SparseArray<>();
        this.f14374g = sparseArray;
        this.f14372e = new SparseIntArray();
        this.f14377j = new TsDurationReader(i2);
        this.f14386s = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray<TsPayloadReader> a = cVar.mo6860a();
        int size = a.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f14374g.put(a.keyAt(i3), a.valueAt(i3));
        }
        this.f14374g.put(0, new SectionReader(new C3395a()));
        this.f14384q = null;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        TsBinarySearchSeeker f0Var;
        C5817h0.m2426r(this.f14368a != 2);
        int size = this.f14370c.size();
        for (int i = 0; i < size; i++) {
            TimestampAdjuster l0Var = this.f14370c.get(i);
            if ((l0Var.m655d() == -9223372036854775807L) || !(l0Var.m655d() == 0 || l0Var.m656c() == j2)) {
                l0Var.m654e(j2);
            }
        }
        if (!(j2 == 0 || (f0Var = this.f14378k) == null)) {
            f0Var.m9242e(j2);
        }
        this.f14371d.m736A(0);
        this.f14372e.clear();
        for (int i2 = 0; i2 < this.f14374g.size(); i2++) {
            this.f14374g.valueAt(i2).mo6835a();
        }
        this.f14385r = 0;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f14379l = iVar;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        boolean z;
        byte[] bArr = this.f14371d.f26283a;
        hVar.mo8335r(bArr, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    z = true;
                    break;
                } else if (bArr[(i2 * 188) + i] != 71) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            if (z) {
                hVar.mo8338k(i);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r4v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    public int mo6422h(ExtractorInput hVar, PositionHolder qVar) {
        ?? r4;
        ?? r3;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        long b = hVar.mo8343b();
        int i2 = 1;
        if (this.f14381n) {
            long j = -9223372036854775807L;
            if ((b == -1 || this.f14368a == 2) ? false : true) {
                TsDurationReader g0Var = this.f14377j;
                if (!g0Var.f14359d) {
                    int i3 = this.f14386s;
                    if (i3 <= 0) {
                        g0Var.m6871a(hVar);
                        return 0;
                    } else if (!g0Var.f14361f) {
                        long b2 = hVar.mo8343b();
                        int min = (int) Math.min(g0Var.f14356a, b2);
                        long j2 = b2 - min;
                        if (hVar.mo8333t() != j2) {
                            qVar.f7289a = j2;
                            return i2;
                        }
                        g0Var.f14358c.m736A(min);
                        hVar.mo8339j();
                        hVar.mo8335r(g0Var.f14358c.f26283a, 0, min);
                        ParsableByteArray b0Var = g0Var.f14358c;
                        int i4 = b0Var.f26284b;
                        int i5 = b0Var.f26285c;
                        int i6 = i5 - 188;
                        while (true) {
                            if (i6 < i4) {
                                break;
                            }
                            byte[] bArr = b0Var.f26283a;
                            int i7 = -4;
                            int i8 = 0;
                            while (true) {
                                if (i7 > 4) {
                                    z4 = false;
                                    break;
                                }
                                int i9 = (i7 * 188) + i6;
                                if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                                    i8 = 0;
                                } else {
                                    i8++;
                                    if (i8 == 5) {
                                        z4 = true;
                                        break;
                                    }
                                }
                                i7++;
                            }
                            if (z4) {
                                long t0 = C5708a.m2868t0(b0Var, i6, i3);
                                if (t0 != -9223372036854775807L) {
                                    j = t0;
                                    break;
                                }
                            }
                            i6--;
                        }
                        g0Var.f14363h = j;
                        g0Var.f14361f = true;
                        i2 = 0;
                        return i2;
                    } else if (g0Var.f14363h == -9223372036854775807L) {
                        g0Var.m6871a(hVar);
                        return 0;
                    } else if (!g0Var.f14360e) {
                        int min2 = (int) Math.min(g0Var.f14356a, hVar.mo8343b());
                        long j3 = 0;
                        if (hVar.mo8333t() != j3) {
                            qVar.f7289a = j3;
                            return i2;
                        }
                        g0Var.f14358c.m736A(min2);
                        hVar.mo8339j();
                        hVar.mo8335r(g0Var.f14358c.f26283a, 0, min2);
                        ParsableByteArray b0Var2 = g0Var.f14358c;
                        int i10 = b0Var2.f26284b;
                        int i11 = b0Var2.f26285c;
                        while (true) {
                            if (i10 >= i11) {
                                break;
                            }
                            if (b0Var2.f26283a[i10] == 71) {
                                long t02 = C5708a.m2868t0(b0Var2, i10, i3);
                                if (t02 != -9223372036854775807L) {
                                    j = t02;
                                    break;
                                }
                            }
                            i10++;
                        }
                        g0Var.f14362g = j;
                        g0Var.f14360e = true;
                        i2 = 0;
                        return i2;
                    } else {
                        long j4 = g0Var.f14362g;
                        if (j4 == -9223372036854775807L) {
                            g0Var.m6871a(hVar);
                            return 0;
                        }
                        g0Var.f14364i = g0Var.f14357b.m657b(g0Var.f14363h) - g0Var.f14357b.m657b(j4);
                        g0Var.m6871a(hVar);
                        return 0;
                    }
                }
            }
            if (!this.f14382o) {
                this.f14382o = true;
                TsDurationReader g0Var2 = this.f14377j;
                long j5 = g0Var2.f14364i;
                if (j5 != -9223372036854775807L) {
                    TsBinarySearchSeeker f0Var = new TsBinarySearchSeeker(g0Var2.f14357b, j5, b, this.f14386s, this.f14369b);
                    this.f14378k = f0Var;
                    this.f14379l.mo333a(f0Var.f7218a);
                } else {
                    this.f14379l.mo333a(new SeekMap.C1491b(j5, 0L));
                }
            }
            if (this.f14383p) {
                z3 = false;
                this.f14383p = false;
                mo6425a(0L, 0L);
                if (hVar.mo8333t() != 0) {
                    qVar.f7289a = 0L;
                    return 1;
                }
            } else {
                z3 = false;
            }
            r4 = 1;
            r4 = 1;
            TsBinarySearchSeeker f0Var2 = this.f14378k;
            r3 = z3;
            if (f0Var2 != null) {
                r3 = z3;
                if (f0Var2.m9245b()) {
                    return this.f14378k.m9246a(hVar, qVar);
                }
            }
        } else {
            r3 = 0;
            r4 = 1;
        }
        ParsableByteArray b0Var3 = this.f14371d;
        byte[] bArr2 = b0Var3.f26283a;
        if (9400 - b0Var3.f26284b < 188) {
            int a = b0Var3.m730a();
            if (a > 0) {
                System.arraycopy(bArr2, this.f14371d.f26284b, bArr2, r3, a);
            }
            this.f14371d.m734C(bArr2, a);
        }
        while (true) {
            if (this.f14371d.m730a() >= 188) {
                boolean z5 = r4 == true ? 1 : 0;
                boolean z6 = r4 == true ? 1 : 0;
                boolean z7 = r4 == true ? 1 : 0;
                z = z5;
                break;
            }
            int i12 = this.f14371d.f26285c;
            int c = hVar.mo225c(bArr2, i12, 9400 - i12);
            if (c == -1) {
                z = r3;
                break;
            }
            this.f14371d.m733D(i12 + c);
        }
        if (!z) {
            return -1;
        }
        ParsableByteArray b0Var4 = this.f14371d;
        int i13 = b0Var4.f26284b;
        int i14 = b0Var4.f26285c;
        byte[] bArr3 = b0Var4.f26283a;
        int i15 = i13;
        while (i15 < i14 && bArr3[i15] != 71) {
            i15++;
        }
        this.f14371d.m732E(i15);
        int i16 = i15 + 188;
        if (i16 > i14) {
            int i17 = (i15 - i13) + this.f14385r;
            this.f14385r = i17;
            i = 2;
            if (this.f14368a == 2 && i17 > 376) {
                throw new ParserException("Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            i = 2;
            this.f14385r = r3;
        }
        ParsableByteArray b0Var5 = this.f14371d;
        int i18 = b0Var5.f26285c;
        if (i16 > i18) {
            return r3;
        }
        int f = b0Var5.m725f();
        if ((8388608 & f) != 0) {
            this.f14371d.m732E(i16);
            return r3;
        }
        int i19 = ((4194304 & f) != 0 ? r4 : r3) | 0;
        int i20 = (2096896 & f) >> 8;
        boolean z8 = (f & 32) != 0 ? r4 : r3;
        TsPayloadReader i0Var = (f & 16) != 0 ? r4 : r3 ? this.f14374g.get(i20) : null;
        if (i0Var == null) {
            this.f14371d.m732E(i16);
            return r3;
        }
        if (this.f14368a != i) {
            int i21 = f & 15;
            int i22 = this.f14372e.get(i20, i21 - 1);
            this.f14372e.put(i20, i21);
            if (i22 == i21) {
                this.f14371d.m732E(i16);
                return r3;
            } else if (i21 != ((i22 + r4) & 15)) {
                i0Var.mo6835a();
            }
        }
        if (z8) {
            int t = this.f14371d.m711t();
            i19 |= (this.f14371d.m711t() & 64) != 0 ? i : r3;
            ParsableByteArray b0Var6 = this.f14371d;
            int i23 = r4 == true ? 1 : 0;
            int i24 = r4 == true ? 1 : 0;
            int i25 = r4 == true ? 1 : 0;
            b0Var6.m731F(t - i23);
        }
        boolean z9 = this.f14381n;
        if (this.f14368a == i || z9 || !this.f14376i.get(i20, r3)) {
            z2 = r4;
        } else {
            boolean z10 = r3 == true ? 1 : 0;
            boolean z11 = r3 == true ? 1 : 0;
            boolean z12 = r3 == true ? 1 : 0;
            boolean z13 = r3 == true ? 1 : 0;
            z2 = z10;
        }
        if (z2) {
            this.f14371d.m733D(i16);
            i0Var.mo6833c(this.f14371d, i19);
            this.f14371d.m733D(i18);
        }
        if (this.f14368a != i && !z9 && this.f14381n && b != -1) {
            this.f14383p = r4;
        }
        this.f14371d.m732E(i16);
        int i26 = r3 == true ? 1 : 0;
        int i27 = r3 == true ? 1 : 0;
        int i28 = r3 == true ? 1 : 0;
        int i29 = r3 == true ? 1 : 0;
        return i26;
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}
