package tencent.p216g6;

import tencent.p216g6.RtpDataChannel;
import tencent.p676v1.C5708a;

/* renamed from: tencent.g6.d0 */
/* loaded from: classes.dex */
public final class TransferRtpDataChannelFactory implements RtpDataChannel.AbstractC2112a {

    /* renamed from: a */
    public final long f9685a;

    public TransferRtpDataChannelFactory(long j) {
        this.f9685a = j;
    }

    @Override // tencent.p216g6.RtpDataChannel.AbstractC2112a
    /* renamed from: a */
    public RtpDataChannel mo8474a(int i) {
        TransferRtpDataChannel c0Var = new TransferRtpDataChannel(this.f9685a);
        c0Var.mo226a(C5708a.m2915S(i * 2));
        return c0Var;
    }
}
