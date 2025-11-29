package com.comod.baselib.view.floatball.floatball;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.buyi.huxq17.serviceagency.exception.AgencyException;
import com.comod.baselib.view.floatball.floatball.FloatBallCfg;
import p067e.p115d.p116a.p117a.ServiceAgency;
import p067e.p130f.p131a.p136e.p138c.FloatBallManager;
import p067e.p130f.p131a.p136e.p138c.FloatBallUtil;
import p067e.p130f.p131a.p136e.p138c.LocationService;
import p067e.p130f.p131a.p136e.p138c.p140e.ICarrier;
import p067e.p130f.p131a.p136e.p138c.p140e.OnceRunnable;
import p067e.p130f.p131a.p136e.p138c.p140e.ScrollRunner;
import p067e.p130f.p131a.p136e.p138c.p141f.MotionVelocityUtil;
import p067e.p130f.p131a.p136e.p138c.p141f.Util;

/* loaded from: classes.dex */
public class FloatBall extends FrameLayout implements ICarrier {

    /* renamed from: b */
    public FloatBallManager f1664b;

    /* renamed from: c */
    public ImageView f1665c;

    /* renamed from: d */
    public WindowManager.LayoutParams f1666d;

    /* renamed from: e */
    public WindowManager f1667e;

    /* renamed from: h */
    public int f1670h;

    /* renamed from: i */
    public boolean f1671i;

    /* renamed from: j */
    public int f1672j;

    /* renamed from: k */
    public int f1673k;

    /* renamed from: l */
    public int f1674l;

    /* renamed from: m */
    public int f1675m;

    /* renamed from: n */
    public int f1676n;

    /* renamed from: o */
    public ScrollRunner f1677o;

    /* renamed from: p */
    public int f1678p;

    /* renamed from: q */
    public MotionVelocityUtil f1679q;

    /* renamed from: s */
    public FloatBallCfg f1681s;

    /* renamed from: w */
    public boolean f1685w;

    /* renamed from: f */
    public boolean f1668f = true;

    /* renamed from: g */
    public boolean f1669g = false;

    /* renamed from: r */
    public boolean f1680r = false;

    /* renamed from: t */
    public boolean f1682t = true;

    /* renamed from: u */
    public boolean f1683u = false;

    /* renamed from: v */
    public int f1684v = -1;

    /* renamed from: x */
    public OnceRunnable f1686x = new C0904a();

    /* renamed from: com.comod.baselib.view.floatball.floatball.FloatBall$a */
    /* loaded from: classes.dex */
    public class C0904a extends OnceRunnable {
        public C0904a() {
        }

        @Override // p067e.p130f.p131a.p136e.p138c.p140e.OnceRunnable
        /* renamed from: a */
        public void mo9035a() {
            if (FloatBall.this.f1682t && !FloatBall.this.f1680r && FloatBall.this.f1669g) {
                FloatBall.this.f1680r = true;
                FloatBall floatBall = FloatBall.this;
                floatBall.m20072a(false, floatBall.f1680r);
                FloatBall floatBall2 = FloatBall.this;
                floatBall2.f1684v = floatBall2.f1666d.x;
            }
        }
    }

    public FloatBall(Context context, FloatBallManager aVar, FloatBallCfg floatBallCfg) {
        super(context);
        this.f1664b = aVar;
        this.f1681s = floatBallCfg;
        try {
            ServiceAgency.m9345b(LocationService.class);
            this.f1685w = true;
        } catch (AgencyException unused) {
            this.f1685w = false;
        }
        m20079a(context);
    }

    /* renamed from: a */
    public final int m20081a(int i) {
        return (int) (((i * 1.0f) / 800.0f) * 250.0f);
    }

    /* renamed from: e */
    public final void m20059e(int i, int i2) {
        int i3 = i2 - this.f1673k;
        int i4 = i - this.f1674l;
        int i5 = i2 - this.f1675m;
        if (Math.abs(i - this.f1672j) > this.f1670h || Math.abs(i3) > this.f1670h) {
            this.f1671i = false;
        }
        this.f1674l = i;
        this.f1675m = i2;
        if (!this.f1671i) {
            m20065c(i4, i5);
        }
    }

    /* renamed from: f */
    public final void m20058f() {
        this.f1679q.m9025a();
        this.f1678p = (int) this.f1679q.m9022c();
        this.f1679q.m9021d();
        this.f1679q.m9020e();
        if (this.f1680r) {
            m20057g();
        } else if (this.f1671i) {
            m20071b();
        } else {
            m20072a(true, false);
        }
        this.f1678p = 0;
    }

