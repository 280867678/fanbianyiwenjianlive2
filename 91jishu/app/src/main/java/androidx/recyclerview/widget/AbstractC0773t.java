package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.t */
/* loaded from: classes.dex */
public abstract class AbstractC0773t extends RecyclerView.AbstractC0693r {

    /* renamed from: a */
    RecyclerView f3863a;

    /* renamed from: b */
    private Scroller f3864b;

    /* renamed from: c */
    private final RecyclerView.AbstractC0695t f3865c = new C0774a();

    /* renamed from: androidx.recyclerview.widget.t$a */
    /* loaded from: classes.dex */
    class C0774a extends RecyclerView.AbstractC0695t {

        /* renamed from: a */
        boolean f3866a = false;

        C0774a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: a */
        public void mo8020a(RecyclerView recyclerView, int i) {
            super.mo8020a(recyclerView, i);
            if (i != 0 || !this.f3866a) {
                return;
            }
            this.f3866a = false;
            AbstractC0773t.this.m23084j();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: b */
        public void mo6483b(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.f3866a = true;
        }
    }

    /* renamed from: e */
    private void m23088e() {
        this.f3863a.m23746c1(this.f3865c);
        this.f3863a.setOnFlingListener(null);
    }

    /* renamed from: h */
    private void m23086h() {
        if (this.f3863a.getOnFlingListener() == null) {
            this.f3863a.m23721l(this.f3865c);
            this.f3863a.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    /* renamed from: i */
    private boolean m23085i(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        RecyclerView.AbstractC0703z mo23089d;
        int mo23087g;
        if (!(layoutManager instanceof RecyclerView.AbstractC0703z.AbstractC0705b) || (mo23089d = mo23089d(layoutManager)) == null || (mo23087g = mo23087g(layoutManager, i, i2)) == -1) {
            return false;
        }
        mo23089d.m23461p(mo23087g);
        layoutManager.m23636U1(mo23089d);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0693r
    /* renamed from: a */
    public boolean mo23092a(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = this.f3863a.getLayoutManager();
        if (layoutManager == null || this.f3863a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f3863a.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && m23085i(layoutManager, i, i2);
    }

    /* renamed from: b */
    public void m23091b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3863a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m23088e();
        }
        this.f3863a = recyclerView;
        if (recyclerView == null) {
            return;
        }
        m23086h();
        this.f3864b = new Scroller(this.f3863a.getContext(), new DecelerateInterpolator());
        m23084j();
    }

    /* renamed from: c */
    public abstract int[] mo23090c(RecyclerView.LayoutManager layoutManager, View view);

    /* renamed from: d */
    protected abstract RecyclerView.AbstractC0703z mo23089d(RecyclerView.LayoutManager layoutManager);

    /* renamed from: f */
    public abstract View mo22777f(RecyclerView.LayoutManager layoutManager);

    /* renamed from: g */
    public abstract int mo23087g(RecyclerView.LayoutManager layoutManager, int i, int i2);

    /* renamed from: j */
    void m23084j() {
        RecyclerView.LayoutManager layoutManager;
        View mo22777f;
        RecyclerView recyclerView = this.f3863a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (mo22777f = mo22777f(layoutManager)) == null) {
            return;
        }
        int[] mo23090c = mo23090c(layoutManager, mo22777f);
        if (mo23090c[0] == 0 && mo23090c[1] == 0) {
            return;
        }
        this.f3863a.m23707p1(mo23090c[0], mo23090c[1]);
    }
}
