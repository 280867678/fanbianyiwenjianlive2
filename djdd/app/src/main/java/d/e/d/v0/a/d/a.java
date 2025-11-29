package d.e.d.v0.a.d;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;

/* compiled from: WrapperUtils.java */
/* loaded from: classes.dex */
public class a {

    /* compiled from: WrapperUtils.java */
    /* renamed from: d.e.d.v0.a.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0260a extends GridLayoutManager.b {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f9183c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ GridLayoutManager f9184d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ GridLayoutManager.b f9185e;

        C0260a(b bVar, GridLayoutManager gridLayoutManager, GridLayoutManager.b bVar2) {
            this.f9183c = bVar;
            this.f9184d = gridLayoutManager;
            this.f9185e = bVar2;
        }

        public int b(int i2) {
            return this.f9183c.a(this.f9184d, this.f9185e, i2);
        }
    }

    /* compiled from: WrapperUtils.java */
    /* loaded from: classes.dex */
    public interface b {
        int a(GridLayoutManager gridLayoutManager, GridLayoutManager.b bVar, int i2);
    }

    public static void a(RecyclerView.g gVar, RecyclerView recyclerView, b bVar) {
        gVar.a(recyclerView);
        GridLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = layoutManager;
            gridLayoutManager.a(new C0260a(bVar, gridLayoutManager, gridLayoutManager.a0()));
            gridLayoutManager.m(gridLayoutManager.Z());
        }
    }

    public static void a(RecyclerView.d0 d0Var) {
        StaggeredGridLayoutManager.LayoutParams layoutParams = d0Var.a.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            layoutParams.a(true);
        }
    }
}
