package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.yalantis.ucrop.p391n.C6841h;

/* loaded from: classes2.dex */
public class GestureCropImageView extends CropImageView {

    /* renamed from: B */
    private ScaleGestureDetector f25715B;

    /* renamed from: C */
    private C6841h f25716C;

    /* renamed from: D */
    private GestureDetector f25717D;

    /* renamed from: G */
    private float f25718G;

    /* renamed from: H */
    private float f25719H;

    /* renamed from: I */
    private boolean f25720I;

    /* renamed from: J */
    private boolean f25721J;

    /* renamed from: K */
    private int f25722K;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$b */
    /* loaded from: classes2.dex */
    public class C6848b extends GestureDetector.SimpleOnGestureListener {
        private C6848b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.mo24438z(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            GestureCropImageView.this.mo24487k(-f, -f2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$c */
    /* loaded from: classes2.dex */
    public class C6849c extends C6841h.C6843b {
        private C6849c() {
        }

        @Override // com.yalantis.ucrop.p391n.C6841h.AbstractC6842a
        /* renamed from: a */
        public boolean mo24410a(C6841h c6841h) {
            GestureCropImageView.this.mo24486i(c6841h.mo24408c(), GestureCropImageView.this.f25718G, GestureCropImageView.this.f25719H);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$d */
    /* loaded from: classes2.dex */
    public class C6850d extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private C6850d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.mo24422j(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.f25718G, GestureCropImageView.this.f25719H);
            return true;
        }
    }

    public GestureCropImageView(Context context) {
        super(context);
        this.f25720I = true;
        this.f25721J = true;
        this.f25722K = 5;
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25720I = true;
        this.f25721J = true;
        this.f25722K = 5;
    }

    /* renamed from: G */
    private void m29728G() {
        this.f25717D = new GestureDetector(getContext(), new C6848b(), null, true);
        this.f25715B = new ScaleGestureDetector(getContext(), new C6850d());
        this.f25716C = new C6841h(new C6849c());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: g */
    public void mo24441g() {
        super.mo24441g();
        m29728G();
    }

    public int getDoubleTapScaleSteps() {
        return this.f25722K;
    }

    protected float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.f25722K));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            mo24423r();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.f25718G = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.f25719H = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        this.f25717D.onTouchEvent(motionEvent);
        if (this.f25721J) {
            this.f25715B.onTouchEvent(motionEvent);
        }
        if (this.f25720I) {
            this.f25716C.mo24409d(motionEvent);
        }
        if ((motionEvent.getAction() & 255) == 1) {
            mo24437x();
        }
        return true;
    }

    public void setDoubleTapScaleSteps(int i) {
        this.f25722K = i;
    }

    public void setRotateEnabled(boolean z) {
        this.f25720I = z;
    }

    public void setScaleEnabled(boolean z) {
        this.f25721J = z;
    }
}
