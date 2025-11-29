package i.b.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AsyncPoster.java */
/* loaded from: classes.dex */
public class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final i f12590a = new i();

    /* renamed from: b  reason: collision with root package name */
    private final c f12591b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(c cVar) {
        this.f12591b = cVar;
    }

    public void a(n nVar, Object obj) {
        this.f12590a.a(h.a(nVar, obj));
        this.f12591b.a().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        h a2 = this.f12590a.a();
        if (a2 != null) {
            this.f12591b.a(a2);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
