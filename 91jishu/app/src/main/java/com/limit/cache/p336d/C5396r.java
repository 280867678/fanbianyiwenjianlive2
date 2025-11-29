package com.limit.cache.p336d;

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

/* renamed from: com.limit.cache.d.r */
/* loaded from: classes.dex */
public class C5396r extends RecyclerView.AbstractC0690o {

    /* renamed from: a */
    private Drawable f22910a;

    /* renamed from: b */
    private boolean f22911b;

    /* renamed from: c */
    private int f22912c;

    /* renamed from: d */
    private int f22913d;

    /* renamed from: com.limit.cache.d.r$b */
    /* loaded from: classes.dex */
    public static class C5398b {

        /* renamed from: a */
        private Context f22914a;

        /* renamed from: b */
        private Resources f22915b;

        /* renamed from: c */
        private boolean f22916c = true;

        /* renamed from: d */
        private int f22917d = 0;

        /* renamed from: e */
        private int f22918e = 0;

        /* renamed from: f */
        private int f22919f = -1;

        public C5398b(Context context) {
            this.f22914a = context;
            this.f22915b = context.getResources();
        }

        /* renamed from: a */
        public C5396r m7396a() {
            return new C5396r(this.f22917d, this.f22918e, this.f22919f, this.f22916c);
        }

        /* renamed from: b */
        public C5398b m7395b(int i) {
            this.f22919f = i;
            return this;
        }

        /* renamed from: c */
        public C5398b m7394c(int i) {
            m7395b(C0464b.m24647b(this.f22914a, i));
            return this;
        }

        /* renamed from: d */
        public C5398b m7393d(float f) {
            this.f22917d = (int) TypedValue.applyDimension(0, f, this.f22915b.getDisplayMetrics());
            return this;
        }

        /* renamed from: e */
        public C5398b m7392e(boolean z) {
            this.f22916c = z;
            return this;
        }

        /* renamed from: f */
        public C5398b m7391f(float f) {
            this.f22918e = (int) TypedValue.applyDimension(0, f, this.f22915b.getDisplayMetrics());
            return this;
        }
    }

    private C5396r(int i, int i2, int i3, boolean z) {
        this.f22912c = i;
        this.f22911b = z;
        this.f22913d = i2;
        this.f22910a = new ColorDrawable(i3);
    }

    /* renamed from: i */
    private void m7401i(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (!m7397m(recyclerView, i, m7398l(recyclerView), childCount) || this.f22911b) {
                RecyclerView.C0691p c0691p = (RecyclerView.C0691p) childAt.getLayoutParams();
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
                this.f22910a.setBounds(childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin, bottom, childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin, this.f22912c + bottom);
                this.f22910a.draw(canvas);
            }
        }
    }

    /* renamed from: j */
    private void m7400j(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if ((recyclerView.m23729i0(childAt).getAdapterPosition() + 1) % m7398l(recyclerView) != 0) {
                RecyclerView.C0691p c0691p = (RecyclerView.C0691p) childAt.getLayoutParams();
                int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0691p).topMargin;
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin + this.f22912c;
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
                int i2 = this.f22913d;
                int i3 = right + i2;
                if (i == childCount - 1) {
                    i3 -= i2;
                }
                this.f22910a.setBounds(right, top, i3, bottom);
                this.f22910a.draw(canvas);
            }
        }
    }

    /* renamed from: k */
    private boolean m7399k(int i, int i2, int i3) {
        int i4 = i3 % i2;
        return i4 == 0 ? i >= i3 - i2 : i >= i3 - i4;
    }

    /* renamed from: l */
    private int m7398l(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).m23885h3();
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return -1;
        }
        return ((StaggeredGridLayoutManager) layoutManager).m23450D2();
    }

    /* renamed from: m */
    private boolean m7397m(RecyclerView recyclerView, int i, int i2, int i3) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return m7399k(i, i2, i3);
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return false;
        }
        return ((StaggeredGridLayoutManager) layoutManager).m23451C2() == 1 ? m7399k(i, i2, i3) : (i + 1) % i2 == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    /* renamed from: d */
    public void mo7403d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        int m7398l = m7398l(recyclerView);
        int itemCount = recyclerView.getAdapter().getItemCount();
        int m23531l = ((RecyclerView.C0691p) view.getLayoutParams()).m23531l();
        if (m23531l < 0) {
            return;
        }
        int i = m23531l % m7398l;
        int i2 = this.f22913d;
        rect.set((i * i2) / m7398l, 0, i2 - (((i + 1) * i2) / m7398l), (!m7397m(recyclerView, m23531l, m7398l, itemCount) || this.f22911b) ? this.f22912c : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    /* renamed from: h */
    public void mo7402h(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        m7401i(canvas, recyclerView);
        m7400j(canvas, recyclerView);
    }
}
