package com.dingmouren.layoutmanagergroup.picker;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.LinearSnapHelper;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes.dex */
public class PickerLayoutManager extends LinearLayoutManager {

    /* renamed from: b  reason: collision with root package name */
    public float f1238b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1239c;

    /* renamed from: d  reason: collision with root package name */
    public LinearSnapHelper f1240d;

    /* renamed from: e  reason: collision with root package name */
    public a f1241e;

    /* renamed from: f  reason: collision with root package name */
    public int f1242f;

    /* renamed from: g  reason: collision with root package name */
    public int f1243g;

    /* renamed from: h  reason: collision with root package name */
    public int f1244h;

    /* renamed from: i  reason: collision with root package name */
    public RecyclerView f1245i;
    public int j;

    /* loaded from: classes.dex */
    public interface a {
        void a(View view, int i2);
    }

    public final void b() {
        float width = getWidth() / 2.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            float min = ((((1.0f - this.f1238b) * (-1.0f)) * Math.min(width, Math.abs(width - ((getDecoratedLeft(childAt) + getDecoratedRight(childAt)) / 2.0f)))) / width) + 1.0f;
            childAt.setScaleX(min);
            childAt.setScaleY(min);
            if (this.f1239c) {
                childAt.setAlpha(min);
            }
        }
    }

    public final void c() {
        float height = getHeight() / 2.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            float min = ((((1.0f - this.f1238b) * (-1.0f)) * Math.min(height, Math.abs(height - ((getDecoratedTop(childAt) + getDecoratedBottom(childAt)) / 2.0f)))) / height) + 1.0f;
            childAt.setScaleX(min);
            childAt.setScaleY(min);
            if (this.f1239c) {
                childAt.setAlpha(min);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f1240d.attachToRecyclerView(recyclerView);
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        super.onLayoutChildren(recycler, state);
        if (getItemCount() >= 0 && !state.isPreLayout()) {
            int i2 = this.j;
            if (i2 == 0) {
                b();
            } else if (i2 == 1) {
                c();
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i2, int i3) {
        if (getItemCount() == 0 || this.f1244h == 0) {
            super.onMeasure(recycler, state, i2, i3);
            return;
        }
        View viewForPosition = recycler.getViewForPosition(0);
        measureChildWithMargins(viewForPosition, i2, i3);
        this.f1242f = viewForPosition.getMeasuredWidth();
        this.f1243g = viewForPosition.getMeasuredHeight();
        int i4 = this.j;
        if (i4 == 0) {
            int i5 = ((this.f1244h - 1) / 2) * this.f1242f;
            this.f1245i.setClipToPadding(false);
            this.f1245i.setPadding(i5, 0, i5, 0);
            setMeasuredDimension(this.f1242f * this.f1244h, this.f1243g);
        } else if (i4 == 1) {
            int i6 = ((this.f1244h - 1) / 2) * this.f1243g;
            this.f1245i.setClipToPadding(false);
            this.f1245i.setPadding(0, i6, 0, i6);
            setMeasuredDimension(this.f1242f, this.f1243g * this.f1244h);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i2) {
        LinearSnapHelper linearSnapHelper;
        super.onScrollStateChanged(i2);
        if (i2 == 0 && this.f1241e != null && (linearSnapHelper = this.f1240d) != null) {
            View findSnapView = linearSnapHelper.findSnapView(this);
            this.f1241e.a(findSnapView, getPosition(findSnapView));
        }
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        b();
        return super.scrollHorizontallyBy(i2, recycler, state);
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        c();
        return super.scrollVerticallyBy(i2, recycler, state);
    }

    public void setOnSelectedViewListener(a aVar) {
        this.f1241e = aVar;
    }
}
