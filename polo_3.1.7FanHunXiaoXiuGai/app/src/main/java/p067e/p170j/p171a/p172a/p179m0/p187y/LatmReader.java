package p067e.p170j.p171a.p172a.p179m0.p187y;

import android.support.annotation.Nullable;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Collections;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.CodecSpecificDataUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.q */
/* loaded from: classes.dex */
public final class LatmReader implements ElementaryStreamReader {

    /* renamed from: a */
    public final String f14704a;

    /* renamed from: b */
    public final ParsableByteArray f14705b = new ParsableByteArray(1024);

    /* renamed from: c */
    public final ParsableBitArray f14706c = new ParsableBitArray(this.f14705b.f16474a);

    /* renamed from: d */
    public TrackOutput f14707d;

    /* renamed from: e */
    public Format f14708e;

    /* renamed from: f */
    public String f14709f;

    /* renamed from: g */
    public int f14710g;

    /* renamed from: h */
    public int f14711h;

    /* renamed from: i */
    public int f14712i;

    /* renamed from: j */
    public int f14713j;

    /* renamed from: k */
    public long f14714k;

    /* renamed from: l */
    public boolean f14715l;

    /* renamed from: m */
    public int f14716m;

    /* renamed from: n */
    public int f14717n;

    /* renamed from: o */
    public int f14718o;

    /* renamed from: p */
    public boolean f14719p;

    /* renamed from: q */
    public long f14720q;

    /* renamed from: r */
    public int f14721r;

    /* renamed from: s */
    public long f14722s;

    /* renamed from: t */
    public int f14723t;

    public LatmReader(@Nullable String str) {
        this.f14704a = str;
    }

