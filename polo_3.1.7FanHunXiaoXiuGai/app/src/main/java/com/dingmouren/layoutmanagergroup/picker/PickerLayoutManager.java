package com.dingmouren.layoutmanagergroup.picker;

import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.LinearSnapHelper;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes.dex */
public class PickerLayoutManager extends LinearLayoutManager {

    /* renamed from: b */
    public float f1985b;

    /* renamed from: c */
    public boolean f1986c;

    /* renamed from: d */
    public LinearSnapHelper f1987d;

    /* renamed from: e */
    public AbstractC0931a f1988e;

    /* renamed from: f */
    public int f1989f;

    /* renamed from: g */
    public int f1990g;

    /* renamed from: h */
    public int f1991h;

    /* renamed from: i */
    public RecyclerView f1992i;

    /* renamed from: j */
    public int f1993j;

    /* renamed from: com.dingmouren.layoutmanagergroup.picker.PickerLayoutManager$a */
    /* loaded from: classes.dex */
    public interface AbstractC0931a {
        /* renamed from: a */
        void m19927a(View view, int i);
    }

    /* renamed from: b */
    public final void m19929b() {
        float width = getWidth() / 2.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            float min = ((((1.0f - this.f1985b) * (-1.0f)) * Math.min(width, Math.abs(width - ((getDecoratedLeft(childAt) + getDecoratedRight(childAt)) / 2.0f)))) / width) + 1.0f;
            childAt.setScaleX(min);
            childAt.setScaleY(min);
            if (this.f1986c) {
                childAt.setAlpha(min);
            }
        }
    }

    /* renamed from: c */
    public final void m19928c() {
        float height = getHeight() / 2.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            float min = ((((1.0f - this.f1985b) * (-1.0f)) * Math.min(height, Math.abs(height - ((getDecoratedTop(childAt) + getDecoratedBottom(childAt)) / 2.0f)))) / height) + 1.0f;
            childAt.setScaleX(min);
            childAt.setScaleY(min);
            if (this.f1986c) {
                childAt.setAlpha(min);
            }
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f1987d.attachToRecyclerView(recyclerView);
    }

    @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        super.onLayoutChildren(recycler, state);
        if (getItemCount() >= 0 && !state.isPreLayout()) {
            int i = this.f1993j;
            if (i == 0) {
                m19929b();
            } else if (i == 1) {
                m19928c();
            }
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        if (getItemCount() == 0 || this.f1991h == 0) {
            super.onMeasure(recycler, state, i, i2);
            return;
        }
        View viewForPosition = recycler.getViewForPosition(0);
        measureChildWithMargins(viewForPosition, i, i2);
        this.f1989f = viewForPosition.getMeasuredWidth();
        this.f1990g = viewForPosition.getMeasuredHeight();
        int i3 = this.f1993j;
        if (i3 == 0) {
            int i4 = ((this.f1991h - 1) / 2) * this.f1989f;
            this.f1992i.setClipToPadding(false);
            this.f1992i.setPadding(i4, 0, i4, 0);
            setMeasuredDimension(this.f1989f * this.f1991h, this.f1990g);
        } else if (i3 == 1) {
            int i5 = ((this.f1991h - 1) / 2) * this.f1990g;
            this.f1992i.setClipToPadding(false);
            this.f1992i.setPadding(0, i5, 0, i5);
            setMeasuredDimension(this.f1989f, this.f1990g * this.f1991h);
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        LinearSnapHelper linearSnapHelper;
        super.onScrollStateChanged(i);
        if (i == 0 && this.f1988e != null && (linearSnapHelper = this.f1987d) != null) {
            View findSnapView = linearSnapHelper.findSnapView(this);
            this.f1988e.m19927a(findSnapView, getPosition(findSnapView));
        }
    }

    @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m19929b();
        return super.scrollHorizontallyBy(i, recycler, state);
    }

    @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m19928c();
        return super.scrollVerticallyBy(i, recycler, state);
    }

    public void setOnSelectedViewListener(AbstractC0931a aVar) {
        this.f1988e = aVar;
    }
}