    /* renamed from: g */
    public final void m20057g() {
        int i = this.f1664b.f13216a;
        int width = getWidth();
        int i2 = this.f1666d.x < (i / 2) - (width / 2) ? 0 : i - width;
        this.f1680r = false;
        m20073a(true, i2);
    }

    public int getSize() {
        return this.f1676n;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1683u = true;
        this.f1664b.m9058a(configuration);
        m20072a(false, false);
        m20063d();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FloatBallManager aVar = this.f1664b;
        WindowManager.LayoutParams layoutParams = this.f1666d;
        aVar.f13225j = layoutParams.x;
        aVar.f13226k = layoutParams.y;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        int i3 = this.f1666d.x;
        if (this.f1680r && i3 != this.f1684v && !this.f1677o.m9032a()) {
            this.f1680r = false;
            m20063d();
        }
        if (this.f1677o.m9032a()) {
            this.f1683u = false;
        }
        if ((measuredHeight != 0 && this.f1668f) || this.f1683u) {
            if (!this.f1668f || measuredHeight == 0) {
                m20072a(false, this.f1680r);
            } else {
                m20080a(measuredWidth, measuredHeight);
            }
            this.f1668f = false;
            this.f1683u = false;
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
            e.f.a.e.c.f.c r3 = r4.f1679q
            r3.m9024a(r5)
            if (r0 == 0) goto L_0x0027
            r3 = 1
            if (r0 == r3) goto L_0x0023
            r3 = 2
            if (r0 == r3) goto L_0x001f
            r1 = 3
            if (r0 == r1) goto L_0x0023
            goto L_0x002a
        L_0x001f:
            r4.m20059e(r1, r2)
            goto L_0x002a
        L_0x0023:
            r4.m20058f()
            goto L_0x002a
        L_0x0027:
            r4.m20062d(r1, r2)
        L_0x002a:
            boolean r5 = super.onTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.comod.baselib.view.floatball.floatball.FloatBall.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            onConfigurationChanged(null);
        }
    }

    /* renamed from: b */
    public final void m20069b(Context context) {
        this.f1666d = FloatBallUtil.m9043a(context);
    }

    /* renamed from: c */
    public void m20066c() {
        this.f1683u = true;
        requestLayout();
    }

    /* renamed from: d */
    public final void m20062d(int i, int i2) {
        this.f1672j = i;
        this.f1673k = i2;
        this.f1674l = this.f1672j;
        this.f1675m = this.f1673k;
        this.f1671i = true;
        m20060e();
    }

    /* renamed from: b */
    public void m20068b(WindowManager windowManager) {
        this.f1667e = null;
        if (this.f1669g) {
            m20060e();
            if (getContext() instanceof Activity) {
                windowManager.removeViewImmediate(this);
            } else {
                windowManager.removeView(this);
            }
            this.f1669g = false;
            this.f1680r = false;
        }
    }

    /* renamed from: c */
    public final void m20065c(int i, int i2) {
        WindowManager.LayoutParams layoutParams = this.f1666d;
        layoutParams.x += i;
        layoutParams.y += i2;
        WindowManager windowManager = this.f1667e;
        if (windowManager != null) {
            windowManager.updateViewLayout(this, layoutParams);
        }
    }

    /* renamed from: a */
    public final void m20079a(Context context) {
        this.f1665c = new ImageView(context);
        FloatBallCfg floatBallCfg = this.f1681s;
        Drawable drawable = floatBallCfg.f1688a;
        this.f1676n = floatBallCfg.f1689b;
        Util.m9019a(this.f1665c, drawable);
        ImageView imageView = this.f1665c;
        int i = this.f1676n;
        addView(imageView, new ViewGroup.LayoutParams(i, i));
        m20069b(context);
        this.f1670h = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f1677o = new ScrollRunner(this);
        this.f1679q = new MotionVelocityUtil(context);
    }

    /* renamed from: d */
    public void m20063d() {
        if (this.f1682t && !this.f1680r && this.f1669g) {
            this.f1686x.m9033a(this, 3000);
        }
    }

    /* renamed from: b */
    public void m20070b(int i, int i2) {
        WindowManager.LayoutParams layoutParams = this.f1666d;
        layoutParams.x = i;
        layoutParams.y = i2;
        WindowManager windowManager = this.f1667e;
        if (windowManager != null) {
            windowManager.updateViewLayout(this, layoutParams);
        }
    }