    /* renamed from: f */
    public static long m7856f(ParsableBitArray uVar) {
        return uVar.m6148a((uVar.m6148a(2) + 1) * 8);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7855a() {
        this.f14710g = 0;
        this.f14715l = false;
    }

    /* renamed from: b */
    public final int m7860b(ParsableBitArray uVar) throws ParserException {
        int b = uVar.m6142b();
        Pair<Integer, Integer> a = CodecSpecificDataUtil.m6304a(uVar, true);
        this.f14721r = ((Integer) a.first).intValue();
        this.f14723t = ((Integer) a.second).intValue();
        return b - uVar.m6142b();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: b */
    public void mo7851b() {
    }

    /* renamed from: c */
    public final void m7859c(ParsableBitArray uVar) {
        this.f14718o = uVar.m6148a(3);
        int i = this.f14718o;
        if (i == 0) {
            uVar.m6138c(8);
        } else if (i == 1) {
            uVar.m6138c(9);
        } else if (i == 3 || i == 4 || i == 5) {
            uVar.m6138c(6);
        } else if (i == 6 || i == 7) {
            uVar.m6138c(1);
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: d */
    public final int m7858d(ParsableBitArray uVar) throws ParserException {
        int a;
        if (this.f14718o == 0) {
            int i = 0;
            do {
                a = uVar.m6148a(8);
                i += a;
            } while (a == 255);
            return i;
        }
        throw new ParserException();
    }

    /* renamed from: e */
    public final void m7857e(ParsableBitArray uVar) throws ParserException {
        boolean f;
        int a = uVar.m6148a(1);
        this.f14716m = a == 1 ? uVar.m6148a(1) : 0;
        if (this.f14716m == 0) {
            if (a == 1) {
                m7856f(uVar);
            }
            if (uVar.m6134f()) {
                this.f14717n = uVar.m6148a(6);
                int a2 = uVar.m6148a(4);
                int a3 = uVar.m6148a(3);
                if (a2 == 0 && a3 == 0) {
                    if (a == 0) {
                        int e = uVar.m6135e();
                        int b = m7860b(uVar);
                        uVar.m6141b(e);
                        byte[] bArr = new byte[(b + 7) / 8];
                        uVar.m6143a(bArr, 0, b);
                        Format a4 = Format.m19261a(this.f14709f, "audio/mp4a-latm", (String) null, -1, -1, this.f14723t, this.f14721r, Collections.singletonList(bArr), (DrmInitData) null, 0, this.f14704a);
                        if (!a4.equals(this.f14708e)) {
                            this.f14708e = a4;
                            this.f14722s = 1024000000 / a4.f3264v;
                            this.f14707d.mo7242a(a4);
                        }
                    } else {
                        uVar.m6138c(((int) m7856f(uVar)) - m7860b(uVar));
                    }
                    m7859c(uVar);
                    this.f14719p = uVar.m6134f();
                    this.f14720q = 0L;
                    if (this.f14719p) {
                        if (a == 1) {
                            this.f14720q = m7856f(uVar);
                        } else {
                            do {
                                f = uVar.m6134f();
                                this.f14720q = (this.f14720q << 8) + uVar.m6148a(8);
                            } while (f);
                        }
                    }
                    if (uVar.m6134f()) {
                        uVar.m6138c(8);
                        return;
                    }
                    return;
                }
                throw new ParserException();
            }
            throw new ParserException();
        }
        throw new ParserException();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7853a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        dVar.m7940a();
        this.f14707d = iVar.mo7098a(dVar.m7938c(), 1);
        this.f14709f = dVar.m7939b();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7854a(long j, int i) {
        this.f14714k = j;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7852a(ParsableByteArray vVar) throws ParserException {
        while (vVar.m6129a() > 0) {
            int i = this.f14710g;
            if (i != 0) {
                if (i == 1) {
                    int u = vVar.m6098u();
                    if ((u & TbsListener.ErrorCode.EXCEED_INCR_UPDATE) == 224) {
                        this.f14713j = u;
                        this.f14710g = 2;
                    } else if (u != 86) {
                        this.f14710g = 0;
                    }
                } else if (i == 2) {
                    this.f14712i = ((this.f14713j & (-225)) << 8) | vVar.m6098u();
                    int i2 = this.f14712i;
                    if (i2 > this.f14705b.f16474a.length) {
                        m7863a(i2);
                    }
                    this.f14711h = 0;
                    this.f14710g = 3;
                } else if (i == 3) {
                    int min = Math.min(vVar.m6129a(), this.f14712i - this.f14711h);
                    vVar.m6123a(this.f14706c.f16470a, this.f14711h, min);
                    this.f14711h += min;
                    if (this.f14711h == this.f14712i) {
                        this.f14706c.m6141b(0);
                        m7862a(this.f14706c);
                        this.f14710g = 0;
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else if (vVar.m6098u() == 86) {
                this.f14710g = 1;
            }
        }
    }

    /* renamed from: a */
    public final void m7862a(ParsableBitArray uVar) throws ParserException {
        if (!uVar.m6134f()) {
            this.f14715l = true;
            m7857e(uVar);
        } else if (!this.f14715l) {
            return;
        }
        if (this.f14716m != 0) {
            throw new ParserException();
        } else if (this.f14717n == 0) {
            m7861a(uVar, m7858d(uVar));
            if (this.f14719p) {
                uVar.m6138c((int) this.f14720q);
            }
        } else {
            throw new ParserException();
        }
    }

    /* renamed from: a */
    public final void m7861a(ParsableBitArray uVar, int i) {
        int e = uVar.m6135e();
        if ((e & 7) == 0) {
            this.f14705b.m6115e(e >> 3);
        } else {
            uVar.m6143a(this.f14705b.f16474a, 0, i * 8);
            this.f14705b.m6115e(0);
        }
        this.f14707d.mo7421a(this.f14705b, i);
        this.f14707d.mo7426a(this.f14714k, 1, i, 0, null);
        this.f14714k += this.f14722s;
    }

    /* renamed from: a */
    public final void m7863a(int i) {
        this.f14705b.m6119c(i);
        this.f14706c.m6145a(this.f14705b.f16474a);
    }
}
