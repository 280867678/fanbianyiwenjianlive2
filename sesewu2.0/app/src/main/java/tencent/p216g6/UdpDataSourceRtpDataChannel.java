package tencent.p216g6;

import android.net.Uri;
import java.net.DatagramSocket;
import java.net.SocketTimeoutException;
import tencent.p216g6.RtspMessageChannel;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.DataSpec;
import tencent.p712w6.TransferListener;
import tencent.p712w6.UdpDataSource;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.g6.e0 */
/* loaded from: classes.dex */
public final class UdpDataSourceRtpDataChannel implements RtpDataChannel {

    /* renamed from: a */
    public final UdpDataSource f9687a;

    /* renamed from: b */
    public UdpDataSourceRtpDataChannel f9688b;

    public UdpDataSourceRtpDataChannel(long j) {
        this.f9687a = new UdpDataSource(2000, AnimatorSetCompat.m2324p(j));
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        this.f9687a.mo226a(mVar);
        return -1L;
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        try {
            return this.f9687a.mo225c(bArr, i, i2);
        } catch (UdpDataSource.C6125a e) {
            if (e.getCause() instanceof SocketTimeoutException) {
                return -1;
            }
            throw e;
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        this.f9687a.close();
        UdpDataSourceRtpDataChannel e0Var = this.f9688b;
        if (e0Var != null) {
            e0Var.close();
        }
    }

    @Override // tencent.p216g6.RtpDataChannel
    /* renamed from: d */
    public String mo8477d() {
        int g = mo8476g();
        C5817h0.m2426r(g != -1);
        return C6958m0.m615n("RTP/AVP;unicast;client_port=%d-%d", Integer.valueOf(g), Integer.valueOf(g + 1));
    }

    @Override // tencent.p216g6.RtpDataChannel
    /* renamed from: g */
    public int mo8476g() {
        DatagramSocket datagramSocket = this.f9687a.f23454i;
        int localPort = datagramSocket == null ? -1 : datagramSocket.getLocalPort();
        if (localPort == -1) {
            return -1;
        }
        return localPort;
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: m */
    public void mo223m(TransferListener d0Var) {
        this.f9687a.mo223m(d0Var);
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return this.f9687a.f23453h;
    }

    @Override // tencent.p216g6.RtpDataChannel
    /* renamed from: q */
    public RtspMessageChannel.AbstractC2132b mo8475q() {
        return null;
    }
}
