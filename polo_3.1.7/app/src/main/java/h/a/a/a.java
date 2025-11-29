package h.a.a;

/* compiled from: AsyncPoster.java */
/* loaded from: classes2.dex */
public class a implements Runnable, k {

    /* renamed from: b  reason: collision with root package name */
    public final j f14640b = new j();

    /* renamed from: c  reason: collision with root package name */
    public final c f14641c;

    public a(c cVar) {
        this.f14641c = cVar;
    }

    @Override // h.a.a.k
    public void a(p pVar, Object obj) {
        this.f14640b.a(i.a(pVar, obj));
        this.f14641c.a().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        i a2 = this.f14640b.a();
        if (a2 != null) {
            this.f14641c.a(a2);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
