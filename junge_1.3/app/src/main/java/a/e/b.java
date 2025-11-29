package a.e;

import java.util.Map;

/* loaded from: classes.dex */
public class b extends g<E, E> {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f559d;

    public b(c cVar) {
        this.f559d = cVar;
    }

    @Override // a.e.g
    public void a() {
        this.f559d.clear();
    }

    @Override // a.e.g
    public Object b(int i, int i2) {
        return this.f559d.f563c[i];
    }

    @Override // a.e.g
    public Map<E, E> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // a.e.g
    public int d() {
        return this.f559d.f564d;
    }

    @Override // a.e.g
    public int e(Object obj) {
        return this.f559d.indexOf(obj);
    }

    @Override // a.e.g
    public int f(Object obj) {
        return this.f559d.indexOf(obj);
    }

    @Override // a.e.g
    public void g(E e2, E e3) {
        this.f559d.add(e2);
    }

    @Override // a.e.g
    public void h(int i) {
        this.f559d.e(i);
    }

    @Override // a.e.g
    public E i(int i, E e2) {
        throw new UnsupportedOperationException("not a map");
    }
}
