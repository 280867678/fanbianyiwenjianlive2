package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.p004v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$styleable;

/* renamed from: com.slzhibo.library.ui.view.widget.MaxHeightRecyclerView */
/* loaded from: classes2.dex */
public class MaxHeightRecyclerView extends RecyclerView {

    /* renamed from: b */
    public int f8111b;

    public MaxHeightRecyclerView(Context context) {
        super(context);
    }

    /* renamed from: a */
    public final void m14358a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaxHeightRecyclerView);
        this.f8111b = obtainStyledAttributes.getLayoutDimension(R$styleable.MaxHeightRecyclerView_maxHeight, this.f8111b);
        obtainStyledAttributes.recycle();
    }

    @Override // android.support.p004v7.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.f8111b;
        if (i3 > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
    }

    public MaxHeightRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14358a(context, attributeSet);
    }

    public MaxHeightRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14358a(context, attributeSet);
    }
}
