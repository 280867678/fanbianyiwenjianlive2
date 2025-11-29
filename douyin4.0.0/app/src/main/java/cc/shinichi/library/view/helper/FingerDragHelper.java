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
import cc.shinichi.library.view.p083b.ViewHelper;
import cc.shinichi.library.view.photoview.PhotoView;
import com.niming.framework.C5124R;

/* loaded from: classes.dex */
public class FingerDragHelper extends LinearLayout {

    /* renamed from: a */
    private static final String f10231a = "FingerDragHelper";

    /* renamed from: b */
    private static final int f10232b = 500;

    /* renamed from: c */
    private static final long f10233c = 200;

    /* renamed from: d */
    private static int f10234d = 500;

    /* renamed from: e */
    private SubsamplingScaleImageViewDragClose f10235e;

    /* renamed from: f */
    private PhotoView f10236f;

    /* renamed from: g */
    private float f10237g;

    /* renamed from: h */
    private float f10238h;

    /* renamed from: i */
    private float f10239i;

    /* renamed from: j */
    private boolean f10240j;

    /* renamed from: k */
    private int f10241k;

    /* renamed from: l */
    private int f10242l;

    /* renamed from: m */
    private int f10243m;

    /* renamed from: n */
    private AbstractC1476a f10244n;

    /* renamed from: cc.shinichi.library.view.helper.FingerDragHelper$a */
    /* loaded from: classes.dex */
    public interface AbstractC1476a {
        /* renamed from: a */
        void mo33909a(MotionEvent motionEvent, float f);
    }

    public FingerDragHelper(Context context) {
        this(context, null);
    }

    public FingerDragHelper(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FingerDragHelper(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f10240j = false;
        this.f10241k = C5124R.anim.fade_in_150;
        this.f10242l = C5124R.anim.fade_out_150;
        m33923a();
    }

    /* renamed from: a */
    private void m33923a() {
        this.f10243m = ViewConfiguration.getTouchSlop();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f10235e = (SubsamplingScaleImageViewDragClose) getChildAt(0);
        this.f10236f = (PhotoView) getChildAt(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & motionEvent.getActionMasked();
        if (action == 0) {
            this.f10237g = motionEvent.getRawY();
        } else if (action != 2) {
            return false;
        }
        if (!ImagePreview.m34297a().m34261l()) {
            return false;
        }
        PhotoView photoView = this.f10236f;
        if (photoView == null || photoView.getVisibility() != 0) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f10235e;
            if (subsamplingScaleImageViewDragClose == null || subsamplingScaleImageViewDragClose.getVisibility() != 0 || this.f10235e.getScale() > this.f10235e.getMinScale() + 0.001f) {
                return false;
            }
            return (this.f10235e.getMaxTouchCount() == 0 || this.f10235e.getMaxTouchCount() == 1) && Math.abs(motionEvent.getRawY() - this.f10237g) > ((float) (this.f10243m * 2)) && this.f10235e.f10354x;
        } else if (this.f10236f.getScale() <= this.f10236f.getMinimumScale() + 0.001f) {
            return (this.f10236f.getMaxTouchCount() == 0 || this.f10236f.getMaxTouchCount() == 1) && Math.abs(motionEvent.getRawY() - this.f10237g) > ((float) (this.f10243m * 2));
        } else {
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction() & motionEvent.getActionMasked()) {
            case 0:
                this.f10237g = motionEvent.getRawY();
                break;
            case 1:
                m33917b();
                return true;
            case 2:
                break;
            default:
                return true;
        }
        if (!ImagePreview.m34297a().m34261l()) {
            return true;
        }
        PhotoView photoView = this.f10236f;
        if (photoView == null || photoView.getVisibility() != 0) {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f10235e;
            if (subsamplingScaleImageViewDragClose == null || subsamplingScaleImageViewDragClose.getVisibility() != 0) {
                return true;
            }
            m33921a(motionEvent);
            return true;
        }
        m33921a(motionEvent);
        return true;
    }

    /* renamed from: a */
    private void m33921a(MotionEvent motionEvent) {
        this.f10238h = (motionEvent.getRawY() - this.f10237g) + this.f10239i;
        AbstractC1476a aVar = this.f10244n;
        if (aVar != null) {
            aVar.mo33909a(motionEvent, this.f10238h);
        }
        ViewHelper.m33974b((View) this, -((int) this.f10238h));
    }

    /* renamed from: b */
    private void m33917b() {
        float f = this.f10238h;
        if (f > 500.0f) {
            m33922a(f);
        } else {
            m33914c();
        }
    }

    /* renamed from: a */
    public void m33922a(float f) {
        if (f > 0.0f) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f10238h, getHeight());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cc.shinichi.library.view.helper.FingerDragHelper.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ViewHelper.m33974b((View) FingerDragHelper.this, -((int) ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                    FingerDragHelper.this.m33912d();
                    Activity activity = (Activity) FingerDragHelper.this.getContext();
                    activity.finish();
                    activity.overridePendingTransition(FingerDragHelper.this.f10241k, FingerDragHelper.this.f10242l);
                }
            });
            ofFloat.setDuration(f10233c);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.start();
            return;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.f10238h, -getHeight());
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cc.shinichi.library.view.helper.FingerDragHelper.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewHelper.m33974b((View) FingerDragHelper.this, -((int) ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                FingerDragHelper.this.m33912d();
                ((Activity) FingerDragHelper.this.getContext()).finish();
                ((Activity) FingerDragHelper.this.getContext()).overridePendingTransition(FingerDragHelper.this.f10241k, FingerDragHelper.this.f10242l);
            }
        });
        ofFloat2.setDuration(f10233c);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.start();
    }

    /* renamed from: c */
    private void m33914c() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f10238h, 0.0f);
        ofFloat.setDuration(f10233c);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cc.shinichi.library.view.helper.FingerDragHelper.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (FingerDragHelper.this.f10240j) {
                    FingerDragHelper.this.f10238h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    FingerDragHelper fingerDragHelper = FingerDragHelper.this;
                    fingerDragHelper.f10239i = fingerDragHelper.f10238h;
                    FingerDragHelper fingerDragHelper2 = FingerDragHelper.this;
                    ViewHelper.m33974b((View) fingerDragHelper2, -((int) fingerDragHelper2.f10238h));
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
                FingerDragHelper.this.f10240j = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (FingerDragHelper.this.f10240j) {
                    FingerDragHelper.this.f10238h = 0.0f;
                    FingerDragHelper.this.invalidate();
                    FingerDragHelper.this.m33912d();
                }
                FingerDragHelper.this.f10240j = false;
            }
        });
        ofFloat.start();
    }

    public void setOnAlphaChangeListener(AbstractC1476a aVar) {
        this.f10244n = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m33912d() {
        AbstractC1476a aVar = this.f10244n;
        if (aVar != null) {
            aVar.mo33909a(null, this.f10238h);
        }
    }
}
