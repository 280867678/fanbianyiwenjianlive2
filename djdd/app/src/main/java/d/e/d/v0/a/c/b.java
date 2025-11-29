package d.e.d.v0.a.c;

import a.b.v.l.s;

/* compiled from: ItemViewDelegateManager.java */
/* loaded from: classes.dex */
public class b<T> {

    /* renamed from: a  reason: collision with root package name */
    s<a<T>> f9182a = new s<>();

    public int a() {
        return this.f9182a.c();
    }

    public int b(int i2) {
        return a(i2).a();
    }

    public b<T> c(a<T> aVar) {
        if (aVar != null) {
            int b2 = this.f9182a.b((s<a<T>>) aVar);
            if (b2 >= 0) {
                this.f9182a.g(b2);
            }
            return this;
        }
        throw new NullPointerException("ItemViewDelegate is null");
    }

    public b<T> a(a<T> aVar) {
        int c2 = this.f9182a.c();
        if (aVar != null) {
            this.f9182a.c(c2, aVar);
        }
        return this;
    }

    public int b(a aVar) {
        return this.f9182a.b((s<a<T>>) aVar);
    }

    public b<T> a(int i2, a<T> aVar) {
        if (this.f9182a.c(i2) == null) {
            this.f9182a.c(i2, aVar);
            return this;
        }
        throw new IllegalArgumentException("An ItemViewDelegate is already registered for the viewType = " + i2 + ". Already registered ItemViewDelegate is " + this.f9182a.c(i2));
    }

    public b<T> c(int i2) {
        int d2 = this.f9182a.d(i2);
        if (d2 >= 0) {
            this.f9182a.g(d2);
        }
        return this;
    }

    public int a(T t, int i2) {
        for (int c2 = this.f9182a.c() - 1; c2 >= 0; c2--) {
            if (this.f9182a.h(c2).a(t, i2)) {
                return this.f9182a.e(c2);
            }
        }
        throw new IllegalArgumentException("No ItemViewDelegate added that matches position=" + i2 + " in data source");
    }

    public void a(c cVar, T t, int i2) {
        int c2 = this.f9182a.c();
        for (int i3 = 0; i3 < c2; i3++) {
            a<T> h2 = this.f9182a.h(i3);
            if (h2.a(t, i2)) {
                h2.a(cVar, t, i2);
                return;
            }
        }
        throw new IllegalArgumentException("No ItemViewDelegateManager added that matches position=" + i2 + " in data source");
    }

    public a a(int i2) {
        return this.f9182a.c(i2);
    }
}
