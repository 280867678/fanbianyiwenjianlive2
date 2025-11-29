package com.github.rubensousa.gravitysnaphelper;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class OrientationAwareRecyclerView extends RecyclerView {

    /* renamed from: a */
    private float f15034a;

    /* renamed from: b */
    private float f15035b;

    /* renamed from: c */
    private int f15036c;

    /* renamed from: d */
    private boolean f15037d;

    public OrientationAwareRecyclerView(@NonNull Context context) {
        this(context, null);
    }

    public OrientationAwareRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OrientationAwareRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15034a = 0.0f;
        this.f15035b = 0.0f;
        this.f15036c = 1;
        this.f15037d = false;
        addOnScrollListener(new RecyclerView.AbstractC0946j() { // from class: com.github.rubensousa.gravitysnaphelper.OrientationAwareRecyclerView.1
            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0946j
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i2) {
                super.onScrollStateChanged(recyclerView, i2);
                OrientationAwareRecyclerView.this.f15037d = i2 != 0;
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(@Nullable RecyclerView.AbstractC0938f fVar) {
        super.setLayoutManager(fVar);
        if (fVar instanceof LinearLayoutManager) {
            this.f15036c = ((LinearLayoutManager) fVar).getOrientation();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = true;
        if (actionMasked == 0) {
            this.f15034a = motionEvent.getX();
            this.f15035b = motionEvent.getY();
            if (this.f15037d) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(1);
                return super.onInterceptTouchEvent(obtain);
            }
        } else if (actionMasked == 2) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (Math.abs(y - this.f15035b) <= Math.abs(x - this.f15034a) ? this.f15036c != 0 : this.f15036c != 1) {
                z = false;
            }
        }
        if (!z) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}
