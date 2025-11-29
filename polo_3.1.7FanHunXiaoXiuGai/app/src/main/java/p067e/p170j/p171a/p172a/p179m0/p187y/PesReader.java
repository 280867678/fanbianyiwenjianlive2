package p067e.p170j.p171a.p172a.p179m0.p187y;

import com.google.android.exoplayer2.ParserException;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.m0.y.t */
/* loaded from: classes.dex */
public final class PesReader implements TsPayloadReader {

    /* renamed from: a */
    public final ElementaryStreamReader f14741a;

    /* renamed from: b */
    public final ParsableBitArray f14742b = new ParsableBitArray(new byte[10]);

    /* renamed from: c */
    public int f14743c = 0;

    /* renamed from: d */
    public int f14744d;

    /* renamed from: e */
    public TimestampAdjuster f14745e;

    /* renamed from: f */
    public boolean f14746f;

    /* renamed from: g */
    public boolean f14747g;

    /* renamed from: h */
    public boolean f14748h;

    /* renamed from: i */
    public int f14749i;

    /* renamed from: j */
    public int f14750j;

    /* renamed from: k */
    public boolean f14751k;

    /* renamed from: l */
    public long f14752l;

    public PesReader(ElementaryStreamReader lVar) {
        this.f14741a = lVar;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader
    /* renamed from: a */
    public void mo7810a(TimestampAdjuster f0Var, ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        this.f14745e = f0Var;
        this.f14741a.mo7853a(iVar, dVar);
    }

    /* renamed from: b */
    public final boolean m7840b() {
        this.f14742b.m6141b(0);
        int a = this.f14742b.m6148a(24);
        if (a != 1) {
            C4646o.m6182d("PesReader", "Unexpected start code prefix: " + a);
            this.f14750j = -1;
            return false;
        }
        this.f14742b.m6138c(8);
        int a2 = this.f14742b.m6148a(16);
        this.f14742b.m6138c(5);
        this.f14751k = this.f14742b.m6134f();
        this.f14742b.m6138c(2);
        this.f14746f = this.f14742b.m6134f();
        this.f14747g = this.f14742b.m6134f();
        this.f14742b.m6138c(6);
        this.f14749i = this.f14742b.m6148a(8);
        if (a2 == 0) {
            this.f14750j = -1;
        } else {
            this.f14750j = ((a2 + 6) - 9) - this.f14749i;
        }
        return true;
    }

    /* renamed from: c */
    public final void m7839c() {
        this.f14742b.m6141b(0);
        this.f14752l = -9223372036854775807L;
        if (this.f14746f) {
            this.f14742b.m6138c(4);
            this.f14742b.m6138c(1);
            this.f14742b.m6138c(1);
            long a = (this.f14742b.m6148a(3) << 30) | (this.f14742b.m6148a(15) << 15) | this.f14742b.m6148a(15);
            this.f14742b.m6138c(1);
            if (!this.f14748h && this.f14747g) {
                this.f14742b.m6138c(4);
                this.f14742b.m6138c(1);
                this.f14742b.m6138c(1);
                this.f14742b.m6138c(1);
                this.f14745e.m6322b((this.f14742b.m6148a(3) << 30) | (this.f14742b.m6148a(15) << 15) | this.f14742b.m6148a(15));
                this.f14748h = true;
            }
            this.f14752l = this.f14745e.m6322b(a);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader
    /* renamed from: a */
    public final void mo7811a() {
        this.f14743c = 0;
        this.f14744d = 0;
        this.f14748h = false;
        this.f14741a.mo7855a();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader
    /* renamed from: a */
    public final void mo7809a(ParsableByteArray vVar, int i) throws ParserException {
        if ((i & 1) != 0) {
            int i2 = this.f14743c;
            if (!(i2 == 0 || i2 == 1)) {
                if (i2 == 2) {
                    C4646o.m6182d("PesReader", "Unexpected start indicator reading extended header");
                } else if (i2 == 3) {
                    if (this.f14750j != -1) {
                        C4646o.m6182d("PesReader", "Unexpected start indicator: expected " + this.f14750j + " more bytes");
                    }
                    this.f14741a.mo7851b();
                } else {
                    throw new IllegalStateException();
                }
            }
            m7842a(1);
        }
        while (vVar.m6129a() > 0) {
            int i3 = this.f14743c;
            if (i3 != 0) {
                int i4 = 0;
                if (i3 != 1) {
                    if (i3 == 2) {
                        if (m7841a(vVar, this.f14742b.f16470a, Math.min(10, this.f14749i)) && m7841a(vVar, (byte[]) null, this.f14749i)) {
                            m7839c();
                            if (this.f14751k) {
                                i4 = 4;
                            }
                            i |= i4;
                            this.f14741a.mo7854a(this.f14752l, i);
                            m7842a(3);
                        }
                    } else if (i3 == 3) {
                        int a = vVar.m6129a();
                        int i5 = this.f14750j;
                        if (i5 != -1) {
                            i4 = a - i5;
                        }
                        if (i4 > 0) {
                            a -= i4;
                            vVar.m6117d(vVar.m6120c() + a);
                        }
                        this.f14741a.mo7852a(vVar);
                        int i6 = this.f14750j;
                        if (i6 != -1) {
                            this.f14750j = i6 - a;
                            if (this.f14750j == 0) {
                                this.f14741a.mo7851b();
                                m7842a(1);
                            }
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (m7841a(vVar, this.f14742b.f16470a, 9)) {
                    if (m7840b()) {
                        i4 = 2;
                    }
                    m7842a(i4);
                }
            } else {
                vVar.m6113f(vVar.m6129a());
            }
        }
    }

    /* renamed from: a */
    public final void m7842a(int i) {
        this.f14743c = i;
        this.f14744d = 0;
    }

    /* renamed from: a */
    public final boolean m7841a(ParsableByteArray vVar, byte[] bArr, int i) {
        int min = Math.min(vVar.m6129a(), i - this.f14744d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            vVar.m6113f(min);
        } else {
            vVar.m6123a(bArr, this.f14744d, min);
        }
        this.f14744d += min;
        return this.f14744d == i;
    }
}