    /* renamed from: e */
    public final void m20060e() {
        this.f1686x.m9034a(this);
    }

    /* renamed from: a */
    public void m20078a(WindowManager windowManager) {
        this.f1667e = windowManager;
        if (!this.f1669g) {
            windowManager.addView(this, this.f1666d);
            this.f1669g = true;
        }
    }

    /* renamed from: b */
    public final void m20071b() {
        FloatBallManager aVar = this.f1664b;
        WindowManager.LayoutParams layoutParams = this.f1666d;
        aVar.f13225j = layoutParams.x;
        aVar.f13226k = layoutParams.y;
        aVar.m9050h();
    }

    /* renamed from: a */
    public final void m20080a(int i, int i2) {
        int i3;
        int i4;
        FloatBallCfg floatBallCfg = this.f1681s;
        FloatBallCfg.Gravity gravity = floatBallCfg.f1690c;
        this.f1682t = floatBallCfg.f1692e;
        int gravity2 = gravity.getGravity();
        FloatBallManager aVar = this.f1664b;
        int i5 = aVar.f13217b - i2;
        int e = aVar.m9053e();
        int i6 = (gravity2 & 3) == 3 ? 0 : this.f1664b.f13216a - i;
        if ((gravity2 & 48) == 48) {
            i3 = 0;
        } else {
            if ((gravity2 & 80) == 80) {
                i4 = this.f1664b.f13217b;
            } else {
                i4 = this.f1664b.f13217b / 2;
                i2 /= 2;
            }
            i3 = (i4 - i2) - e;
        }
        int i7 = this.f1681s.f1691d;
        if (i7 != 0) {
            i3 += i7;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 > i5) {
            i3 = 0;
        }
        if (this.f1685w) {
            int[] a = ((LocationService) ServiceAgency.m9345b(LocationService.class)).m9040a();
            if (a.length == 2) {
                int i8 = a[0];
                int i9 = a[1];
                if (!(i8 == -1 || i9 == -1)) {
                    m20070b(i8, i9);
                    return;
                }
            }
        }
        m20070b(i6, i3);
    }

    /* renamed from: a */
    public final void m20073a(boolean z, int i) {
        int e = this.f1664b.f13217b - this.f1664b.m9053e();
        int height = getHeight();
        int i2 = this.f1666d.y;
        int i3 = 0;
        if (i2 < 0) {
            i3 = 0 - i2;
        } else {
            int i4 = e - height;
            if (i2 > i4) {
                i3 = i4 - i2;
            }
        }
        if (z) {
            int i5 = i - this.f1666d.x;
            this.f1677o.m9031a(i5, i3, m20081a(Math.abs(i5)));
            return;
        }
        m20065c(i - this.f1666d.x, i3);
        m20063d();
    }

    /* renamed from: a */
    public final void m20072a(boolean z, boolean z2) {
        int i = this.f1664b.f13216a;
        int width = getWidth();
        int i2 = width / 2;
        int i3 = (i / 2) - i2;
        int b = this.f1679q.m9023b();
        boolean z3 = true;
        int i4 = 0;
        if (this.f1666d.x < i3) {
            if (!z2 && ((Math.abs(this.f1678p) <= b || this.f1678p >= 0) && this.f1666d.x >= 0)) {
                z3 = false;
            }
            this.f1680r = z3;
            if (this.f1680r) {
                i4 = -i2;
            }
        } else {
            if (!z2 && ((Math.abs(this.f1678p) <= b || this.f1678p <= 0) && this.f1666d.x <= i - width)) {
                z3 = false;
            }
            this.f1680r = z3;
            i4 = this.f1680r ? i - i2 : i - width;
        }
        if (this.f1680r) {
            this.f1684v = i4;
        }
        m20073a(z, i4);
    }

    @Override // p067e.p130f.p131a.p136e.p138c.p140e.ICarrier
    /* renamed from: a */
    public void mo9036a(int i, int i2, int i3, int i4) {
        m20065c(i3 - i, i4 - i2);
    }

    @Override // p067e.p130f.p131a.p136e.p138c.p140e.ICarrier
    /* renamed from: a */
    public void mo9037a() {
        m20063d();
        if (this.f1685w) {
            WindowManager.LayoutParams layoutParams = this.f1666d;
            ((LocationService) ServiceAgency.m9345b(LocationService.class)).m9039a(layoutParams.x, layoutParams.y);
        }
    }
}
