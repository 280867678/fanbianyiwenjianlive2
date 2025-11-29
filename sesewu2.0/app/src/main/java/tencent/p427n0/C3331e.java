package tencent.p427n0;

/* compiled from: Pools.java */
/* renamed from: tencent.n0.e */
/* loaded from: classes.dex */
public class C3331e<T> extends C3330d<T> {

    /* renamed from: c */
    public final Object f14145c = new Object();

    public C3331e(int i) {
        super(i);
    }

    @Override // tencent.p427n0.C3330d, tencent.p427n0.Pools
    /* renamed from: a */
    public boolean mo6911a(T t) {
        boolean a;
        synchronized (this.f14145c) {
            a = super.mo6911a(t);
        }
        return a;
    }

    @Override // tencent.p427n0.C3330d, tencent.p427n0.Pools
    /* renamed from: b */
    public T mo6910b() {
        T t;
        synchronized (this.f14145c) {
            t = (T) super.mo6910b();
        }
        return t;
    }
}
