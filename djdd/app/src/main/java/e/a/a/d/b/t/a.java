package e.a.a.d.b.t;

import e.a.a.d.b.t.c;

/* compiled from: FinitePool.java */
/* loaded from: classes.dex */
class a<T extends c<T>> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final d<T> f11330a;

    /* renamed from: b  reason: collision with root package name */
    private final int f11331b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f11332c;

    /* renamed from: d  reason: collision with root package name */
    private T f11333d;

    /* renamed from: e  reason: collision with root package name */
    private int f11334e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(d<T> dVar) {
        this.f11330a = dVar;
        this.f11331b = 0;
        this.f11332c = true;
    }

    @Override // e.a.a.d.b.t.b
    public T a() {
        T t = this.f11333d;
        if (t != null) {
            this.f11333d = (T) ((c) t.b());
            this.f11334e--;
        } else {
            t = this.f11330a.a();
        }
        if (t != null) {
            t.a(null);
            t.a(false);
            this.f11330a.a(t);
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(d<T> dVar, int i2) {
        if (i2 > 0) {
            this.f11330a = dVar;
            this.f11331b = i2;
            this.f11332c = false;
            return;
        }
        throw new IllegalArgumentException("The pool limit must be > 0");
    }

    @Override // e.a.a.d.b.t.b
    public void a(T t) {
        if (!t.a()) {
            if (this.f11332c || this.f11334e < this.f11331b) {
                this.f11334e++;
                t.a(this.f11333d);
                t.a(true);
                this.f11333d = t;
            }
            this.f11330a.b(t);
            return;
        }
        System.out.print("[FinitePool] Element is already in pool: " + t);
    }
}
