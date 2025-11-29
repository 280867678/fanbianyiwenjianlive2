package cc.shinichi.library.view.helper;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import cc.shinichi.library.C1007R;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.view.p037b.C1061b;
import cc.shinichi.library.view.photoview.PhotoView;

/* loaded from: classes2.dex */
public class FingerDragHelper extends LinearLayout {

    /* renamed from: a */
    private static final String f3139a = "FingerDragHelper";

    /* renamed from: b */
    private static final int f3140b = 500;

    /* renamed from: c */
    private static final long f3141c = 200;

    /* renamed from: d */
    private static int f3142d = 500;

    /* renamed from: e */
    private SubsamplingScaleImageViewDragClose f3143e;

    /* renamed from: f */
    private PhotoView f3144f;

    /* renamed from: g */
    private float f3145g;

    /* renamed from: h */
    private float f3146h;

    /* renamed from: i */
    private float f3147i;

    /* renamed from: j */
    private boolean f3148j;

    /* renamed from: k */
    private int f3149k;

    /* renamed from: l */
    private int f3150l;

    /* renamed from: m */
    private int f3151m;

    /* renamed from: n */
    private AbstractC1069a f3152n;

    /* renamed from: cc.shinichi.library.view.helper.FingerDragHelper$a */
    /* loaded from: classes2.dex */
    public interface AbstractC1069a {
        /* renamed from: a */
        void mo69965a(MotionEvent motionEvent, float f);
    }

    public FingerDragHelper(Context context) {
        this(context, null);
    }

