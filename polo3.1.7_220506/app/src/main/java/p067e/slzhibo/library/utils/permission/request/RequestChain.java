package p067e.slzhibo.library.utils.permission.request;

/* renamed from: e.t.a.i.l0.d.g */
/* loaded from: classes2.dex */
public class RequestChain {

    /* renamed from: a */
    public BaseTask f20285a;

    /* renamed from: b */
    public BaseTask f20286b;

    /* renamed from: a */
    public void m1199a(BaseTask aVar) {
        if (this.f20285a == null) {
            this.f20285a = aVar;
        }
        BaseTask aVar2 = this.f20286b;
        if (aVar2 != null) {
            aVar2.f20264a = aVar;
        }
        this.f20286b = aVar;
    }

    /* renamed from: a */
    public void m1200a() {
        this.f20285a.request();
    }
}
