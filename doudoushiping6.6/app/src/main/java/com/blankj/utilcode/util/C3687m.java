package com.blankj.utilcode.util;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0250x;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: com.blankj.utilcode.util.m */
/* loaded from: classes2.dex */
public class C3687m {

    /* renamed from: a */
    private static final int f11070a = -1;

    /* renamed from: b */
    private static final float f11071b = -0.06f;

    /* renamed from: c */
    private static final long f11072c = 200;

    /* renamed from: a */
    public static void m58338a(View... viewArr) {
        m58334a(viewArr, (float[]) null);
    }

    /* renamed from: a */
    public static void m58334a(View[] viewArr, float[] fArr) {
        if (!(viewArr == null || viewArr.length == 0)) {
            for (int i = 0; i < viewArr.length; i++) {
                if (viewArr[i] != null) {
                    if (fArr == null || i >= fArr.length) {
                        viewArr[i].setTag(-1, Float.valueOf((float) f11071b));
                    } else {
                        viewArr[i].setTag(-1, Float.valueOf(fArr[i]));
                    }
                    viewArr[i].setClickable(true);
                    viewArr[i].setOnTouchListener(View$OnTouchListenerC3693d.m58323a());
                }
            }
        }
    }

    /* renamed from: a */
    public static void m58339a(View view, View.OnClickListener onClickListener) {
        m58336a(new View[]{view}, onClickListener);
    }

    /* renamed from: a */
    public static void m58340a(View view, @AbstractC0250x(m72204a = 0) long j, View.OnClickListener onClickListener) {
        m58337a(new View[]{view}, j, onClickListener);
    }

    /* renamed from: a */
    public static void m58336a(View[] viewArr, View.OnClickListener onClickListener) {
        m58337a(viewArr, (long) f11072c, onClickListener);
    }

    /* renamed from: a */
    public static void m58337a(View[] viewArr, @AbstractC0250x(m72204a = 0) long j, View.OnClickListener onClickListener) {
        m58335a(viewArr, false, j, onClickListener);
    }

    /* renamed from: b */
    public static void m58332b(View view, View.OnClickListener onClickListener) {
        m58330b(new View[]{view}, onClickListener);
    }

    /* renamed from: b */
    public static void m58333b(View view, @AbstractC0250x(m72204a = 0) long j, View.OnClickListener onClickListener) {
        m58331b(new View[]{view}, j, onClickListener);
    }

    /* renamed from: b */
    public static void m58330b(View[] viewArr, View.OnClickListener onClickListener) {
        m58331b(viewArr, (long) f11072c, onClickListener);
    }

    /* renamed from: b */
    public static void m58331b(View[] viewArr, @AbstractC0250x(m72204a = 0) long j, View.OnClickListener onClickListener) {
        m58335a(viewArr, true, j, onClickListener);
    }

