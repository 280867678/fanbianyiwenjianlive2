package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.yalantis.ucrop.p339c.RotationGestureDetector;

/* loaded from: classes2.dex */
public class GestureCropImageView extends CropImageView {

    /* renamed from: n */
    private static final int f35099n = 200;

    /* renamed from: o */
    private ScaleGestureDetector f35100o;

    /* renamed from: p */
    private RotationGestureDetector f35101p;

    /* renamed from: q */
    private GestureDetector f35102q;

    /* renamed from: r */
    private float f35103r;

    /* renamed from: s */
    private float f35104s;

    /* renamed from: t */
    private boolean f35105t;

    /* renamed from: u */
    private boolean f35106u;

    /* renamed from: v */
    private int f35107v;

    public GestureCropImageView(Context context) {
        super(context);
        this.f35105t = true;
        this.f35106u = true;
        this.f35107v = 5;
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f35105t = true;
        this.f35106u = true;
        this.f35107v = 5;
    }

    public void setScaleEnabled(boolean z) {
        this.f35106u = z;
    }

    /* renamed from: e */
    public boolean m4075e() {
        return this.f35106u;
    }

    public void setRotateEnabled(boolean z) {
        this.f35105t = z;
    }

    /* renamed from: f */
    public boolean m4074f() {
        return this.f35105t;
    }

    public void setDoubleTapScaleSteps(int i) {
        this.f35107v = i;
    }

    public int getDoubleTapScaleSteps() {
        return this.f35107v;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            m4094a();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.f35103r = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.f35104s = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        this.f35102q.onTouchEvent(motionEvent);
        if (this.f35106u) {
            this.f35100o.onTouchEvent(motionEvent);
        }
        if (this.f35105t) {
            this.f35101p.m4117a(motionEvent);
        }
        if ((motionEvent.getAction() & 255) == 1) {
            m4086b();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: g */
    public void mo4047g() {
        super.mo4047g();
        m4073h();
    }

    protected float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.f35107v));
    }

    /* renamed from: h */
    private void m4073h() {
        this.f35102q = new GestureDetector(getContext(), new C6963a(), null, true);
        this.f35100o = new ScaleGestureDetector(getContext(), new C6965c());
        this.f35101p = new RotationGestureDetector(new C6964b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$c */
    /* loaded from: classes2.dex */
    public class C6965c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private C6965c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.mo4049c(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.f35103r, GestureCropImageView.this.f35104s);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$a */
    /* loaded from: classes2.dex */
    public class C6963a extends GestureDetector.SimpleOnGestureListener {
        private C6963a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.m4091a(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            GestureCropImageView.this.m4059a(-f, -f2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$b */
    /* loaded from: classes2.dex */
    public class C6964b extends RotationGestureDetector.C6958b {
        private C6964b() {
        }

        @Override // com.yalantis.ucrop.p339c.RotationGestureDetector.C6958b, com.yalantis.ucrop.p339c.RotationGestureDetector.AbstractC6957a
        /* renamed from: a */
        public boolean mo4072a(RotationGestureDetector hVar) {
            GestureCropImageView.this.m4048d(hVar.m4120a(), GestureCropImageView.this.f35103r, GestureCropImageView.this.f35104s);
            return true;
        }
    }
}
