package p067e.p170j.p171a.p172a.p179m0.p187y;

import com.google.android.exoplayer2.Format;
import p067e.p170j.p171a.p172a.p174i0.DtsUtil;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.j */
/* loaded from: classes.dex */
public final class DtsReader implements ElementaryStreamReader {

    /* renamed from: b */
    public final String f14584b;

    /* renamed from: c */
    public String f14585c;

    /* renamed from: d */
    public TrackOutput f14586d;

    /* renamed from: f */
    public int f14588f;

    /* renamed from: g */
    public int f14589g;

    /* renamed from: h */
    public long f14590h;

    /* renamed from: i */
    public Format f14591i;

    /* renamed from: j */
    public int f14592j;

    /* renamed from: k */
    public long f14593k;

    /* renamed from: a */
    public final ParsableByteArray f14583a = new ParsableByteArray(new byte[18]);

    /* renamed from: e */
    public int f14587e = 0;

    public DtsReader(String str) {
        this.f14584b = str;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7855a() {
        this.f14587e = 0;
        this.f14588f = 0;
        this.f14589g = 0;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: b */
    public void mo7851b() {
    }

    /* renamed from: b */
    public final boolean m7898b(ParsableByteArray vVar) {
        while (vVar.m6129a() > 0) {
            this.f14589g <<= 8;
            this.f14589g |= vVar.m6098u();
            if (DtsUtil.m8598a(this.f14589g)) {
                byte[] bArr = this.f14583a.f16474a;
                int i = this.f14589g;
                bArr[0] = (byte) ((i >> 24) & 255);
                bArr[1] = (byte) ((i >> 16) & 255);
                bArr[2] = (byte) ((i >> 8) & 255);
                bArr[3] = (byte) (i & 255);
                this.f14588f = 4;
                this.f14589g = 0;
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final void m7897c() {
        byte[] bArr = this.f14583a.f16474a;
        if (this.f14591i == null) {
            this.f14591i = DtsUtil.m8595a(bArr, this.f14585c, this.f14584b, null);
            this.f14586d.mo7242a(this.f14591i);
        }
        this.f14592j = DtsUtil.m8596a(bArr);
        this.f14590h = (int) ((DtsUtil.m8592d(bArr) * 1000000) / this.f14591i.f3264v);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7853a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        dVar.m7940a();
        this.f14585c = dVar.m7939b();
        this.f14586d = iVar.mo7098a(dVar.m7938c(), 1);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7854a(long j, int i) {
        this.f14593k = j;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7852a(ParsableByteArray vVar) {
        while (vVar.m6129a() > 0) {
            int i = this.f14587e;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(vVar.m6129a(), this.f14592j - this.f14588f);
                        this.f14586d.mo7421a(vVar, min);
                        this.f14588f += min;
                        int i2 = this.f14588f;
                        int i3 = this.f14592j;
                        if (i2 == i3) {
                            this.f14586d.mo7426a(this.f14593k, 1, i3, 0, null);
                            this.f14593k += this.f14590h;
                            this.f14587e = 0;
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (m7899a(vVar, this.f14583a.f16474a, 18)) {
                    m7897c();
                    this.f14583a.m6115e(0);
                    this.f14586d.mo7421a(this.f14583a, 18);
                    this.f14587e = 2;
                }
            } else if (m7898b(vVar)) {
                this.f14587e = 1;
            }
        }
    }

    /* renamed from: a */
    public final boolean m7899a(ParsableByteArray vVar, byte[] bArr, int i) {
        int min = Math.min(vVar.m6129a(), i - this.f14588f);
        vVar.m6123a(bArr, this.f14588f, min);
        this.f14588f += min;
        return this.f14588f == i;
    }
}
