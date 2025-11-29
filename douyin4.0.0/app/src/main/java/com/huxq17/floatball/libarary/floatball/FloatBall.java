package com.huxq17.floatball.libarary.floatball;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.buyi.huxq17.serviceagency.ServiceAgency;
import com.buyi.huxq17.serviceagency.exception.AgencyException;
import com.huxq17.floatball.libarary.FloatBallManager;
import com.huxq17.floatball.libarary.FloatBallUtil;
import com.huxq17.floatball.libarary.LocationService;
import com.huxq17.floatball.libarary.floatball.FloatBallCfg;
import com.huxq17.floatball.libarary.p266b.ICarrier;
import com.huxq17.floatball.libarary.p266b.OnceRunnable;
import com.huxq17.floatball.libarary.p266b.ScrollRunner;
import com.huxq17.floatball.libarary.p267c.C4691e;
import com.huxq17.floatball.libarary.p267c.MotionVelocityUtil;

/* loaded from: classes2.dex */
public class FloatBall extends FrameLayout implements ICarrier {

    /* renamed from: a */
    private FloatBallManager f26617a;

    /* renamed from: b */
    private ImageView f26618b;

    /* renamed from: c */
    private WindowManager.LayoutParams f26619c;

    /* renamed from: d */
    private WindowManager f26620d;

    /* renamed from: g */
    private int f26623g;

    /* renamed from: h */
    private boolean f26624h;

    /* renamed from: i */
    private int f26625i;

    /* renamed from: j */
    private int f26626j;

    /* renamed from: k */
    private int f26627k;

    /* renamed from: l */
    private int f26628l;

    /* renamed from: m */
    private int f26629m;

    /* renamed from: n */
    private ScrollRunner f26630n;

    /* renamed from: o */
    private int f26631o;

    /* renamed from: p */
    private int f26632p;

    /* renamed from: q */
    private MotionVelocityUtil f26633q;

    /* renamed from: s */
    private FloatBallCfg f26635s;

    /* renamed from: w */
    private boolean f26639w;

    /* renamed from: e */
    private boolean f26621e = true;

    /* renamed from: f */
    private boolean f26622f = false;

    /* renamed from: r */
    private boolean f26634r = false;

    /* renamed from: t */
    private boolean f26636t = true;

    /* renamed from: u */
    private boolean f26637u = false;

    /* renamed from: v */
    private int f26638v = -1;

    /* renamed from: x */
    private OnceRunnable f26640x = new OnceRunnable() { // from class: com.huxq17.floatball.libarary.floatball.FloatBall.1
        @Override // com.huxq17.floatball.libarary.p266b.OnceRunnable
        /* renamed from: a */
        public void mo14694a() {
            if (FloatBall.this.f26636t && !FloatBall.this.f26634r && FloatBall.this.f26622f) {
                FloatBall.this.f26634r = true;
                FloatBall floatBall = FloatBall.this;
                floatBall.m14710a(false, floatBall.f26634r);
                FloatBall floatBall2 = FloatBall.this;
                floatBall2.f26638v = floatBall2.f26619c.x;
            }
        }
    };

    /* renamed from: a */
    private int m14719a(int i) {
        return (int) (((i * 1.0f) / 800.0f) * 250.0f);
    }

    public FloatBall(Context context, FloatBallManager cVar, FloatBallCfg floatBallCfg) {
        super(context);
        this.f26617a = cVar;
        this.f26635s = floatBallCfg;
        try {
            ServiceAgency.m27289a(LocationService.class);
            this.f26639w = true;
        } catch (AgencyException unused) {
            this.f26639w = false;
        }
        m14717a(context);
    }

    /* renamed from: a */
    private void m14717a(Context context) {
        this.f26618b = new ImageView(context);
        Drawable drawable = this.f26635s.f26642a;
        this.f26629m = this.f26635s.f26643b;
        C4691e.m14743a(this.f26618b, drawable);
        ImageView imageView = this.f26618b;
        int i = this.f26629m;
        addView(imageView, new ViewGroup.LayoutParams(i, i));
        m14708b(context);
        this.f26623g = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f26630n = new ScrollRunner(this);
        this.f26633q = new MotionVelocityUtil(context);
    }

