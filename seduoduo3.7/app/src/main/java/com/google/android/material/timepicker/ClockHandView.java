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
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ClockHandView extends View {

    /* renamed from: a */
    public ValueAnimator f23906a;

    /* renamed from: b */
    public boolean f23907b;

    /* renamed from: c */
    public float f23908c;

    /* renamed from: d */
    public float f23909d;

    /* renamed from: e */
    public boolean f23910e;

    /* renamed from: f */
    public int f23911f;

    /* renamed from: g */
    public final List<OnRotateListener> f23912g;

    /* renamed from: h */
    public final int f23913h;

    /* renamed from: i */
    public final float f23914i;

    /* renamed from: j */
    public final Paint f23915j;

    /* renamed from: k */
    public final RectF f23916k;
    @AbstractC0070Px

    /* renamed from: l */
    public final int f23917l;

    /* renamed from: m */
    public float f23918m;

    /* renamed from: n */
    public boolean f23919n;

    /* renamed from: o */
    public OnActionUpListener f23920o;

    /* renamed from: p */
    public double f23921p;

    /* renamed from: q */
    public int f23922q;

    /* loaded from: classes.dex */
    public interface OnActionUpListener {
        /* renamed from: b */
        void mo19455b(@FloatRange(from = 0.0d, to = 360.0d) float f, boolean z);
    }

    /* loaded from: classes.dex */
    public interface OnRotateListener {
        /* renamed from: a */
        void mo19460a(@FloatRange(from = 0.0d, to = 360.0d) float f, boolean z);
    }

    public ClockHandView(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public void m19492b(@FloatRange(from = 0.0d, to = 360.0d) float f) {
        m19500a(f, false);
    }

    /* renamed from: c */
    public int m19490c() {
        return this.f23913h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m19498a(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m19492b(m19493b());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        OnActionUpListener onActionUpListener;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i = (int) (x - this.f23908c);
                int i2 = (int) (y - this.f23909d);
                this.f23910e = (i * i) + (i2 * i2) > this.f23911f;
                boolean z4 = this.f23919n;
                z3 = actionMasked == 1;
                z2 = z4;
            } else {
                z3 = false;
                z2 = false;
            }
            z = false;
        } else {
            this.f23908c = x;
            this.f23909d = y;
            this.f23910e = true;
            this.f23919n = false;
            z3 = false;
            z2 = false;
            z = true;
        }
        this.f23919n = m19501a(x, y, z2, z, z3) | this.f23919n;
        if (this.f23919n && z3 && (onActionUpListener = this.f23920o) != null) {
            onActionUpListener.mo19455b(m19502a(x, y), this.f23910e);
        }
        return true;
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.materialClockStyle);
    }

    /* renamed from: a */
    public void m19500a(@FloatRange(from = 0.0d, to = 360.0d) float f, boolean z) {
        ValueAnimator valueAnimator = this.f23906a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            m19491b(f, false);
            return;
        }
        Pair<Float, Float> a = m19503a(f);
        this.f23906a = ValueAnimator.ofFloat(((Float) a.first).floatValue(), ((Float) a.second).floatValue());
        this.f23906a.setDuration(200L);
        this.f23906a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.ClockHandView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.this.m19491b(((Float) valueAnimator2.getAnimatedValue()).floatValue(), true);
            }
        });
        this.f23906a.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.timepicker.ClockHandView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                animator.end();
            }
        });
        this.f23906a.start();
    }

    /* renamed from: b */
    public final void m19491b(@FloatRange(from = 0.0d, to = 360.0d) float f, boolean z) {
        float f2 = f % 360.0f;
        this.f23918m = f2;
        this.f23921p = Math.toRadians(this.f23918m - 90.0f);
        float width = (getWidth() / 2) + (this.f23922q * ((float) Math.cos(this.f23921p)));
        float height = (getHeight() / 2) + (this.f23922q * ((float) Math.sin(this.f23921p)));
        RectF rectF = this.f23916k;
        int i = this.f23913h;
        rectF.set(width - i, height - i, width + i, height + i);
        for (OnRotateListener onRotateListener : this.f23912g) {
            onRotateListener.mo19460a(f2, z);
        }
        invalidate();
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23912g = new ArrayList();
        this.f23915j = new Paint();
        this.f23916k = new RectF();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3162R.styleable.ClockHandView, i, C3162R.C3169style.Widget_MaterialComponents_TimePicker_Clock);
        this.f23922q = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.ClockHandView_materialCircleRadius, 0);
        this.f23913h = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.ClockHandView_selectorSize, 0);
        Resources resources = getResources();
        this.f23917l = resources.getDimensionPixelSize(C3162R.dimen.material_clock_hand_stroke_width);
        this.f23914i = resources.getDimensionPixelSize(C3162R.dimen.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(C3162R.styleable.ClockHandView_clockHandColor, 0);
        this.f23915j.setAntiAlias(true);
        this.f23915j.setColor(color);
        m19492b(0.0f);
        this.f23911f = ViewConfiguration.get(context).getScaledTouchSlop();
        ViewCompat.m39602h(this, 2);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final Pair<Float, Float> m19503a(float f) {
        float b = m19493b();
        if (Math.abs(b - f) > 180.0f) {
            if (b > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (b < 180.0f && f > 180.0f) {
                b += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(b), Float.valueOf(f));
    }

    /* renamed from: b */
    public float m19493b() {
        return this.f23918m;
    }

    /* renamed from: a */
    public void m19494a(boolean z) {
        this.f23907b = z;
    }

    /* renamed from: a */
    public void m19496a(OnRotateListener onRotateListener) {
        this.f23912g.add(onRotateListener);
    }

    /* renamed from: a */
    public void m19497a(OnActionUpListener onActionUpListener) {
        this.f23920o = onActionUpListener;
    }

    /* renamed from: a */
    public final void m19498a(Canvas canvas) {
        int width;
        int height = getHeight() / 2;
        float width2 = getWidth() / 2;
        float f = height;
        this.f23915j.setStrokeWidth(0.0f);
        canvas.drawCircle((this.f23922q * ((float) Math.cos(this.f23921p))) + width2, (this.f23922q * ((float) Math.sin(this.f23921p))) + f, this.f23913h, this.f23915j);
        double sin = Math.sin(this.f23921p);
        double cos = Math.cos(this.f23921p);
        this.f23915j.setStrokeWidth(this.f23917l);
        canvas.drawLine(width2, f, width + ((int) (cos * r6)), height + ((int) (r6 * sin)), this.f23915j);
        canvas.drawCircle(width2, f, this.f23914i, this.f23915j);
    }

    /* renamed from: a */
    public RectF m19504a() {
        return this.f23916k;
    }

    /* renamed from: a */
    public void m19499a(@Dimension int i) {
        this.f23922q = i;
        invalidate();
    }

    /* renamed from: a */
    public final boolean m19501a(float f, float f2, boolean z, boolean z2, boolean z3) {
        float a = m19502a(f, f2);
        boolean z4 = false;
        boolean z5 = m19493b() != a;
        if (z2 && z5) {
            return true;
        }
        if (!z5 && !z) {
            return false;
        }
        if (z3 && this.f23907b) {
            z4 = true;
        }
        m19500a(a, z4);
        return true;
    }

    /* renamed from: a */
    public final int m19502a(float f, float f2) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }
}
