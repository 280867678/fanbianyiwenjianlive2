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
import cc.shinichi.library.view.p081b.ViewHelper;
import cc.shinichi.library.view.photoview.PhotoView;
import com.niming.framework.C4728R;

/* loaded from: classes.dex */
public class FingerDragHelper extends LinearLayout {

    /* renamed from: a */
    private static final String f8707a = "FingerDragHelper";

    /* renamed from: b */
    private static final int f8708b = 500;

    /* renamed from: c */
    private static final long f8709c = 200;

    /* renamed from: d */
    private static int f8710d = 500;

    /* renamed from: e */
    private SubsamplingScaleImageViewDragClose f8711e;

    /* renamed from: f */
    private PhotoView f8712f;

    /* renamed from: g */
    private float f8713g;

    /* renamed from: h */
    private float f8714h;

    /* renamed from: i */
    private float f8715i;

    /* renamed from: j */
    private boolean f8716j;

    /* renamed from: k */
    private int f8717k;

    /* renamed from: l */
    private int f8718l;

    /* renamed from: m */
    private int f8719m;

    /* renamed from: n */
    private AbstractC1270a f8720n;

    /* renamed from: cc.shinichi.library.view.helper.FingerDragHelper$a */
    /* loaded from: classes.dex */
    public interface AbstractC1270a {
        /* renamed from: a */
        void mo30052a(MotionEvent motionEvent, float f);
    }

    public FingerDragHelper(Context context) {
        this(context, null);
    }

    public FingerDragHelper(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FingerDragHelper(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8716j = false;
        this.f8717k = C4728R.anim.fade_in_150;
        this.f8718l = C4728R.anim.fade_out_150;
        m30066a();
    }

    /* renamed from: a */
    private void m30066a() {
        this.f8719m = ViewConfiguration.getTouchSlop();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f8711e = (SubsamplingScaleImageViewDragClose) getChildAt(0);
        this.f8712f = (PhotoView) getChildAt(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & motionEvent.getActionMasked();
        if (action == 0) {
            this.f8713g = motionEvent.getRawY();
        } else if (action != 2) {
            return false;
        }
        if (!ImagePreview.m30440a().m30404l()) {
            return false;
        }
        PhotoView photoView = this.f8712f;
        if (photoView == null || photoView.getVisibility() != 0) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f8711e;
            if (subsamplingScaleImageViewDragClose == null || subsamplingScaleImageViewDragClose.getVisibility() != 0 || this.f8711e.getScale() > this.f8711e.getMinScale() + 0.001f) {
                return false;
            }
            return (this.f8711e.getMaxTouchCount() == 0 || this.f8711e.getMaxTouchCount() == 1) && Math.abs(motionEvent.getRawY() - this.f8713g) > ((float) (this.f8719m * 2)) && this.f8711e.f8830x;
        } else if (this.f8712f.getScale() <= this.f8712f.getMinimumScale() + 0.001f) {
            return (this.f8712f.getMaxTouchCount() == 0 || this.f8712f.getMaxTouchCount() == 1) && Math.abs(motionEvent.getRawY() - this.f8713g) > ((float) (this.f8719m * 2));
        } else {
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction() & motionEvent.getActionMasked()) {
            case 0:
                this.f8713g = motionEvent.getRawY();
                break;
            case 1:
                m30060b();
                return true;
            case 2:
                break;
            default:
                return true;
        }
        if (!ImagePreview.m30440a().m30404l()) {
            return true;
        }
        PhotoView photoView = this.f8712f;
        if (photoView == null || photoView.getVisibility() != 0) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f8711e;
            if (subsamplingScaleImageViewDragClose == null || subsamplingScaleImageViewDragClose.getVisibility() != 0) {
                return true;
            }
            m30064a(motionEvent);
            return true;
        }
        m30064a(motionEvent);
        return true;
    }

    /* renamed from: a */
    private void m30064a(MotionEvent motionEvent) {
        this.f8714h = (motionEvent.getRawY() - this.f8713g) + this.f8715i;
        AbstractC1270a aVar = this.f8720n;
        if (aVar != null) {
            aVar.mo30052a(motionEvent, this.f8714h);
        }
        ViewHelper.m30117b((View) this, -((int) this.f8714h));
    }

    /* renamed from: b */
    private void m30060b() {
        float f = this.f8714h;
        if (f > 500.0f) {
            m30065a(f);
        } else {
            m30057c();
        }
    }

    /* renamed from: a */
    public void m30065a(float f) {
        if (f > 0.0f) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f8714h, getHeight());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cc.shinichi.library.view.helper.FingerDragHelper.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ViewHelper.m30117b((View) FingerDragHelper.this, -((int) ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                    FingerDragHelper.this.m30055d();
                    Activity activity = (Activity) FingerDragHelper.this.getContext();
                    activity.finish();
                    activity.overridePendingTransition(FingerDragHelper.this.f8717k, FingerDragHelper.this.f8718l);
                }
            });
            ofFloat.setDuration(f8709c);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.start();
            return;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.f8714h, -getHeight());
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cc.shinichi.library.view.helper.FingerDragHelper.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewHelper.m30117b((View) FingerDragHelper.this, -((int) ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                FingerDragHelper.this.m30055d();
                ((Activity) FingerDragHelper.this.getContext()).finish();
                ((Activity) FingerDragHelper.this.getContext()).overridePendingTransition(FingerDragHelper.this.f8717k, FingerDragHelper.this.f8718l);
            }
        });
        ofFloat2.setDuration(f8709c);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.start();
    }

    /* renamed from: c */
    private void m30057c() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f8714h, 0.0f);
        ofFloat.setDuration(f8709c);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cc.shinichi.library.view.helper.FingerDragHelper.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (FingerDragHelper.this.f8716j) {
                    FingerDragHelper.this.f8714h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    FingerDragHelper fingerDragHelper = FingerDragHelper.this;
                    fingerDragHelper.f8715i = fingerDragHelper.f8714h;
                    FingerDragHelper fingerDragHelper2 = FingerDragHelper.this;
                    ViewHelper.m30117b((View) fingerDragHelper2, -((int) fingerDragHelper2.f8714h));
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
                FingerDragHelper.this.f8716j = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (FingerDragHelper.this.f8716j) {
                    FingerDragHelper.this.f8714h = 0.0f;
                    FingerDragHelper.this.invalidate();
                    FingerDragHelper.this.m30055d();
                }
                FingerDragHelper.this.f8716j = false;
            }
        });
        ofFloat.start();
    }

    public void setOnAlphaChangeListener(AbstractC1270a aVar) {
        this.f8720n = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m30055d() {
        AbstractC1270a aVar = this.f8720n;
        if (aVar != null) {
            aVar.mo30052a(null, this.f8714h);
        }
    }
}
