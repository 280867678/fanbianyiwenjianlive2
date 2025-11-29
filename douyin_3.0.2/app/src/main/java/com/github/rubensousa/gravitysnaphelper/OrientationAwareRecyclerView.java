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

    /* renamed from: al */
    private float f13008al;

    /* renamed from: am */
    private float f13009am;

    /* renamed from: an */
    private int f13010an;

    /* renamed from: ao */
    private boolean f13011ao;

    public OrientationAwareRecyclerView(@NonNull Context context) {
        this(context, null);
    }

    public OrientationAwareRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OrientationAwareRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13008al = 0.0f;
        this.f13009am = 0.0f;
        this.f13010an = 1;
        this.f13011ao = false;
        mo9914a(new RecyclerView.AbstractC0819k() { // from class: com.github.rubensousa.gravitysnaphelper.OrientationAwareRecyclerView.1
            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0819k
            /* renamed from: a */
            public void mo9905a(@NonNull RecyclerView recyclerView, int i2) {
                super.mo9905a(recyclerView, i2);
                OrientationAwareRecyclerView.this.f13011ao = i2 != 0;
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(@Nullable RecyclerView.AbstractC0811g gVar) {
        super.setLayoutManager(gVar);
        if (gVar instanceof LinearLayoutManager) {
            this.f13010an = ((LinearLayoutManager) gVar).mo11854k();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = true;
        if (actionMasked == 0) {
            this.f13008al = motionEvent.getX();
            this.f13009am = motionEvent.getY();
            if (this.f13011ao) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(1);
                return super.onInterceptTouchEvent(obtain);
            }
        } else if (actionMasked == 2) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (Math.abs(y - this.f13009am) <= Math.abs(x - this.f13008al) ? this.f13010an != 0 : this.f13010an != 1) {
                z = false;
            }
        }
        if (!z) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}
