package master.flame.danmaku.danmaku.model.p521a;

import master.flame.danmaku.danmaku.model.p521a.AbstractC19873c;

/* renamed from: master.flame.danmaku.danmaku.model.a.f */
/* loaded from: classes.dex */
class C19876f<T extends AbstractC19873c<T>> implements AbstractC19872b<T> {

    /* renamed from: a */
    private final AbstractC19872b<T> f60715a;

    /* renamed from: b */
    private final Object f60716b;

    public C19876f(AbstractC19872b<T> bVar) {
        this.f60715a = bVar;
        this.f60716b = this;
    }

    public C19876f(AbstractC19872b<T> bVar, Object obj) {
        this.f60715a = bVar;
        this.f60716b = obj;
    }

    @Override // master.flame.danmaku.danmaku.model.p521a.AbstractC19872b
    /* renamed from: a */
    public T mo9080a() {
        T a;
        synchronized (this.f60716b) {
            a = this.f60715a.mo9080a();
        }
        return a;
    }

    @Override // master.flame.danmaku.danmaku.model.p521a.AbstractC19872b
    /* renamed from: a */
    public void mo9079a(T t) {
        synchronized (this.f60716b) {
            this.f60715a.mo9079a(t);
        }
    }
}
