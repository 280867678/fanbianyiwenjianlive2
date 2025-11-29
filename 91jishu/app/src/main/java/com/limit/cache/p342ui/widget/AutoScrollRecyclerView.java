package com.limit.cache.p342ui.widget;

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
    private static final String f24452N0 = AutoScrollRecyclerView.class.getSimpleName();

    /* renamed from: O0 */
    private animationInterpolatorC6118c f24453O0;

    /* renamed from: P0 */
    private int f24454P0;

    /* renamed from: Q0 */
    private int f24455Q0;

    /* renamed from: R0 */
    private int f24456R0;

    /* renamed from: S0 */
    private boolean f24457S0;

    /* renamed from: T0 */
    private boolean f24458T0;

    /* renamed from: U0 */
    private boolean f24459U0;

    /* renamed from: V0 */
    private boolean f24460V0;

    /* renamed from: W0 */
    private boolean f24461W0;

    /* renamed from: X0 */
    private boolean f24462X0;

    /* renamed from: Y0 */
    private boolean f24463Y0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.limit.cache.ui.widget.AutoScrollRecyclerView$b */
    /* loaded from: classes.dex */
    public static class C6117b<VH extends RecyclerView.AbstractC0675d0> extends RecyclerView.AbstractC0679h<VH> {

        /* renamed from: a */
        private AutoScrollRecyclerView f24464a;

        /* renamed from: b */
        RecyclerView.AbstractC0679h<VH> f24465b;

        C6117b(AutoScrollRecyclerView autoScrollRecyclerView, RecyclerView.AbstractC0679h<VH> abstractC0679h) {
            this.f24465b = abstractC0679h;
            this.f24464a = autoScrollRecyclerView;
        }

        /* renamed from: a */
        private int m5327a(int i) {
            return m5325c() ? m5326b(i) : i;
        }

        /* renamed from: b */
        private int m5326b(int i) {
            int itemCount = this.f24465b.getItemCount();
            return i >= itemCount ? i % itemCount : i;
        }

        /* renamed from: c */
        private boolean m5325c() {
            return this.f24464a.f24457S0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemCount() {
            return m5325c() ? SubsamplingScaleImageView.TILE_SIZE_AUTO : this.f24465b.getItemCount();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public long getItemId(int i) {
            return this.f24465b.getItemId(m5327a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemViewType(int i) {
            return this.f24465b.getItemViewType(m5327a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public void onBindViewHolder(VH vh, int i) {
            this.f24465b.onBindViewHolder(vh, m5327a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: onCreateViewHolder */
        public VH mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
            return this.f24465b.mo26638onCreateViewHolder(viewGroup, i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public void registerAdapterDataObserver(RecyclerView.AbstractC0682j abstractC0682j) {
            super.registerAdapterDataObserver(abstractC0682j);
            this.f24465b.registerAdapterDataObserver(abstractC0682j);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public void setHasStableIds(boolean z) {
            super.setHasStableIds(z);
            this.f24465b.setHasStableIds(z);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public void unregisterAdapterDataObserver(RecyclerView.AbstractC0682j abstractC0682j) {
            super.unregisterAdapterDataObserver(abstractC0682j);
            this.f24465b.unregisterAdapterDataObserver(abstractC0682j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.limit.cache.ui.widget.AutoScrollRecyclerView$c  reason: invalid class name */
    /* loaded from: classes.dex */
    public static class animationInterpolatorC6118c implements Interpolator {
        private animationInterpolatorC6118c() {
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
        this.f24456R0 = 60;
        this.f24460V0 = true;
        this.f24453O0 = new animationInterpolatorC6118c();
        this.f24462X0 = false;
    }

    /* renamed from: C1 */
    private C6117b m5332C1(RecyclerView.AbstractC0679h abstractC0679h) {
        return new C6117b(this, abstractC0679h);
    }

    /* renamed from: D1 */
    private void m5331D1() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).m23859N2(this.f24458T0);
        } else if (layoutManager == null) {
        } else {
            ((StaggeredGridLayoutManager) layoutManager).m23424W2(this.f24458T0);
        }
    }

    /* renamed from: E1 */
    private void m5330E1() {
        int abs = Math.abs(this.f24456R0);
        if (this.f24458T0) {
            abs = -abs;
        }
        m23704q1(abs, abs, this.f24453O0);
    }

    /* renamed from: F1 */
    private void m5329F1() {
        if (this.f24459U0 && getScrollState() != 2 && this.f24463Y0 && this.f24462X0) {
            this.f24455Q0 = 0;
            this.f24454P0 = 0;
            m5330E1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* renamed from: P0 */
    public void mo5328P0(int i, int i2) {
        boolean z;
        if (this.f24461W0) {
            this.f24454P0 = 0;
            this.f24455Q0 = 0;
            return;
        }
        if (i == 0) {
            this.f24455Q0 += i2;
            z = true;
        } else {
            this.f24454P0 += i;
            z = false;
        }
        if (z) {
            if (Math.abs(this.f24455Q0) < Math.abs(this.f24456R0)) {
                return;
            }
            this.f24455Q0 = 0;
        } else if (Math.abs(this.f24454P0) < Math.abs(this.f24456R0)) {
            return;
        } else {
            this.f24454P0 = 0;
        }
        m5330E1();
    }

    public boolean getReverse() {
        return this.f24458T0;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f24463Y0 = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f24460V0) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f24461W0 = true;
            } else if ((action == 1 || action == 3) && this.f24459U0) {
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
        m5329F1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f24460V0) {
            int action = motionEvent.getAction();
            if ((action != 1 && action != 3) || !this.f24459U0) {
                return super.onTouchEvent(motionEvent);
            }
            this.f24461W0 = false;
            m5330E1();
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.AbstractC0679h abstractC0679h) {
        super.setAdapter(m5332C1(abstractC0679h));
        this.f24462X0 = true;
    }

    public void setCanTouch(boolean z) {
        this.f24460V0 = z;
    }

    public void setLoopEnabled(boolean z) {
        this.f24457S0 = z;
        RecyclerView.AbstractC0679h adapter = getAdapter();
        Objects.requireNonNull(adapter);
        adapter.notifyDataSetChanged();
        m5329F1();
    }

    public void setReverse(boolean z) {
        this.f24458T0 = z;
        m5331D1();
        m5329F1();
    }
}
