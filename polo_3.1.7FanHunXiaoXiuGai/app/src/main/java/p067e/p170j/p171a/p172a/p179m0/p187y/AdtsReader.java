package p067e.p170j.p171a.p172a.p179m0.p187y;

import android.util.Pair;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.Arrays;
import java.util.Collections;
import p067e.p170j.p171a.p172a.p179m0.DummyTrackOutput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.CodecSpecificDataUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.h */
/* loaded from: classes.dex */
public final class AdtsReader implements ElementaryStreamReader {

    /* renamed from: v */
    public static final byte[] f14559v = {73, 68, 51};

    /* renamed from: a */
    public final boolean f14560a;

    /* renamed from: b */
    public final ParsableBitArray f14561b;

    /* renamed from: c */
    public final ParsableByteArray f14562c;

    /* renamed from: d */
    public final String f14563d;

    /* renamed from: e */
    public String f14564e;

    /* renamed from: f */
    public TrackOutput f14565f;

    /* renamed from: g */
    public TrackOutput f14566g;

    /* renamed from: h */
    public int f14567h;

    /* renamed from: i */
    public int f14568i;

    /* renamed from: j */
    public int f14569j;

    /* renamed from: k */
    public boolean f14570k;

    /* renamed from: l */
    public boolean f14571l;

    /* renamed from: m */
    public int f14572m;

    /* renamed from: n */
    public int f14573n;

    /* renamed from: o */
    public int f14574o;

    /* renamed from: p */
    public boolean f14575p;

    /* renamed from: q */
    public long f14576q;

    /* renamed from: r */
    public int f14577r;

    /* renamed from: s */
    public long f14578s;

    /* renamed from: t */
    public TrackOutput f14579t;

    /* renamed from: u */
    public long f14580u;

    public AdtsReader(boolean z) {
        this(z, null);
    }

