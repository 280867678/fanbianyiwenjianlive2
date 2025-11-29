package p067e.slzhibo.library.utils;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.LayoutAnimationController;
import com.slzhibo.library.R$anim;

import us.ceubf.qeqeff.R;

/* renamed from: e.t.a.i.d0 */
/* loaded from: classes2.dex */
public class SwipeAnimationController {

    /* renamed from: a */
    public Context f20051a;

    /* renamed from: b */
    public ViewGroup f20052b;

    /* renamed from: c */
    public float f20053c;

    /* renamed from: d */
    public float f20054d;

    /* renamed from: f */
    public float f20056f;

    /* renamed from: g */
    public float f20057g;

    /* renamed from: i */
    public Animation f20059i;

    /* renamed from: j */
    public LayoutAnimationController f20060j;

    /* renamed from: e */
    public boolean f20055e = false;

    /* renamed from: h */
    public ValueAnimator f20058h = new ValueAnimator();

    /* compiled from: SwipeAnimationController.java */
    /* renamed from: e.t.a.i.d0$a */
    /* loaded from: classes2.dex */
    public class C5979a implements ValueAnimator.AnimatorUpdateListener {
        public C5979a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SwipeAnimationController.this.f20052b.setTranslationX(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public SwipeAnimationController(Context context, ViewGroup viewGroup) {
        this.f20051a = context;
        this.f20052b = viewGroup;
        this.f20057g = context.getResources().getDisplayMetrics().widthPixels;
        this.f20056f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f20058h.setInterpolator(new AnticipateOvershootInterpolator());
        this.f20058h.setDuration(200L);
        this.f20058h.addUpdateListener(new C5979a());
        this.f20059i = AnimationUtils.loadAnimation(this.f20051a, R.anim.fq_anim_slice_in_right);
        this.f20059i.setDuration(150L);
        this.f20059i.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f20060j = new LayoutAnimationController(this.f20059i);
        this.f20060j.setOrder(1);
    }

    /* renamed from: b */
    public void m1602b() {
        if (this.f20052b.getTranslationX() < 0.0f) {
            this.f20052b.setLayoutAnimation(null);
            this.f20052b.setTranslationX((int) this.f20057g);
            this.f20052b.setLayoutAnimation(this.f20060j);
            this.f20052b.startLayoutAnimation();
            this.f20052b.setTranslationX(0.0f);
            this.f20055e = false;
            this.f20053c = 0.0f;
            this.f20054d = 0.0f;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        if (r3 != 3) goto L_0x00f3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m1604a(MotionEvent motionEvent) {
        if (this.f20058h.isRunning()) {
            return true;
        }
        VelocityTracker obtain = VelocityTracker.obtain();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float rawX = motionEvent.getRawX() - this.f20053c;
                    float rawY = motionEvent.getRawY() - this.f20054d;
                    if (!this.f20055e && Math.abs(rawX) > this.f20056f && Math.abs(rawX) > Math.abs(rawY)) {
                        this.f20055e = true;
                    }
                }
            }
            int rawX2 = (int) (motionEvent.getRawX() - this.f20053c);
            obtain.addMovement(motionEvent);
            obtain.computeCurrentVelocity(100);
            float xVelocity = obtain.getXVelocity(-1);
            if (this.f20055e) {
                if (rawX2 >= this.f20051a.getResources().getDisplayMetrics().widthPixels / 5 || xVelocity > 1000.0f) {
                    if (this.f20052b.getTranslationX() < 0.0f) {
                        this.f20052b.setLayoutAnimation(null);
                        this.f20052b.setTranslationX((int) this.f20057g);
                        this.f20052b.setLayoutAnimation(this.f20060j);
                        this.f20052b.startLayoutAnimation();
                        this.f20052b.setTranslationX(0.0f);
                    }
                } else if (rawX2 < 0 - (this.f20051a.getResources().getDisplayMetrics().widthPixels / 5) && this.f20052b.getTranslationX() == 0.0f) {
                    this.f20058h.setIntValues(0, -((int) this.f20057g));
                    this.f20058h.start();
                }
                this.f20055e = false;
            }
            this.f20053c = 0.0f;
            this.f20054d = 0.0f;
            obtain.clear();
            obtain.recycle();
        } else {
            this.f20053c = motionEvent.getRawX();
            this.f20054d = motionEvent.getRawY();
            obtain.addMovement(motionEvent);
        }
        return true;
    }

    /* renamed from: a */
    public void m1605a() {
        ValueAnimator valueAnimator = this.f20058h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f20058h.removeAllUpdateListeners();
        }
        Animation animation = this.f20059i;
        if (animation != null) {
            animation.cancel();
        }
    }
}
