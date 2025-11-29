package tencent.p247h6;

import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.Objects;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p216g6.RtpPayloadFormat;
import tencent.p681v6.C5817h0;
import tencent.p741x4.Ac3Util;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.h6.b */
/* loaded from: classes.dex */
public final class RtpAc3Reader implements RtpPayloadReader {

    /* renamed from: a */
    public final RtpPayloadFormat f10130a;

    /* renamed from: c */
    public TrackOutput f10132c;

    /* renamed from: d */
    public int f10133d;

    /* renamed from: f */
    public long f10135f;

    /* renamed from: g */
    public long f10136g;

    /* renamed from: b */
    public final ParsableBitArray f10131b = new ParsableBitArray();

    /* renamed from: e */
    public long f10134e = -9223372036854775807L;

    public RtpAc3Reader(RtpPayloadFormat oVar) {
        this.f10130a = oVar;
    }

    @Override // tencent.p247h6.RtpPayloadReader
    /* renamed from: a */
    public void mo8328a(long j, long j2) {
        this.f10134e = j;
        this.f10136g = j2;
    }

    @Override // tencent.p247h6.RtpPayloadReader
    /* renamed from: b */
    public void mo8327b(long j, int i) {
        C5817h0.m2426r(this.f10134e == -9223372036854775807L);
        this.f10134e = j;
    }

    @Override // tencent.p247h6.RtpPayloadReader
    /* renamed from: c */
    public void mo8326c(ParsableByteArray b0Var, long j, int i, boolean z) {
        int t = b0Var.m711t() & 3;
        int t2 = b0Var.m711t() & NeuQuant.maxnetpos;
        long P = this.f10136g + C6958m0.m637P(j - this.f10134e, 1000000L, this.f10130a.f9764b);
        if (t != 0) {
            if (t == 1 || t == 2) {
                if (this.f10133d > 0) {
                    m8330e();
                }
            } else if (t != 3) {
                throw new IllegalArgumentException(String.valueOf(t));
            }
            int a = b0Var.m730a();
            TrackOutput tVar = this.f10132c;
            Objects.requireNonNull(tVar);
            tVar.m9212a(b0Var, a);
            this.f10133d += a;
            this.f10135f = P;
            if (z && t == 3) {
                m8330e();
                return;
            }
            return;
        }
        if (this.f10133d > 0) {
            m8330e();
        }
        if (t2 == 1) {
            int a2 = b0Var.m730a();
            TrackOutput tVar2 = this.f10132c;
            Objects.requireNonNull(tVar2);
            tVar2.m9212a(b0Var, a2);
            TrackOutput tVar3 = this.f10132c;
            int i2 = C6958m0.f26345a;
            tVar3.mo298c(P, 1, a2, 0, null);
            return;
        }
        this.f10131b.m742j(b0Var.f26283a);
        this.f10131b.m737o(2);
        long j2 = P;
        for (int i3 = 0; i3 < t2; i3++) {
            Ac3Util.C6700b b = Ac3Util.m1431b(this.f10131b);
            TrackOutput tVar4 = this.f10132c;
            Objects.requireNonNull(tVar4);
            tVar4.m9212a(b0Var, b.f25032d);
            TrackOutput tVar5 = this.f10132c;
            int i4 = C6958m0.f26345a;
            tVar5.mo298c(j2, 1, b.f25032d, 0, null);
            j2 += (b.f25033e / b.f25030b) * 1000000;
            this.f10131b.m737o(b.f25032d);
        }
    }

    @Override // tencent.p247h6.RtpPayloadReader
    /* renamed from: d */
    public void mo8325d(ExtractorOutput iVar, int i) {
        TrackOutput q = iVar.mo328q(i, 1);
        this.f10132c = q;
        q.mo297d(this.f10130a.f9765c);
    }

    /* renamed from: e */
    public final void m8330e() {
        TrackOutput tVar = this.f10132c;
        int i = C6958m0.f26345a;
        tVar.mo298c(this.f10135f, 1, this.f10133d, 0, null);
        this.f10133d = 0;
    }
}
