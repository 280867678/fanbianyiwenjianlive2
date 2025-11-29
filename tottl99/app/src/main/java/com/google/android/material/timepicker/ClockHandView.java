package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ClockHandView extends View {

    /* renamed from: a */
    private ValueAnimator f19519a;

    /* renamed from: b */
    private boolean f19520b;

    /* renamed from: c */
    private float f19521c;

    /* renamed from: d */
    private float f19522d;

    /* renamed from: e */
    private boolean f19523e;

    /* renamed from: f */
    private int f19524f;

    /* renamed from: g */
    private final List<AbstractC5019d> f19525g;

    /* renamed from: h */
    private final int f19526h;

    /* renamed from: i */
    private final float f19527i;

    /* renamed from: j */
    private final Paint f19528j;

    /* renamed from: k */
    private final RectF f19529k;

    /* renamed from: l */
    private final int f19530l;

    /* renamed from: m */
    private float f19531m;

    /* renamed from: n */
    private boolean f19532n;

    /* renamed from: o */
    private AbstractC5018c f19533o;

    /* renamed from: p */
    private double f19534p;

    /* renamed from: q */
    private int f19535q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.ClockHandView$a */
    /* loaded from: classes.dex */
    public class C5016a implements ValueAnimator.AnimatorUpdateListener {
        C5016a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ClockHandView.this.m22484n(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.ClockHandView$b */
    /* loaded from: classes.dex */
    public class C5017b extends AnimatorListenerAdapter {
        C5017b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockHandView$c */
    /* loaded from: classes.dex */
    public interface AbstractC5018c {
        /* renamed from: c */
        void mo18329c(float f, boolean z);
    }

    /* renamed from: com.google.android.material.timepicker.ClockHandView$d */
    /* loaded from: classes.dex */
    public interface AbstractC5019d {
        /* renamed from: a */
        void mo18312a(float f, boolean z);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10866E);
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19525g = new ArrayList();
        Paint paint = new Paint();
        this.f19528j = paint;
        this.f19529k = new RectF();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11310N1, i, C2540k.f11144J);
        this.f19535q = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11330P1, 0);
        this.f19526h = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11340Q1, 0);
        Resources resources = getResources();
        this.f19530l = resources.getDimensionPixelSize(C2533d.f10997v);
        this.f19527i = resources.getDimensionPixelSize(C2533d.f10995t);
        int color = obtainStyledAttributes.getColor(C2541l.f11320O1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        mo18321l(0.0f);
        this.f19524f = ViewConfiguration.get(context).getScaledTouchSlop();
        C1132w.m6341y0(this, 2);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: c */
    private void m22480c(Canvas canvas) {
        int width;
        int height = getHeight() / 2;
        float width2 = getWidth() / 2;
        float f = height;
        this.f19528j.setStrokeWidth(0.0f);
        canvas.drawCircle((this.f19535q * ((float) Math.cos(this.f19534p))) + width2, (this.f19535q * ((float) Math.sin(this.f19534p))) + f, this.f19526h, this.f19528j);
        double sin = Math.sin(this.f19534p);
        double cos = Math.cos(this.f19534p);
        this.f19528j.setStrokeWidth(this.f19530l);
        canvas.drawLine(width2, f, width + ((int) (cos * r6)), height + ((int) (r6 * sin)), this.f19528j);
        canvas.drawCircle(width2, f, this.f19527i, this.f19528j);
    }

    /* renamed from: e */
    private int m22481e(float f, float f2) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    /* renamed from: h */
    private Pair<Float, Float> m22482h(float f) {
        float mo18317f = mo18317f();
        if (Math.abs(mo18317f - f) > 180.0f) {
            if (mo18317f > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (mo18317f < 180.0f && f > 180.0f) {
                mo18317f += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(mo18317f), Float.valueOf(f));
    }

    /* renamed from: i */
    private boolean m22483i(float f, float f2, boolean z, boolean z2, boolean z3) {
        float m22481e = m22481e(f, f2);
        boolean z4 = false;
        boolean z5 = mo18317f() != m22481e;
        if (!z2 || !z5) {
            if (!z5 && !z) {
                return false;
            }
            if (z3 && this.f19520b) {
                z4 = true;
            }
            mo18322m(m22481e, z4);
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m22484n(float f, boolean z) {
        float f2 = f % 360.0f;
        this.f19531m = f2;
        this.f19534p = Math.toRadians(f2 - 90.0f);
        float width = (getWidth() / 2) + (this.f19535q * ((float) Math.cos(this.f19534p)));
        float height = (getHeight() / 2) + (this.f19535q * ((float) Math.sin(this.f19534p)));
        RectF rectF = this.f19529k;
        int i = this.f19526h;
        rectF.set(width - i, height - i, width + i, height + i);
        for (AbstractC5019d abstractC5019d : this.f19525g) {
            abstractC5019d.mo18312a(f2, z);
        }
        invalidate();
    }

    /* renamed from: b */
    public void mo18315b(AbstractC5019d abstractC5019d) {
        this.f19525g.add(abstractC5019d);
    }

    /* renamed from: d */
    public RectF mo18316d() {
        return this.f19529k;
    }

    /* renamed from: f */
    public float mo18317f() {
        return this.f19531m;
    }

    /* renamed from: g */
    public int mo18318g() {
        return this.f19526h;
    }

    /* renamed from: j */
    public void mo18319j(boolean z) {
        this.f19520b = z;
    }

    /* renamed from: k */
    public void mo18320k(int i) {
        this.f19535q = i;
        invalidate();
    }

    /* renamed from: l */
    public void mo18321l(float f) {
        mo18322m(f, false);
    }

    /* renamed from: m */
    public void mo18322m(float f, boolean z) {
        ValueAnimator valueAnimator = this.f19519a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            m22484n(f, false);
            return;
        }
        Pair<Float, Float> m22482h = m22482h(f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) m22482h.first).floatValue(), ((Float) m22482h.second).floatValue());
        this.f19519a = ofFloat;
        ofFloat.setDuration(200L);
        this.f19519a.addUpdateListener(new C5016a());
        this.f19519a.addListener(new C5017b());
        this.f19519a.start();
    }

    /* renamed from: o */
    public void mo18323o(AbstractC5018c abstractC5018c) {
        this.f19533o = abstractC5018c;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m22480c(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        mo18321l(mo18317f());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        AbstractC5018c abstractC5018c;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i = (int) (x - this.f19521c);
                int i2 = (int) (y - this.f19522d);
                this.f19523e = (i * i) + (i2 * i2) > this.f19524f;
                boolean z4 = this.f19532n;
                z = actionMasked == 1;
                z2 = z4;
            } else {
                z = false;
                z2 = false;
            }
            z3 = false;
        } else {
            this.f19521c = x;
            this.f19522d = y;
            this.f19523e = true;
            this.f19532n = false;
            z = false;
            z2 = false;
            z3 = true;
        }
        boolean m22483i = m22483i(x, y, z2, z3, z) | this.f19532n;
        this.f19532n = m22483i;
        if (m22483i && z && (abstractC5018c = this.f19533o) != null) {
            abstractC5018c.mo18329c(m22481e(x, y), this.f19523e);
        }
        return true;
    }
}
