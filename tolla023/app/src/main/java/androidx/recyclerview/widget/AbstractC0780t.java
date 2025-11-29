package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.t */
/* loaded from: classes.dex */
public abstract class AbstractC0780t extends RecyclerView.AbstractC0693r {

    /* renamed from: a */
    RecyclerView f3908a;

    /* renamed from: b */
    private Scroller f3909b;

    /* renamed from: c */
    private final RecyclerView.AbstractC0695t f3910c = new C0781a();

    /* renamed from: androidx.recyclerview.widget.t$a */
    /* loaded from: classes.dex */
    class C0781a extends RecyclerView.AbstractC0695t {

        /* renamed from: a */
        boolean f3911a = false;

        C0781a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: a */
        public void mo8930a(RecyclerView recyclerView, int i) {
            super.mo8930a(recyclerView, i);
            if (i != 0 || !this.f3911a) {
                return;
            }
            this.f3911a = false;
            AbstractC0780t.this.m24086j();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: b */
        public void mo6970b(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.f3911a = true;
        }
    }

    /* renamed from: e */
    private void m24090e() {
        this.f3908a.m24777d1(this.f3910c);
        this.f3908a.setOnFlingListener(null);
    }

    /* renamed from: h */
    private void m24088h() {
        if (this.f3908a.getOnFlingListener() == null) {
            this.f3908a.m24755l(this.f3910c);
            this.f3908a.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    /* renamed from: i */
    private boolean m24087i(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        RecyclerView.AbstractC0703z mo24091d;
        int mo24089g;
        if (!(layoutManager instanceof RecyclerView.AbstractC0703z.AbstractC0705b) || (mo24091d = mo24091d(layoutManager)) == null || (mo24089g = mo24089g(layoutManager, i, i2)) == -1) {
            return false;
        }
        mo24091d.m24495p(mo24089g);
        layoutManager.m24670U1(mo24091d);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0693r
    /* renamed from: a */
    public boolean mo24094a(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = this.f3908a.getLayoutManager();
        if (layoutManager == null || this.f3908a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f3908a.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && m24087i(layoutManager, i, i2);
    }

    /* renamed from: b */
    public void m24093b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3908a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m24090e();
        }
        this.f3908a = recyclerView;
        if (recyclerView == null) {
            return;
        }
        m24088h();
        this.f3909b = new Scroller(this.f3908a.getContext(), new DecelerateInterpolator());
        m24086j();
    }

    /* renamed from: c */
    public abstract int[] mo24092c(RecyclerView.LayoutManager layoutManager, View view);

    /* renamed from: d */
    protected abstract RecyclerView.AbstractC0703z mo24091d(RecyclerView.LayoutManager layoutManager);

    /* renamed from: f */
    public abstract View mo23822f(RecyclerView.LayoutManager layoutManager);

    /* renamed from: g */
    public abstract int mo24089g(RecyclerView.LayoutManager layoutManager, int i, int i2);

    /* renamed from: j */
    void m24086j() {
        RecyclerView.LayoutManager layoutManager;
        View mo23822f;
        RecyclerView recyclerView = this.f3908a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (mo23822f = mo23822f(layoutManager)) == null) {
            return;
        }
        int[] mo24092c = mo24092c(layoutManager, mo23822f);
        if (mo24092c[0] == 0 && mo24092c[1] == 0) {
            return;
        }
        this.f3908a.m24738q1(mo24092c[0], mo24092c[1]);
    }
}
