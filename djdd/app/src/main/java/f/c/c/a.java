package f.c.c;

import android.os.Handler;
import f.a.b.b;
import f.c.d.e;
import f.d.c;

/* compiled from: ApiID.java */
/* loaded from: classes.dex */
public class a implements e {

    /* renamed from: d  reason: collision with root package name */
    private static final String f11482d = "mtopsdk.ApiID";

    /* renamed from: a  reason: collision with root package name */
    private com.taobao.tao.remotebusiness.b.e f11483a;

    /* renamed from: b  reason: collision with root package name */
    private volatile c f11484b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f11485c = false;

    public a(c cVar, com.taobao.tao.remotebusiness.b.e eVar) {
        this.f11484b = cVar;
        this.f11483a = eVar;
    }

    public void a(c cVar) {
        this.f11484b = cVar;
    }

    public c b() {
        return this.f11484b;
    }

    public com.taobao.tao.remotebusiness.b.e c() {
        return this.f11483a;
    }

    public boolean d() {
        return this.f11485c;
    }

    public a e() {
        return a((Handler) null);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("ApiID [call=");
        sb.append(this.f11484b);
        sb.append(", mtopContext=");
        sb.append(this.f11483a);
        sb.append("]");
        return sb.toString();
    }

    public boolean a() {
        if (this.f11484b != null) {
            this.f11484b.cancel();
            this.f11485c = true;
        }
        return true;
    }

    public a a(Handler handler) {
        com.taobao.tao.remotebusiness.b.e eVar = this.f11483a;
        if (eVar == null) {
            return null;
        }
        eVar.d.Q = handler;
        b bVar = eVar.a.e().L;
        if (bVar != null) {
            bVar.a(null, this.f11483a);
        }
        f.a.c.a.a(bVar, this.f11483a);
        return new a(null, this.f11483a);
    }
}
