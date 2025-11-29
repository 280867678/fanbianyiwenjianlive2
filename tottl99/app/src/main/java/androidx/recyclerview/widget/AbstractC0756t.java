package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.t */
/* loaded from: classes.dex */
public abstract class AbstractC0756t extends RecyclerView.AbstractC0676r {

    /* renamed from: a */
    RecyclerView f3857a;

    /* renamed from: b */
    private Scroller f3858b;

    /* renamed from: c */
    private final RecyclerView.AbstractC0678t f3859c = new C0757a();

    /* renamed from: androidx.recyclerview.widget.t$a */
    /* loaded from: classes.dex */
    class C0757a extends RecyclerView.AbstractC0678t {

        /* renamed from: a */
        boolean f3860a = false;

        C0757a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0678t
        /* renamed from: a */
        public void mo4199a(RecyclerView recyclerView, int i) {
            super.mo4199a(recyclerView, i);
            if (i != 0 || !this.f3860a) {
                return;
            }
            this.f3860a = false;
            AbstractC0756t.this.mo4578j();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0678t
        /* renamed from: b */
        public void mo4200b(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.f3860a = true;
        }
    }

    /* renamed from: e */
    private void m4417e() {
        this.f3857a.mo3792c1(this.f3859c);
        this.f3857a.setOnFlingListener(null);
    }

    /* renamed from: h */
    private void m4418h() {
        if (this.f3857a.getOnFlingListener() == null) {
            this.f3857a.mo3847l(this.f3859c);
            this.f3857a.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    /* renamed from: i */
    private boolean m4419i(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        RecyclerView.AbstractC0686z mo4549d;
        int mo4551g;
        if (!(layoutManager instanceof RecyclerView.AbstractC0686z.AbstractC0688b) || (mo4549d = mo4549d(layoutManager)) == null || (mo4551g = mo4551g(layoutManager, i, i2)) == -1) {
            return false;
        }
        mo4549d.mo4271p(mo4551g);
        layoutManager.mo3958U1(mo4549d);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0676r
    /* renamed from: a */
    public boolean mo4195a(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = this.f3857a.getLayoutManager();
        if (layoutManager == null || this.f3857a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f3857a.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && m4419i(layoutManager, i, i2);
    }

    /* renamed from: b */
    public void mo4577b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3857a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m4417e();
        }
        this.f3857a = recyclerView;
        if (recyclerView == null) {
            return;
        }
        m4418h();
        this.f3858b = new Scroller(this.f3857a.getContext(), new DecelerateInterpolator());
        mo4578j();
    }

    /* renamed from: c */
    public abstract int[] mo4548c(RecyclerView.LayoutManager layoutManager, View view);

    /* renamed from: d */
    protected abstract RecyclerView.AbstractC0686z mo4549d(RecyclerView.LayoutManager layoutManager);

    /* renamed from: f */
    public abstract View mo4550f(RecyclerView.LayoutManager layoutManager);

    /* renamed from: g */
    public abstract int mo4551g(RecyclerView.LayoutManager layoutManager, int i, int i2);

    /* renamed from: j */
    void mo4578j() {
        RecyclerView.LayoutManager layoutManager;
        View mo4550f;
        RecyclerView recyclerView = this.f3857a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (mo4550f = mo4550f(layoutManager)) == null) {
            return;
        }
        int[] mo4548c = mo4548c(layoutManager, mo4550f);
        if (mo4548c[0] == 0 && mo4548c[1] == 0) {
            return;
        }
        this.f3857a.mo3868p1(mo4548c[0], mo4548c[1]);
    }
}
