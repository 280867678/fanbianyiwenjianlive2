package master.flame.danmaku.danmaku.model.p521a;

import master.flame.danmaku.danmaku.model.p521a.AbstractC19873c;

/* renamed from: master.flame.danmaku.danmaku.model.a.a */
/* loaded from: classes.dex */
class C19871a<T extends AbstractC19873c<T>> implements AbstractC19872b<T> {

    /* renamed from: a */
    private final AbstractC19874d<T> f60710a;

    /* renamed from: b */
    private final int f60711b;

    /* renamed from: c */
    private final boolean f60712c;

    /* renamed from: d */
    private T f60713d;

    /* renamed from: e */
    private int f60714e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C19871a(AbstractC19874d<T> dVar) {
        this.f60710a = dVar;
        this.f60711b = 0;
        this.f60712c = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C19871a(AbstractC19874d<T> dVar, int i) {
        if (i > 0) {
            this.f60710a = dVar;
            this.f60711b = i;
            this.f60712c = false;
            return;
        }
        throw new IllegalArgumentException("The pool limit must be > 0");
    }

    @Override // master.flame.danmaku.danmaku.model.p521a.AbstractC19872b
    /* renamed from: a */
    public T mo9080a() {
        T t = this.f60713d;
        if (t != null) {
            this.f60713d = (T) t.mo8954m();
            this.f60714e--;
        } else {
            t = this.f60710a.mo8942b();
        }
        if (t != null) {
            t.mo8960a(null);
            t.mo8958a(false);
            this.f60710a.mo8941b(t);
        }
        return t;
    }

    @Override // master.flame.danmaku.danmaku.model.p521a.AbstractC19872b
    /* renamed from: a */
    public void mo9079a(T t) {
        if (!t.mo8955l()) {
            if (this.f60712c || this.f60714e < this.f60711b) {
                this.f60714e++;
                t.mo8960a(this.f60713d);
                t.mo8958a(true);
                this.f60713d = t;
            }
            this.f60710a.mo8944a(t);
            return;
        }
        System.out.print("[FinitePool] Element is already in pool: " + t);
    }
}
