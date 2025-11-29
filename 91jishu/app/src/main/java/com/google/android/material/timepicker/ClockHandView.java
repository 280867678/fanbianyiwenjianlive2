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
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ClockHandView extends View {

    /* renamed from: a */
    private ValueAnimator f19532a;

    /* renamed from: b */
    private boolean f19533b;

    /* renamed from: c */
    private float f19534c;

    /* renamed from: d */
    private float f19535d;

    /* renamed from: e */
    private boolean f19536e;

    /* renamed from: f */
    private int f19537f;

    /* renamed from: g */
    private final List<AbstractC5043d> f19538g;

    /* renamed from: h */
    private final int f19539h;

    /* renamed from: i */
    private final float f19540i;

    /* renamed from: j */
    private final Paint f19541j;

    /* renamed from: k */
    private final RectF f19542k;

    /* renamed from: l */
    private final int f19543l;

    /* renamed from: m */
    private float f19544m;

    /* renamed from: n */
    private boolean f19545n;

    /* renamed from: o */
    private AbstractC5042c f19546o;

    /* renamed from: p */
    private double f19547p;

    /* renamed from: q */
    private int f19548q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.ClockHandView$a */
    /* loaded from: classes.dex */
    public class C5040a implements ValueAnimator.AnimatorUpdateListener {
        C5040a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ClockHandView.this.m8597n(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.ClockHandView$b */
    /* loaded from: classes.dex */
    public class C5041b extends AnimatorListenerAdapter {
        C5041b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockHandView$c */
    /* loaded from: classes.dex */
    public interface AbstractC5042c {
        /* renamed from: c */
        void mo8545c(float f, boolean z);
    }

    /* renamed from: com.google.android.material.timepicker.ClockHandView$d */
    /* loaded from: classes.dex */
    public interface AbstractC5043d {
        /* renamed from: a */
        void mo8546a(float f, boolean z);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10872E);
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19538g = new ArrayList();
        Paint paint = new Paint();
        this.f19541j = paint;
        this.f19542k = new RectF();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11316N1, i, C2558k.f11150J);
        this.f19548q = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11336P1, 0);
        this.f19539h = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11346Q1, 0);
        Resources resources = getResources();
        this.f19543l = resources.getDimensionPixelSize(C2551d.f11003v);
        this.f19540i = resources.getDimensionPixelSize(C2551d.f11001t);
        int color = obtainStyledAttributes.getColor(C2559l.f11326O1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m8599l(0.0f);
        this.f19537f = ViewConfiguration.get(context).getScaledTouchSlop();
        C1150w.m21507y0(this, 2);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: c */
    private void m8608c(Canvas canvas) {
        int width;
        int height = getHeight() / 2;
        float width2 = getWidth() / 2;
        float f = height;
        this.f19541j.setStrokeWidth(0.0f);
        canvas.drawCircle((this.f19548q * ((float) Math.cos(this.f19547p))) + width2, (this.f19548q * ((float) Math.sin(this.f19547p))) + f, this.f19539h, this.f19541j);
        double sin = Math.sin(this.f19547p);
        double cos = Math.cos(this.f19547p);
        this.f19541j.setStrokeWidth(this.f19543l);
        canvas.drawLine(width2, f, width + ((int) (cos * r6)), height + ((int) (r6 * sin)), this.f19541j);
        canvas.drawCircle(width2, f, this.f19540i, this.f19541j);
    }

    /* renamed from: e */
    private int m8606e(float f, float f2) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    /* renamed from: h */
    private Pair<Float, Float> m8603h(float f) {
        float m8605f = m8605f();
        if (Math.abs(m8605f - f) > 180.0f) {
            if (m8605f > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (m8605f < 180.0f && f > 180.0f) {
                m8605f += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(m8605f), Float.valueOf(f));
    }

    /* renamed from: i */
    private boolean m8602i(float f, float f2, boolean z, boolean z2, boolean z3) {
        float m8606e = m8606e(f, f2);
        boolean z4 = false;
        boolean z5 = m8605f() != m8606e;
        if (!z2 || !z5) {
            if (!z5 && !z) {
                return false;
            }
            if (z3 && this.f19533b) {
                z4 = true;
            }
            m8598m(m8606e, z4);
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m8597n(float f, boolean z) {
        float f2 = f % 360.0f;
        this.f19544m = f2;
        this.f19547p = Math.toRadians(f2 - 90.0f);
        float width = (getWidth() / 2) + (this.f19548q * ((float) Math.cos(this.f19547p)));
        float height = (getHeight() / 2) + (this.f19548q * ((float) Math.sin(this.f19547p)));
        RectF rectF = this.f19542k;
        int i = this.f19539h;
        rectF.set(width - i, height - i, width + i, height + i);
        for (AbstractC5043d abstractC5043d : this.f19538g) {
            abstractC5043d.mo8546a(f2, z);
        }
        invalidate();
    }

    /* renamed from: b */
    public void m8609b(AbstractC5043d abstractC5043d) {
        this.f19538g.add(abstractC5043d);
    }

    /* renamed from: d */
    public RectF m8607d() {
        return this.f19542k;
    }

    /* renamed from: f */
    public float m8605f() {
        return this.f19544m;
    }

    /* renamed from: g */
    public int m8604g() {
        return this.f19539h;
    }

    /* renamed from: j */
    public void m8601j(boolean z) {
        this.f19533b = z;
    }

    /* renamed from: k */
    public void m8600k(int i) {
        this.f19548q = i;
        invalidate();
    }

    /* renamed from: l */
    public void m8599l(float f) {
        m8598m(f, false);
    }

    /* renamed from: m */
    public void m8598m(float f, boolean z) {
        ValueAnimator valueAnimator = this.f19532a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            m8597n(f, false);
            return;
        }
        Pair<Float, Float> m8603h = m8603h(f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) m8603h.first).floatValue(), ((Float) m8603h.second).floatValue());
        this.f19532a = ofFloat;
        ofFloat.setDuration(200L);
        this.f19532a.addUpdateListener(new C5040a());
        this.f19532a.addListener(new C5041b());
        this.f19532a.start();
    }

    /* renamed from: o */
    public void m8596o(AbstractC5042c abstractC5042c) {
        this.f19546o = abstractC5042c;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m8608c(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m8599l(m8605f());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        AbstractC5042c abstractC5042c;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i = (int) (x - this.f19534c);
                int i2 = (int) (y - this.f19535d);
                this.f19536e = (i * i) + (i2 * i2) > this.f19537f;
                boolean z4 = this.f19545n;
                z = actionMasked == 1;
                z2 = z4;
            } else {
                z = false;
                z2 = false;
            }
            z3 = false;
        } else {
            this.f19534c = x;
            this.f19535d = y;
            this.f19536e = true;
            this.f19545n = false;
            z = false;
            z2 = false;
            z3 = true;
        }
        boolean m8602i = m8602i(x, y, z2, z3, z) | this.f19545n;
        this.f19545n = m8602i;
        if (m8602i && z && (abstractC5042c = this.f19546o) != null) {
            abstractC5042c.mo8545c(m8606e(x, y), this.f19536e);
        }
        return true;
    }
}
