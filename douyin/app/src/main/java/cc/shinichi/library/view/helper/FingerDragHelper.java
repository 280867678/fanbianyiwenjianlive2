package cc.shinichi.library.view.helper;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.view.photoview.PhotoView;
import com.niming.framework.R;

/* loaded from: classes.dex */
public class FingerDragHelper extends LinearLayout {
    private static final long A0 = 200;
    private static final int z0 = 500;
    private SubsamplingScaleImageViewDragClose o0;
    private PhotoView p0;
    private float q0;
    private float r0;
    private float s0;
    private boolean t0;
    private int u0;
    private int v0;
    private int w0;
    private g x0;
    private static final String y0 = FingerDragHelper.class.getSimpleName();
    private static int B0 = 500;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            cc.shinichi.library.view.c.b.b((View) FingerDragHelper.this, -((int) ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FingerDragHelper.this.c();
            Activity activity = (Activity) FingerDragHelper.this.getContext();
            activity.finish();
            activity.overridePendingTransition(FingerDragHelper.this.u0, FingerDragHelper.this.v0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            cc.shinichi.library.view.c.b.b((View) FingerDragHelper.this, -((int) ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements Animator.AnimatorListener {
        d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FingerDragHelper.this.c();
            ((Activity) FingerDragHelper.this.getContext()).finish();
            ((Activity) FingerDragHelper.this.getContext()).overridePendingTransition(FingerDragHelper.this.u0, FingerDragHelper.this.v0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (FingerDragHelper.this.t0) {
                FingerDragHelper.this.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FingerDragHelper fingerDragHelper = FingerDragHelper.this;
                fingerDragHelper.s0 = fingerDragHelper.r0;
                FingerDragHelper fingerDragHelper2 = FingerDragHelper.this;
                cc.shinichi.library.view.c.b.b((View) fingerDragHelper2, -((int) fingerDragHelper2.r0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements Animator.AnimatorListener {
        f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (FingerDragHelper.this.t0) {
                FingerDragHelper.this.r0 = 0.0f;
                FingerDragHelper.this.invalidate();
                FingerDragHelper.this.c();
            }
            FingerDragHelper.this.t0 = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            FingerDragHelper.this.t0 = true;
        }
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(MotionEvent motionEvent, float f);
    }

    public FingerDragHelper(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.o0 = (SubsamplingScaleImageViewDragClose) getChildAt(0);
        this.p0 = (PhotoView) getChildAt(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & motionEvent.getActionMasked();
        if (action == 0) {
            this.q0 = motionEvent.getRawY();
        } else if (action != 2) {
            return false;
        }
        if (!ImagePreview.x().r()) {
            return false;
        }
        PhotoView photoView = this.p0;
        if (photoView == null || photoView.getVisibility() != 0) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.o0;
            if (subsamplingScaleImageViewDragClose == null || subsamplingScaleImageViewDragClose.getVisibility() != 0 || this.o0.getScale() > this.o0.getMinScale() + 0.001f) {
                return false;
            }
            if ((this.o0.getMaxTouchCount() != 0 && this.o0.getMaxTouchCount() != 1) || Math.abs(motionEvent.getRawY() - this.q0) <= this.w0 * 2 || !this.o0.v0) {
                return false;
            }
        } else if (this.p0.getScale() > this.p0.getMinimumScale() + 0.001f) {
            return false;
        } else {
            if ((this.p0.getMaxTouchCount() != 0 && this.p0.getMaxTouchCount() != 1) || Math.abs(motionEvent.getRawY() - this.q0) <= this.w0 * 2) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
        if (r0 != 2) goto L_0x0041;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            int r0 = r4.getAction()
            int r1 = r4.getActionMasked()
            r0 = r0 & r1
            r1 = 1
            if (r0 == 0) goto L_0x0016
            if (r0 == r1) goto L_0x0012
            r2 = 2
            if (r0 == r2) goto L_0x001c
            goto L_0x0041
        L_0x0012:
            r3.b()
            goto L_0x0041
        L_0x0016:
            float r0 = r4.getRawY()
            r3.q0 = r0
        L_0x001c:
            cc.shinichi.library.ImagePreview r0 = cc.shinichi.library.ImagePreview.x()
            boolean r0 = r0.r()
            if (r0 == 0) goto L_0x0041
            cc.shinichi.library.view.photoview.PhotoView r0 = r3.p0
            if (r0 == 0) goto L_0x0034
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0034
            r3.a(r4)
            goto L_0x0041
        L_0x0034:
            cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose r0 = r3.o0
            if (r0 == 0) goto L_0x0041
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0041
            r3.a(r4)
        L_0x0041:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.helper.FingerDragHelper.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setOnAlphaChangeListener(g gVar) {
        this.x0 = gVar;
    }

    public FingerDragHelper(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        g gVar = this.x0;
        if (gVar != null) {
            gVar.a(null, this.r0);
        }
    }

    private void d() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r0, 0.0f);
        ofFloat.setDuration(A0);
        ofFloat.addUpdateListener(new e());
        ofFloat.addListener(new f());
        ofFloat.start();
    }

    public FingerDragHelper(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.t0 = false;
        this.u0 = R.anim.fade_in_150;
        this.v0 = R.anim.fade_out_150;
        a();
    }

    private void b() {
        float f2 = this.r0;
        if (f2 > 500.0f) {
            a(f2);
        } else {
            d();
        }
    }

    private void a() {
        this.w0 = ViewConfiguration.getTouchSlop();
    }

    private void a(MotionEvent motionEvent) {
        this.r0 = (motionEvent.getRawY() - this.q0) + this.s0;
        g gVar = this.x0;
        if (gVar != null) {
            gVar.a(motionEvent, this.r0);
        }
        cc.shinichi.library.view.c.b.b((View) this, -((int) this.r0));
    }

    public void a(float f2) {
        if (f2 > 0.0f) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r0, getHeight());
            ofFloat.addUpdateListener(new a());
            ofFloat.addListener(new b());
            ofFloat.setDuration(A0);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.start();
            return;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.r0, -getHeight());
        ofFloat2.addUpdateListener(new c());
        ofFloat2.addListener(new d());
        ofFloat2.setDuration(A0);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.start();
    }
}
