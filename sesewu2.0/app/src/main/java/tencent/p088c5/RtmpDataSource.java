package tencent.p088c5;

import android.net.Uri;
import net.butterflytv.rtmp_client.RtmpClient;
import tencent.p679v4.ExoPlayerLibraryInfo;
import tencent.p712w6.BaseDataSource;
import tencent.p712w6.DataSpec;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.c5.a */
/* loaded from: classes.dex */
public final class RtmpDataSource extends BaseDataSource {

    /* renamed from: e */
    public RtmpClient f6505e;

    /* renamed from: f */
    public Uri f6506f;

    static {
        ExoPlayerLibraryInfo.m2647a("goog.exo.rtmp");
    }

    public RtmpDataSource() {
        super(true);
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        m1886w(mVar);
        RtmpClient rtmpClient = new RtmpClient();
        this.f6505e = rtmpClient;
        String uri = mVar.f23474a.toString();
        long nativeAlloc = rtmpClient.nativeAlloc();
        rtmpClient.f5001a = nativeAlloc;
        if (nativeAlloc != 0) {
            int nativeOpen = rtmpClient.nativeOpen(uri, false, nativeAlloc, 10000, 10000);
            if (nativeOpen == 0) {
                this.f6506f = mVar.f23474a;
                m1885x(mVar);
                return -1L;
            }
            rtmpClient.f5001a = 0L;
            throw new RtmpClient.C0801a(nativeOpen);
        }
        throw new RtmpClient.C0801a(-2);
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        RtmpClient rtmpClient = this.f6505e;
        int i3 = C6958m0.f26345a;
        int nativeRead = rtmpClient.nativeRead(bArr, i, i2, rtmpClient.f5001a);
        if (nativeRead < 0 && nativeRead != -1) {
            throw new RtmpClient.C0801a(nativeRead);
        } else if (nativeRead == -1) {
            return -1;
        } else {
            m1888u(nativeRead);
            return nativeRead;
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        if (this.f6506f != null) {
            this.f6506f = null;
            m1887v();
        }
        RtmpClient rtmpClient = this.f6505e;
        if (rtmpClient != null) {
            rtmpClient.nativeClose(rtmpClient.f5001a);
            rtmpClient.f5001a = 0L;
            this.f6505e = null;
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return this.f6506f;
    }
}