    /* renamed from: a */
    public static boolean m7921a(int i) {
        return (i & 65526) == 65520;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7855a() {
        m7910f();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: b */
    public void mo7851b() {
    }

    /* renamed from: b */
    public final void m7917b(ParsableByteArray vVar) {
        if (vVar.m6129a() != 0) {
            this.f14561b.f16470a[0] = vVar.f16474a[vVar.m6120c()];
            this.f14561b.m6141b(2);
            int a = this.f14561b.m6148a(4);
            int i = this.f14573n;
            if (i == -1 || a == i) {
                if (!this.f14571l) {
                    this.f14571l = true;
                    this.f14572m = this.f14574o;
                    this.f14573n = a;
                }
                m7907i();
                return;
            }
            m7910f();
        }
    }

    /* renamed from: c */
    public long m7915c() {
        return this.f14576q;
    }

    /* renamed from: d */
    public final void m7913d() throws ParserException {
        this.f14561b.m6141b(0);
        if (!this.f14575p) {
            int a = this.f14561b.m6148a(2) + 1;
            if (a != 2) {
                C4646o.m6182d("AdtsReader", "Detected audio object type: " + a + ", but assuming AAC LC.");
                a = 2;
            }
            this.f14561b.m6138c(5);
            byte[] a2 = CodecSpecificDataUtil.m6307a(a, this.f14573n, this.f14561b.m6148a(3));
            Pair<Integer, Integer> a3 = CodecSpecificDataUtil.m6303a(a2);
            Format a4 = Format.m19261a(this.f14564e, "audio/mp4a-latm", (String) null, -1, -1, ((Integer) a3.second).intValue(), ((Integer) a3.first).intValue(), Collections.singletonList(a2), (DrmInitData) null, 0, this.f14563d);
            this.f14576q = 1024000000 / a4.f3264v;
            this.f14565f.mo7242a(a4);
            this.f14575p = true;
        } else {
            this.f14561b.m6138c(10);
        }
        this.f14561b.m6138c(4);
        int a5 = (this.f14561b.m6148a(13) - 2) - 5;
        if (this.f14570k) {
            a5 -= 2;
        }
        m7920a(this.f14565f, this.f14576q, 0, a5);
    }

    /* renamed from: e */
    public final void m7911e() {
        this.f14566g.mo7421a(this.f14562c, 10);
        this.f14562c.m6115e(6);
        m7920a(this.f14566g, 0L, 10, this.f14562c.m6099t() + 10);
    }

    /* renamed from: f */
    public final void m7910f() {
        this.f14571l = false;
        m7908h();
    }

    /* renamed from: g */
    public final void m7909g() {
        this.f14567h = 1;
        this.f14568i = 0;
    }

    /* renamed from: h */
    public final void m7908h() {
        this.f14567h = 0;
        this.f14568i = 0;
        this.f14569j = 256;
    }

    /* renamed from: i */
    public final void m7907i() {
        this.f14567h = 3;
        this.f14568i = 0;
    }

    /* renamed from: j */
    public final void m7906j() {
        this.f14567h = 2;
        this.f14568i = f14559v.length;
        this.f14577r = 0;
        this.f14562c.m6115e(0);
    }

    public AdtsReader(boolean z, String str) {
        this.f14561b = new ParsableBitArray(new byte[7]);
        this.f14562c = new ParsableByteArray(Arrays.copyOf(f14559v, 10));
        m7908h();
        this.f14572m = -1;
        this.f14573n = -1;
        this.f14576q = -9223372036854775807L;
        this.f14560a = z;
        this.f14563d = str;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7853a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        dVar.m7940a();
        this.f14564e = dVar.m7939b();
        this.f14565f = iVar.mo7098a(dVar.m7938c(), 1);
        if (this.f14560a) {
            dVar.m7940a();
            this.f14566g = iVar.mo7098a(dVar.m7938c(), 4);
            this.f14566g.mo7242a(Format.m19257a(dVar.m7939b(), "application/id3", (String) null, -1, (DrmInitData) null));
            return;
        }
        this.f14566g = new DummyTrackOutput();
    }

    /* renamed from: c */
    public final void m7914c(ParsableByteArray vVar) {
        byte[] bArr = vVar.f16474a;
        int c = vVar.m6120c();
        int d = vVar.m6118d();
        while (c < d) {
            c++;
            int i = bArr[c] & Constants.UNKNOWN;
            if (this.f14569j != 512 || !m7922a((byte) -1, (byte) i) || (!this.f14571l && !m7919a(vVar, c - 2))) {
                int i2 = this.f14569j;
                int i3 = i | i2;
                if (i3 == 329) {
                    this.f14569j = 768;
                } else if (i3 == 511) {
                    this.f14569j = 512;
                } else if (i3 == 836) {
                    this.f14569j = 1024;
                } else if (i3 == 1075) {
                    m7906j();
                    vVar.m6115e(c);
                    return;
                } else if (i2 != 256) {
                    this.f14569j = 256;
                    c--;
                }
            } else {
                this.f14574o = (i & 8) >> 3;
                boolean z = true;
                if ((i & 1) != 0) {
                    z = false;
                }
                this.f14570k = z;
                if (!this.f14571l) {
                    m7909g();
                } else {
                    m7907i();
                }
                vVar.m6115e(c);
                return;
            }
        }
        vVar.m6115e(c);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7854a(long j, int i) {
        this.f14578s = j;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7852a(ParsableByteArray vVar) throws ParserException {
        while (vVar.m6129a() > 0) {
            int i = this.f14567h;
            if (i == 0) {
                m7914c(vVar);
            } else if (i == 1) {
                m7917b(vVar);
            } else if (i != 2) {
                if (i == 3) {
                    if (m7918a(vVar, this.f14561b.f16470a, this.f14570k ? 7 : 5)) {
                        m7913d();
                    }
                } else if (i == 4) {
                    m7912d(vVar);
                } else {
                    throw new IllegalStateException();
                }
            } else if (m7918a(vVar, this.f14562c.f16474a, 10)) {
                m7911e();
            }
        }
    }

    /* renamed from: b */
    public final boolean m7916b(ParsableByteArray vVar, byte[] bArr, int i) {
        if (vVar.m6129a() < i) {
            return false;
        }
        vVar.m6123a(bArr, 0, i);
        return true;
    }

    /* renamed from: a */
    public final boolean m7918a(ParsableByteArray vVar, byte[] bArr, int i) {
        int min = Math.min(vVar.m6129a(), i - this.f14568i);
        vVar.m6123a(bArr, this.f14568i, min);
        this.f14568i += min;
        return this.f14568i == i;
    }

    /* renamed from: d */
    public final void m7912d(ParsableByteArray vVar) {
        int min = Math.min(vVar.m6129a(), this.f14577r - this.f14568i);
        this.f14579t.mo7421a(vVar, min);
        this.f14568i += min;
        int i = this.f14568i;
        int i2 = this.f14577r;
        if (i == i2) {
            this.f14579t.mo7426a(this.f14578s, 1, i2, 0, null);
            this.f14578s += this.f14580u;
            m7908h();
        }
    }

    /* renamed from: a */
    public final void m7920a(TrackOutput qVar, long j, int i, int i2) {
        this.f14567h = 4;
        this.f14568i = i;
        this.f14579t = qVar;
        this.f14580u = j;
        this.f14577r = i2;
    }

    /* renamed from: a */
    public final boolean m7919a(ParsableByteArray vVar, int i) {
        vVar.m6115e(i + 1);
        if (!m7916b(vVar, this.f14561b.f16470a, 1)) {
            return false;
        }
        this.f14561b.m6141b(4);
        int a = this.f14561b.m6148a(1);
        int i2 = this.f14572m;
        if (i2 != -1 && a != i2) {
            return false;
        }
        if (this.f14573n != -1) {
            if (!m7916b(vVar, this.f14561b.f16470a, 1)) {
                return true;
            }
            this.f14561b.m6141b(2);
            if (this.f14561b.m6148a(4) != this.f14573n) {
                return false;
            }
            vVar.m6115e(i + 2);
        }
        if (!m7916b(vVar, this.f14561b.f16470a, 4)) {
            return true;
        }
        this.f14561b.m6141b(14);
        int a2 = this.f14561b.m6148a(13);
        if (a2 <= 6) {
            return false;
        }
        int i3 = i + a2;
        int i4 = i3 + 1;
        if (i4 >= vVar.m6118d()) {
            return true;
        }
        byte[] bArr = vVar.f16474a;
        return m7922a(bArr[i3], bArr[i4]) && (this.f14572m == -1 || ((vVar.f16474a[i4] & 8) >> 3) == a);
    }

    /* renamed from: a */
    public final boolean m7922a(byte b, byte b2) {
        return m7921a(((b & Constants.UNKNOWN) << 8) | (b2 & Constants.UNKNOWN));
    }
}
