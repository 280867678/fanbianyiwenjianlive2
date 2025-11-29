package androidx.recyclerview.widget;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.ab */
/* loaded from: classes.dex */
public abstract class SnapHelper extends RecyclerView.AbstractC0817i {

    /* renamed from: a */
    static final float f6373a = 100.0f;

    /* renamed from: b */
    RecyclerView f6374b;

    /* renamed from: c */
    private Scroller f6375c;

    /* renamed from: d */
    private final RecyclerView.AbstractC0819k f6376d = new RecyclerView.AbstractC0819k() { // from class: androidx.recyclerview.widget.ab.1

        /* renamed from: a */
        boolean f6377a = false;

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0819k
        /* renamed from: a */
        public void mo9905a(RecyclerView recyclerView, int i) {
            super.mo9905a(recyclerView, i);
            if (i == 0 && this.f6377a) {
                this.f6377a = false;
                SnapHelper.this.m32348a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0819k
        /* renamed from: a */
        public void mo8132a(RecyclerView recyclerView, int i, int i2) {
            if (i != 0 || i2 != 0) {
                this.f6377a = true;
            }
        }
    };

    /* renamed from: a */
    public abstract int mo8091a(RecyclerView.AbstractC0811g gVar, int i, int i2);

    @Nullable
    /* renamed from: a */
    public abstract View mo23811a(RecyclerView.AbstractC0811g gVar);

    @Nullable
    /* renamed from: a */
    public abstract int[] mo6193a(@NonNull RecyclerView.AbstractC0811g gVar, @NonNull View view);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0817i
    /* renamed from: a */
    public boolean mo11805a(int i, int i2) {
        RecyclerView.AbstractC0811g layoutManager = this.f6374b.getLayoutManager();
        if (layoutManager == null || this.f6374b.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f6374b.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && m32345b(layoutManager, i, i2);
    }

    /* renamed from: a */
    public void mo23810a(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f6374b;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m32344c();
            }
            this.f6374b = recyclerView;
            if (this.f6374b != null) {
                m32347b();
                this.f6375c = new Scroller(this.f6374b.getContext(), new DecelerateInterpolator());
                m32348a();
            }
        }
    }

    /* renamed from: b */
    private void m32347b() throws IllegalStateException {
        if (this.f6374b.getOnFlingListener() == null) {
            this.f6374b.mo9914a(this.f6376d);
            this.f6374b.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    /* renamed from: c */
    private void m32344c() {
        this.f6374b.m32944b(this.f6376d);
        this.f6374b.setOnFlingListener(null);
    }

    /* renamed from: b */
    public int[] m32346b(int i, int i2) {
        this.f6375c.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.f6375c.getFinalX(), this.f6375c.getFinalY()};
    }

    /* renamed from: b */
    private boolean m32345b(@NonNull RecyclerView.AbstractC0811g gVar, int i, int i2) {
        RecyclerView.AbstractC0826q c;
        int a;
        if (!(gVar instanceof RecyclerView.AbstractC0826q.AbstractC0828b) || (c = m32343c(gVar)) == null || (a = mo8091a(gVar, i, i2)) == -1) {
            return false;
        }
        c.m32648c(a);
        gVar.m32779a(c);
        return true;
    }

    /* renamed from: a */
    void m32348a() {
        RecyclerView.AbstractC0811g layoutManager;
        View a;
        RecyclerView recyclerView = this.f6374b;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (a = mo23811a(layoutManager)) != null) {
            int[] a2 = mo6193a(layoutManager, a);
            if (a2[0] != 0 || a2[1] != 0) {
                this.f6374b.m32951b(a2[0], a2[1]);
            }
        }
    }

    @Nullable
    /* renamed from: c */
    protected RecyclerView.AbstractC0826q m32343c(RecyclerView.AbstractC0811g gVar) {
        return mo31961b(gVar);
    }

    @Nullable
    @Deprecated
    /* renamed from: b */
    protected LinearSmoothScroller mo31961b(RecyclerView.AbstractC0811g gVar) {
        if (!(gVar instanceof RecyclerView.AbstractC0826q.AbstractC0828b)) {
            return null;
        }
        return new LinearSmoothScroller(this.f6374b.getContext()) { // from class: androidx.recyclerview.widget.ab.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.AbstractC0826q
            /* renamed from: a */
            public void mo28100a(View view, RecyclerView.C0829r rVar, RecyclerView.AbstractC0826q.C0827a aVar) {
                if (SnapHelper.this.f6374b != null) {
                    SnapHelper abVar = SnapHelper.this;
                    int[] a = abVar.mo6193a(abVar.f6374b.getLayoutManager(), view);
                    int i = a[0];
                    int i2 = a[1];
                    int a2 = m32033a(Math.max(Math.abs(i), Math.abs(i2)));
                    if (a2 > 0) {
                        aVar.m32637a(i, i2, a2, this.f6756e);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            /* renamed from: a */
            protected float mo24075a(DisplayMetrics displayMetrics) {
                return SnapHelper.f6373a / displayMetrics.densityDpi;
            }
        };
    }
}
