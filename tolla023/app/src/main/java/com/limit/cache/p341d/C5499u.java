package com.limit.cache.p341d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.C0464b;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* renamed from: com.limit.cache.d.u */
/* loaded from: classes.dex */
public class C5499u extends RecyclerView.AbstractC0690o {

    /* renamed from: a */
    private Drawable f23191a;

    /* renamed from: b */
    private boolean f23192b;

    /* renamed from: c */
    private int f23193c;

    /* renamed from: d */
    private int f23194d;

    /* renamed from: com.limit.cache.d.u$b */
    /* loaded from: classes.dex */
    public static class C5501b {

        /* renamed from: a */
        private Context f23195a;

        /* renamed from: b */
        private Resources f23196b;

        /* renamed from: c */
        private boolean f23197c = true;

        /* renamed from: d */
        private int f23198d = 0;

        /* renamed from: e */
        private int f23199e = 0;

        /* renamed from: f */
        private int f23200f = -1;

        public C5501b(Context context) {
            this.f23195a = context;
            this.f23196b = context.getResources();
        }

        /* renamed from: a */
        public C5499u m8186a() {
            return new C5499u(this.f23198d, this.f23199e, this.f23200f, this.f23197c);
        }

        /* renamed from: b */
        public C5501b m8185b(int i) {
            this.f23200f = i;
            return this;
        }

        /* renamed from: c */
        public C5501b m8184c(int i) {
            m8185b(C0464b.m25682b(this.f23195a, i));
            return this;
        }

        /* renamed from: d */
        public C5501b m8183d(float f) {
            this.f23198d = (int) TypedValue.applyDimension(0, f, this.f23196b.getDisplayMetrics());
            return this;
        }

        /* renamed from: e */
        public C5501b m8182e(boolean z) {
            this.f23197c = z;
            return this;
        }

        /* renamed from: f */
        public C5501b m8181f(float f) {
            this.f23199e = (int) TypedValue.applyDimension(0, f, this.f23196b.getDisplayMetrics());
            return this;
        }
    }

    private C5499u(int i, int i2, int i3, boolean z) {
        this.f23193c = i;
        this.f23192b = z;
        this.f23194d = i2;
        this.f23191a = new ColorDrawable(i3);
    }

    /* renamed from: i */
    private void m8191i(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (!m8187m(recyclerView, i, m8188l(recyclerView), childCount) || this.f23192b) {
                RecyclerView.C0691p c0691p = (RecyclerView.C0691p) childAt.getLayoutParams();
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
                this.f23191a.setBounds(childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin, bottom, childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin, this.f23193c + bottom);
                this.f23191a.draw(canvas);
            }
        }
    }

    /* renamed from: j */
    private void m8190j(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if ((recyclerView.m24763i0(childAt).getAdapterPosition() + 1) % m8188l(recyclerView) != 0) {
                RecyclerView.C0691p c0691p = (RecyclerView.C0691p) childAt.getLayoutParams();
                int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0691p).topMargin;
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin + this.f23193c;
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
                int i2 = this.f23194d;
                int i3 = right + i2;
                if (i == childCount - 1) {
                    i3 -= i2;
                }
                this.f23191a.setBounds(right, top, i3, bottom);
                this.f23191a.draw(canvas);
            }
        }
    }

    /* renamed from: k */
    private boolean m8189k(int i, int i2, int i3) {
        int i4 = i3 % i2;
        return i4 == 0 ? i >= i3 - i2 : i >= i3 - i4;
    }

    /* renamed from: l */
    private int m8188l(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).m24920h3();
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return -1;
        }
        return ((StaggeredGridLayoutManager) layoutManager).m24484D2();
    }

    /* renamed from: m */
    private boolean m8187m(RecyclerView recyclerView, int i, int i2, int i3) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return m8189k(i, i2, i3);
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return false;
        }
        return ((StaggeredGridLayoutManager) layoutManager).m24485C2() == 1 ? m8189k(i, i2, i3) : (i + 1) % i2 == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    /* renamed from: d */
    public void mo8193d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        int m8188l = m8188l(recyclerView);
        int itemCount = recyclerView.getAdapter().getItemCount();
        int m24565n = ((RecyclerView.C0691p) view.getLayoutParams()).m24565n();
        if (m24565n < 0) {
            return;
        }
        int i = m24565n % m8188l;
        int i2 = this.f23194d;
        rect.set((i * i2) / m8188l, 0, i2 - (((i + 1) * i2) / m8188l), (!m8187m(recyclerView, m24565n, m8188l, itemCount) || this.f23192b) ? this.f23193c : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    /* renamed from: h */
    public void mo8192h(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        m8191i(canvas, recyclerView);
        m8190j(canvas, recyclerView);
    }
}
