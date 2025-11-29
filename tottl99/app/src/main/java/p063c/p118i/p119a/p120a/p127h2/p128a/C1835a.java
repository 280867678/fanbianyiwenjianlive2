package p063c.p118i.p119a.p120a.p127h2.p128a;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4509i;
import com.google.android.exoplayer2.upstream.C4558r;
import net.butterflytv.rtmp_client.RtmpClient;
import p063c.p118i.p119a.p120a.C2497t0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.h2.a.a */
/* loaded from: classes.dex */
public final class C1835a extends AbstractC4509i {

    /* renamed from: f */
    private RtmpClient f7939f;

    /* renamed from: g */
    private Uri f7940g;

    static {
        C2497t0.m12341a("goog.exo.rtmp");
    }

    public C1835a() {
        super(true);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        mo15755r(c4558r);
        RtmpClient rtmpClient = new RtmpClient();
        this.f7939f = rtmpClient;
        rtmpClient.mo26413b(c4558r.f17528a.toString(), false);
        this.f7940g = c4558r.f17528a;
        mo15756s(c4558r);
        return -1L;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        if (this.f7940g != null) {
            this.f7940g = null;
            mo15754q();
        }
        RtmpClient rtmpClient = this.f7939f;
        if (rtmpClient != null) {
            rtmpClient.mo26412a();
            this.f7939f = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        return this.f7940g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        int mo26414c = ((RtmpClient) C2458p0.m11962i(this.f7939f)).mo26414c(bArr, i, i2);
        if (mo26414c == -1) {
            return -1;
        }
        mo15753p(mo26414c);
        return mo26414c;
    }
}
