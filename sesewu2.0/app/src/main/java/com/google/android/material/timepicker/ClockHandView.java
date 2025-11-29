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
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p651u7.C5582a;

/* loaded from: classes.dex */
public class ClockHandView extends View {

    /* renamed from: p */
    public static final /* synthetic */ int f2576p = 0;

    /* renamed from: a */
    public ValueAnimator f2577a;

    /* renamed from: b */
    public float f2578b;

    /* renamed from: c */
    public float f2579c;

    /* renamed from: d */
    public boolean f2580d;

    /* renamed from: e */
    public int f2581e;

    /* renamed from: g */
    public final int f2583g;

    /* renamed from: h */
    public final float f2584h;

    /* renamed from: i */
    public final Paint f2585i;

    /* renamed from: k */
    public final int f2587k;

    /* renamed from: l */
    public float f2588l;

    /* renamed from: m */
    public boolean f2589m;

    /* renamed from: n */
    public double f2590n;

    /* renamed from: o */
    public int f2591o;

    /* renamed from: f */
    public final List<AbstractC0448c> f2582f = new ArrayList();

    /* renamed from: j */
    public final RectF f2586j = new RectF();

    /* renamed from: com.google.android.material.timepicker.ClockHandView$a */
    /* loaded from: classes.dex */
    public class C0446a implements ValueAnimator.AnimatorUpdateListener {
        public C0446a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ClockHandView clockHandView = ClockHandView.this;
            int i = ClockHandView.f2576p;
            clockHandView.m11655c(floatValue, true);
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockHandView$b */
    /* loaded from: classes.dex */
    public class C0447b extends AnimatorListenerAdapter {
        public C0447b(ClockHandView clockHandView) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockHandView$c */
    /* loaded from: classes.dex */
    public interface AbstractC0448c {
        /* renamed from: a */
        void mo11654a(float f, boolean z);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        Paint paint = new Paint();
        this.f2585i = paint;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5582a.f21251m, R.attr.materialClockStyle, 2131755834);
        this.f2591o = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f2583g = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.f2587k = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f2584h = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m11656b(0.0f, false);
        this.f2581e = ViewConfiguration.get(context).getScaledTouchSlop();
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        setImportantForAccessibility(2);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final int m11657a(float f, float f2) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    /* renamed from: b */
    public void m11656b(float f, boolean z) {
        ValueAnimator valueAnimator = this.f2577a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            m11655c(f, false);
            return;
        }
        float f2 = this.f2588l;
        if (Math.abs(f2 - f) > 180.0f) {
            if (f2 > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (f2 < 180.0f && f > 180.0f) {
                f2 += 360.0f;
            }
        }
        Pair pair = new Pair(Float.valueOf(f2), Float.valueOf(f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        this.f2577a = ofFloat;
        ofFloat.setDuration(200L);
        this.f2577a.addUpdateListener(new C0446a());
        this.f2577a.addListener(new C0447b(this));
        this.f2577a.start();
    }

    /* renamed from: c */
    public final void m11655c(float f, boolean z) {
        float f2 = f % 360.0f;
        this.f2588l = f2;
        this.f2590n = Math.toRadians(f2 - 90.0f);
        float cos = (this.f2591o * ((float) Math.cos(this.f2590n))) + (getWidth() / 2);
        float sin = (this.f2591o * ((float) Math.sin(this.f2590n))) + (getHeight() / 2);
        RectF rectF = this.f2586j;
        int i = this.f2583g;
        rectF.set(cos - i, sin - i, cos + i, sin + i);
        for (AbstractC0448c cVar : this.f2582f) {
            cVar.mo11654a(f2, z);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        int height = getHeight() / 2;
        float width2 = getWidth() / 2;
        float f = height;
        this.f2585i.setStrokeWidth(0.0f);
        canvas.drawCircle((this.f2591o * ((float) Math.cos(this.f2590n))) + width2, (this.f2591o * ((float) Math.sin(this.f2590n))) + f, this.f2583g, this.f2585i);
        double sin = Math.sin(this.f2590n);
        double cos = Math.cos(this.f2590n);
        this.f2585i.setStrokeWidth(this.f2587k);
        canvas.drawLine(width2, f, width + ((int) (cos * r6)), height + ((int) (r6 * sin)), this.f2585i);
        canvas.drawCircle(width2, f, this.f2584h, this.f2585i);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m11656b(this.f2588l, false);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z3 = false;
        if (actionMasked == 0) {
            this.f2578b = x;
            this.f2579c = y;
            this.f2580d = true;
            this.f2589m = false;
            z2 = false;
            z = true;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i = (int) (x - this.f2578b);
            int i2 = (int) (y - this.f2579c);
            this.f2580d = (i2 * i2) + (i * i) > this.f2581e;
            z2 = this.f2589m;
            if (actionMasked == 1) {
            }
            z = false;
        } else {
            z2 = false;
            z = false;
        }
        boolean z4 = this.f2589m;
        float a = m11657a(x, y);
        boolean z5 = this.f2588l != a;
        if (!z || !z5) {
            if (z5 || z2) {
                m11656b(a, false);
            }
            this.f2589m = z4 | z3;
            return true;
        }
        z3 = true;
        this.f2589m = z4 | z3;
        return true;
    }
}
