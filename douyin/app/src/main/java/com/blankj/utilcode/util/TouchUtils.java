package com.blankj.utilcode.util;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class TouchUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final int f3527a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f3528b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f3529c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f3530d = 4;
    public static final int e = 8;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Direction {
    }

    private TouchUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void a(View view, a aVar) {
        if (view != null && aVar != null) {
            view.setOnTouchListener(aVar);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class a implements View.OnTouchListener {
        private static final int A0 = 2;
        private static final int B0 = 1000;
        private static final int y0 = 0;
        private static final int z0 = 1;
        private int o0;
        private int p0;
        private int q0;
        private int r0;
        private int s0;
        private int t0;
        private int u0;
        private VelocityTracker v0;
        private int w0;
        private int x0;

        public a() {
            a(-1, -1);
        }

        private void a(int i, int i2) {
            this.p0 = i;
            this.q0 = i2;
            this.r0 = i;
            this.s0 = i2;
            this.t0 = 0;
            this.u0 = 0;
            VelocityTracker velocityTracker = this.v0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }

        public abstract boolean a(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, MotionEvent motionEvent);

        public abstract boolean a(View view, int i, int i2, MotionEvent motionEvent);

        public abstract boolean b(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, MotionEvent motionEvent);

        public boolean b(View view, MotionEvent motionEvent) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            if (this.p0 == -1) {
                a(rawX, rawY);
                view.setPressed(true);
            }
            if (this.t0 != 1) {
                if (Math.abs(rawX - this.r0) < this.o0 && Math.abs(rawY - this.s0) < this.o0) {
                    return true;
                }
                this.t0 = 1;
                if (Math.abs(rawX - this.r0) >= Math.abs(rawY - this.s0)) {
                    if (rawX - this.r0 < 0) {
                        this.u0 = 1;
                    } else {
                        this.u0 = 4;
                    }
                } else if (rawY - this.s0 < 0) {
                    this.u0 = 2;
                } else {
                    this.u0 = 8;
                }
            }
            boolean a2 = a(view, this.u0, rawX, rawY, rawX - this.r0, rawY - this.s0, rawX - this.p0, rawY - this.q0, motionEvent);
            this.r0 = rawX;
            this.s0 = rawY;
            return a2;
        }

        public boolean c(View view, MotionEvent motionEvent) {
            int i;
            int i2;
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            VelocityTracker velocityTracker = this.v0;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, this.w0);
                i2 = (int) this.v0.getXVelocity();
                i = (int) this.v0.getYVelocity();
                this.v0.recycle();
                if (Math.abs(i2) < this.x0) {
                    i2 = 0;
                }
                if (Math.abs(i) < this.x0) {
                    i = 0;
                }
                this.v0 = null;
            } else {
                i2 = 0;
                i = 0;
            }
            view.setPressed(false);
            boolean b2 = b(view, this.u0, rawX, rawY, rawX - this.p0, rawY - this.q0, i2, i, motionEvent);
            if (motionEvent.getAction() == 1 && this.t0 == 0) {
                if (motionEvent.getEventTime() - motionEvent.getDownTime() <= 1000) {
                    view.performClick();
                } else {
                    view.performLongClick();
                }
            }
            a(-1, -1);
            return b2;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (this.o0 == 0) {
                this.o0 = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            }
            if (this.w0 == 0) {
                this.w0 = ViewConfiguration.get(view.getContext()).getScaledMaximumFlingVelocity();
            }
            if (this.x0 == 0) {
                this.x0 = ViewConfiguration.get(view.getContext()).getScaledMinimumFlingVelocity();
            }
            if (this.v0 == null) {
                this.v0 = VelocityTracker.obtain();
            }
            this.v0.addMovement(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                return a(view, motionEvent);
            }
            if (action != 1) {
                if (action == 2) {
                    return b(view, motionEvent);
                }
                if (action != 3) {
                    return false;
                }
            }
            return c(view, motionEvent);
        }

        public boolean a(View view, MotionEvent motionEvent) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            a(rawX, rawY);
            view.setPressed(true);
            return a(view, rawX, rawY, motionEvent);
        }
    }
}
