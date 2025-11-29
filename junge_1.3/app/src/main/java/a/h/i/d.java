package a.h.i;

/* loaded from: classes.dex */
public class d<T> extends c<T> {

    /* renamed from: c  reason: collision with root package name */
    public final Object f890c = new Object();

    public d(int i) {
        super(i);
    }

    @Override // a.h.i.c
    public T a() {
        T t;
        synchronized (this.f890c) {
            t = (T) super.a();
        }
        return t;
    }

    @Override // a.h.i.c
    public boolean b(T t) {
        boolean b2;
        synchronized (this.f890c) {
            b2 = super.b(t);
        }
        return b2;
    }
}
