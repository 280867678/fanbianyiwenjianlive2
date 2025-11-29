package com.one.cucumber.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0240n;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.StaggeredGridLayoutManager;
import android.util.TypedValue;
import android.view.View;

/* loaded from: classes3.dex */
public class GridItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    private Drawable f37320a;

    /* renamed from: b */
    private boolean f37321b;

    /* renamed from: c */
    private int f37322c;

    /* renamed from: d */
    private int f37323d;

    private GridItemDecoration(int i, int i2, int i3, boolean z) {
        this.f37322c = i;
        this.f37321b = z;
        this.f37323d = i2;
        this.f37320a = new ColorDrawable(i3);
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        m35339a(canvas, recyclerView);
        m35336b(canvas, recyclerView);
    }

    /* renamed from: a */
    private void m35339a(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (!m35337a(recyclerView, i, m35338a(recyclerView), childCount) || this.f37321b) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                int bottom = childAt.getBottom() + layoutParams.bottomMargin;
                this.f37320a.setBounds(childAt.getLeft() - layoutParams.leftMargin, bottom, childAt.getRight() + layoutParams.rightMargin, this.f37322c + bottom);
                this.f37320a.draw(canvas);
            }
        }
    }

    /* renamed from: b */
    private void m35336b(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if ((recyclerView.getChildViewHolder(childAt).getAdapterPosition() + 1) % m35338a(recyclerView) != 0) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                int top2 = childAt.getTop() - layoutParams.topMargin;
                int bottom = childAt.getBottom() + layoutParams.bottomMargin + this.f37322c;
                int right = childAt.getRight() + layoutParams.rightMargin;
                this.f37320a.setBounds(right, top2, this.f37323d + right, bottom);
                this.f37320a.draw(canvas);
            }
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        int a = m35338a(recyclerView);
        int itemCount = recyclerView.getAdapter().getItemCount();
        int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
        if (viewLayoutPosition >= 0) {
            int i2 = viewLayoutPosition % a;
            int i3 = this.f37323d;
            int i4 = (i2 * i3) / a;
            int i5 = i3 - (((i2 + 1) * i3) / a);
            if (m35337a(recyclerView, viewLayoutPosition, a, itemCount)) {
                i = this.f37321b ? this.f37322c : 0;
            } else {
                i = this.f37322c;
            }
            rect.set(i4, 0, i5, i);
        }
    }

    /* renamed from: a */
    private int m35338a(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).getSpanCount();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
        }
        return -1;
    }

    /* renamed from: a */
    private boolean m35337a(RecyclerView recyclerView, int i, int i2, int i3) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return m35340a(i, i2, i3);
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return false;
        }
        if (((StaggeredGridLayoutManager) layoutManager).getOrientation() == 1) {
            return m35340a(i, i2, i3);
        }
        return (i + 1) % i2 == 0;
    }

    /* renamed from: a */
    private boolean m35340a(int i, int i2, int i3) {
        int i4 = i3 % i2;
        return i4 == 0 ? i >= i3 - i2 : i >= i3 - i4;
    }

    /* renamed from: com.one.cucumber.widget.GridItemDecoration$a */
    /* loaded from: classes3.dex */
    public static class C10933a {

        /* renamed from: a */
        private Context f37324a;

        /* renamed from: b */
        private Resources f37325b;

        /* renamed from: c */
        private boolean f37326c = true;

        /* renamed from: d */
        private int f37327d = 0;

        /* renamed from: e */
        private int f37328e = 0;

        /* renamed from: f */
        private int f37329f = -1;

        public C10933a(Context context) {
            this.f37324a = context;
            this.f37325b = context.getResources();
        }

        /* renamed from: a */
        public C10933a m35333a(@AbstractC0239m int i) {
            m35330b(ContextCompat.getColor(this.f37324a, i));
            return this;
        }

        /* renamed from: b */
        public C10933a m35330b(@AbstractC0237k int i) {
            this.f37329f = i;
            return this;
        }

        /* renamed from: c */
        public C10933a m35329c(@AbstractC0240n int i) {
            this.f37328e = this.f37325b.getDimensionPixelSize(i);
            return this;
        }

        /* renamed from: a */
        public C10933a m35334a(float f) {
            this.f37328e = (int) TypedValue.applyDimension(0, f, this.f37325b.getDisplayMetrics());
            return this;
        }

        /* renamed from: d */
        public C10933a m35328d(@AbstractC0240n int i) {
            this.f37327d = this.f37325b.getDimensionPixelSize(i);
            return this;
        }

        /* renamed from: b */
        public C10933a m35331b(float f) {
            this.f37327d = (int) TypedValue.applyDimension(0, f, this.f37325b.getDisplayMetrics());
            return this;
        }

        /* renamed from: a */
        public C10933a m35332a(boolean z) {
            this.f37326c = z;
            return this;
        }

        /* renamed from: a */
        public GridItemDecoration m35335a() {
            return new GridItemDecoration(this.f37327d, this.f37328e, this.f37329f, this.f37326c);
        }
    }
}
