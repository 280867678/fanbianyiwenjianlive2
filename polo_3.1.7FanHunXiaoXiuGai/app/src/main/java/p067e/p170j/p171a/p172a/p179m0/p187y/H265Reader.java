package p067e.p170j.p171a.p172a.p179m0.p187y;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.Collections;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.NalUnitUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableNalUnitBitArray;

/* renamed from: e.j.a.a.m0.y.o */
/* loaded from: classes.dex */
public final class H265Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final SeiReader f14671a;

    /* renamed from: b */
    public String f14672b;

    /* renamed from: c */
    public TrackOutput f14673c;

    /* renamed from: d */
    public C4468a f14674d;

    /* renamed from: e */
    public boolean f14675e;

    /* renamed from: l */
    public long f14682l;

    /* renamed from: m */
    public long f14683m;

    /* renamed from: f */
    public final boolean[] f14676f = new boolean[3];

    /* renamed from: g */
    public final NalUnitTargetBuffer f14677g = new NalUnitTargetBuffer(32, 128);

    /* renamed from: h */
    public final NalUnitTargetBuffer f14678h = new NalUnitTargetBuffer(33, 128);

    /* renamed from: i */
    public final NalUnitTargetBuffer f14679i = new NalUnitTargetBuffer(34, 128);

    /* renamed from: j */
    public final NalUnitTargetBuffer f14680j = new NalUnitTargetBuffer(39, 128);

    /* renamed from: k */
    public final NalUnitTargetBuffer f14681k = new NalUnitTargetBuffer(40, 128);

    /* renamed from: n */
    public final ParsableByteArray f14684n = new ParsableByteArray();

    public H265Reader(SeiReader zVar) {
        this.f14671a = zVar;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7855a() {
        NalUnitUtil.m6155a(this.f14676f);
        this.f14677g.m7844b();
        this.f14678h.m7844b();
        this.f14679i.m7844b();
        this.f14680j.m7844b();
        this.f14681k.m7844b();
        this.f14674d.m7868a();
        this.f14682l = 0L;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: b */
    public void mo7851b() {
    }

    /* renamed from: b */
    public final void m7870b(long j, int i, int i2, long j2) {
        if (this.f14675e) {
            this.f14674d.m7865a(j, i, i2, j2);
        } else {
            this.f14677g.m7843b(i2);
            this.f14678h.m7843b(i2);
            this.f14679i.m7843b(i2);
        }
        this.f14680j.m7843b(i2);
        this.f14681k.m7843b(i2);
    }

    /* compiled from: H265Reader.java */
    /* renamed from: e.j.a.a.m0.y.o$a */
    /* loaded from: classes.dex */
    public static final class C4468a {

        /* renamed from: a */
        public final TrackOutput f14685a;

        /* renamed from: b */
        public long f14686b;

        /* renamed from: c */
        public boolean f14687c;

        /* renamed from: d */
        public int f14688d;

        /* renamed from: e */
        public long f14689e;

        /* renamed from: f */
        public boolean f14690f;

        /* renamed from: g */
        public boolean f14691g;

        /* renamed from: h */
        public boolean f14692h;

        /* renamed from: i */
        public boolean f14693i;

        /* renamed from: j */
        public boolean f14694j;

        /* renamed from: k */
        public long f14695k;

        /* renamed from: l */
        public long f14696l;

        /* renamed from: m */
        public boolean f14697m;

        public C4468a(TrackOutput qVar) {
            this.f14685a = qVar;
        }

        /* renamed from: a */
        public void m7868a() {
            this.f14690f = false;
            this.f14691g = false;
            this.f14692h = false;
            this.f14693i = false;
            this.f14694j = false;
        }

        /* renamed from: a */
        public void m7865a(long j, int i, int i2, long j2) {
            this.f14691g = false;
            this.f14692h = false;
            this.f14689e = j2;
            this.f14688d = 0;
            this.f14686b = j;
            boolean z = true;
            if (i2 >= 32) {
                if (!this.f14694j && this.f14693i) {
                    m7867a(i);
                    this.f14693i = false;
                }
                if (i2 <= 34) {
                    this.f14692h = !this.f14694j;
                    this.f14694j = true;
                }
            }
            this.f14687c = i2 >= 16 && i2 <= 21;
            if (!this.f14687c && i2 > 9) {
                z = false;
            }
            this.f14690f = z;
        }

        /* renamed from: a */
        public void m7864a(byte[] bArr, int i, int i2) {
            if (this.f14690f) {
                int i3 = this.f14688d;
                int i4 = (i + 2) - i3;
                if (i4 < i2) {
                    this.f14691g = (bArr[i4] & 128) != 0;
                    this.f14690f = false;
                    return;
                }
                this.f14688d = i3 + (i2 - i);
            }
        }

        /* renamed from: a */
        public void m7866a(long j, int i) {
            if (this.f14694j && this.f14691g) {
                this.f14697m = this.f14687c;
                this.f14694j = false;
            } else if (this.f14692h || this.f14691g) {
                if (this.f14693i) {
                    m7867a(i + ((int) (j - this.f14686b)));
                }
                this.f14695k = this.f14686b;
                this.f14696l = this.f14689e;
                this.f14693i = true;
                this.f14697m = this.f14687c;
            }
        }

        /* renamed from: a */
        public final void m7867a(int i) {
            boolean z = this.f14697m;
            this.f14685a.mo7426a(this.f14696l, z ? 1 : 0, (int) (this.f14686b - this.f14695k), i, null);
        }
    }

    /* renamed from: b */
    public static void m7869b(ParsableNalUnitBitArray wVar) {
        int f = wVar.m6082f();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < f; i2++) {
            if (i2 != 0) {
                z = wVar.m6087c();
            }
            if (z) {
                wVar.m6081g();
                wVar.m6082f();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (wVar.m6087c()) {
                        wVar.m6081g();
                    }
                }
            } else {
                int f2 = wVar.m6082f();
                int f3 = wVar.m6082f();
                i = f2 + f3;
                for (int i4 = 0; i4 < f2; i4++) {
                    wVar.m6082f();
                    wVar.m6081g();
                }
                for (int i5 = 0; i5 < f3; i5++) {
                    wVar.m6082f();
                    wVar.m6081g();
                }
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7853a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        dVar.m7940a();
        this.f14672b = dVar.m7939b();
        this.f14673c = iVar.mo7098a(dVar.m7938c(), 2);
        this.f14674d = new C4468a(this.f14673c);
        this.f14671a.m7807a(iVar, dVar);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7854a(long j, int i) {
        this.f14683m = j;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7852a(ParsableByteArray vVar) {
        while (vVar.m6129a() > 0) {
            int c = vVar.m6120c();
            int d = vVar.m6118d();
            byte[] bArr = vVar.f16474a;
            this.f14682l += vVar.m6129a();
            this.f14673c.mo7421a(vVar, vVar.m6129a());
            while (c < d) {
                int a = NalUnitUtil.m6156a(bArr, c, d, this.f14676f);
                if (a == d) {
                    m7871a(bArr, c, d);
                    return;
                }
                int a2 = NalUnitUtil.m6158a(bArr, a);
                int i = a - c;
                if (i > 0) {
                    m7871a(bArr, c, a);
                }
                int i2 = d - a;
                long j = this.f14682l - i2;
                m7874a(j, i2, i < 0 ? -i : 0, this.f14683m);
                m7870b(j, i2, a2, this.f14683m);
                c = a + 3;
            }
        }
    }

    /* renamed from: a */
    public final void m7871a(byte[] bArr, int i, int i2) {
        if (this.f14675e) {
            this.f14674d.m7864a(bArr, i, i2);
        } else {
            this.f14677g.m7845a(bArr, i, i2);
            this.f14678h.m7845a(bArr, i, i2);
            this.f14679i.m7845a(bArr, i, i2);
        }
        this.f14680j.m7845a(bArr, i, i2);
        this.f14681k.m7845a(bArr, i, i2);
    }

    /* renamed from: a */
    public final void m7874a(long j, int i, int i2, long j2) {
        if (this.f14675e) {
            this.f14674d.m7866a(j, i);
        } else {
            this.f14677g.m7846a(i2);
            this.f14678h.m7846a(i2);
            this.f14679i.m7846a(i2);
            if (this.f14677g.m7847a() && this.f14678h.m7847a() && this.f14679i.m7847a()) {
                this.f14673c.mo7242a(m7872a(this.f14672b, this.f14677g, this.f14678h, this.f14679i));
                this.f14675e = true;
            }
        }
        if (this.f14680j.m7846a(i2)) {
            NalUnitTargetBuffer sVar = this.f14680j;
            this.f14684n.m6124a(this.f14680j.f14739d, NalUnitUtil.m6152c(sVar.f14739d, sVar.f14740e));
            this.f14684n.m6113f(5);
            this.f14671a.m7808a(j2, this.f14684n);
        }
        if (this.f14681k.m7846a(i2)) {
            NalUnitTargetBuffer sVar2 = this.f14681k;
            this.f14684n.m6124a(this.f14681k.f14739d, NalUnitUtil.m6152c(sVar2.f14739d, sVar2.f14740e));
            this.f14684n.m6113f(5);
            this.f14671a.m7808a(j2, this.f14684n);
        }
    }

    /* renamed from: a */
    public static Format m7872a(String str, NalUnitTargetBuffer sVar, NalUnitTargetBuffer sVar2, NalUnitTargetBuffer sVar3) {
        int i = sVar.f14740e;
        byte[] bArr = new byte[sVar2.f14740e + i + sVar3.f14740e];
        System.arraycopy(sVar.f14739d, 0, bArr, 0, i);
        System.arraycopy(sVar2.f14739d, 0, bArr, sVar.f14740e, sVar2.f14740e);
        System.arraycopy(sVar3.f14739d, 0, bArr, sVar.f14740e + sVar2.f14740e, sVar3.f14740e);
        ParsableNalUnitBitArray wVar = new ParsableNalUnitBitArray(sVar2.f14739d, 0, sVar2.f14740e);
        wVar.m6084d(44);
        int b = wVar.m6088b(3);
        wVar.m6081g();
        wVar.m6084d(88);
        wVar.m6084d(8);
        int i2 = 0;
        for (int i3 = 0; i3 < b; i3++) {
            if (wVar.m6087c()) {
                i2 += 89;
            }
            if (wVar.m6087c()) {
                i2 += 8;
            }
        }
        wVar.m6084d(i2);
        if (b > 0) {
            wVar.m6084d((8 - b) * 2);
        }
        wVar.m6082f();
        int f = wVar.m6082f();
        if (f == 3) {
            wVar.m6081g();
        }
        int f2 = wVar.m6082f();
        int f3 = wVar.m6082f();
        if (wVar.m6087c()) {
            int f4 = wVar.m6082f();
            int f5 = wVar.m6082f();
            int f6 = wVar.m6082f();
            int f7 = wVar.m6082f();
            f2 -= ((f == 1 || f == 2) ? 2 : 1) * (f4 + f5);
            f3 -= (f == 1 ? 2 : 1) * (f6 + f7);
        }
        wVar.m6082f();
        wVar.m6082f();
        int f8 = wVar.m6082f();
        for (int i4 = wVar.m6087c() ? 0 : b; i4 <= b; i4++) {
            wVar.m6082f();
            wVar.m6082f();
            wVar.m6082f();
        }
        wVar.m6082f();
        wVar.m6082f();
        wVar.m6082f();
        wVar.m6082f();
        wVar.m6082f();
        wVar.m6082f();
        if (wVar.m6087c() && wVar.m6087c()) {
            m7873a(wVar);
        }
        wVar.m6084d(2);
        if (wVar.m6087c()) {
            wVar.m6084d(8);
            wVar.m6082f();
            wVar.m6082f();
            wVar.m6081g();
        }
        m7869b(wVar);
        if (wVar.m6087c()) {
            for (int i5 = 0; i5 < wVar.m6082f(); i5++) {
                wVar.m6084d(f8 + 4 + 1);
            }
        }
        wVar.m6084d(2);
        float f9 = 1.0f;
        if (wVar.m6087c() && wVar.m6087c()) {
            int b2 = wVar.m6088b(8);
            if (b2 == 255) {
                int b3 = wVar.m6088b(16);
                int b4 = wVar.m6088b(16);
                if (!(b3 == 0 || b4 == 0)) {
                    f9 = b3 / b4;
                }
            } else {
                float[] fArr = NalUnitUtil.f16451b;
                if (b2 < fArr.length) {
                    f9 = fArr[b2];
                } else {
                    C4646o.m6182d("H265Reader", "Unexpected aspect_ratio_idc value: " + b2);
                }
            }
            return Format.m19265a(str, "video/hevc", (String) null, -1, -1, f2, f3, -1.0f, Collections.singletonList(bArr), -1, f9, (DrmInitData) null);
        }
        f9 = 1.0f;
        return Format.m19265a(str, "video/hevc", (String) null, -1, -1, f2, f3, -1.0f, Collections.singletonList(bArr), -1, f9, (DrmInitData) null);
    }

    /* renamed from: a */
    public static void m7873a(ParsableNalUnitBitArray wVar) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                if (!wVar.m6087c()) {
                    wVar.m6082f();
                } else {
                    int min = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        wVar.m6083e();
                    }
                    for (int i3 = 0; i3 < min; i3++) {
                        wVar.m6083e();
                    }
                }
                int i4 = 3;
                if (i != 3) {
                    i4 = 1;
                }
                i2 += i4;
            }
        }
    }
}