    public FingerDragHelper(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FingerDragHelper(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3148j = false;
        this.f3149k = C1007R.C1008anim.fade_in_150;
        this.f3150l = C1007R.C1008anim.fade_out_150;
        m69979a();
    }

    /* renamed from: a */
    private void m69979a() {
        this.f3151m = ViewConfiguration.getTouchSlop();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f3143e = (SubsamplingScaleImageViewDragClose) getChildAt(0);
        this.f3144f = (PhotoView) getChildAt(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & motionEvent.getActionMasked();
        if (action == 0) {
            this.f3145g = motionEvent.getRawY();
        } else if (action != 2) {
            return false;
        }
        if (!ImagePreview.m70337a().m70298l()) {
            return false;
        }
        PhotoView photoView = this.f3144f;
        if (photoView == null || photoView.getVisibility() != 0) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f3143e;
            if (subsamplingScaleImageViewDragClose == null || subsamplingScaleImageViewDragClose.getVisibility() != 0 || this.f3143e.getScale() > this.f3143e.getMinScale() + 0.001f) {
                return false;
            }
            if ((this.f3143e.getMaxTouchCount() != 0 && this.f3143e.getMaxTouchCount() != 1) || Math.abs(motionEvent.getRawY() - this.f3145g) <= this.f3151m * 2 || !this.f3143e.f3262x) {
                return false;
            }
        } else if (this.f3144f.getScale() > this.f3144f.getMinimumScale() + 0.001f) {
            return false;
        } else {
            if ((this.f3144f.getMaxTouchCount() != 0 && this.f3144f.getMaxTouchCount() != 1) || Math.abs(motionEvent.getRawY() - this.f3145g) <= this.f3151m * 2) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
        if (r0 != 2) goto L21;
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
            if (r0 == 0) goto L16
            if (r0 == r1) goto L12
            r2 = 2
            if (r0 == r2) goto L1c
            goto L41
        L12:
            r3.m69973b()
            goto L41
        L16:
            float r0 = r4.getRawY()
            r3.f3145g = r0
        L1c:
            cc.shinichi.library.ImagePreview r0 = cc.shinichi.library.ImagePreview.m70337a()
            boolean r0 = r0.m70298l()
            if (r0 == 0) goto L41
            cc.shinichi.library.view.photoview.PhotoView r0 = r3.f3144f
            if (r0 == 0) goto L34
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L34
            r3.m69977a(r4)
            goto L41
        L34:
            cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose r0 = r3.f3143e
            if (r0 == 0) goto L41
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L41
            r3.m69977a(r4)
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.helper.FingerDragHelper.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: a */
    private void m69977a(MotionEvent motionEvent) {
        this.f3146h = (motionEvent.getRawY() - this.f3145g) + this.f3147i;
        AbstractC1069a aVar = this.f3152n;
        if (aVar != null) {
            aVar.mo69965a(motionEvent, this.f3146h);
        }
        C1061b.m70030b((View) this, -((int) this.f3146h));
    }

    /* renamed from: b */
    private void m69973b() {
        if (!ImagePreview.m70337a().m70297m()) {
            float f = this.f3146h;
            if (f > 500.0f) {
                m69978a(f);
            } else {
                m69970c();
            }
        } else if (Math.abs(this.f3146h) > 500.0f) {
            m69978a(this.f3146h);
        } else {
            m69970c();
        }
    }

    /* renamed from: a */
    public void m69978a(float f) {
        if (f > 0.0f) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f3146h, getHeight());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cc.shinichi.library.view.helper.FingerDragHelper.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    C1061b.m70030b((View) FingerDragHelper.this, -((int) ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                }
            });
            ofFloat.addListener(new Animator.AnimatorListener() { // from class: cc.shinichi.library.view.helper.FingerDragHelper.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    FingerDragHelper.this.m69968d();
                    Activity activity = (Activity) FingerDragHelper.this.getContext();
                    activity.finish();
                    activity.overridePendingTransition(FingerDragHelper.this.f3149k, FingerDragHelper.this.f3150l);
                }
            });
            ofFloat.setDuration(f3141c);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.start();
            return;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.f3146h, -getHeight());
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cc.shinichi.library.view.helper.FingerDragHelper.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1061b.m70030b((View) FingerDragHelper.this, -((int) ((Float) valueAnimator.getAnimatedValue()).floatValue()));
            }
        });
        ofFloat2.addListener(new Animator.AnimatorListener() { // from class: cc.shinichi.library.view.helper.FingerDragHelper.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                FingerDragHelper.this.m69968d();
                ((Activity) FingerDragHelper.this.getContext()).finish();
                ((Activity) FingerDragHelper.this.getContext()).overridePendingTransition(FingerDragHelper.this.f3149k, FingerDragHelper.this.f3150l);
            }
        });
        ofFloat2.setDuration(f3141c);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.start();
    }

    /* renamed from: c */
    private void m69970c() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f3146h, 0.0f);
        ofFloat.setDuration(f3141c);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cc.shinichi.library.view.helper.FingerDragHelper.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (FingerDragHelper.this.f3148j) {
                    FingerDragHelper.this.f3146h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    FingerDragHelper fingerDragHelper = FingerDragHelper.this;
                    fingerDragHelper.f3147i = fingerDragHelper.f3146h;
                    FingerDragHelper fingerDragHelper2 = FingerDragHelper.this;
                    C1061b.m70030b((View) fingerDragHelper2, -((int) fingerDragHelper2.f3146h));
                }
            }
        });
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: cc.shinichi.library.view.helper.FingerDragHelper.6
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                FingerDragHelper.this.f3148j = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (FingerDragHelper.this.f3148j) {
                    FingerDragHelper.this.f3146h = 0.0f;
                    FingerDragHelper.this.invalidate();
                    FingerDragHelper.this.m69968d();
                }
                FingerDragHelper.this.f3148j = false;
            }
        });
        ofFloat.start();
    }

    public void setOnAlphaChangeListener(AbstractC1069a aVar) {
        this.f3152n = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m69968d() {
        AbstractC1069a aVar = this.f3152n;
        if (aVar != null) {
            aVar.mo69965a(null, this.f3146h);
        }
    }
}
