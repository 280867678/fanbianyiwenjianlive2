package com.huxq17.floatball.libarary.floatball;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import c.d.a.a.e;
import c.d.a.a.i.b;
import c.d.a.a.i.c;
import c.d.a.a.j.d;
import com.buyi.huxq17.serviceagency.exception.AgencyException;
import com.huxq17.floatball.libarary.floatball.FloatBallCfg;

/* loaded from: classes2.dex */
public class FloatBall extends FrameLayout implements c.d.a.a.i.a {
    private int A0;
    private c B0;
    private int C0;
    private int D0;
    private d E0;
    private FloatBallCfg G0;
    private boolean K0;
    private c.d.a.a.c o0;
    private ImageView p0;
    private WindowManager.LayoutParams q0;
    private WindowManager r0;
    private int u0;
    private boolean v0;
    private int w0;
    private int x0;
    private int y0;
    private int z0;
    private boolean s0 = true;
    private boolean t0 = false;
    private boolean F0 = false;
    private boolean H0 = true;
    private boolean I0 = false;
    private int J0 = -1;
    private b L0 = new a();

    /* loaded from: classes2.dex */
    class a extends b {
        a() {
        }

        @Override // c.d.a.a.i.b
        public void b() {
            if (FloatBall.this.H0 && !FloatBall.this.F0 && FloatBall.this.t0) {
                FloatBall.this.F0 = true;
                FloatBall floatBall = FloatBall.this;
                floatBall.a(false, floatBall.F0);
                FloatBall floatBall2 = FloatBall.this;
                floatBall2.J0 = floatBall2.q0.x;
            }
        }
    }

    public FloatBall(Context context, c.d.a.a.c cVar, FloatBallCfg floatBallCfg) {
        super(context);
        this.o0 = cVar;
        this.G0 = floatBallCfg;
        try {
            c.b.a.a.a.b(e.class);
            this.K0 = true;
        } catch (AgencyException unused) {
            this.K0 = false;
        }
        a(context);
    }

    private int a(int i) {
        return (int) (((i * 1.0f) / 800.0f) * 250.0f);
    }

    private void e(int i, int i2) {
        this.w0 = i;
        this.x0 = i2;
        this.y0 = this.w0;
        this.z0 = this.x0;
        this.v0 = true;
        e();
    }

    private void f(int i, int i2) {
        int i3 = i2 - this.x0;
        int i4 = i - this.y0;
        int i5 = i2 - this.z0;
        if (Math.abs(i - this.w0) > this.u0 || Math.abs(i3) > this.u0) {
            this.v0 = false;
        }
        this.y0 = i;
        this.z0 = i2;
        if (!this.v0) {
            d(i4, i5);
        }
    }

    private void g() {
        int i = this.o0.f2738a;
        int width = getWidth();
        int i2 = this.q0.x < (i / 2) - (width / 2) ? 0 : i - width;
        this.F0 = false;
        a(true, i2);
    }

    public int getSize() {
        return this.A0;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.I0 = true;
        this.o0.a(configuration);
        a(false, false);
        c();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c.d.a.a.c cVar = this.o0;
        WindowManager.LayoutParams layoutParams = this.q0;
        cVar.j = layoutParams.x;
        cVar.k = layoutParams.y;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        int i3 = this.q0.x;
        if (this.F0 && i3 != this.J0 && !this.B0.a()) {
            this.F0 = false;
            c();
        }
        if (this.B0.a()) {
            this.I0 = false;
        }
        if ((measuredHeight != 0 && this.s0) || this.I0) {
            if (!this.s0 || measuredHeight == 0) {
                a(false, this.F0);
            } else {
                b(measuredWidth, measuredHeight);
            }
            this.s0 = false;
            this.I0 = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
        if (r0 != 3) goto L_0x002a;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r0 = r5.getAction()
            float r1 = r5.getRawX()
            int r1 = (int) r1
            float r2 = r5.getRawY()
            int r2 = (int) r2
            c.d.a.a.j.d r3 = r4.E0
            r3.a(r5)
            if (r0 == 0) goto L_0x0027
            r3 = 1
            if (r0 == r3) goto L_0x0023
            r3 = 2
            if (r0 == r3) goto L_0x001f
            r1 = 3
            if (r0 == r1) goto L_0x0023
            goto L_0x002a
        L_0x001f:
            r4.f(r1, r2)
            goto L_0x002a
        L_0x0023:
            r4.f()
            goto L_0x002a
        L_0x0027:
            r4.e(r1, r2)
        L_0x002a:
            boolean r5 = super.onTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huxq17.floatball.libarary.floatball.FloatBall.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            onConfigurationChanged(null);
        }
    }

    private void b(Context context) {
        this.q0 = c.d.a.a.d.a(context);
    }

    private void c(int i, int i2) {
        WindowManager.LayoutParams layoutParams = this.q0;
        int i3 = layoutParams.x;
        layoutParams.x = i3 + (i - i3);
        int i4 = layoutParams.y;
        layoutParams.y = i4 + (i2 - i4);
        WindowManager windowManager = this.r0;
        if (windowManager != null) {
            windowManager.updateViewLayout(this, layoutParams);
        }
    }

    private void d(int i, int i2) {
        WindowManager.LayoutParams layoutParams = this.q0;
        layoutParams.x += i;
        layoutParams.y += i2;
        WindowManager windowManager = this.r0;
        if (windowManager != null) {
            windowManager.updateViewLayout(this, layoutParams);
        }
    }