    /* renamed from: a */
    private static void m58335a(View[] viewArr, boolean z, @AbstractC0250x(m72204a = 0) long j, final View.OnClickListener onClickListener) {
        if (!(viewArr == null || viewArr.length == 0 || onClickListener == null)) {
            for (View view : viewArr) {
                if (view != null) {
                    view.setOnClickListener(new AbstractView$OnClickListenerC3690b(z, j) { // from class: com.blankj.utilcode.util.m.1
                        @Override // com.blankj.utilcode.util.C3687m.AbstractView$OnClickListenerC3690b
                        /* renamed from: a */
                        public void mo58328a(View view2) {
                            onClickListener.onClick(view2);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: com.blankj.utilcode.util.m$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractView$OnClickListenerC3690b implements View.OnClickListener {

        /* renamed from: a */
        private static final int f11075a = 2130706431;

        /* renamed from: b */
        private static boolean f11076b = true;

        /* renamed from: c */
        private static final Runnable f11077c = new Runnable() { // from class: com.blankj.utilcode.util.m.b.1
            @Override // java.lang.Runnable
            public void run() {
                boolean unused = AbstractView$OnClickListenerC3690b.f11076b = true;
            }
        };

        /* renamed from: d */
        private long f11078d;

        /* renamed from: e */
        private boolean f11079e;

        /* renamed from: a */
        public abstract void mo58328a(View view);

        /* renamed from: a */
        private static boolean m58327a(@AbstractC0208af View view, long j) {
            if (view != null) {
                long currentTimeMillis = System.currentTimeMillis();
                Object tag = view.getTag(f11075a);
                if (!(tag instanceof Long)) {
                    view.setTag(f11075a, Long.valueOf(currentTimeMillis));
                    return true;
                } else if (currentTimeMillis - ((Long) tag).longValue() <= j) {
                    return false;
                } else {
                    view.setTag(f11075a, Long.valueOf(currentTimeMillis));
                    return true;
                }
            } else {
                throw new NullPointerException("Argument 'view' of type View (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }

        public AbstractView$OnClickListenerC3690b() {
            this(true, C3687m.f11072c);
        }

        public AbstractView$OnClickListenerC3690b(boolean z) {
            this(z, C3687m.f11072c);
        }

        public AbstractView$OnClickListenerC3690b(long j) {
            this(true, j);
        }

        public AbstractView$OnClickListenerC3690b(boolean z, long j) {
            this.f11079e = z;
            this.f11078d = j;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.f11079e) {
                if (f11076b) {
                    f11076b = false;
                    view.postDelayed(f11077c, this.f11078d);
                    mo58328a(view);
                }
            } else if (m58327a(view, this.f11078d)) {
                mo58328a(view);
            }
        }
    }

    /* renamed from: com.blankj.utilcode.util.m$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractView$OnClickListenerC3692c implements View.OnClickListener {

        /* renamed from: a */
        private static final long f11080a = 666;

        /* renamed from: b */
        private final int f11081b;

        /* renamed from: c */
        private final long f11082c;

        /* renamed from: d */
        private long f11083d;

        /* renamed from: e */
        private int f11084e;

        /* renamed from: a */
        public abstract void m58325a(View view);

        /* renamed from: a */
        public abstract void m58324a(View view, int i);

        public AbstractView$OnClickListenerC3692c(int i) {
            this(i, f11080a);
        }

        public AbstractView$OnClickListenerC3692c(int i, long j) {
            this.f11081b = i;
            this.f11082c = j;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f11081b <= 1) {
                m58325a(view);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f11083d < this.f11082c) {
                this.f11084e++;
                int i = this.f11084e;
                int i2 = this.f11081b;
                if (i == i2) {
                    m58325a(view);
                } else if (i < i2) {
                    m58324a(view, i);
                } else {
                    this.f11084e = 1;
                    m58324a(view, this.f11084e);
                }
            } else {
                this.f11084e = 1;
                m58324a(view, this.f11084e);
            }
            this.f11083d = currentTimeMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.m$d */
    /* loaded from: classes2.dex */
    public static class View$OnTouchListenerC3693d implements View.OnTouchListener {
        /* renamed from: a */
        public static View$OnTouchListenerC3693d m58323a() {
            return C3689a.f11074a;
        }

        private View$OnTouchListenerC3693d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                m58322a(view, true);
            } else if (action == 1 || action == 3) {
                m58322a(view, false);
            }
            return false;
        }

        /* renamed from: a */
        private void m58322a(View view, boolean z) {
            Object tag = view.getTag(-1);
            if (tag instanceof Float) {
                float f = 1.0f;
                if (z) {
                    f = 1.0f + ((Float) tag).floatValue();
                }
                view.animate().scaleX(f).scaleY(f).setDuration(100L).start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.m$a */
    /* loaded from: classes2.dex */
    public static class C3689a {

        /* renamed from: a */
        private static final View$OnTouchListenerC3693d f11074a = new View$OnTouchListenerC3693d();

        private C3689a() {
        }
    }
}
