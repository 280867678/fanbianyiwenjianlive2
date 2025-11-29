package com.leochuan;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class AutoPlayRecyclerView extends RecyclerView {

    /* renamed from: al */
    private AutoPlaySnapHelper f24648al;

    public AutoPlayRecyclerView(Context context) {
        this(context, null);
    }

    public AutoPlayRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AutoPlayRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4349R.styleable.AutoPlayRecyclerView);
        int i2 = obtainStyledAttributes.getInt(C4349R.styleable.AutoPlayRecyclerView_timeInterval, 2000);
        int i3 = obtainStyledAttributes.getInt(C4349R.styleable.AutoPlayRecyclerView_direction, 2);
        obtainStyledAttributes.recycle();
        this.f24648al = new AutoPlaySnapHelper(i2, i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        switch (motionEvent.getAction()) {
            case 0:
                AutoPlaySnapHelper aVar = this.f24648al;
                if (aVar != null) {
                    aVar.m11838b();
                    break;
                }
                break;
            case 1:
                AutoPlaySnapHelper aVar2 = this.f24648al;
                if (aVar2 != null) {
                    aVar2.m11835c();
                    break;
                }
                break;
        }
        return dispatchTouchEvent;
    }

    /* renamed from: E */
    public void m12125E() {
        this.f24648al.m11835c();
    }

    /* renamed from: F */
    public void m12124F() {
        this.f24648al.m11838b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.AbstractC0811g gVar) {
        super.setLayoutManager(gVar);
        this.f24648al.mo11829a(this);
    }
}
