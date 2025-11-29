package e.t.a.i.l0.d;

/* compiled from: RequestChain.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public a f14034a;

    /* renamed from: b  reason: collision with root package name */
    public a f14035b;

    public void a(a aVar) {
        if (this.f14034a == null) {
            this.f14034a = aVar;
        }
        a aVar2 = this.f14035b;
        if (aVar2 != null) {
            aVar2.f14021a = aVar;
        }
        this.f14035b = aVar;
    }

    public void a() {
        this.f14034a.request();
    }
}
