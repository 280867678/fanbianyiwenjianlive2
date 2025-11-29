package androidx.recyclerview.widget;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class SnapHelper extends RecyclerView.OnFlingListener {

    /* renamed from: a */
    public RecyclerView f5439a;

    /* renamed from: b */
    public Scroller f5440b;

    /* renamed from: c */
    public final RecyclerView.OnScrollListener f5441c = new RecyclerView.OnScrollListener() { // from class: androidx.recyclerview.widget.SnapHelper.1

        /* renamed from: a */
        public boolean f5442a = false;

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        /* renamed from: a */
        public void mo20989a(RecyclerView recyclerView, int i) {
            super.mo20989a(recyclerView, i);
            if (i == 0 && this.f5442a) {
                this.f5442a = false;
                SnapHelper.this.m37145c();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        /* renamed from: a */
        public void mo20988a(RecyclerView recyclerView, int i, int i2) {
            if (i != 0 || i2 != 0) {
                this.f5442a = true;
            }
        }
    };

    /* renamed from: a */
    public abstract int mo37152a(RecyclerView.LayoutManager layoutManager, int i, int i2);

    @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
    /* renamed from: a */
    public boolean mo37154a(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = this.f5439a.getLayoutManager();
        if (layoutManager == null || this.f5439a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f5439a.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && m37146b(layoutManager, i, i2);
    }

    @Nullable
    /* renamed from: a */
    public abstract int[] mo37151a(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view);

    /* renamed from: b */
    public final void m37149b() throws IllegalStateException {
        if (this.f5439a.getOnFlingListener() == null) {
            this.f5439a.m37543a(this.f5441c);
            this.f5439a.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    @Nullable
    /* renamed from: c */
    public abstract View mo36119c(RecyclerView.LayoutManager layoutManager);

    /* renamed from: c */
    public void m37145c() {
        RecyclerView.LayoutManager layoutManager;
        View c;
        RecyclerView recyclerView = this.f5439a;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (c = mo36119c(layoutManager)) != null) {
            int[] a = mo37151a(layoutManager, c);
            if (a[0] != 0 || a[1] != 0) {
                this.f5439a.m37482j(a[0], a[1]);
            }
        }
    }

    /* renamed from: b */
    public int[] m37148b(int i, int i2) {
        this.f5440b.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.f5440b.getFinalX(), this.f5440b.getFinalY()};
    }

    /* renamed from: a */
    public void m37150a(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f5439a;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m37155a();
            }
            this.f5439a = recyclerView;
            if (this.f5439a != null) {
                m37149b();
                this.f5440b = new Scroller(this.f5439a.getContext(), new DecelerateInterpolator());
                m37145c();
            }
        }
    }

    /* renamed from: b */
    public final boolean m37146b(@NonNull RecyclerView.LayoutManager layoutManager, int i, int i2) {
        RecyclerView.SmoothScroller a;
        int a2;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (a = m37153a(layoutManager)) == null || (a2 = mo37152a(layoutManager, i, i2)) == -1) {
            return false;
        }
        a.m37217c(a2);
        layoutManager.m37341b(a);
        return true;
    }

    /* renamed from: a */
    public final void m37155a() {
        this.f5439a.m37520b(this.f5441c);
        this.f5439a.setOnFlingListener(null);
    }

    @Nullable
    @Deprecated
    /* renamed from: b */
    public LinearSmoothScroller mo37147b(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider)) {
            return null;
        }
        return new LinearSmoothScroller(this.f5439a.getContext()) { // from class: androidx.recyclerview.widget.SnapHelper.2
            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            /* renamed from: a */
            public void mo37144a(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                SnapHelper snapHelper = SnapHelper.this;
                RecyclerView recyclerView = snapHelper.f5439a;
                if (recyclerView != null) {
                    int[] a = snapHelper.mo37151a(recyclerView.getLayoutManager(), view);
                    int i = a[0];
                    int i2 = a[1];
                    int d = m37648d(Math.max(Math.abs(i), Math.abs(i2)));
                    if (d > 0) {
                        action.m37209a(i, i2, d, this.f5225j);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            /* renamed from: a */
            public float mo20904a(DisplayMetrics displayMetrics) {
                return 100.0f / displayMetrics.densityDpi;
            }
        };
    }

    @Nullable
    /* renamed from: a */
    public RecyclerView.SmoothScroller m37153a(RecyclerView.LayoutManager layoutManager) {
        return mo37147b(layoutManager);
    }
}
