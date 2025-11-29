package com.limit.cache.p337d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.C0453b;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* renamed from: com.limit.cache.d.r */
/* loaded from: classes.dex */
public class C5371r extends RecyclerView.AbstractC0673o {

    /* renamed from: a */
    private Drawable f20757a;

    /* renamed from: b */
    private boolean f20758b;

    /* renamed from: c */
    private int f20759c;

    /* renamed from: d */
    private int f20760d;

    /* renamed from: com.limit.cache.d.r$b */
    /* loaded from: classes.dex */
    public static class C5373b {

        /* renamed from: a */
        private Context f20761a;

        /* renamed from: b */
        private Resources f20762b;

        /* renamed from: c */
        private boolean f20763c = true;

        /* renamed from: d */
        private int f20764d = 0;

        /* renamed from: e */
        private int f20765e = 0;

        /* renamed from: f */
        private int f20766f = -1;

        public C5373b(Context context) {
            this.f20761a = context;
            this.f20762b = context.getResources();
        }

        /* renamed from: a */
        public C5371r mo20847a() {
            return new C5371r(this.f20764d, this.f20765e, this.f20766f, this.f20763c);
        }

        /* renamed from: b */
        public C5373b mo20848b(int i) {
            this.f20766f = i;
            return this;
        }

        /* renamed from: c */
        public C5373b mo20849c(int i) {
            mo20848b(C0453b.m2466b(this.f20761a, i));
            return this;
        }

        /* renamed from: d */
        public C5373b mo20850d(float f) {
            this.f20764d = (int) TypedValue.applyDimension(0, f, this.f20762b.getDisplayMetrics());
            return this;
        }

        /* renamed from: e */
        public C5373b mo20851e(boolean z) {
            this.f20763c = z;
            return this;
        }

        /* renamed from: f */
        public C5373b mo20852f(float f) {
            this.f20765e = (int) TypedValue.applyDimension(0, f, this.f20762b.getDisplayMetrics());
            return this;
        }
    }

    private C5371r(int i, int i2, int i3, boolean z) {
        this.f20759c = i;
        this.f20758b = z;
        this.f20760d = i2;
        this.f20757a = new ColorDrawable(i3);
    }

    /* renamed from: i */
    private void m23934i(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (!m23938m(recyclerView, i, m23937l(recyclerView), childCount) || this.f20758b) {
                RecyclerView.C0674p c0674p = (RecyclerView.C0674p) childAt.getLayoutParams();
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin;
                this.f20757a.setBounds(childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0674p).leftMargin, bottom, childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0674p).rightMargin, this.f20759c + bottom);
                this.f20757a.draw(canvas);
            }
        }
    }

    /* renamed from: j */
    private void m23935j(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if ((recyclerView.mo3839i0(childAt).getAdapterPosition() + 1) % m23937l(recyclerView) != 0) {
                RecyclerView.C0674p c0674p = (RecyclerView.C0674p) childAt.getLayoutParams();
                int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0674p).topMargin;
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin + this.f20759c;
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0674p).rightMargin;
                int i2 = this.f20760d;
                int i3 = right + i2;
                if (i == childCount - 1) {
                    i3 -= i2;
                }
                this.f20757a.setBounds(right, top, i3, bottom);
                this.f20757a.draw(canvas);
            }
        }
    }

    /* renamed from: k */
    private boolean m23936k(int i, int i2, int i3) {
        int i4 = i3 % i2;
        return i4 == 0 ? i >= i3 - i2 : i >= i3 - i4;
    }

    /* renamed from: l */
    private int m23937l(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).mo3668h3();
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return -1;
        }
        return ((StaggeredGridLayoutManager) layoutManager).mo4279D2();
    }

    /* renamed from: m */
    private boolean m23938m(RecyclerView recyclerView, int i, int i2, int i3) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return m23936k(i, i2, i3);
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return false;
        }
        return ((StaggeredGridLayoutManager) layoutManager).mo4278C2() == 1 ? m23936k(i, i2, i3) : (i + 1) % i2 == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0673o
    /* renamed from: d */
    public void mo4184d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0652a0 c0652a0) {
        int m23937l = m23937l(recyclerView);
        int itemCount = recyclerView.getAdapter().getItemCount();
        int mo4192l = ((RecyclerView.C0674p) view.getLayoutParams()).mo4192l();
        if (mo4192l < 0) {
            return;
        }
        int i = mo4192l % m23937l;
        int i2 = this.f20760d;
        rect.set((i * i2) / m23937l, 0, i2 - (((i + 1) * i2) / m23937l), (!m23938m(recyclerView, mo4192l, m23937l, itemCount) || this.f20758b) ? this.f20759c : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0673o
    /* renamed from: h */
    public void mo4188h(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0652a0 c0652a0) {
        m23934i(canvas, recyclerView);
        m23935j(canvas, recyclerView);
    }
}
