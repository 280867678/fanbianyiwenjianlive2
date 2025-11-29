package com.amap.api.maps;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.p416ut.device.AidConstants;

/* loaded from: classes.dex */
public class SwipeDismissTouchListener implements View.OnTouchListener {
    public static final int A_HALF = 2;
    public static final int MIN_VIEW_WIDTH = 2;
    public static final int ONE_THIRD = 3;

    /* renamed from: a */
    private int f11935a;

    /* renamed from: b */
    private int f11936b;

    /* renamed from: c */
    private int f11937c;

    /* renamed from: d */
    private long f11938d;

    /* renamed from: e */
    private View f11939e;

    /* renamed from: f */
    private DismissCallbacks f11940f;

    /* renamed from: g */
    private int f11941g = 1;

    /* renamed from: h */
    private float f11942h;

    /* renamed from: i */
    private float f11943i;

    /* renamed from: j */
    private boolean f11944j;

    /* renamed from: k */
    private int f11945k;

    /* renamed from: l */
    private Object f11946l;

    /* renamed from: m */
    private VelocityTracker f11947m;

    /* renamed from: n */
    private float f11948n;

    /* renamed from: o */
    private boolean f11949o;

    /* renamed from: p */
    private boolean f11950p;

    /* loaded from: classes.dex */
    public interface DismissCallbacks {
        boolean canDismiss(Object obj);

        void onDismiss(View view, Object obj);

        void onNotifySwipe();
    }

    public SwipeDismissTouchListener(View view, Object obj, DismissCallbacks dismissCallbacks) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        this.f11935a = viewConfiguration.getScaledTouchSlop();
        this.f11936b = viewConfiguration.getScaledMinimumFlingVelocity() * 16;
        this.f11937c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f11938d = view.getContext().getResources().getInteger(17694720);
        this.f11939e = view;
        this.f11946l = obj;
        this.f11940f = dismissCallbacks;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        motionEvent.offsetLocation(this.f11948n, 0.0f);
        if (this.f11941g < 2) {
            this.f11941g = this.f11939e.getWidth();
        }
        boolean z2 = true;
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f11942h = motionEvent.getRawX();
                this.f11943i = motionEvent.getRawY();
                if (this.f11940f.canDismiss(this.f11946l)) {
                    this.f11949o = false;
                    this.f11947m = VelocityTracker.obtain();
                    this.f11947m.addMovement(motionEvent);
                }
                return true;
            case 1:
                if (this.f11947m != null) {
                    float rawX = motionEvent.getRawX() - this.f11942h;
                    this.f11947m.addMovement(motionEvent);
                    this.f11947m.computeCurrentVelocity(AidConstants.EVENT_REQUEST_STARTED);
                    float xVelocity = this.f11947m.getXVelocity();
                    float abs = Math.abs(xVelocity);
                    float abs2 = Math.abs(this.f11947m.getYVelocity());
                    if (Math.abs(rawX) > this.f11941g / 2 && this.f11944j) {
                        z2 = rawX > 0.0f;
                        z = true;
                    } else if (this.f11936b > abs || abs > this.f11937c || abs2 >= abs || !this.f11944j) {
                        z = false;
                        z2 = false;
                    } else {
                        z = ((xVelocity > 0.0f ? 1 : (xVelocity == 0.0f ? 0 : -1)) < 0) == ((rawX > 0.0f ? 1 : (rawX == 0.0f ? 0 : -1)) < 0);
                        if (this.f11947m.getXVelocity() <= 0.0f) {
                            z2 = false;
                        }
                    }
                    if (z) {
                        this.f11939e.animate().translationX(z2 ? this.f11941g : -this.f11941g).alpha(0.0f).setDuration(50L).setListener(new AnimatorListenerAdapter() { // from class: com.amap.api.maps.SwipeDismissTouchListener.1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                SwipeDismissTouchListener.this.m12763a();
                            }
                        });
                    } else if (this.f11944j) {
                        this.f11939e.animate().translationX(0.0f).alpha(1.0f).setDuration(this.f11938d).setListener(null);
                    }
                    this.f11947m.recycle();
                    this.f11947m = null;
                    this.f11948n = 0.0f;
                    this.f11942h = 0.0f;
                    this.f11943i = 0.0f;
                    this.f11944j = false;
                    break;
                }
                break;
            case 2:
                VelocityTracker velocityTracker = this.f11947m;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                    float rawX2 = motionEvent.getRawX() - this.f11942h;
                    float rawY = motionEvent.getRawY() - this.f11943i;
                    if (Math.abs(rawX2) > this.f11935a && Math.abs(rawY) < Math.abs(rawX2) / 2.0f) {
                        this.f11944j = true;
                        this.f11945k = rawX2 > 0.0f ? this.f11935a : -this.f11935a;
                        this.f11939e.getParent().requestDisallowInterceptTouchEvent(true);
                        if (!this.f11949o) {
                            this.f11949o = true;
                            this.f11940f.onNotifySwipe();
                        }
                        if (Math.abs(rawX2) <= this.f11941g / 3) {
                            this.f11950p = false;
                        } else if (!this.f11950p) {
                            this.f11950p = true;
                            this.f11940f.onNotifySwipe();
                        }
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        obtain.setAction((motionEvent.getActionIndex() << 8) | 3);
                        this.f11939e.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (this.f11944j) {
                        this.f11948n = rawX2;
                        this.f11939e.setTranslationX(rawX2 - this.f11945k);
                        this.f11939e.setAlpha(Math.max(0.0f, Math.min(1.0f, 1.0f - ((Math.abs(rawX2) * 2.0f) / this.f11941g))));
                        return true;
                    }
                }
                break;
            case 3:
                if (this.f11947m != null) {
                    this.f11939e.animate().translationX(0.0f).alpha(1.0f).setDuration(this.f11938d).setListener(null);
                    this.f11947m.recycle();
                    this.f11947m = null;
                    this.f11948n = 0.0f;
                    this.f11942h = 0.0f;
                    this.f11943i = 0.0f;
                    this.f11944j = false;
                    break;
                }
                break;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12763a() {
        this.f11940f.onDismiss(this.f11939e, this.f11946l);
        final ViewGroup.LayoutParams layoutParams = this.f11939e.getLayoutParams();
        final int height = this.f11939e.getHeight();
        ValueAnimator duration = ValueAnimator.ofInt(height, 1).setDuration(this.f11938d);
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.amap.api.maps.SwipeDismissTouchListener.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SwipeDismissTouchListener.this.f11939e.setAlpha(0.0f);
                SwipeDismissTouchListener.this.f11939e.setTranslationX(0.0f);
                layoutParams.height = height;
                SwipeDismissTouchListener.this.f11939e.setLayoutParams(layoutParams);
            }
        });
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.amap.api.maps.SwipeDismissTouchListener.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                SwipeDismissTouchListener.this.f11939e.setLayoutParams(layoutParams);
            }
        });
        duration.start();
    }
}
