package com.kwad.sdk.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.y;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public class KSFrameLayout extends FrameLayout implements e, i {

    /* renamed from: b  reason: collision with root package name */
    private g f3791b;
    private i c;
    private h d;
    private View h;

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f3790a = new AtomicBoolean(true);
    private float e = 0.0f;
    private final y.a f = new y.a();
    private boolean g = true;

    public KSFrameLayout(Context context) {
        super(context);
        a(context, null);
    }

    public KSFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public KSFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, attributeSet);
    }

    public KSFrameLayout(Context context, View view) {
        super(context);
        this.h = view;
        a(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            int i = R.attr.ksad_ratio;
            int[] iArr = {i};
            Arrays.sort(iArr);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
            this.e = obtainStyledAttributes.getFloat(Arrays.binarySearch(iArr, i), 0.0f);
            obtainStyledAttributes.recycle();
        }
        g gVar = new g(getPvView(), this);
        this.f3791b = gVar;
        gVar.a(true);
        h hVar = new h();
        this.d = hVar;
        hVar.a(context, attributeSet);
    }

    private static float[] b(float f, float f2, float f3, float f4) {
        return new float[]{f, f, f2, f2, f3, f3, f4, f4};
    }

    private void c() {
        if (this.f3790a.getAndSet(false)) {
            com.kwad.sdk.core.d.b.c("KSFrameLayout", "onViewAttached");
            b_();
        }
    }

    private void d() {
        if (!this.f3790a.getAndSet(true)) {
            com.kwad.sdk.core.d.b.c("KSFrameLayout", "onViewDetached");
            a_();
        }
    }

    private View getPvView() {
        View view = this.h;
        return view == null ? this : view;
    }

    public final void a(float f, float f2, float f3, float f4) {
        this.d.a(b(f, f2, f3, f4));
        postInvalidate();
    }

    public void a(View view) {
        i iVar = this.c;
        if (iVar != null) {
            iVar.a(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a_() {
        this.f3791b.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b_() {
        this.f3791b.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.d.c(canvas);
        super.dispatchDraw(canvas);
        this.d.d(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f.a(getWidth(), getHeight());
            this.f.a(motionEvent.getX(), motionEvent.getY());
        } else if (action == 1) {
            this.f.b(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        this.d.a(canvas);
        super.draw(canvas);
        this.d.b(canvas);
    }

    @Override // com.kwad.sdk.widget.e
    public y.a getTouchCoords() {
        return this.f;
    }

    public float getVisiblePercent() {
        return this.f3791b.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.e != 0.0f) {
            if (this.g) {
                i2 = View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i) * this.e), 1073741824);
            } else {
                i = View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i2) / this.e), 1073741824);
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        this.f3791b.a(i, i2, i3, i4);
        super.onSizeChanged(i, i2, i3, i4);
        this.f3791b.b();
        this.d.a(i, i2);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        d();
    }

    public void setRadius(float f) {
        this.d.a(f);
        postInvalidate();
    }

    public void setRatio(float f) {
        this.e = f;
    }

    public void setViewVisibleListener(i iVar) {
        this.c = iVar;
    }

    public void setVisiblePercent(float f) {
        this.f3791b.a(f);
    }

    public void setWidthBasedRatio(boolean z) {
        this.g = z;
    }
}
