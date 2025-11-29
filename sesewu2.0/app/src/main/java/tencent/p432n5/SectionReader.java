package tencent.p432n5;

import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.analytics.pro.CoreProtocolImpl;
import tencent.p120d5.ExtractorOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.n5.d0 */
/* loaded from: classes.dex */
public final class SectionReader implements TsPayloadReader {

    /* renamed from: a */
    public final SectionPayloadReader f14328a;

    /* renamed from: b */
    public final ParsableByteArray f14329b = new ParsableByteArray(32);

    /* renamed from: c */
    public int f14330c;

    /* renamed from: d */
    public int f14331d;

    /* renamed from: e */
    public boolean f14332e;

    /* renamed from: f */
    public boolean f14333f;

    public SectionReader(SectionPayloadReader c0Var) {
        this.f14328a = c0Var;
    }

    @Override // tencent.p432n5.TsPayloadReader
    /* renamed from: a */
    public void mo6835a() {
        this.f14333f = true;
    }

    @Override // tencent.p432n5.TsPayloadReader
    /* renamed from: b */
    public void mo6834b(TimestampAdjuster l0Var, ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        this.f14328a.mo6837b(l0Var, iVar, dVar);
        this.f14333f = true;
    }

    @Override // tencent.p432n5.TsPayloadReader
    /* renamed from: c */
    public void mo6833c(ParsableByteArray b0Var, int i) {
        boolean z = (i & 1) != 0;
        int t = z ? b0Var.f26284b + b0Var.m711t() : -1;
        if (this.f14333f) {
            if (z) {
                this.f14333f = false;
                b0Var.m732E(t);
                this.f14331d = 0;
            } else {
                return;
            }
        }
        while (b0Var.m730a() > 0) {
            int i2 = this.f14331d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int t2 = b0Var.m711t();
                    b0Var.m732E(b0Var.f26284b - 1);
                    if (t2 == 255) {
                        this.f14333f = true;
                        return;
                    }
                }
                int min = Math.min(b0Var.m730a(), 3 - this.f14331d);
                b0Var.m726e(this.f14329b.f26283a, this.f14331d, min);
                int i3 = this.f14331d + min;
                this.f14331d = i3;
                if (i3 == 3) {
                    this.f14329b.m732E(0);
                    this.f14329b.m733D(3);
                    this.f14329b.m731F(1);
                    int t3 = this.f14329b.m711t();
                    int t4 = this.f14329b.m711t();
                    this.f14332e = (t3 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0;
                    int i4 = (((t3 & 15) << 8) | t4) + 3;
                    this.f14330c = i4;
                    byte[] bArr = this.f14329b.f26283a;
                    if (bArr.length < i4) {
                        this.f14329b.m729b(Math.min((int) CoreProtocolImpl.C0635a.f3780b, Math.max(i4, bArr.length * 2)));
                    }
                }
            } else {
                int min2 = Math.min(b0Var.m730a(), this.f14330c - this.f14331d);
                b0Var.m726e(this.f14329b.f26283a, this.f14331d, min2);
                int i5 = this.f14331d + min2;
                this.f14331d = i5;
                int i6 = this.f14330c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (this.f14332e) {
                        byte[] bArr2 = this.f14329b.f26283a;
                        int i7 = C6958m0.f26345a;
                        int i8 = -1;
                        for (int i9 = 0; i9 < i6; i9++) {
                            i8 = C6958m0.f26358n[((i8 >>> 24) ^ (bArr2[i9] & 255)) & NeuQuant.maxnetpos] ^ (i8 << 8);
                        }
                        if (i8 != 0) {
                            this.f14333f = true;
                            return;
                        }
                        this.f14329b.m733D(this.f14330c - 4);
                    } else {
                        this.f14329b.m733D(i6);
                    }
                    this.f14329b.m732E(0);
                    this.f14328a.mo6836c(this.f14329b);
                    this.f14331d = 0;
                }
            }
        }
    }
}
