package tencent.p216g6;

import android.net.Uri;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import tencent.p216g6.RtspMessageChannel;
import tencent.p681v6.C5817h0;
import tencent.p712w6.BaseDataSource;
import tencent.p712w6.DataSpec;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.g6.c0 */
/* loaded from: classes.dex */
public final class TransferRtpDataChannel extends BaseDataSource implements RtpDataChannel, RtspMessageChannel.AbstractC2132b {

    /* renamed from: f */
    public final long f9680f;

    /* renamed from: e */
    public final LinkedBlockingQueue<byte[]> f9679e = new LinkedBlockingQueue<>();

    /* renamed from: g */
    public byte[] f9681g = new byte[0];

    /* renamed from: h */
    public int f9682h = -1;

    public TransferRtpDataChannel(long j) {
        super(true);
        this.f9680f = j;
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        this.f9682h = mVar.f23474a.getPort();
        return -1L;
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int min = Math.min(i2, this.f9681g.length);
        System.arraycopy(this.f9681g, 0, bArr, i, min);
        int i3 = min + 0;
        byte[] bArr2 = this.f9681g;
        this.f9681g = Arrays.copyOfRange(bArr2, min, bArr2.length);
        if (i3 == i2) {
            return i3;
        }
        try {
            byte[] poll = this.f9679e.poll(this.f9680f, TimeUnit.MILLISECONDS);
            if (poll == null) {
                return -1;
            }
            int min2 = Math.min(i2 - i3, poll.length);
            System.arraycopy(poll, 0, bArr, i + i3, min2);
            if (min2 < poll.length) {
                this.f9681g = Arrays.copyOfRange(poll, min2, poll.length);
            }
            return i3 + min2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
    }

    @Override // tencent.p216g6.RtpDataChannel
    /* renamed from: d */
    public String mo8477d() {
        C5817h0.m2426r(this.f9682h != -1);
        return C6958m0.m615n("RTP/AVP/TCP;unicast;interleaved=%d-%d", Integer.valueOf(this.f9682h), Integer.valueOf(this.f9682h + 1));
    }

    @Override // tencent.p216g6.RtpDataChannel
    /* renamed from: g */
    public int mo8476g() {
        return this.f9682h;
    }

    @Override // tencent.p216g6.RtspMessageChannel.AbstractC2132b
    /* renamed from: l */
    public void mo8447l(byte[] bArr) {
        this.f9679e.add(bArr);
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return null;
    }

    @Override // tencent.p216g6.RtpDataChannel
    /* renamed from: q */
    public RtspMessageChannel.AbstractC2132b mo8475q() {
        return this;
    }
}
