package p067e.p170j.p171a.p172a.p179m0.p187y;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.ArrayList;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.CodecSpecificDataUtil;
import p067e.p170j.p171a.p172a.p219w0.NalUnitUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableNalUnitBitArray;

/* renamed from: e.j.a.a.m0.y.n */
/* loaded from: classes.dex */
public final class H264Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final SeiReader f14622a;

    /* renamed from: b */
    public final boolean f14623b;

    /* renamed from: c */
    public final boolean f14624c;

    /* renamed from: g */
    public long f14628g;

    /* renamed from: i */
    public String f14630i;

    /* renamed from: j */
    public TrackOutput f14631j;

    /* renamed from: k */
    public C4466b f14632k;

    /* renamed from: l */
    public boolean f14633l;

    /* renamed from: m */
    public long f14634m;

    /* renamed from: n */
    public boolean f14635n;

    /* renamed from: h */
    public final boolean[] f14629h = new boolean[3];

    /* renamed from: d */
    public final NalUnitTargetBuffer f14625d = new NalUnitTargetBuffer(7, 128);

    /* renamed from: e */
    public final NalUnitTargetBuffer f14626e = new NalUnitTargetBuffer(8, 128);

    /* renamed from: f */
    public final NalUnitTargetBuffer f14627f = new NalUnitTargetBuffer(6, 128);

    /* renamed from: o */
    public final ParsableByteArray f14636o = new ParsableByteArray();

    /* compiled from: H264Reader.java */
    /* renamed from: e.j.a.a.m0.y.n$b */
    /* loaded from: classes.dex */
    public static final class C4466b {

        /* renamed from: a */
        public final TrackOutput f14637a;

        /* renamed from: b */
        public final boolean f14638b;

        /* renamed from: c */
        public final boolean f14639c;

        /* renamed from: h */
        public int f14644h;

        /* renamed from: i */
        public int f14645i;

        /* renamed from: j */
        public long f14646j;

        /* renamed from: k */
        public boolean f14647k;

        /* renamed from: l */
        public long f14648l;

        /* renamed from: o */
        public boolean f14651o;

        /* renamed from: p */
        public long f14652p;

        /* renamed from: q */
        public long f14653q;

        /* renamed from: r */
        public boolean f14654r;

        /* renamed from: d */
        public final SparseArray<NalUnitUtil.C4649b> f14640d = new SparseArray<>();

        /* renamed from: e */
        public final SparseArray<NalUnitUtil.C4648a> f14641e = new SparseArray<>();

        /* renamed from: m */
        public C4467a f14649m = new C4467a();

        /* renamed from: n */
        public C4467a f14650n = new C4467a();

        /* renamed from: g */
        public byte[] f14643g = new byte[128];

        /* renamed from: f */
        public final ParsableNalUnitBitArray f14642f = new ParsableNalUnitBitArray(this.f14643g, 0, 0);

        /* compiled from: H264Reader.java */
        /* renamed from: e.j.a.a.m0.y.n$b$a */
        /* loaded from: classes.dex */
        public static final class C4467a {

            /* renamed from: a */
            public boolean f14655a;

            /* renamed from: b */
            public boolean f14656b;

            /* renamed from: c */
            public NalUnitUtil.C4649b f14657c;

            /* renamed from: d */
            public int f14658d;

            /* renamed from: e */
            public int f14659e;

            /* renamed from: f */
            public int f14660f;

            /* renamed from: g */
            public int f14661g;

            /* renamed from: h */
            public boolean f14662h;

            /* renamed from: i */
            public boolean f14663i;

            /* renamed from: j */
            public boolean f14664j;

            /* renamed from: k */
            public boolean f14665k;

            /* renamed from: l */
            public int f14666l;

            /* renamed from: m */
            public int f14667m;

            /* renamed from: n */
            public int f14668n;

            /* renamed from: o */
            public int f14669o;

            /* renamed from: p */
            public int f14670p;

            public C4467a() {
            }

            /* renamed from: b */
            public boolean m7875b() {
                int i;
                return this.f14656b && ((i = this.f14659e) == 7 || i == 2);
            }

            /* renamed from: a */
            public void m7880a() {
                this.f14656b = false;
                this.f14655a = false;
            }

            /* renamed from: a */
            public void m7879a(int i) {
                this.f14659e = i;
                this.f14656b = true;
            }

            /* renamed from: a */
            public void m7876a(NalUnitUtil.C4649b bVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.f14657c = bVar;
                this.f14658d = i;
                this.f14659e = i2;
                this.f14660f = i3;
                this.f14661g = i4;
                this.f14662h = z;
                this.f14663i = z2;
                this.f14664j = z3;
                this.f14665k = z4;
                this.f14666l = i5;
                this.f14667m = i6;
                this.f14668n = i7;
                this.f14669o = i8;
                this.f14670p = i9;
                this.f14655a = true;
                this.f14656b = true;
            }

            /* renamed from: a */
            public final boolean m7878a(C4467a aVar) {
                boolean z;
                boolean z2;
                if (this.f14655a) {
                    if (!aVar.f14655a || this.f14660f != aVar.f14660f || this.f14661g != aVar.f14661g || this.f14662h != aVar.f14662h) {
                        return true;
                    }
                    if (this.f14663i && aVar.f14663i && this.f14664j != aVar.f14664j) {
                        return true;
                    }
                    int i = this.f14658d;
                    int i2 = aVar.f14658d;
                    if (i != i2 && (i == 0 || i2 == 0)) {
                        return true;
                    }
                    if (this.f14657c.f16467k == 0 && aVar.f14657c.f16467k == 0 && (this.f14667m != aVar.f14667m || this.f14668n != aVar.f14668n)) {
                        return true;
                    }
                    if ((this.f14657c.f16467k == 1 && aVar.f14657c.f16467k == 1 && (this.f14669o != aVar.f14669o || this.f14670p != aVar.f14670p)) || (z = this.f14665k) != (z2 = aVar.f14665k)) {
                        return true;
                    }
                    if (z && z2 && this.f14666l != aVar.f14666l) {
                        return true;
                    }
                }
                return false;
            }
        }

        public C4466b(TrackOutput qVar, boolean z, boolean z2) {
            this.f14637a = qVar;
            this.f14638b = z;
            this.f14639c = z2;
            m7881b();
        }

        /* renamed from: a */
        public boolean m7888a() {
            return this.f14639c;
        }

        /* renamed from: b */
        public void m7881b() {
            this.f14647k = false;
            this.f14651o = false;
            this.f14650n.m7880a();
        }

        /* renamed from: a */
        public void m7883a(NalUnitUtil.C4649b bVar) {
            this.f14640d.append(bVar.f16460d, bVar);
        }

        /* renamed from: a */
        public void m7884a(NalUnitUtil.C4648a aVar) {
            this.f14641e.append(aVar.f16454a, aVar);
        }

        /* renamed from: a */
        public void m7886a(long j, int i, long j2) {
            this.f14645i = i;
            this.f14648l = j2;
            this.f14646j = j;
            if (!this.f14638b || this.f14645i != 1) {
                if (this.f14639c) {
                    int i2 = this.f14645i;
                    if (!(i2 == 5 || i2 == 1 || i2 == 2)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            C4467a aVar = this.f14649m;
            this.f14649m = this.f14650n;
            this.f14650n = aVar;
            this.f14650n.m7880a();
            this.f14644h = 0;
            this.f14647k = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0108  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x011a  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0120  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0150  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m7882a(byte[] bArr, int i, int i2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            if (this.f14647k) {
                int i9 = i2 - i;
                byte[] bArr2 = this.f14643g;
                int length = bArr2.length;
                int i10 = this.f14644h;
                if (length < i10 + i9) {
                    this.f14643g = Arrays.copyOf(bArr2, (i10 + i9) * 2);
                }
                System.arraycopy(bArr, i, this.f14643g, this.f14644h, i9);
                this.f14644h += i9;
                this.f14642f.m6090a(this.f14643g, 0, this.f14644h);
                if (this.f14642f.m6091a(8)) {
                    this.f14642f.m6081g();
                    int b = this.f14642f.m6088b(2);
                    this.f14642f.m6084d(5);
                    if (this.f14642f.m6089b()) {
                        this.f14642f.m6082f();
                        if (this.f14642f.m6089b()) {
                            int f = this.f14642f.m6082f();
                            if (!this.f14639c) {
                                this.f14647k = false;
                                this.f14650n.m7879a(f);
                            } else if (this.f14642f.m6089b()) {
                                int f2 = this.f14642f.m6082f();
                                if (this.f14641e.indexOfKey(f2) < 0) {
                                    this.f14647k = false;
                                    return;
                                }
                                NalUnitUtil.C4648a aVar = this.f14641e.get(f2);
                                NalUnitUtil.C4649b bVar = this.f14640d.get(aVar.f16455b);
                                if (bVar.f16464h) {
                                    if (this.f14642f.m6091a(2)) {
                                        this.f14642f.m6084d(2);
                                    } else {
                                        return;
                                    }
                                }
                                if (this.f14642f.m6091a(bVar.f16466j)) {
                                    int b2 = this.f14642f.m6088b(bVar.f16466j);
                                    if (bVar.f16465i) {
                                        z3 = false;
                                    } else if (this.f14642f.m6091a(1)) {
                                        boolean c = this.f14642f.m6087c();
                                        if (!c) {
                                            z3 = c;
                                        } else if (this.f14642f.m6091a(1)) {
                                            z = this.f14642f.m6087c();
                                            z3 = c;
                                            z2 = true;
                                            z4 = this.f14645i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (this.f14642f.m6089b()) {
                                                i3 = this.f14642f.m6082f();
                                            } else {
                                                return;
                                            }
                                            i4 = bVar.f16467k;
                                            if (i4 != 0) {
                                                if (this.f14642f.m6091a(bVar.f16468l)) {
                                                    int b3 = this.f14642f.m6088b(bVar.f16468l);
                                                    if (!aVar.f16456c || z3) {
                                                        i8 = b3;
                                                    } else if (this.f14642f.m6089b()) {
                                                        i7 = this.f14642f.m6083e();
                                                        i8 = b3;
                                                        i6 = 0;
                                                        i5 = 0;
                                                        this.f14650n.m7876a(bVar, b, f, b2, f2, z3, z2, z, z4, i3, i8, i7, i6, i5);
                                                        this.f14647k = false;
                                                    } else {
                                                        return;
                                                    }
                                                } else {
                                                    return;
                                                }
                                            } else if (i4 != 1 || bVar.f16469m) {
                                                i8 = 0;
                                            } else if (this.f14642f.m6089b()) {
                                                int e = this.f14642f.m6083e();
                                                if (!aVar.f16456c || z3) {
                                                    i6 = e;
                                                    i8 = 0;
                                                    i7 = 0;
                                                    i5 = 0;
                                                    this.f14650n.m7876a(bVar, b, f, b2, f2, z3, z2, z, z4, i3, i8, i7, i6, i5);
                                                    this.f14647k = false;
                                                } else if (this.f14642f.m6089b()) {
                                                    i5 = this.f14642f.m6083e();
                                                    i6 = e;
                                                    i8 = 0;
                                                    i7 = 0;
                                                    this.f14650n.m7876a(bVar, b, f, b2, f2, z3, z2, z, z4, i3, i8, i7, i6, i5);
                                                    this.f14647k = false;
                                                } else {
                                                    return;
                                                }
                                            } else {
                                                return;
                                            }
                                            i7 = 0;
                                            i6 = 0;
                                            i5 = 0;
                                            this.f14650n.m7876a(bVar, b, f, b2, f2, z3, z2, z, z4, i3, i8, i7, i6, i5);
                                            this.f14647k = false;
                                        } else {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                    z2 = false;
                                    z = false;
                                    if (this.f14645i != 5) {
                                    }
                                    if (z4) {
                                    }
                                    i4 = bVar.f16467k;
                                    if (i4 != 0) {
                                    }
                                    i7 = 0;
                                    i6 = 0;
                                    i5 = 0;
                                    this.f14650n.m7876a(bVar, b, f, b2, f2, z3, z2, z, z4, i3, i8, i7, i6, i5);
                                    this.f14647k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        public boolean m7885a(long j, int i, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.f14645i == 9 || (this.f14639c && this.f14650n.m7878a(this.f14649m))) {
                if (z && this.f14651o) {
                    m7887a(i + ((int) (j - this.f14646j)));
                }
                this.f14652p = this.f14646j;
                this.f14653q = this.f14648l;
                this.f14654r = false;
                this.f14651o = true;
            }
            if (this.f14638b) {
                z2 = this.f14650n.m7875b();
            }
            boolean z4 = this.f14654r;
            int i2 = this.f14645i;
            if (i2 == 5 || (z2 && i2 == 1)) {
                z3 = true;
            }
            this.f14654r = z4 | z3;
            return this.f14654r;
        }

        /* renamed from: a */
        public final void m7887a(int i) {
            boolean z = this.f14654r;
            this.f14637a.mo7426a(this.f14653q, z ? 1 : 0, (int) (this.f14646j - this.f14652p), i, null);
        }
    }

    public H264Reader(SeiReader zVar, boolean z, boolean z2) {
        this.f14622a = zVar;
        this.f14623b = z;
        this.f14624c = z2;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7855a() {
        NalUnitUtil.m6155a(this.f14629h);
        this.f14625d.m7844b();
        this.f14626e.m7844b();
        this.f14627f.m7844b();
        this.f14632k.m7881b();
        this.f14628g = 0L;
        this.f14635n = false;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: b */
    public void mo7851b() {
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7853a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        dVar.m7940a();
        this.f14630i = dVar.m7939b();
        this.f14631j = iVar.mo7098a(dVar.m7938c(), 2);
        this.f14632k = new C4466b(this.f14631j, this.f14623b, this.f14624c);
        this.f14622a.m7807a(iVar, dVar);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7854a(long j, int i) {
        this.f14634m = j;
        this.f14635n |= (i & 2) != 0;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7852a(ParsableByteArray vVar) {
        int c = vVar.m6120c();
        int d = vVar.m6118d();
        byte[] bArr = vVar.f16474a;
        this.f14628g += vVar.m6129a();
        this.f14631j.mo7421a(vVar, vVar.m6129a());
        while (true) {
            int a = NalUnitUtil.m6156a(bArr, c, d, this.f14629h);
            if (a == d) {
                m7889a(bArr, c, d);
                return;
            }
            int b = NalUnitUtil.m6154b(bArr, a);
            int i = a - c;
            if (i > 0) {
                m7889a(bArr, c, a);
            }
            int i2 = d - a;
            long j = this.f14628g - i2;
            m7891a(j, i2, i < 0 ? -i : 0, this.f14634m);
            m7890a(j, b, this.f14634m);
            c = a + 3;
        }
    }

    /* renamed from: a */
    public final void m7890a(long j, int i, long j2) {
        if (!this.f14633l || this.f14632k.m7888a()) {
            this.f14625d.m7843b(i);
            this.f14626e.m7843b(i);
        }
        this.f14627f.m7843b(i);
        this.f14632k.m7886a(j, i, j2);
    }

    /* renamed from: a */
    public final void m7889a(byte[] bArr, int i, int i2) {
        if (!this.f14633l || this.f14632k.m7888a()) {
            this.f14625d.m7845a(bArr, i, i2);
            this.f14626e.m7845a(bArr, i, i2);
        }
        this.f14627f.m7845a(bArr, i, i2);
        this.f14632k.m7882a(bArr, i, i2);
    }

    /* renamed from: a */
    public final void m7891a(long j, int i, int i2, long j2) {
        if (!this.f14633l || this.f14632k.m7888a()) {
            this.f14625d.m7846a(i2);
            this.f14626e.m7846a(i2);
            if (!this.f14633l) {
                if (this.f14625d.m7847a() && this.f14626e.m7847a()) {
                    ArrayList arrayList = new ArrayList();
                    NalUnitTargetBuffer sVar = this.f14625d;
                    arrayList.add(Arrays.copyOf(sVar.f14739d, sVar.f14740e));
                    NalUnitTargetBuffer sVar2 = this.f14626e;
                    arrayList.add(Arrays.copyOf(sVar2.f14739d, sVar2.f14740e));
                    NalUnitTargetBuffer sVar3 = this.f14625d;
                    NalUnitUtil.C4649b c = NalUnitUtil.m6151c(sVar3.f14739d, 3, sVar3.f14740e);
                    NalUnitTargetBuffer sVar4 = this.f14626e;
                    NalUnitUtil.C4648a b = NalUnitUtil.m6153b(sVar4.f14739d, 3, sVar4.f14740e);
                    this.f14631j.mo7242a(Format.m19265a(this.f14630i, "video/avc", CodecSpecificDataUtil.m6300b(c.f16457a, c.f16458b, c.f16459c), -1, -1, c.f16461e, c.f16462f, -1.0f, arrayList, -1, c.f16463g, (DrmInitData) null));
                    this.f14633l = true;
                    this.f14632k.m7883a(c);
                    this.f14632k.m7884a(b);
                    this.f14625d.m7844b();
                    this.f14626e.m7844b();
                }
            } else if (this.f14625d.m7847a()) {
                NalUnitTargetBuffer sVar5 = this.f14625d;
                this.f14632k.m7883a(NalUnitUtil.m6151c(sVar5.f14739d, 3, sVar5.f14740e));
                this.f14625d.m7844b();
            } else if (this.f14626e.m7847a()) {
                NalUnitTargetBuffer sVar6 = this.f14626e;
                this.f14632k.m7884a(NalUnitUtil.m6153b(sVar6.f14739d, 3, sVar6.f14740e));
                this.f14626e.m7844b();
            }
        }
        if (this.f14627f.m7846a(i2)) {
            NalUnitTargetBuffer sVar7 = this.f14627f;
            this.f14636o.m6124a(this.f14627f.f14739d, NalUnitUtil.m6152c(sVar7.f14739d, sVar7.f14740e));
            this.f14636o.m6115e(4);
            this.f14622a.m7808a(j2, this.f14636o);
        }
        if (this.f14632k.m7885a(j, i, this.f14633l, this.f14635n)) {
            this.f14635n = false;
        }
    }
}
