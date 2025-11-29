package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.yalantis.ucrop.f.h;

/* loaded from: classes2.dex */
public class GestureCropImageView extends CropImageView {
    private static final int g1 = 200;
    private ScaleGestureDetector Y0;
    private h Z0;
    private GestureDetector a1;
    private float b1;
    private float c1;
    private boolean d1;
    private boolean e1;
    private int f1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class b extends GestureDetector.SimpleOnGestureListener {
        private b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.a(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            GestureCropImageView.this.a(-f, -f2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class c extends h.b {
        private c() {
        }

        @Override // com.yalantis.ucrop.f.h.b, com.yalantis.ucrop.f.h.a
        public boolean a(h hVar) {
            GestureCropImageView.this.a(hVar.a(), GestureCropImageView.this.b1, GestureCropImageView.this.c1);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class d extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.b(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.b1, GestureCropImageView.this.c1);
            return true;
        }
    }

    public GestureCropImageView(Context context) {
        super(context);
        this.d1 = true;
        this.e1 = true;
        this.f1 = 5;
    }

    private void h() {
        this.a1 = new GestureDetector(getContext(), new b(), null, true);
        this.Y0 = new ScaleGestureDetector(getContext(), new d());
        this.Z0 = new h(new c());
    }

    public boolean f() {
        return this.d1;
    }

    public boolean g() {
        return this.e1;
    }

    public int getDoubleTapScaleSteps() {
        return this.f1;
    }

    protected float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.f1));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            c();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.b1 = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.c1 = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        this.a1.onTouchEvent(motionEvent);
        if (this.e1) {
            this.Y0.onTouchEvent(motionEvent);
        }
        if (this.d1) {
            this.Z0.a(motionEvent);
        }
        if ((motionEvent.getAction() & 255) == 1) {
            e();
        }
        return true;
    }

    public void setDoubleTapScaleSteps(int i) {
        this.f1 = i;
    }

    public void setRotateEnabled(boolean z) {
        this.d1 = z;
    }

    public void setScaleEnabled(boolean z) {
        this.e1 = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yalantis.ucrop.view.TransformImageView
    public void a() {
        super.a();
        h();
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d1 = true;
        this.e1 = true;
        this.f1 = 5;
    }
}
