package e.j.a.a.l0.a;

import android.net.Uri;
import e.j.a.a.n;
import e.j.a.a.v0.f;
import e.j.a.a.v0.l;
import java.io.IOException;
import net.butterflytv.rtmp_client.RtmpClient;

/* compiled from: RtmpDataSource.java */
/* loaded from: classes.dex */
public final class a extends f {

    /* renamed from: e  reason: collision with root package name */
    public RtmpClient f9150e;

    /* renamed from: f  reason: collision with root package name */
    public Uri f9151f;

    static {
        n.a("goog.exo.rtmp");
    }

    public a() {
        super(true);
    }

    @Override // e.j.a.a.v0.j
    public long a(l lVar) throws RtmpClient.RtmpIOException {
        b(lVar);
        this.f9150e = new RtmpClient();
        this.f9150e.a(lVar.f10750a.toString(), false);
        this.f9151f = lVar.f10750a;
        c(lVar);
        return -1L;
    }

    @Override // e.j.a.a.v0.j
    public Uri b() {
        return this.f9151f;
    }

    @Override // e.j.a.a.v0.j
    public void close() {
        if (this.f9151f != null) {
            this.f9151f = null;
            c();
        }
        RtmpClient rtmpClient = this.f9150e;
        if (rtmpClient != null) {
            rtmpClient.a();
            this.f9150e = null;
        }
    }

    @Override // e.j.a.a.v0.j
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int a2 = this.f9150e.a(bArr, i2, i3);
        if (a2 == -1) {
            return -1;
        }
        a(a2);
        return a2;
    }
}