    /* renamed from: b */
    private void m14708b(Context context) {
        this.f26619c = FloatBallUtil.m14741a(context);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            onConfigurationChanged(null);
        }
    }

    /* renamed from: a */
    public void m14716a(WindowManager windowManager) {
        this.f26620d = windowManager;
        if (!this.f26622f) {
            windowManager.addView(this, this.f26619c);
            this.f26622f = true;
        }
    }

    /* renamed from: b */
    public void m14707b(WindowManager windowManager) {
        this.f26620d = null;
        if (this.f26622f) {
            m14695g();
            if (getContext() instanceof Activity) {
                windowManager.removeViewImmediate(this);
            } else {
                windowManager.removeView(this);
            }
            this.f26622f = false;
            this.f26634r = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        int i3 = this.f26619c.x;
        if (this.f26634r && i3 != this.f26638v && !this.f26630n.m14817a()) {
            this.f26634r = false;
            m14705c();
        }
        if (this.f26630n.m14817a()) {
            this.f26637u = false;
        }
        if ((measuredHeight != 0 && this.f26621e) || this.f26637u) {
            if (!this.f26621e || measuredHeight == 0) {
                m14710a(false, this.f26634r);
            } else {
                m14709b(measuredWidth, measuredHeight);
            }
            this.f26621e = false;
            this.f26637u = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f26617a.f26578c = this.f26619c.x;
        this.f26617a.f26579d = this.f26619c.y;
    }

    /* renamed from: b */
    private void m14709b(int i, int i2) {
        int i3;
        FloatBallCfg.Gravity gravity = this.f26635s.f26644c;
        this.f26636t = this.f26635s.f26646e;
        int gravity2 = gravity.getGravity();
        int i4 = this.f26617a.f26577b - i2;
        int e = this.f26617a.m14803e();
        int i5 = (gravity2 & 3) == 3 ? 0 : this.f26617a.f26576a - i;
        if ((gravity2 & 48) == 48) {
            i3 = 0;
        } else if ((gravity2 & 80) == 80) {
            i3 = (this.f26617a.f26577b - i2) - e;
        } else {
            i3 = ((this.f26617a.f26577b / 2) - (i2 / 2)) - e;
        }
        if (this.f26635s.f26645d != 0) {
            i3 += this.f26635s.f26645d;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 > i4) {
            i3 = 0;
        }
        if (this.f26639w) {
            int[] a = ((LocationService) ServiceAgency.m27289a(LocationService.class)).m14738a();
            if (a.length == 2) {
                int i6 = a[0];
                int i7 = a[1];
                if (!(i6 == -1 || i7 == -1)) {
                    m14718a(i6, i7);
                    return;
                }
            }
        }
        m14718a(i5, i3);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f26637u = true;
        this.f26617a.m14811a(configuration);
        m14710a(false, false);
        m14705c();
    }

    /* renamed from: a */
    public void m14720a() {
        this.f26637u = true;
        requestLayout();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        this.f26633q.m14749a(motionEvent);
        switch (action) {
            case 0:
                m14704c(rawX, rawY);
                break;
            case 1:
            case 3:
                m14702d();
                break;
            case 2:
                m14701d(rawX, rawY);
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: c */
    private void m14704c(int i, int i2) {
        this.f26625i = i;
        this.f26626j = i2;
        this.f26627k = this.f26625i;
        this.f26628l = this.f26626j;
        this.f26624h = true;
        m14695g();
    }

    /* renamed from: d */
    private void m14701d(int i, int i2) {
        int i3 = i2 - this.f26626j;
        int i4 = i - this.f26627k;
        int i5 = i2 - this.f26628l;
        if (Math.abs(i - this.f26625i) > this.f26623g || Math.abs(i3) > this.f26623g) {
            this.f26624h = false;
        }
        this.f26627k = i;
        this.f26628l = i2;
        if (!this.f26624h) {
            m14698e(i4, i5);
        }
    }

    /* renamed from: d */
    private void m14702d() {
        this.f26633q.m14748b();
        this.f26631o = (int) this.f26633q.m14747c();
        this.f26632p = (int) this.f26633q.m14746d();
        this.f26633q.m14745e();
        if (this.f26634r) {
            m14699e();
        } else if (this.f26624h) {
            m14697f();
        } else {
            m14710a(true, false);
        }
        this.f26631o = 0;
        this.f26632p = 0;
    }

    /* renamed from: a */
    private void m14711a(boolean z, int i) {
        int e = this.f26617a.f26577b - this.f26617a.m14803e();
        int height = getHeight();
        int i2 = 0;
        if (this.f26619c.y < 0) {
            i2 = 0 - this.f26619c.y;
        } else {
            int i3 = e - height;
            if (this.f26619c.y > i3) {
                i2 = i3 - this.f26619c.y;
            }
        }
        if (z) {
            int i4 = i - this.f26619c.x;
            this.f26630n.m14815a(i4, i2, m14719a(Math.abs(i4)));
            return;
        }
        m14698e(i - this.f26619c.x, i2);
        m14705c();
    }

    /* renamed from: e */
    private void m14699e() {
        int i = this.f26617a.f26576a;
        int width = getWidth();
        int i2 = this.f26619c.x < (i / 2) - (width / 2) ? 0 : i - width;
        this.f26634r = false;
        m14711a(true, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14710a(boolean z, boolean z2) {
        int i = this.f26617a.f26576a;
        int width = getWidth();
        int i2 = width / 2;
        int i3 = (i / 2) - i2;
        int a = this.f26633q.m14750a();
        boolean z3 = true;
        int i4 = 0;
        if (this.f26619c.x < i3) {
            if (!z2 && ((Math.abs(this.f26631o) <= a || this.f26631o >= 0) && this.f26619c.x >= 0)) {
                z3 = false;
            }
            this.f26634r = z3;
            if (this.f26634r) {
                i4 = -i2;
            }
        } else {
            if (!z2 && ((Math.abs(this.f26631o) <= a || this.f26631o <= 0) && this.f26619c.x <= i - width)) {
                z3 = false;
            }
            this.f26634r = z3;
            i4 = this.f26634r ? i - i2 : i - width;
        }
        if (this.f26634r) {
            this.f26638v = i4;
        }
        m14711a(z, i4);
    }

    /* renamed from: e */
    private void m14698e(int i, int i2) {
        this.f26619c.x += i;
        this.f26619c.y += i2;
        WindowManager windowManager = this.f26620d;
        if (windowManager != null) {
            windowManager.updateViewLayout(this, this.f26619c);
        }
    }

    /* renamed from: a */
    public void m14718a(int i, int i2) {
        WindowManager.LayoutParams layoutParams = this.f26619c;
        layoutParams.x = i;
        layoutParams.y = i2;
        WindowManager windowManager = this.f26620d;
        if (windowManager != null) {
            windowManager.updateViewLayout(this, layoutParams);
        }
    }

    @Override // com.huxq17.floatball.libarary.p266b.ICarrier
    /* renamed from: a */
    public void mo14663a(int i, int i2, int i3, int i4) {
        m14698e(i3 - i, i4 - i2);
    }

    @Override // com.huxq17.floatball.libarary.p266b.ICarrier
    /* renamed from: b */
    public void mo14662b() {
        m14705c();
        if (this.f26639w) {
            ((LocationService) ServiceAgency.m27289a(LocationService.class)).m14737a(this.f26619c.x, this.f26619c.y);
        }
    }

    /* renamed from: f */
    private void m14696f(int i, int i2) {
        this.f26619c.x += i - this.f26619c.x;
        this.f26619c.y += i2 - this.f26619c.y;
        WindowManager windowManager = this.f26620d;
        if (windowManager != null) {
            windowManager.updateViewLayout(this, this.f26619c);
        }
    }

    public int getSize() {
        return this.f26629m;
    }

    /* renamed from: f */
    private void m14697f() {
        this.f26617a.f26578c = this.f26619c.x;
        this.f26617a.f26579d = this.f26619c.y;
        this.f26617a.m14798j();
    }

    /* renamed from: g */
    private void m14695g() {
        this.f26640x.m14818b(this);
    }

    /* renamed from: c */
    public void m14705c() {
        if (this.f26636t && !this.f26634r && this.f26622f) {
            this.f26640x.m14820a(this, 3000);
        }
    }
}
