package p006b.p028g.p037k;

/* renamed from: b.g.k.g */
/* loaded from: classes.dex */
public class C1080g<T> extends C1079f<T> {

    /* renamed from: c */
    private final Object f5644c = new Object();

    public C1080g(int i) {
        super(i);
    }

    @Override // p006b.p028g.p037k.C1079f, p006b.p028g.p037k.AbstractC1078e
    /* renamed from: a */
    public boolean mo12928a(T t) {
        boolean mo12928a;
        synchronized (this.f5644c) {
            mo12928a = super.mo12928a(t);
        }
        return mo12928a;
    }

    @Override // p006b.p028g.p037k.C1079f, p006b.p028g.p037k.AbstractC1078e
    /* renamed from: b */
    public T mo12927b() {
        T t;
        synchronized (this.f5644c) {
            t = (T) super.mo12927b();
        }
        return t;
    }
}