    public void b(WindowManager windowManager) {
        this.r0 = null;
        if (this.t0) {
            e();
            if (getContext() instanceof Activity) {
                windowManager.removeViewImmediate(this);
            } else {
                windowManager.removeView(this);
            }
            this.t0 = false;
            this.F0 = false;
        }
    }

    private void a(Context context) {
        this.p0 = new ImageView(context);
        FloatBallCfg floatBallCfg = this.G0;
        Drawable drawable = floatBallCfg.f7739a;
        this.A0 = floatBallCfg.f7740b;
        c.d.a.a.j.e.a(this.p0, drawable);
        ImageView imageView = this.p0;
        int i = this.A0;
        addView(imageView, new ViewGroup.LayoutParams(i, i));
        b(context);
        this.u0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.B0 = new c(this);
        this.E0 = new d(context);
    }

    private void d() {
        c.d.a.a.c cVar = this.o0;
        WindowManager.LayoutParams layoutParams = this.q0;
        cVar.j = layoutParams.x;
        cVar.k = layoutParams.y;
        cVar.h();
    }

    public void c() {
        if (this.H0 && !this.F0 && this.t0) {
            this.L0.a(this, 3000);
        }
    }

    private void e() {
        this.L0.b(this);
    }

    private void b(int i, int i2) {
        int i3;
        int i4;
        FloatBallCfg floatBallCfg = this.G0;
        FloatBallCfg.Gravity gravity = floatBallCfg.f7741c;
        this.H0 = floatBallCfg.e;
        int gravity2 = gravity.getGravity();
        c.d.a.a.c cVar = this.o0;
        int i5 = cVar.f2739b - i2;
        int f = cVar.f();
        int i6 = (gravity2 & 3) == 3 ? 0 : this.o0.f2738a - i;
        if ((gravity2 & 48) == 48) {
            i3 = 0;
        } else {
            if ((gravity2 & 80) == 80) {
                i4 = this.o0.f2739b;
            } else {
                i4 = this.o0.f2739b / 2;
                i2 /= 2;
            }
            i3 = (i4 - i2) - f;
        }
        int i7 = this.G0.f7742d;
        if (i7 != 0) {
            i3 += i7;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 > i5) {
            i3 = 0;
        }
        if (this.K0) {
            int[] a2 = ((e) c.b.a.a.a.b(e.class)).a();
            if (a2.length == 2) {
                int i8 = a2[0];
                int i9 = a2[1];
                if (!(i8 == -1 || i9 == -1)) {
                    a(i8, i9);
                    return;
                }
            }
        }
        a(i6, i3);
    }

    private void f() {
        this.E0.a();
        this.C0 = (int) this.E0.c();
        this.D0 = (int) this.E0.d();
        this.E0.e();
        if (this.F0) {
            g();
        } else if (this.v0) {
            d();
        } else {
            a(true, false);
        }
        this.C0 = 0;
        this.D0 = 0;
    }

    public void a(WindowManager windowManager) {
        this.r0 = windowManager;
        if (!this.t0) {
            windowManager.addView(this, this.q0);
            this.t0 = true;
        }
    }

    private void a(boolean z, int i) {
        int f = this.o0.f2739b - this.o0.f();
        int height = getHeight();
        int i2 = this.q0.y;
        int i3 = 0;
        if (i2 < 0) {
            i3 = 0 - i2;
        } else {
            int i4 = f - height;
            if (i2 > i4) {
                i3 = i4 - i2;
            }
        }
        if (z) {
            int i5 = i - this.q0.x;
            this.B0.a(i5, i3, a(Math.abs(i5)));
            return;
        }
        d(i - this.q0.x, i3);
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, boolean z2) {
        int i = this.o0.f2738a;
        int width = getWidth();
        int i2 = width / 2;
        int i3 = (i / 2) - i2;
        int b2 = this.E0.b();
        boolean z3 = true;
        int i4 = 0;
        if (this.q0.x < i3) {
            if (!z2 && ((Math.abs(this.C0) <= b2 || this.C0 >= 0) && this.q0.x >= 0)) {
                z3 = false;
            }
            this.F0 = z3;
            if (this.F0) {
                i4 = -i2;
            }
        } else {
            if (!z2 && ((Math.abs(this.C0) <= b2 || this.C0 <= 0) && this.q0.x <= i - width)) {
                z3 = false;
            }
            this.F0 = z3;
            i4 = this.F0 ? i - i2 : i - width;
        }
        if (this.F0) {
            this.J0 = i4;
        }
        a(z, i4);
    }

    public void b() {
        this.I0 = true;
        requestLayout();
    }

    public void a(int i, int i2) {
        WindowManager.LayoutParams layoutParams = this.q0;
        layoutParams.x = i;
        layoutParams.y = i2;
        WindowManager windowManager = this.r0;
        if (windowManager != null) {
            windowManager.updateViewLayout(this, layoutParams);
        }
    }

    @Override // c.d.a.a.i.a
    public void a(int i, int i2, int i3, int i4) {
        d(i3 - i, i4 - i2);
    }

    @Override // c.d.a.a.i.a
    public void a() {
        c();
        if (this.K0) {
            WindowManager.LayoutParams layoutParams = this.q0;
            ((e) c.b.a.a.a.b(e.class)).a(layoutParams.x, layoutParams.y);
        }
    }
}
