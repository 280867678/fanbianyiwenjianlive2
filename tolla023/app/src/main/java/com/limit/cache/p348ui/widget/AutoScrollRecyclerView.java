package com.limit.cache.p348ui.widget;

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
    private static final String f25198N0 = AutoScrollRecyclerView.class.getSimpleName();

    /* renamed from: O0 */
    private animationInterpolatorC6459c f25199O0;

    /* renamed from: P0 */
    private int f25200P0;

    /* renamed from: Q0 */
    private int f25201Q0;

    /* renamed from: R0 */
    private int f25202R0;

    /* renamed from: S0 */
    private boolean f25203S0;

    /* renamed from: T0 */
    private boolean f25204T0;

    /* renamed from: U0 */
    private boolean f25205U0;

    /* renamed from: V0 */
    private boolean f25206V0;

    /* renamed from: W0 */
    private boolean f25207W0;

    /* renamed from: X0 */
    private boolean f25208X0;

    /* renamed from: Y0 */
    private boolean f25209Y0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.limit.cache.ui.widget.AutoScrollRecyclerView$b */
    /* loaded from: classes.dex */
    public static class C6458b<VH extends RecyclerView.AbstractC0675d0> extends RecyclerView.AbstractC0679h<VH> {

        /* renamed from: a */
        private AutoScrollRecyclerView f25210a;

        /* renamed from: b */
        RecyclerView.AbstractC0679h<VH> f25211b;

        C6458b(AutoScrollRecyclerView autoScrollRecyclerView, RecyclerView.AbstractC0679h<VH> abstractC0679h) {
            this.f25211b = abstractC0679h;
            this.f25210a = autoScrollRecyclerView;
        }

        /* renamed from: a */
        private int m5458a(int i) {
            return m5456c() ? m5457b(i) : i;
        }

        /* renamed from: b */
        private int m5457b(int i) {
            int itemCount = this.f25211b.getItemCount();
            return i >= itemCount ? i % itemCount : i;
        }

        /* renamed from: c */
        private boolean m5456c() {
            return this.f25210a.f25203S0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemCount() {
            return m5456c() ? SubsamplingScaleImageView.TILE_SIZE_AUTO : this.f25211b.getItemCount();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public long getItemId(int i) {
            return this.f25211b.getItemId(m5458a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemViewType(int i) {
            return this.f25211b.getItemViewType(m5458a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public void onBindViewHolder(VH vh, int i) {
            this.f25211b.onBindViewHolder(vh, m5458a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: onCreateViewHolder */
        public VH mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
            return this.f25211b.mo27673onCreateViewHolder(viewGroup, i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public void registerAdapterDataObserver(RecyclerView.AbstractC0682j abstractC0682j) {
            super.registerAdapterDataObserver(abstractC0682j);
            this.f25211b.registerAdapterDataObserver(abstractC0682j);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public void setHasStableIds(boolean z) {
            super.setHasStableIds(z);
            this.f25211b.setHasStableIds(z);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public void unregisterAdapterDataObserver(RecyclerView.AbstractC0682j abstractC0682j) {
            super.unregisterAdapterDataObserver(abstractC0682j);
            this.f25211b.unregisterAdapterDataObserver(abstractC0682j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.limit.cache.ui.widget.AutoScrollRecyclerView$c  reason: invalid class name */
    /* loaded from: classes.dex */
    public static class animationInterpolatorC6459c implements Interpolator {
        private animationInterpolatorC6459c() {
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
        this.f25202R0 = 60;
        this.f25206V0 = true;
        this.f25199O0 = new animationInterpolatorC6459c();
        this.f25208X0 = false;
    }

    /* renamed from: D1 */
    private C6458b m5463D1(RecyclerView.AbstractC0679h abstractC0679h) {
        return new C6458b(this, abstractC0679h);
    }

    /* renamed from: E1 */
    private void m5462E1() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).m24894N2(this.f25204T0);
        } else if (layoutManager == null) {
        } else {
            ((StaggeredGridLayoutManager) layoutManager).m24458W2(this.f25204T0);
        }
    }

    /* renamed from: F1 */
    private void m5461F1() {
        int abs = Math.abs(this.f25202R0);
        if (this.f25204T0) {
            abs = -abs;
        }
        m24735r1(abs, abs, this.f25199O0);
    }

    /* renamed from: G1 */
    private void m5460G1() {
        if (this.f25205U0 && getScrollState() != 2 && this.f25209Y0 && this.f25208X0) {
            this.f25201Q0 = 0;
            this.f25200P0 = 0;
            m5461F1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* renamed from: P0 */
    public void mo5459P0(int i, int i2) {
        boolean z;
        if (this.f25207W0) {
            this.f25200P0 = 0;
            this.f25201Q0 = 0;
            return;
        }
        if (i == 0) {
            this.f25201Q0 += i2;
            z = true;
        } else {
            this.f25200P0 += i;
            z = false;
        }
        if (z) {
            if (Math.abs(this.f25201Q0) < Math.abs(this.f25202R0)) {
                return;
            }
            this.f25201Q0 = 0;
        } else if (Math.abs(this.f25200P0) < Math.abs(this.f25202R0)) {
            return;
        } else {
            this.f25200P0 = 0;
        }
        m5461F1();
    }

    public boolean getReverse() {
        return this.f25204T0;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f25209Y0 = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f25206V0) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f25207W0 = true;
            } else if ((action == 1 || action == 3) && this.f25205U0) {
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
        m5460G1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f25206V0) {
            int action = motionEvent.getAction();
            if ((action != 1 && action != 3) || !this.f25205U0) {
                return super.onTouchEvent(motionEvent);
            }
            this.f25207W0 = false;
            m5461F1();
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
        super.setAdapter(m5463D1(abstractC0679h));
        this.f25208X0 = true;
    }

    public void setCanTouch(boolean z) {
        this.f25206V0 = z;
    }

    public void setLoopEnabled(boolean z) {
        this.f25203S0 = z;
        RecyclerView.AbstractC0679h adapter = getAdapter();
        Objects.requireNonNull(adapter);
        adapter.notifyDataSetChanged();
        m5460G1();
    }

    public void setReverse(boolean z) {
        this.f25204T0 = z;
        m5462E1();
        m5460G1();
    }
}
