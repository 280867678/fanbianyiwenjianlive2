package a.b.w.e.b;

import a.b.a.g0;
import a.b.a.h0;
import a.b.w.e.b.a;
import a.b.w.g.a;
import a.b.w.g.d;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.RecyclerView.d0;
import java.util.List;

/* compiled from: ListAdapter.java */
/* loaded from: classes.dex */
public abstract class c<T, VH extends RecyclerView.d0> extends RecyclerView.g<VH> {

    /* renamed from: c  reason: collision with root package name */
    private final b<T> f743c;

    protected c(@g0 d.AbstractC0046d<T> dVar) {
        this.f743c = new b<>(new a(this), new a.C0041a(dVar).a());
    }

    public void a(@h0 List<T> list) {
        this.f743c.a(list);
    }

    protected T f(int i2) {
        return this.f743c.a().get(i2);
    }

    public int a() {
        return this.f743c.a().size();
    }

    protected c(@g0 a<T> aVar) {
        this.f743c = new b<>(new a.b.w.g.a(this), aVar);
    }
}
