package a.r.c;

import android.view.View;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class y extends RecyclerView.n {

    /* renamed from: a  reason: collision with root package name */
    public RecyclerView f1361a;

    /* renamed from: b  reason: collision with root package name */
    public Scroller f1362b;

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView.p f1363c = new a();

    /* loaded from: classes.dex */
    public class a extends RecyclerView.p {

        /* renamed from: a  reason: collision with root package name */
        public boolean f1364a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void a(RecyclerView recyclerView, int i) {
            if (i == 0 && this.f1364a) {
                this.f1364a = false;
                y.this.c();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void b(RecyclerView recyclerView, int i, int i2) {
            if (i != 0 || i2 != 0) {
                this.f1364a = true;
            }
        }
    }

    public abstract int[] a(RecyclerView.l lVar, View view);

    public abstract View b(RecyclerView.l lVar);

    public void c() {
        RecyclerView.l layoutManager;
        View b2;
        RecyclerView recyclerView = this.f1361a;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (b2 = b(layoutManager)) != null) {
            int[] a2 = a(layoutManager, b2);
            if (a2[0] != 0 || a2[1] != 0) {
                this.f1361a.k0(a2[0], a2[1], null, Integer.MIN_VALUE, false);
            }
        }
    }
}
