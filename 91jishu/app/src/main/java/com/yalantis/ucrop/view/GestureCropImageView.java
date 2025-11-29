package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.yalantis.ucrop.p390n.C6868h;

/* loaded from: classes2.dex */
public class GestureCropImageView extends CropImageView {

    /* renamed from: B */
    private ScaleGestureDetector f28564B;

    /* renamed from: C */
    private C6868h f28565C;

    /* renamed from: D */
    private GestureDetector f28566D;

    /* renamed from: G */
    private float f28567G;

    /* renamed from: H */
    private float f28568H;

    /* renamed from: I */
    private boolean f28569I;

    /* renamed from: J */
    private boolean f28570J;

    /* renamed from: K */
    private int f28571K;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$b */
    /* loaded from: classes2.dex */
    public class C6875b extends GestureDetector.SimpleOnGestureListener {
        private C6875b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.m2622z(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            GestureCropImageView.this.m2597k(-f, -f2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$c */
    /* loaded from: classes2.dex */
    public class C6876c extends C6868h.C6870b {
        private C6876c() {
        }

        @Override // com.yalantis.ucrop.p390n.C6868h.AbstractC6869a
        /* renamed from: a */
        public boolean mo2618a(C6868h c6868h) {
            GestureCropImageView.this.m2599i(c6868h.m2641c(), GestureCropImageView.this.f28567G, GestureCropImageView.this.f28568H);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$d */
    /* loaded from: classes2.dex */
    public class C6877d extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private C6877d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.mo2598j(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.f28567G, GestureCropImageView.this.f28568H);
            return true;
        }
    }

    public GestureCropImageView(Context context) {
        super(context);
        this.f28569I = true;
        this.f28570J = true;
        this.f28571K = 5;
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28569I = true;
        this.f28570J = true;
        this.f28571K = 5;
    }

    /* renamed from: G */
    private void m2619G() {
        this.f28566D = new GestureDetector(getContext(), new C6875b(), null, true);
        this.f28564B = new ScaleGestureDetector(getContext(), new C6877d());
        this.f28565C = new C6868h(new C6876c());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: g */
    public void mo2601g() {
        super.mo2601g();
        m2619G();
    }

    public int getDoubleTapScaleSteps() {
        return this.f28571K;
    }

    protected float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.f28571K));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            m2631r();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.f28567G = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.f28568H = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        this.f28566D.onTouchEvent(motionEvent);
        if (this.f28570J) {
            this.f28564B.onTouchEvent(motionEvent);
        }
        if (this.f28569I) {
            this.f28565C.m2640d(motionEvent);
        }
        if ((motionEvent.getAction() & 255) == 1) {
            m2624x();
        }
        return true;
    }

    public void setDoubleTapScaleSteps(int i) {
        this.f28571K = i;
    }

    public void setRotateEnabled(boolean z) {
        this.f28569I = z;
    }

    public void setScaleEnabled(boolean z) {
        this.f28570J = z;
    }
}
