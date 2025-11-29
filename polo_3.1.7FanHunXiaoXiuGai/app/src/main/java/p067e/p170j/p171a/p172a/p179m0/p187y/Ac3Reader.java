package p067e.p170j.p171a.p172a.p179m0.p187y;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.tencent.beacon.pack.JceStruct;
import java.util.List;
import p067e.p170j.p171a.p172a.p174i0.Ac3Util;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.f */
/* loaded from: classes.dex */
public final class Ac3Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final ParsableBitArray f14531a;

    /* renamed from: b */
    public final ParsableByteArray f14532b;

    /* renamed from: c */
    public final String f14533c;

    /* renamed from: d */
    public String f14534d;

    /* renamed from: e */
    public TrackOutput f14535e;

    /* renamed from: f */
    public int f14536f;

    /* renamed from: g */
    public int f14537g;

    /* renamed from: h */
    public boolean f14538h;

    /* renamed from: i */
    public long f14539i;

    /* renamed from: j */
    public Format f14540j;

    /* renamed from: k */
    public int f14541k;

    /* renamed from: l */
    public long f14542l;

    public Ac3Reader() {
        this(null);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7855a() {
        this.f14536f = 0;
        this.f14537g = 0;
        this.f14538h = false;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: b */
    public void mo7851b() {
    }

    /* renamed from: b */
    public final boolean m7935b(ParsableByteArray vVar) {
        while (true) {
            boolean z = false;
            if (vVar.m6129a() <= 0) {
                return false;
            }
            if (!this.f14538h) {
                if (vVar.m6098u() == 11) {
                    z = true;
                }
                this.f14538h = z;
            } else {
                int u = vVar.m6098u();
                if (u == 119) {
                    this.f14538h = false;
                    return true;
                }
                if (u == 11) {
                    z = true;
                }
                this.f14538h = z;
            }
        }
    }

    /* renamed from: c */
    public final void m7934c() {
        this.f14531a.m6141b(0);
        Ac3Util.C4367b a = Ac3Util.m8684a(this.f14531a);
        Format format = this.f14540j;
        if (!(format != null && a.f13472c == format.f3263u && a.f13471b == format.f3264v && a.f13470a == format.f3250h)) {
            this.f14540j = Format.m19261a(this.f14534d, a.f13470a, (String) null, -1, -1, a.f13472c, a.f13471b, (List<byte[]>) null, (DrmInitData) null, 0, this.f14533c);
            this.f14535e.mo7242a(this.f14540j);
        }
        this.f14541k = a.f13473d;
        this.f14539i = (a.f13474e * 1000000) / this.f14540j.f3264v;
    }

    public Ac3Reader(String str) {
        this.f14531a = new ParsableBitArray(new byte[128]);
        this.f14532b = new ParsableByteArray(this.f14531a.f16470a);
        this.f14536f = 0;
        this.f14533c = str;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7853a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        dVar.m7940a();
        this.f14534d = dVar.m7939b();
        this.f14535e = iVar.mo7098a(dVar.m7938c(), 1);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7854a(long j, int i) {
        this.f14542l = j;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7852a(ParsableByteArray vVar) {
        while (vVar.m6129a() > 0) {
            int i = this.f14536f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(vVar.m6129a(), this.f14541k - this.f14537g);
                        this.f14535e.mo7421a(vVar, min);
                        this.f14537g += min;
                        int i2 = this.f14537g;
                        int i3 = this.f14541k;
                        if (i2 == i3) {
                            this.f14535e.mo7426a(this.f14542l, 1, i3, 0, null);
                            this.f14542l += this.f14539i;
                            this.f14536f = 0;
                        }
                    }
                } else if (m7936a(vVar, this.f14532b.f16474a, 128)) {
                    m7934c();
                    this.f14532b.m6115e(0);
                    this.f14535e.mo7421a(this.f14532b, 128);
                    this.f14536f = 2;
                }
            } else if (m7935b(vVar)) {
                this.f14536f = 1;
                byte[] bArr = this.f14532b.f16474a;
                bArr[0] = JceStruct.STRUCT_END;
                bArr[1] = 119;
                this.f14537g = 2;
            }
        }
    }

    /* renamed from: a */
    public final boolean m7936a(ParsableByteArray vVar, byte[] bArr, int i) {
        int min = Math.min(vVar.m6129a(), i - this.f14537g);
        vVar.m6123a(bArr, this.f14537g, min);
        this.f14537g += min;
        return this.f14537g == i;
    }
}
