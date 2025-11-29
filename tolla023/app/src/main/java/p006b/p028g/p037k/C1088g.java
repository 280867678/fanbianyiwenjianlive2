package p006b.p028g.p037k;

/* renamed from: b.g.k.g */
/* loaded from: classes.dex */
public class C1088g<T> extends C1087f<T> {

    /* renamed from: c */
    private final Object f5629c = new Object();

    public C1088g(int i) {
        super(i);
    }

    @Override // p006b.p028g.p037k.C1087f, p006b.p028g.p037k.AbstractC1086e
    /* renamed from: a */
    public boolean mo13839a(T t) {
        boolean mo13839a;
        synchronized (this.f5629c) {
            mo13839a = super.mo13839a(t);
        }
        return mo13839a;
    }

    @Override // p006b.p028g.p037k.C1087f, p006b.p028g.p037k.AbstractC1086e
    /* renamed from: b */
    public T mo13838b() {
        T t;
        synchronized (this.f5629c) {
            t = (T) super.mo13838b();
        }
        return t;
    }
}
