package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.yalantis.ucrop.p310c.RotationGestureDetector;

/* loaded from: classes2.dex */
public class GestureCropImageView extends CropImageView {

    /* renamed from: n */
    private static final int f31473n = 200;

    /* renamed from: o */
    private ScaleGestureDetector f31474o;

    /* renamed from: p */
    private RotationGestureDetector f31475p;

    /* renamed from: q */
    private GestureDetector f31476q;

    /* renamed from: r */
    private float f31477r;

    /* renamed from: s */
    private float f31478s;

    /* renamed from: t */
    private boolean f31479t;

    /* renamed from: u */
    private boolean f31480u;

    /* renamed from: v */
    private int f31481v;

    public GestureCropImageView(Context context) {
        super(context);
        this.f31479t = true;
        this.f31480u = true;
        this.f31481v = 5;
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31479t = true;
        this.f31480u = true;
        this.f31481v = 5;
    }

    public void setScaleEnabled(boolean z) {
        this.f31480u = z;
    }

    /* renamed from: e */
    public boolean m4148e() {
        return this.f31480u;
    }

    public void setRotateEnabled(boolean z) {
        this.f31479t = z;
    }

    /* renamed from: f */
    public boolean m4147f() {
        return this.f31479t;
    }

    public void setDoubleTapScaleSteps(int i) {
        this.f31481v = i;
    }

    public int getDoubleTapScaleSteps() {
        return this.f31481v;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            m4167a();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.f31477r = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.f31478s = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        this.f31476q.onTouchEvent(motionEvent);
        if (this.f31480u) {
            this.f31474o.onTouchEvent(motionEvent);
        }
        if (this.f31479t) {
            this.f31475p.m4190a(motionEvent);
        }
        if ((motionEvent.getAction() & 255) == 1) {
            m4159b();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: g */
    public void mo4120g() {
        super.mo4120g();
        m4146h();
    }

    protected float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.f31481v));
    }

    /* renamed from: h */
    private void m4146h() {
        this.f31476q = new GestureDetector(getContext(), new C5893a(), null, true);
        this.f31474o = new ScaleGestureDetector(getContext(), new C5895c());
        this.f31475p = new RotationGestureDetector(new C5894b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$c */
    /* loaded from: classes2.dex */
    public class C5895c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private C5895c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.mo4122c(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.f31477r, GestureCropImageView.this.f31478s);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$a */
    /* loaded from: classes2.dex */
    public class C5893a extends GestureDetector.SimpleOnGestureListener {
        private C5893a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.m4164a(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            GestureCropImageView.this.m4132a(-f, -f2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.GestureCropImageView$b */
    /* loaded from: classes2.dex */
    public class C5894b extends RotationGestureDetector.C5888b {
        private C5894b() {
        }

        @Override // com.yalantis.ucrop.p310c.RotationGestureDetector.C5888b, com.yalantis.ucrop.p310c.RotationGestureDetector.AbstractC5887a
        /* renamed from: a */
        public boolean mo4145a(RotationGestureDetector hVar) {
            GestureCropImageView.this.m4121d(hVar.m4193a(), GestureCropImageView.this.f31477r, GestureCropImageView.this.f31478s);
            return true;
        }
    }
}
