package i.b.a.q;

/* compiled from: ThrowableFailureEvent.java */
/* loaded from: classes.dex */
public class h implements g {

    /* renamed from: a  reason: collision with root package name */
    protected final Throwable f12704a;

    /* renamed from: b  reason: collision with root package name */
    protected final boolean f12705b;

    /* renamed from: c  reason: collision with root package name */
    private Object f12706c;

    public h(Throwable th) {
        this.f12704a = th;
        this.f12705b = false;
    }

    @Override // i.b.a.q.g
    public Object a() {
        return this.f12706c;
    }

    public Throwable b() {
        return this.f12704a;
    }

    public boolean c() {
        return this.f12705b;
    }

    @Override // i.b.a.q.g
    public void a(Object obj) {
        this.f12706c = obj;
    }

    public h(Throwable th, boolean z) {
        this.f12704a = th;
        this.f12705b = z;
    }
}
