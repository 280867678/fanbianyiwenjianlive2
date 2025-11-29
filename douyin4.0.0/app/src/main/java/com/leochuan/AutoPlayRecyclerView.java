package com.leochuan;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public class AutoPlayRecyclerView extends RecyclerView {

    /* renamed from: a */
    private AutoPlaySnapHelper f26832a;

    public AutoPlayRecyclerView(Context context) {
        this(context, null);
    }

    public AutoPlayRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AutoPlayRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4738R.styleable.AutoPlayRecyclerView);
        int i2 = obtainStyledAttributes.getInt(C4738R.styleable.AutoPlayRecyclerView_timeInterval, 2000);
        int i3 = obtainStyledAttributes.getInt(C4738R.styleable.AutoPlayRecyclerView_direction, 2);
        obtainStyledAttributes.recycle();
        this.f26832a = new AutoPlaySnapHelper(i2, i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        switch (motionEvent.getAction()) {
            case 0:
                AutoPlaySnapHelper aVar = this.f26832a;
                if (aVar != null) {
                    aVar.m14239b();
                    break;
                }
                break;
            case 1:
                AutoPlaySnapHelper aVar2 = this.f26832a;
                if (aVar2 != null) {
                    aVar2.m14236c();
                    break;
                }
                break;
        }
        return dispatchTouchEvent;
    }

    /* renamed from: a */
    public void m14501a() {
        this.f26832a.m14236c();
    }

    /* renamed from: b */
    public void m14500b() {
        this.f26832a.m14239b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.AbstractC0938f fVar) {
        super.setLayoutManager(fVar);
        this.f26832a.mo14230a(this);
    }
}
