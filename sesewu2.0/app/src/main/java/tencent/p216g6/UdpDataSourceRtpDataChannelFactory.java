package tencent.p216g6;

import java.io.IOException;
import tencent.p216g6.RtpDataChannel;
import tencent.p676v1.C5708a;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.g6.f0 */
/* loaded from: classes.dex */
public final class UdpDataSourceRtpDataChannelFactory implements RtpDataChannel.AbstractC2112a {

    /* renamed from: a */
    public final long f9690a;

    public UdpDataSourceRtpDataChannelFactory(long j) {
        this.f9690a = j;
    }

    @Override // tencent.p216g6.RtpDataChannel.AbstractC2112a
    /* renamed from: a */
    public RtpDataChannel mo8474a(int i) {
        UdpDataSourceRtpDataChannel e0Var = new UdpDataSourceRtpDataChannel(this.f9690a);
        UdpDataSourceRtpDataChannel e0Var2 = new UdpDataSourceRtpDataChannel(this.f9690a);
        boolean z = false;
        try {
            e0Var.f9687a.mo226a(C5708a.m2915S(0));
            int g = e0Var.mo8476g();
            boolean z2 = g % 2 == 0;
            e0Var2.f9687a.mo226a(C5708a.m2915S(z2 ? g + 1 : g - 1));
            if (z2) {
                if (e0Var != e0Var2) {
                    z = true;
                }
                C5817h0.m2460f(z);
                e0Var.f9688b = e0Var2;
                return e0Var;
            }
            if (e0Var2 != e0Var) {
                z = true;
            }
            C5817h0.m2460f(z);
            e0Var2.f9688b = e0Var;
            return e0Var2;
        } catch (IOException e) {
            int i2 = C6958m0.f26345a;
            try {
                e0Var.close();
            } catch (IOException unused) {
            }
            try {
                e0Var2.close();
            } catch (IOException unused2) {
            }
            throw e;
        }
    }

    @Override // tencent.p216g6.RtpDataChannel.AbstractC2112a
    /* renamed from: b */
    public RtpDataChannel.AbstractC2112a mo8473b() {
        return new TransferRtpDataChannelFactory(this.f9690a);
    }
}
