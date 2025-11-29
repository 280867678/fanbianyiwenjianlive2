package d.e.d.v0.a.e;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import d.e.d.v0.a.c.c;
import d.e.d.v0.a.d.a;

/* compiled from: EmptyWrapper.java */
/* loaded from: classes.dex */
public class a<T> extends RecyclerView.g<RecyclerView.d0> {
    public static final int ITEM_TYPE_EMPTY = 2147483646;

    /* renamed from: c  reason: collision with root package name */
    private RecyclerView.g f9186c;

    /* renamed from: d  reason: collision with root package name */
    private View f9187d;

    /* renamed from: e  reason: collision with root package name */
    private int f9188e;

    /* compiled from: EmptyWrapper.java */
    /* renamed from: d.e.d.v0.a.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0261a implements a.b {
        C0261a() {
        }

        @Override // d.e.d.v0.a.d.a.b
        public int a(GridLayoutManager gridLayoutManager, GridLayoutManager.b bVar, int i2) {
            if (a.this.e()) {
                return gridLayoutManager.Z();
            }
            if (bVar != null) {
                return bVar.b(i2);
            }
            return 1;
        }
    }

    public a(RecyclerView.g gVar) {
        this.f9186c = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        return !(this.f9187d == null && this.f9188e == 0) && this.f9186c.a() == 0;
    }

    public RecyclerView.d0 b(ViewGroup viewGroup, int i2) {
        if (!e()) {
            return this.f9186c.b(viewGroup, i2);
        }
        if (this.f9187d != null) {
            return c.a(viewGroup.getContext(), this.f9187d);
        }
        return c.a(viewGroup.getContext(), viewGroup, this.f9188e);
    }

    public void f(int i2) {
        this.f9188e = i2;
    }

    public void a(RecyclerView recyclerView) {
        d.e.d.v0.a.d.a.a(this.f9186c, recyclerView, new C0261a());
    }

    public int a() {
        if (e()) {
            return 1;
        }
        return this.f9186c.a();
    }

    public void a(View view) {
        this.f9187d = view;
    }

    public void b(RecyclerView.d0 d0Var) {
        this.f9186c.b(d0Var);
        if (e()) {
            d.e.d.v0.a.d.a.a(d0Var);
        }
    }

    public int b(int i2) {
        return e() ? ITEM_TYPE_EMPTY : this.f9186c.b(i2);
    }

    public void b(RecyclerView.d0 d0Var, int i2) {
        if (!e()) {
            this.f9186c.b(d0Var, i2);
        }
    }
}
