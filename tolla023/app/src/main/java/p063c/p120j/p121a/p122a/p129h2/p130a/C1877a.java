package p063c.p120j.p121a.p122a.p129h2.p130a;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4604i;
import com.google.android.exoplayer2.upstream.C4653r;
import net.butterflytv.rtmp_client.RtmpClient;
import p063c.p120j.p121a.p122a.C2539t0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.h2.a.a */
/* loaded from: classes.dex */
public final class C1877a extends AbstractC4604i {

    /* renamed from: f */
    private RtmpClient f7973f;

    /* renamed from: g */
    private Uri f7974g;

    static {
        C2539t0.m18061a("goog.exo.rtmp");
    }

    public C1877a() {
        super(true);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        m12100r(c4653r);
        RtmpClient rtmpClient = new RtmpClient();
        this.f7973f = rtmpClient;
        rtmpClient.m190b(c4653r.f17714a.toString(), false);
        this.f7974g = c4653r.f17714a;
        m12099s(c4653r);
        return -1L;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        if (this.f7974g != null) {
            this.f7974g = null;
            m12101q();
        }
        RtmpClient rtmpClient = this.f7973f;
        if (rtmpClient != null) {
            rtmpClient.m191a();
            this.f7973f = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        return this.f7974g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        int m189c = ((RtmpClient) C2500p0.m18394i(this.f7973f)).m189c(bArr, i, i2);
        if (m189c == -1) {
            return -1;
        }
        m12102p(m189c);
        return m189c;
    }
}
