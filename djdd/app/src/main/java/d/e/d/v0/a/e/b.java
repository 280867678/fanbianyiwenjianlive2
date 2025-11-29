package d.e.d.v0.a.e;

import a.b.v.l.s;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import d.e.d.v0.a.c.c;
import d.e.d.v0.a.d.a;

/* compiled from: HeaderAndFooterWrapper.java */
/* loaded from: classes.dex */
public class b<T> extends RecyclerView.g<RecyclerView.d0> {

    /* renamed from: f  reason: collision with root package name */
    private static final int f9190f = 100000;

    /* renamed from: g  reason: collision with root package name */
    private static final int f9191g = 200000;

    /* renamed from: c  reason: collision with root package name */
    private s<View> f9192c = new s<>();

    /* renamed from: d  reason: collision with root package name */
    private s<View> f9193d = new s<>();

    /* renamed from: e  reason: collision with root package name */
    private RecyclerView.g f9194e;

    /* compiled from: HeaderAndFooterWrapper.java */
    /* loaded from: classes.dex */
    class a implements a.b {
        a() {
        }

        @Override // d.e.d.v0.a.d.a.b
        public int a(GridLayoutManager gridLayoutManager, GridLayoutManager.b bVar, int i2) {
            int b2 = b.this.b(i2);
            if (b.this.f9192c.c(b2) != null) {
                return gridLayoutManager.Z();
            }
            if (b.this.f9193d.c(b2) != null) {
                return gridLayoutManager.Z();
            }
            if (bVar != null) {
                return bVar.b(i2);
            }
            return 1;
        }
    }

    public b(RecyclerView.g gVar) {
        this.f9194e = gVar;
    }

    private boolean f(int i2) {
        return i2 >= g() + h();
    }

    private boolean g(int i2) {
        return i2 < g();
    }

    private int h() {
        return this.f9194e.a();
    }

    public void e() {
        this.f9192c.a();
        this.f9193d.a();
    }

    public int a() {
        return g() + f() + h();
    }

    public RecyclerView.d0 b(ViewGroup viewGroup, int i2) {
        if (this.f9192c.c(i2) != null) {
            return c.a(viewGroup.getContext(), this.f9192c.c(i2));
        }
        if (this.f9193d.c(i2) != null) {
            return c.a(viewGroup.getContext(), this.f9193d.c(i2));
        }
        return this.f9194e.b(viewGroup, i2);
    }

    public int f() {
        return this.f9193d.c();
    }

    public int g() {
        return this.f9192c.c();
    }

    public void a(RecyclerView recyclerView) {
        d.e.d.v0.a.d.a.a(this.f9194e, recyclerView, new a());
    }

    public void a(View view) {
        s<View> sVar = this.f9193d;
        sVar.c(sVar.c() + f9191g, view);
    }

    public int b(int i2) {
        if (g(i2)) {
            return this.f9192c.e(i2);
        }
        if (f(i2)) {
            return this.f9193d.e((i2 - g()) - h());
        }
        return this.f9194e.b(i2 - g());
    }

    public void b(RecyclerView.d0 d0Var, int i2) {
        if (!g(i2) && !f(i2)) {
            this.f9194e.b(d0Var, i2 - g());
        }
    }

    public void b(RecyclerView.d0 d0Var) {
        this.f9194e.b(d0Var);
        int i2 = d0Var.i();
        if (g(i2) || f(i2)) {
            d.e.d.v0.a.d.a.a(d0Var);
        }
    }

    public void b(View view) {
        s<View> sVar = this.f9192c;
        sVar.c(sVar.c() + f9190f, view);
    }
}
