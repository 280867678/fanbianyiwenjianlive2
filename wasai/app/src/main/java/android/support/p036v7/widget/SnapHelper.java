package android.support.p036v7.widget;

import android.support.p036v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.zhihu.matisse.filter.Filter;

/* renamed from: android.support.v7.widget.bj */
/* loaded from: classes.dex */
public abstract class SnapHelper extends RecyclerView.AbstractC0665l {

    /* renamed from: a */
    RecyclerView f4086a;

    /* renamed from: b */
    private Scroller f4087b;

    /* renamed from: c */
    private final RecyclerView.AbstractC0667n f4088c = new RecyclerView.AbstractC0667n() { // from class: android.support.v7.widget.bj.1

        /* renamed from: a */
        boolean f4089a = false;

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0667n
        /* renamed from: a */
        public void mo3541a(RecyclerView recyclerView, int i) {
            super.mo3541a(recyclerView, i);
            if (i == 0 && this.f4089a) {
                this.f4089a = false;
                SnapHelper.this.m22057a();
            }
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0667n
        /* renamed from: a */
        public void mo3540a(RecyclerView recyclerView, int i, int i2) {
            if (i != 0 || i2 != 0) {
                this.f4089a = true;
            }
        }
    };

    /* renamed from: a */
    public abstract int mo22055a(RecyclerView.AbstractC0658i iVar, int i, int i2);

    /* renamed from: a */
    public abstract View mo22056a(RecyclerView.AbstractC0658i iVar);

    /* renamed from: a */
    public abstract int[] mo22054a(RecyclerView.AbstractC0658i iVar, View view);

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0665l
    /* renamed from: a */
    public boolean mo3554a(int i, int i2) {
        RecyclerView.AbstractC0658i layoutManager = this.f4086a.getLayoutManager();
        if (layoutManager == null || this.f4086a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f4086a.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && m22049b(layoutManager, i, i2);
    }

    /* renamed from: a */
    public void m22053a(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f4086a;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m22048c();
            }
            this.f4086a = recyclerView;
            if (this.f4086a != null) {
                m22052b();
                this.f4087b = new Scroller(this.f4086a.getContext(), new DecelerateInterpolator());
                m22057a();
            }
        }
    }

    /* renamed from: b */
    private void m22052b() throws IllegalStateException {
        if (this.f4086a.getOnFlingListener() == null) {
            this.f4086a.addOnScrollListener(this.f4088c);
            this.f4086a.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    /* renamed from: c */
    private void m22048c() {
        this.f4086a.removeOnScrollListener(this.f4088c);
        this.f4086a.setOnFlingListener(null);
    }

    /* renamed from: b */
    public int[] m22051b(int i, int i2) {
        this.f4087b.fling(0, 0, i, i2, Integer.MIN_VALUE, Filter.MAX, Integer.MIN_VALUE, Filter.MAX);
        return new int[]{this.f4087b.getFinalX(), this.f4087b.getFinalY()};
    }

    /* renamed from: b */
    private boolean m22049b(RecyclerView.AbstractC0658i iVar, int i, int i2) {
        RecyclerView.AbstractC0675t c;
        int a;
        if (!(iVar instanceof RecyclerView.AbstractC0675t.AbstractC0677b) || (c = m22047c(iVar)) == null || (a = mo22055a(iVar, i, i2)) == -1) {
            return false;
        }
        c.m22671c(a);
        iVar.startSmoothScroll(c);
        return true;
    }

    /* renamed from: a */
    void m22057a() {
        RecyclerView.AbstractC0658i layoutManager;
        View a;
        RecyclerView recyclerView = this.f4086a;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (a = mo22056a(layoutManager)) != null) {
            int[] a2 = mo22054a(layoutManager, a);
            if (a2[0] != 0 || a2[1] != 0) {
                this.f4086a.smoothScrollBy(a2[0], a2[1]);
            }
        }
    }

    /* renamed from: c */
    protected RecyclerView.AbstractC0675t m22047c(RecyclerView.AbstractC0658i iVar) {
        return mo22050b(iVar);
    }

    @Deprecated
    /* renamed from: b */
    protected LinearSmoothScroller mo22050b(RecyclerView.AbstractC0658i iVar) {
        if (!(iVar instanceof RecyclerView.AbstractC0675t.AbstractC0677b)) {
            return null;
        }
        return new LinearSmoothScroller(this.f4086a.getContext()) { // from class: android.support.v7.widget.bj.2
            @Override // android.support.p036v7.widget.LinearSmoothScroller, android.support.p036v7.widget.RecyclerView.AbstractC0675t
            /* renamed from: a */
            protected void mo3538a(View view, RecyclerView.C0678u uVar, RecyclerView.AbstractC0675t.C0676a aVar) {
                if (SnapHelper.this.f4086a != null) {
                    SnapHelper bjVar = SnapHelper.this;
                    int[] a = bjVar.mo22054a(bjVar.f4086a.getLayoutManager(), view);
                    int i = a[0];
                    int i2 = a[1];
                    int a2 = m22219a(Math.max(Math.abs(i), Math.abs(i2)));
                    if (a2 > 0) {
                        aVar.m22661a(i, i2, a2, this.f3959b);
                    }
                }
            }

            @Override // android.support.p036v7.widget.LinearSmoothScroller
            /* renamed from: a */
            protected float mo3539a(DisplayMetrics displayMetrics) {
                return 100.0f / displayMetrics.densityDpi;
            }
        };
    }
}
