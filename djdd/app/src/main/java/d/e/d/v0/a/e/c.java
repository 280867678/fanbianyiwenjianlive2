package d.e.d.v0.a.e;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import android.view.ViewGroup;
import d.e.d.v0.a.d.a;

/* compiled from: LoadMoreWrapper.java */
/* loaded from: classes.dex */
public class c<T> extends RecyclerView.g<RecyclerView.d0> {
    public static final int ITEM_TYPE_LOAD_MORE = 2147483645;

    /* renamed from: c  reason: collision with root package name */
    private RecyclerView.g f9196c;

    /* renamed from: d  reason: collision with root package name */
    private View f9197d;

    /* renamed from: e  reason: collision with root package name */
    private int f9198e;

    /* renamed from: f  reason: collision with root package name */
    private b f9199f;

    /* compiled from: LoadMoreWrapper.java */
    /* loaded from: classes.dex */
    class a implements a.b {
        a() {
        }

        @Override // d.e.d.v0.a.d.a.b
        public int a(GridLayoutManager gridLayoutManager, GridLayoutManager.b bVar, int i2) {
            if (c.this.g(i2)) {
                return gridLayoutManager.Z();
            }
            if (bVar != null) {
                return bVar.b(i2);
            }
            return 1;
        }
    }

    /* compiled from: LoadMoreWrapper.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    public c(RecyclerView.g gVar) {
        this.f9196c = gVar;
    }

    private boolean e() {
        return (this.f9197d == null && this.f9198e == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(int i2) {
        return e() && i2 >= this.f9196c.a();
    }

    public int b(int i2) {
        return g(i2) ? ITEM_TYPE_LOAD_MORE : this.f9196c.b(i2);
    }

    public c f(int i2) {
        this.f9198e = i2;
        return this;
    }

    private void e(RecyclerView.d0 d0Var) {
        StaggeredGridLayoutManager.LayoutParams layoutParams = d0Var.a.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            layoutParams.a(true);
        }
    }

    public void a(RecyclerView recyclerView) {
        d.e.d.v0.a.d.a.a(this.f9196c, recyclerView, new a());
    }

    public int a() {
        return this.f9196c.a() + (e() ? 1 : 0);
    }

    public RecyclerView.d0 b(ViewGroup viewGroup, int i2) {
        if (i2 != 2147483645) {
            return this.f9196c.b(viewGroup, i2);
        }
        if (this.f9197d != null) {
            return d.e.d.v0.a.c.c.a(viewGroup.getContext(), this.f9197d);
        }
        return d.e.d.v0.a.c.c.a(viewGroup.getContext(), viewGroup, this.f9198e);
    }

    public c a(b bVar) {
        if (bVar != null) {
            this.f9199f = bVar;
        }
        return this;
    }

    public c a(View view) {
        this.f9197d = view;
        return this;
    }

    public void b(RecyclerView.d0 d0Var, int i2) {
        if (g(i2)) {
            b bVar = this.f9199f;
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        this.f9196c.b(d0Var, i2);
    }

    public void b(RecyclerView.d0 d0Var) {
        this.f9196c.b(d0Var);
        if (g(d0Var.i())) {
            e(d0Var);
        }
    }
}
