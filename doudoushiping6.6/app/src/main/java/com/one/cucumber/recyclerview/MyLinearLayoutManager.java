package com.one.cucumber.recyclerview;

import android.content.Context;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes4.dex */
public class MyLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    private static final int f30814a = 0;

    /* renamed from: b */
    private static final int f30815b = 1;

    /* renamed from: c */
    private static final int f30816c = 100;

    /* renamed from: d */
    private final int[] f30817d;

    /* renamed from: e */
    private int f30818e;

    /* renamed from: f */
    private boolean f30819f;

    /* renamed from: g */
    private int[] f30820g;

    public MyLinearLayoutManager(Context context) {
        super(context);
        this.f30817d = new int[2];
        this.f30818e = 100;
        this.f30820g = new int[2];
    }

    public MyLinearLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
        this.f30817d = new int[2];
        this.f30818e = 100;
        this.f30820g = new int[2];
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        View.MeasureSpec.getMode(i);
        int mode = View.MeasureSpec.getMode(i2);
        View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        int i3 = 0;
        for (int i4 = 0; i4 < getItemCount(); i4++) {
            try {
                m40588a(recycler, i4, i, View.MeasureSpec.makeMeasureSpec(i4, 0), this.f30820g);
            } catch (IndexOutOfBoundsException e) {
                e.printStackTrace();
            }
            if (getOrientation() == 0) {
                int[] iArr = this.f30820g;
                int i5 = iArr[0];
                if (i4 == 0) {
                    i3 = iArr[1];
                }
            } else {
                int[] iArr2 = this.f30820g;
                i3 += iArr2[1];
                if (i4 == 0) {
                    int i6 = iArr2[0];
                }
            }
        }
        if (mode != 1073741824) {
            size = i3;
        }
        setMeasuredDimension(i, size);
    }

    /* renamed from: a */
    private void m40588a(RecyclerView.Recycler recycler, int i, int i2, int i3, int[] iArr) {
        View viewForPosition = recycler.getViewForPosition(i);
        if (viewForPosition != null) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewForPosition.getLayoutParams();
            viewForPosition.measure(i2, ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom(), layoutParams.height));
            iArr[0] = viewForPosition.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            iArr[1] = viewForPosition.getMeasuredHeight() + layoutParams.bottomMargin + layoutParams.topMargin;
            recycler.recycleView(viewForPosition);
        }
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        super.onLayoutChildren(recycler, state);
    }
}
