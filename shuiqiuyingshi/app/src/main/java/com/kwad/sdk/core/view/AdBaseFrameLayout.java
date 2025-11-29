package com.kwad.sdk.core.view;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.kwad.sdk.core.d.b;
import com.kwad.sdk.service.a;
import com.kwad.sdk.utils.y;
import com.kwad.sdk.widget.e;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class AdBaseFrameLayout extends FrameLayout implements e {

    /* renamed from: b  reason: collision with root package name */
    private static final y.a f3503b = new y.a();

    /* renamed from: a  reason: collision with root package name */
    private List<View.OnTouchListener> f3504a = new ArrayList();

    public AdBaseFrameLayout(Context context) {
        super(context);
    }

    public AdBaseFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AdBaseFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public final void a(View.OnTouchListener onTouchListener) {
        if (!this.f3504a.contains(onTouchListener)) {
            this.f3504a.add(onTouchListener);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        try {
            super.dispatchRestoreInstanceState(sparseArray);
        } catch (Throwable th) {
            b.a(th);
            a.a(th);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.f3504a.isEmpty()) {
            for (View.OnTouchListener onTouchListener : this.f3504a) {
                onTouchListener.onTouch(this, motionEvent);
            }
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            y.a aVar = f3503b;
            aVar.a(getWidth(), getHeight());
            aVar.a(motionEvent.getX(), motionEvent.getY());
        } else if (action == 1) {
            f3503b.b(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.kwad.sdk.widget.e
    public y.a getTouchCoords() {
        return f3503b;
    }

    @Override // android.view.View
    public void saveHierarchyState(SparseArray<Parcelable> sparseArray) {
    }
}
