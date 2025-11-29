package p006b.p028g.p037k;

/* renamed from: b.g.k.g */
/* loaded from: classes.dex */
public class C1062g<T> extends C1061f<T> {

    /* renamed from: c */
    private final Object f5638c = new Object();

    public C1062g(int i) {
        super(i);
    }

    @Override // p006b.p028g.p037k.C1061f, p006b.p028g.p037k.AbstractC1060e
    /* renamed from: a */
    public boolean mo5914a(T t) {
        boolean mo5914a;
        synchronized (this.f5638c) {
            mo5914a = super.mo5914a(t);
        }
        return mo5914a;
    }

    @Override // p006b.p028g.p037k.C1061f, p006b.p028g.p037k.AbstractC1060e
    /* renamed from: b */
    public T mo5915b() {
        T t;
        synchronized (this.f5638c) {
            t = (T) super.mo5915b();
        }
        return t;
    }
}
