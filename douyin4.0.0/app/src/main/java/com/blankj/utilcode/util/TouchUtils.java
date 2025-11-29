package com.blankj.utilcode.util;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class TouchUtils {

    /* renamed from: a */
    public static final int f12530a = 0;

    /* renamed from: b */
    public static final int f12531b = 1;

    /* renamed from: c */
    public static final int f12532c = 2;

    /* renamed from: d */
    public static final int f12533d = 4;

    /* renamed from: e */
    public static final int f12534e = 8;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Direction {
    }

    private TouchUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m31123a(View view, AbstractView$OnTouchListenerC1907a aVar) {
        if (view != null && aVar != null) {
            view.setOnTouchListener(aVar);
        }
    }

    /* renamed from: com.blankj.utilcode.util.TouchUtils$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractView$OnTouchListenerC1907a implements View.OnTouchListener {

        /* renamed from: a */
        private static final int f12535a = 0;

        /* renamed from: b */
        private static final int f12536b = 1;

        /* renamed from: c */
        private static final int f12537c = 2;

        /* renamed from: d */
        private static final int f12538d = 1000;

        /* renamed from: e */
        private int f12539e;

        /* renamed from: f */
        private int f12540f;

        /* renamed from: g */
        private int f12541g;

        /* renamed from: h */
        private int f12542h;

        /* renamed from: i */
        private int f12543i;

        /* renamed from: j */
        private int f12544j;

        /* renamed from: k */
        private int f12545k;

        /* renamed from: l */
        private VelocityTracker f12546l;

        /* renamed from: m */
        private int f12547m;

        /* renamed from: n */
        private int f12548n;

        /* renamed from: a */
        public abstract boolean m31121a(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, MotionEvent motionEvent);

        /* renamed from: a */
        public abstract boolean m31120a(View view, int i, int i2, MotionEvent motionEvent);

        /* renamed from: b */
        public abstract boolean m31118b(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, MotionEvent motionEvent);

        public AbstractView$OnTouchListenerC1907a() {
            m31122a(-1, -1);
        }

        /* renamed from: a */
        private void m31122a(int i, int i2) {
            this.f12540f = i;
            this.f12541g = i2;
            this.f12542h = i;
            this.f12543i = i2;
            this.f12544j = 0;
            this.f12545k = 0;
            VelocityTracker velocityTracker = this.f12546l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (this.f12539e == 0) {
                this.f12539e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            }
            if (this.f12547m == 0) {
                this.f12547m = ViewConfiguration.get(view.getContext()).getScaledMaximumFlingVelocity();
            }
            if (this.f12548n == 0) {
                this.f12548n = ViewConfiguration.get(view.getContext()).getScaledMinimumFlingVelocity();
            }
            if (this.f12546l == null) {
                this.f12546l = VelocityTracker.obtain();
            }
            this.f12546l.addMovement(motionEvent);
            switch (motionEvent.getAction()) {
                case 0:
                    return m31119a(view, motionEvent);
                case 1:
                case 3:
                    return m31116c(view, motionEvent);
                case 2:
                    return m31117b(view, motionEvent);
                default:
                    return false;
            }
        }

        /* renamed from: a */
        public boolean m31119a(View view, MotionEvent motionEvent) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            m31122a(rawX, rawY);
            view.setPressed(true);
            return m31120a(view, rawX, rawY, motionEvent);
        }

        /* renamed from: b */
        public boolean m31117b(View view, MotionEvent motionEvent) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            if (this.f12540f == -1) {
                m31122a(rawX, rawY);
                view.setPressed(true);
            }
            if (this.f12544j != 1) {
                if (Math.abs(rawX - this.f12542h) < this.f12539e && Math.abs(rawY - this.f12543i) < this.f12539e) {
                    return true;
                }
                this.f12544j = 1;
                if (Math.abs(rawX - this.f12542h) >= Math.abs(rawY - this.f12543i)) {
                    if (rawX - this.f12542h < 0) {
                        this.f12545k = 1;
                    } else {
                        this.f12545k = 4;
                    }
                } else if (rawY - this.f12543i < 0) {
                    this.f12545k = 2;
                } else {
                    this.f12545k = 8;
                }
            }
            boolean a = m31121a(view, this.f12545k, rawX, rawY, rawX - this.f12542h, rawY - this.f12543i, rawX - this.f12540f, rawY - this.f12541g, motionEvent);
            this.f12542h = rawX;
            this.f12543i = rawY;
            return a;
        }

        /* renamed from: c */
        public boolean m31116c(View view, MotionEvent motionEvent) {
            int i;
            int i2;
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            VelocityTracker velocityTracker = this.f12546l;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, this.f12547m);
                i2 = (int) this.f12546l.getXVelocity();
                i = (int) this.f12546l.getYVelocity();
                this.f12546l.recycle();
                if (Math.abs(i2) < this.f12548n) {
                    i2 = 0;
                }
                if (Math.abs(i) < this.f12548n) {
                    i = 0;
                }
                this.f12546l = null;
            } else {
                i2 = 0;
                i = 0;
            }
            view.setPressed(false);
            boolean b = m31118b(view, this.f12545k, rawX, rawY, rawX - this.f12540f, rawY - this.f12541g, i2, i, motionEvent);
            if (motionEvent.getAction() == 1 && this.f12544j == 0) {
                if (motionEvent.getEventTime() - motionEvent.getDownTime() <= 1000) {
                    view.performClick();
                } else {
                    view.performLongClick();
                }
            }
            m31122a(-1, -1);
            return b;
        }
    }
}
