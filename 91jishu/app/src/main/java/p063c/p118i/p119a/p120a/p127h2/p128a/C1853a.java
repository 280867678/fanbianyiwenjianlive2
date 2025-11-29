package p063c.p118i.p119a.p120a.p127h2.p128a;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4531i;
import com.google.android.exoplayer2.upstream.C4580r;
import net.butterflytv.rtmp_client.RtmpClient;
import p063c.p118i.p119a.p120a.C2515t0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.h2.a.a */
/* loaded from: classes.dex */
public final class C1853a extends AbstractC4531i {

    /* renamed from: f */
    private RtmpClient f7945f;

    /* renamed from: g */
    private Uri f7946g;

    static {
        C2515t0.m17054a("goog.exo.rtmp");
    }

    public C1853a() {
        super(true);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        m11190r(c4580r);
        RtmpClient rtmpClient = new RtmpClient();
        this.f7945f = rtmpClient;
        rtmpClient.m190b(c4580r.f17541a.toString(), false);
        this.f7946g = c4580r.f17541a;
        m11189s(c4580r);
        return -1L;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        if (this.f7946g != null) {
            this.f7946g = null;
            m11191q();
        }
        RtmpClient rtmpClient = this.f7945f;
        if (rtmpClient != null) {
            rtmpClient.m191a();
            this.f7945f = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        return this.f7946g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        int m189c = ((RtmpClient) C2476p0.m17387i(this.f7945f)).m189c(bArr, i, i2);
        if (m189c == -1) {
            return -1;
        }
        m11192p(m189c);
        return m189c;
    }
}
