package p067e.p170j.p171a.p172a.p177l0.p178a;

import android.net.Uri;
import java.io.IOException;
import net.butterflytv.rtmp_client.RtmpClient;
import p067e.p170j.p171a.p172a.ExoPlayerLibraryInfo;
import p067e.p170j.p171a.p172a.p217v0.BaseDataSource;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;

/* renamed from: e.j.a.a.l0.a.a */
/* loaded from: classes.dex */
public final class RtmpDataSource extends BaseDataSource {

    /* renamed from: e */
    public RtmpClient f13754e;

    /* renamed from: f */
    public Uri f13755f;

    static {
        ExoPlayerLibraryInfo.m7788a("goog.exo.rtmp");
    }

    public RtmpDataSource() {
        super(true);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public long mo6398a(DataSpec lVar) throws RtmpClient.RtmpIOException {
        m6470b(lVar);
        this.f13754e = new RtmpClient();
        this.f13754e.m45a(lVar.f16295a.toString(), false);
        this.f13755f = lVar.f16295a;
        m6468c(lVar);
        return -1L;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: b */
    public Uri mo6397b() {
        return this.f13755f;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() {
        if (this.f13755f != null) {
            this.f13755f = null;
            m6469c();
        }
        RtmpClient rtmpClient = this.f13754e;
        if (rtmpClient != null) {
            rtmpClient.m46a();
            this.f13754e = null;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int a = this.f13754e.m44a(bArr, i, i2);
        if (a == -1) {
            return -1;
        }
        m6471a(a);
        return a;
    }
}
