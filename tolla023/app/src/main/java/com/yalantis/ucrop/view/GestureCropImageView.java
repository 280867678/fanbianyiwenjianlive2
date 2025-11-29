package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.yalantis.ucrop.p395n.C7210h;

/* loaded from: classes2.dex */
public class GestureCropImageView extends CropImageView {

    /* renamed from: B */
    private ScaleGestureDetector f29322B;

    /* renamed from: C */
    private C7210h f29323C;

    /* renamed from: D */
    private GestureDetector f29324D;

    /* renamed from: G */
    private float f29325G;

    /* renamed from: H */
    private float f29326H;

    /* renamed from: I */
    private boolean f29327I;

    /* renamed from: J */
    private boolean f29328J;

    /* renamed from: K */
    private int f29329K;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$b */
    /* loaded from: classes2.dex */
    public class C7217b extends GestureDetector.SimpleOnGestureListener {
        private C7217b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.m2751z(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            GestureCropImageView.this.m2726k(-f, -f2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$c */
    /* loaded from: classes2.dex */
    public class C7218c extends C7210h.C7212b {
        private C7218c() {
        }

        @Override // com.yalantis.ucrop.p395n.C7210h.AbstractC7211a
        /* renamed from: a */
        public boolean mo2747a(C7210h c7210h) {
            GestureCropImageView.this.m2728i(c7210h.m2770c(), GestureCropImageView.this.f29325G, GestureCropImageView.this.f29326H);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$d */
    /* loaded from: classes2.dex */
    public class C7219d extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private C7219d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.mo2727j(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.f29325G, GestureCropImageView.this.f29326H);
            return true;
        }
    }

    public GestureCropImageView(Context context) {
        super(context);
        this.f29327I = true;
        this.f29328J = true;
        this.f29329K = 5;
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29327I = true;
        this.f29328J = true;
        this.f29329K = 5;
    }

    /* renamed from: G */
    private void m2748G() {
        this.f29324D = new GestureDetector(getContext(), new C7217b(), null, true);
        this.f29322B = new ScaleGestureDetector(getContext(), new C7219d());
        this.f29323C = new C7210h(new C7218c());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: g */
    public void mo2730g() {
        super.mo2730g();
        m2748G();
    }

    public int getDoubleTapScaleSteps() {
        return this.f29329K;
    }

    protected float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.f29329K));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            m2760r();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.f29325G = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.f29326H = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        this.f29324D.onTouchEvent(motionEvent);
        if (this.f29328J) {
            this.f29322B.onTouchEvent(motionEvent);
        }
        if (this.f29327I) {
            this.f29323C.m2769d(motionEvent);
        }
        if ((motionEvent.getAction() & 255) == 1) {
            m2753x();
        }
        return true;
    }

    public void setDoubleTapScaleSteps(int i) {
        this.f29329K = i;
    }

    public void setRotateEnabled(boolean z) {
        this.f29327I = z;
    }

    public void setScaleEnabled(boolean z) {
        this.f29328J = z;
    }
}
