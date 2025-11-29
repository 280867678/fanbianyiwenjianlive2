package tencent.p432n5;

import android.util.Log;
import tencent.p120d5.ExtractorOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.n5.y */
/* loaded from: classes.dex */
public final class PesReader implements TsPayloadReader {

    /* renamed from: a */
    public final ElementaryStreamReader f14640a;

    /* renamed from: b */
    public final ParsableBitArray f14641b = new ParsableBitArray(new byte[10]);

    /* renamed from: c */
    public int f14642c = 0;

    /* renamed from: d */
    public int f14643d;

    /* renamed from: e */
    public TimestampAdjuster f14644e;

    /* renamed from: f */
    public boolean f14645f;

    /* renamed from: g */
    public boolean f14646g;

    /* renamed from: h */
    public boolean f14647h;

    /* renamed from: i */
    public int f14648i;

    /* renamed from: j */
    public int f14649j;

    /* renamed from: k */
    public boolean f14650k;

    /* renamed from: l */
    public long f14651l;

    public PesReader(ElementaryStreamReader oVar) {
        this.f14640a = oVar;
    }

    @Override // tencent.p432n5.TsPayloadReader
    /* renamed from: a */
    public final void mo6835a() {
        this.f14642c = 0;
        this.f14643d = 0;
        this.f14647h = false;
        this.f14640a.mo6846a();
    }

    @Override // tencent.p432n5.TsPayloadReader
    /* renamed from: b */
    public void mo6834b(TimestampAdjuster l0Var, ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        this.f14644e = l0Var;
        this.f14640a.mo6842f(iVar, dVar);
    }

    @Override // tencent.p432n5.TsPayloadReader
    /* renamed from: c */
    public final void mo6833c(ParsableByteArray b0Var, int i) {
        boolean z;
        int i2;
        C5817h0.m2418v(this.f14644e);
        int i3 = -1;
        int i4 = 3;
        if ((i & 1) != 0) {
            int i5 = this.f14642c;
            if (!(i5 == 0 || i5 == 1)) {
                if (i5 == 2) {
                    Log.w("PesReader", "Unexpected start indicator reading extended header");
                } else if (i5 == 3) {
                    int i6 = this.f14649j;
                    if (i6 != -1) {
                        StringBuilder sb = new StringBuilder(59);
                        sb.append("Unexpected start indicator: expected ");
                        sb.append(i6);
                        sb.append(" more bytes");
                        Log.w("PesReader", sb.toString());
                    }
                    this.f14640a.mo6844d();
                } else {
                    throw new IllegalStateException();
                }
            }
            m6831e(1);
        }
        while (b0Var.m730a() > 0) {
            int i7 = this.f14642c;
            if (i7 != 0) {
                int i8 = 0;
                if (i7 != 1) {
                    if (i7 == 2) {
                        if (m6832d(b0Var, this.f14641b.f26278a, Math.min(10, this.f14648i)) && m6832d(b0Var, null, this.f14648i)) {
                            this.f14641b.m740l(0);
                            this.f14651l = -9223372036854775807L;
                            int i9 = 4;
                            if (this.f14645f) {
                                this.f14641b.m738n(4);
                                this.f14641b.m738n(1);
                                this.f14641b.m738n(1);
                                long g = (this.f14641b.m745g(i4) << 30) | (this.f14641b.m745g(15) << 15) | this.f14641b.m745g(15);
                                this.f14641b.m738n(1);
                                if (!this.f14647h && this.f14646g) {
                                    this.f14641b.m738n(4);
                                    this.f14641b.m738n(1);
                                    this.f14641b.m738n(1);
                                    this.f14641b.m738n(1);
                                    this.f14644e.m657b((this.f14641b.m745g(i4) << 30) | (this.f14641b.m745g(15) << 15) | this.f14641b.m745g(15));
                                    this.f14647h = true;
                                }
                                this.f14651l = this.f14644e.m657b(g);
                            }
                            if (!this.f14650k) {
                                i9 = 0;
                            }
                            i |= i9;
                            this.f14640a.mo6843e(this.f14651l, i);
                            i4 = 3;
                            m6831e(3);
                            i3 = -1;
                        }
                    } else if (i7 == i4) {
                        int a = b0Var.m730a();
                        int i10 = this.f14649j;
                        if (i10 != i3) {
                            i8 = a - i10;
                        }
                        if (i8 > 0) {
                            a -= i8;
                            b0Var.m733D(b0Var.f26284b + a);
                        }
                        this.f14640a.mo6845c(b0Var);
                        int i11 = this.f14649j;
                        if (i11 != i3) {
                            int i12 = i11 - a;
                            this.f14649j = i12;
                            if (i12 == 0) {
                                this.f14640a.mo6844d();
                                m6831e(1);
                            }
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (m6832d(b0Var, this.f14641b.f26278a, 9)) {
                    int i13 = 0;
                    this.f14641b.m740l(0);
                    int g2 = this.f14641b.m745g(24);
                    if (g2 != 1) {
                        outline.m3624h0(41, "Unexpected start code prefix: ", g2, "PesReader");
                        i2 = -1;
                        this.f14649j = -1;
                        z = false;
                    } else {
                        this.f14641b.m738n(8);
                        int g3 = this.f14641b.m745g(16);
                        this.f14641b.m738n(5);
                        this.f14650k = this.f14641b.m746f();
                        this.f14641b.m738n(2);
                        this.f14645f = this.f14641b.m746f();
                        this.f14646g = this.f14641b.m746f();
                        this.f14641b.m738n(6);
                        int g4 = this.f14641b.m745g(8);
                        this.f14648i = g4;
                        if (g3 == 0) {
                            i2 = -1;
                            this.f14649j = -1;
                        } else {
                            int i14 = ((g3 + 6) - 9) - g4;
                            this.f14649j = i14;
                            if (i14 < 0) {
                                outline.m3624h0(47, "Found negative packet payload size: ", i14, "PesReader");
                                i2 = -1;
                                this.f14649j = -1;
                            } else {
                                i2 = -1;
                            }
                        }
                        z = true;
                    }
                    if (z) {
                        i13 = 2;
                    }
                    m6831e(i13);
                    i3 = i2;
                }
                i2 = -1;
                i3 = i2;
            } else {
                b0Var.m731F(b0Var.m730a());
            }
        }
    }

    /* renamed from: d */
    public final boolean m6832d(ParsableByteArray b0Var, byte[] bArr, int i) {
        int min = Math.min(b0Var.m730a(), i - this.f14643d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            b0Var.m731F(min);
        } else {
            System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, this.f14643d, min);
            b0Var.f26284b += min;
        }
        int i2 = this.f14643d + min;
        this.f14643d = i2;
        return i2 == i;
    }

    /* renamed from: e */
    public final void m6831e(int i) {
        this.f14642c = i;
        this.f14643d = 0;
    }
}
