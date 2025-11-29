package com.limit.cache.p343ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Objects;

/* renamed from: com.limit.cache.ui.widget.AutoScrollRecyclerView */
/* loaded from: classes.dex */
public class AutoScrollRecyclerView extends RecyclerView {

    /* renamed from: N0 */
    private static final String f22300N0 = AutoScrollRecyclerView.class.getSimpleName();

    /* renamed from: O0 */
    private animationInterpolatorC6091c f22301O0;

    /* renamed from: P0 */
    private int f22302P0;

    /* renamed from: Q0 */
    private int f22303Q0;

    /* renamed from: R0 */
    private int f22304R0;

    /* renamed from: S0 */
    private boolean f22305S0;

    /* renamed from: T0 */
    private boolean f22306T0;

    /* renamed from: U0 */
    private boolean f22307U0;

    /* renamed from: V0 */
    private boolean f22308V0;

    /* renamed from: W0 */
    private boolean f22309W0;

    /* renamed from: X0 */
    private boolean f22310X0;

    /* renamed from: Y0 */
    private boolean f22311Y0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.limit.cache.ui.widget.AutoScrollRecyclerView$b */
    /* loaded from: classes.dex */
    public static class C6090b<VH extends RecyclerView.AbstractC0658d0> extends RecyclerView.AbstractC0662h<VH> {

        /* renamed from: a */
        private AutoScrollRecyclerView f22312a;

        /* renamed from: b */
        RecyclerView.AbstractC0662h<VH> f22313b;

        C6090b(AutoScrollRecyclerView autoScrollRecyclerView, RecyclerView.AbstractC0662h<VH> abstractC0662h) {
            this.f22313b = abstractC0662h;
            this.f22312a = autoScrollRecyclerView;
        }

        /* renamed from: a */
        private int m26608a(int i) {
            return m26610c() ? m26609b(i) : i;
        }

        /* renamed from: b */
        private int m26609b(int i) {
            int itemCount = this.f22313b.getItemCount();
            return i >= itemCount ? i % itemCount : i;
        }

        /* renamed from: c */
        private boolean m26610c() {
            return this.f22312a.f22305S0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public int getItemCount() {
            return m26610c() ? SubsamplingScaleImageView.TILE_SIZE_AUTO : this.f22313b.getItemCount();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public long getItemId(int i) {
            return this.f22313b.getItemId(m26608a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public int getItemViewType(int i) {
            return this.f22313b.getItemViewType(m26608a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public void onBindViewHolder(VH vh, int i) {
            this.f22313b.onBindViewHolder(vh, m26608a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        /* renamed from: onCreateViewHolder */
        public VH mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
            return this.f22313b.mo33103onCreateViewHolder(viewGroup, i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public void registerAdapterDataObserver(RecyclerView.AbstractC0665j abstractC0665j) {
            super.registerAdapterDataObserver(abstractC0665j);
            this.f22313b.registerAdapterDataObserver(abstractC0665j);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public void setHasStableIds(boolean z) {
            super.setHasStableIds(z);
            this.f22313b.setHasStableIds(z);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public void unregisterAdapterDataObserver(RecyclerView.AbstractC0665j abstractC0665j) {
            super.unregisterAdapterDataObserver(abstractC0665j);
            this.f22313b.unregisterAdapterDataObserver(abstractC0665j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.limit.cache.ui.widget.AutoScrollRecyclerView$c  reason: invalid class name */
    /* loaded from: classes.dex */
    public static class animationInterpolatorC6091c implements Interpolator {
        private animationInterpolatorC6091c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f;
        }
    }

    public AutoScrollRecyclerView(Context context) {
        this(context, null);
    }

    public AutoScrollRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AutoScrollRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22304R0 = 60;
        this.f22308V0 = true;
        this.f22301O0 = new animationInterpolatorC6091c();
        this.f22310X0 = false;
    }

    /* renamed from: C1 */
    private C6090b m26603C1(RecyclerView.AbstractC0662h abstractC0662h) {
        return new C6090b(this, abstractC0662h);
    }

    /* renamed from: D1 */
    private void m26604D1() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).mo3698N2(this.f22306T0);
        } else if (layoutManager == null) {
        } else {
            ((StaggeredGridLayoutManager) layoutManager).mo4286W2(this.f22306T0);
        }
    }

    /* renamed from: E1 */
    private void m26605E1() {
        int abs = Math.abs(this.f22304R0);
        if (this.f22306T0) {
            abs = -abs;
        }
        mo3870q1(abs, abs, this.f22301O0);
    }

    /* renamed from: F1 */
    private void m26606F1() {
        if (this.f22307U0 && getScrollState() != 2 && this.f22311Y0 && this.f22310X0) {
            this.f22303Q0 = 0;
            this.f22302P0 = 0;
            m26605E1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* renamed from: P0 */
    public void mo3773P0(int i, int i2) {
        boolean z;
        if (this.f22309W0) {
            this.f22302P0 = 0;
            this.f22303Q0 = 0;
            return;
        }
        if (i == 0) {
            this.f22303Q0 += i2;
            z = true;
        } else {
            this.f22302P0 += i;
            z = false;
        }
        if (z) {
            if (Math.abs(this.f22303Q0) < Math.abs(this.f22304R0)) {
                return;
            }
            this.f22303Q0 = 0;
        } else if (Math.abs(this.f22302P0) < Math.abs(this.f22304R0)) {
            return;
        } else {
            this.f22302P0 = 0;
        }
        m26605E1();
    }

    public boolean getReverse() {
        return this.f22306T0;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f22311Y0 = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f22308V0) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f22309W0 = true;
            } else if ((action == 1 || action == 3) && this.f22307U0) {
                return true;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m26606F1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f22308V0) {
            int action = motionEvent.getAction();
            if ((action != 1 && action != 3) || !this.f22307U0) {
                return super.onTouchEvent(motionEvent);
            }
            this.f22309W0 = false;
            m26605E1();
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.AbstractC0662h abstractC0662h) {
        super.setAdapter(m26603C1(abstractC0662h));
        this.f22310X0 = true;
    }

    public void setCanTouch(boolean z) {
        this.f22308V0 = z;
    }

    public void setLoopEnabled(boolean z) {
        this.f22305S0 = z;
        RecyclerView.AbstractC0662h adapter = getAdapter();
        Objects.requireNonNull(adapter);
        adapter.notifyDataSetChanged();
        m26606F1();
    }

    public void setReverse(boolean z) {
        this.f22306T0 = z;
        m26604D1();
        m26606F1();
    }
}
