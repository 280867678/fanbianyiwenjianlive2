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
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ClockHandView extends View {

    /* renamed from: a */
    private ValueAnimator f19705a;

    /* renamed from: b */
    private boolean f19706b;

    /* renamed from: c */
    private float f19707c;

    /* renamed from: d */
    private float f19708d;

    /* renamed from: e */
    private boolean f19709e;

    /* renamed from: f */
    private int f19710f;

    /* renamed from: g */
    private final List<AbstractC5116d> f19711g;

    /* renamed from: h */
    private final int f19712h;

    /* renamed from: i */
    private final float f19713i;

    /* renamed from: j */
    private final Paint f19714j;

    /* renamed from: k */
    private final RectF f19715k;

    /* renamed from: l */
    private final int f19716l;

    /* renamed from: m */
    private float f19717m;

    /* renamed from: n */
    private boolean f19718n;

    /* renamed from: o */
    private AbstractC5115c f19719o;

    /* renamed from: p */
    private double f19720p;

    /* renamed from: q */
    private int f19721q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.ClockHandView$a */
    /* loaded from: classes.dex */
    public class C5113a implements ValueAnimator.AnimatorUpdateListener {
        C5113a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ClockHandView.this.m9507n(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.ClockHandView$b */
    /* loaded from: classes.dex */
    public class C5114b extends AnimatorListenerAdapter {
        C5114b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockHandView$c */
    /* loaded from: classes.dex */
    public interface AbstractC5115c {
        /* renamed from: c */
        void mo9455c(float f, boolean z);
    }

    /* renamed from: com.google.android.material.timepicker.ClockHandView$d */
    /* loaded from: classes.dex */
    public interface AbstractC5116d {
        /* renamed from: a */
        void mo9456a(float f, boolean z);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10900E);
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19711g = new ArrayList();
        Paint paint = new Paint();
        this.f19714j = paint;
        this.f19715k = new RectF();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2583l.f11344N1, i, C2582k.f11178J);
        this.f19721q = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11364P1, 0);
        this.f19712h = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11374Q1, 0);
        Resources resources = getResources();
        this.f19716l = resources.getDimensionPixelSize(C2575d.f11031v);
        this.f19713i = resources.getDimensionPixelSize(C2575d.f11029t);
        int color = obtainStyledAttributes.getColor(C2583l.f11354O1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m9509l(0.0f);
        this.f19710f = ViewConfiguration.get(context).getScaledTouchSlop();
        C1158w.m22552y0(this, 2);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: c */
    private void m9518c(Canvas canvas) {
        int width;
        int height = getHeight() / 2;
        float width2 = getWidth() / 2;
        float f = height;
        this.f19714j.setStrokeWidth(0.0f);
        canvas.drawCircle((this.f19721q * ((float) Math.cos(this.f19720p))) + width2, (this.f19721q * ((float) Math.sin(this.f19720p))) + f, this.f19712h, this.f19714j);
        double sin = Math.sin(this.f19720p);
        double cos = Math.cos(this.f19720p);
        this.f19714j.setStrokeWidth(this.f19716l);
        canvas.drawLine(width2, f, width + ((int) (cos * r6)), height + ((int) (r6 * sin)), this.f19714j);
        canvas.drawCircle(width2, f, this.f19713i, this.f19714j);
    }

    /* renamed from: e */
    private int m9516e(float f, float f2) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    /* renamed from: h */
    private Pair<Float, Float> m9513h(float f) {
        float m9515f = m9515f();
        if (Math.abs(m9515f - f) > 180.0f) {
            if (m9515f > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (m9515f < 180.0f && f > 180.0f) {
                m9515f += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(m9515f), Float.valueOf(f));
    }

    /* renamed from: i */
    private boolean m9512i(float f, float f2, boolean z, boolean z2, boolean z3) {
        float m9516e = m9516e(f, f2);
        boolean z4 = false;
        boolean z5 = m9515f() != m9516e;
        if (!z2 || !z5) {
            if (!z5 && !z) {
                return false;
            }
            if (z3 && this.f19706b) {
                z4 = true;
            }
            m9508m(m9516e, z4);
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m9507n(float f, boolean z) {
        float f2 = f % 360.0f;
        this.f19717m = f2;
        this.f19720p = Math.toRadians(f2 - 90.0f);
        float width = (getWidth() / 2) + (this.f19721q * ((float) Math.cos(this.f19720p)));
        float height = (getHeight() / 2) + (this.f19721q * ((float) Math.sin(this.f19720p)));
        RectF rectF = this.f19715k;
        int i = this.f19712h;
        rectF.set(width - i, height - i, width + i, height + i);
        for (AbstractC5116d abstractC5116d : this.f19711g) {
            abstractC5116d.mo9456a(f2, z);
        }
        invalidate();
    }

    /* renamed from: b */
    public void m9519b(AbstractC5116d abstractC5116d) {
        this.f19711g.add(abstractC5116d);
    }

    /* renamed from: d */
    public RectF m9517d() {
        return this.f19715k;
    }

    /* renamed from: f */
    public float m9515f() {
        return this.f19717m;
    }

    /* renamed from: g */
    public int m9514g() {
        return this.f19712h;
    }

    /* renamed from: j */
    public void m9511j(boolean z) {
        this.f19706b = z;
    }

    /* renamed from: k */
    public void m9510k(int i) {
        this.f19721q = i;
        invalidate();
    }

    /* renamed from: l */
    public void m9509l(float f) {
        m9508m(f, false);
    }

    /* renamed from: m */
    public void m9508m(float f, boolean z) {
        ValueAnimator valueAnimator = this.f19705a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            m9507n(f, false);
            return;
        }
        Pair<Float, Float> m9513h = m9513h(f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) m9513h.first).floatValue(), ((Float) m9513h.second).floatValue());
        this.f19705a = ofFloat;
        ofFloat.setDuration(200L);
        this.f19705a.addUpdateListener(new C5113a());
        this.f19705a.addListener(new C5114b());
        this.f19705a.start();
    }

    /* renamed from: o */
    public void m9506o(AbstractC5115c abstractC5115c) {
        this.f19719o = abstractC5115c;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m9518c(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m9509l(m9515f());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        AbstractC5115c abstractC5115c;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i = (int) (x - this.f19707c);
                int i2 = (int) (y - this.f19708d);
                this.f19709e = (i * i) + (i2 * i2) > this.f19710f;
                boolean z4 = this.f19718n;
                z = actionMasked == 1;
                z2 = z4;
            } else {
                z = false;
                z2 = false;
            }
            z3 = false;
        } else {
            this.f19707c = x;
            this.f19708d = y;
            this.f19709e = true;
            this.f19718n = false;
            z = false;
            z2 = false;
            z3 = true;
        }
        boolean m9512i = m9512i(x, y, z2, z3, z) | this.f19718n;
        this.f19718n = m9512i;
        if (m9512i && z && (abstractC5115c = this.f19719o) != null) {
            abstractC5115c.mo9455c(m9516e(x, y), this.f19709e);
        }
        return true;
    }
}
