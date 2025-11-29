package com.like;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import androidx.annotation.ColorInt;

/* loaded from: classes2.dex */
public class DotsView extends View {

    /* renamed from: a */
    public static final Property<DotsView, Float> f27077a = new Property<DotsView, Float>(Float.class, "dotsProgress") { // from class: com.like.DotsView.1
        /* renamed from: a */
        public Float get(DotsView dotsView) {
            return Float.valueOf(dotsView.getCurrentProgress());
        }

        /* renamed from: a */
        public void set(DotsView dotsView, Float f) {
            dotsView.setCurrentProgress(f.floatValue());
        }
    };

    /* renamed from: b */
    private static final int f27078b = 7;

    /* renamed from: c */
    private static final int f27079c = 51;

    /* renamed from: d */
    private int f27080d;

    /* renamed from: e */
    private int f27081e;

    /* renamed from: f */
    private int f27082f;

    /* renamed from: g */
    private int f27083g;

    /* renamed from: h */
    private int f27084h;

    /* renamed from: i */
    private int f27085i;

    /* renamed from: j */
    private final Paint[] f27086j;

    /* renamed from: k */
    private int f27087k;

    /* renamed from: l */
    private int f27088l;

    /* renamed from: m */
    private float f27089m;

    /* renamed from: n */
    private float f27090n;

    /* renamed from: o */
    private float f27091o;

    /* renamed from: p */
    private float f27092p;

    /* renamed from: q */
    private float f27093q;

    /* renamed from: r */
    private float f27094r;

    /* renamed from: s */
    private float f27095s;

    /* renamed from: t */
    private float f27096t;

    /* renamed from: u */
    private ArgbEvaluator f27097u;

    public DotsView(Context context) {
        super(context);
        this.f27080d = -16121;
        this.f27081e = -26624;
        this.f27082f = -43230;
        this.f27083g = -769226;
        this.f27084h = 0;
        this.f27085i = 0;
        this.f27086j = new Paint[4];
        this.f27092p = 0.0f;
        this.f27093q = 0.0f;
        this.f27094r = 0.0f;
        this.f27095s = 0.0f;
        this.f27096t = 0.0f;
        this.f27097u = new ArgbEvaluator();
        m14189a();
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27080d = -16121;
        this.f27081e = -26624;
        this.f27082f = -43230;
        this.f27083g = -769226;
        this.f27084h = 0;
        this.f27085i = 0;
        this.f27086j = new Paint[4];
        this.f27092p = 0.0f;
        this.f27093q = 0.0f;
        this.f27094r = 0.0f;
        this.f27095s = 0.0f;
        this.f27096t = 0.0f;
        this.f27097u = new ArgbEvaluator();
        m14189a();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27080d = -16121;
        this.f27081e = -26624;
        this.f27082f = -43230;
        this.f27083g = -769226;
        this.f27084h = 0;
        this.f27085i = 0;
        this.f27086j = new Paint[4];
        this.f27092p = 0.0f;
        this.f27093q = 0.0f;
        this.f27094r = 0.0f;
        this.f27095s = 0.0f;
        this.f27096t = 0.0f;
        this.f27097u = new ArgbEvaluator();
        m14189a();
    }

    /* renamed from: a */
    private void m14189a() {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.f27086j;
            if (i < paintArr.length) {
                paintArr[i] = new Paint();
                this.f27086j[i].setStyle(Paint.Style.FILL);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i / 2;
        this.f27087k = i5;
        this.f27088l = i2 / 2;
        this.f27091o = 5.0f;
        this.f27089m = i5 - (this.f27091o * 2.0f);
        this.f27090n = this.f27089m * 0.8f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        m14187a(canvas);
        m14184b(canvas);
    }

    /* renamed from: a */
    private void m14187a(Canvas canvas) {
        for (int i = 0; i < 7; i++) {
            double d = ((i * 51) * 3.141592653589793d) / 180.0d;
            float f = this.f27094r;
            Paint[] paintArr = this.f27086j;
            canvas.drawCircle((int) (this.f27087k + (this.f27093q * Math.cos(d))), (int) (this.f27088l + (this.f27093q * Math.sin(d))), f, paintArr[i % paintArr.length]);
        }
    }

    /* renamed from: b */
    private void m14184b(Canvas canvas) {
        int i = 0;
        while (i < 7) {
            double d = (((i * 51) - 10) * 3.141592653589793d) / 180.0d;
            float f = this.f27095s;
            Paint[] paintArr = this.f27086j;
            i++;
            canvas.drawCircle((int) (this.f27087k + (this.f27096t * Math.cos(d))), (int) (this.f27088l + (this.f27096t * Math.sin(d))), f, paintArr[i % paintArr.length]);
        }
    }

    public void setCurrentProgress(float f) {
        this.f27092p = f;
        m14186b();
        m14183c();
        m14182d();
        m14181e();
        postInvalidate();
    }

    public float getCurrentProgress() {
        return this.f27092p;
    }

    /* renamed from: b */
    private void m14186b() {
        float f = this.f27092p;
        if (f < 0.3f) {
            this.f27096t = (float) C4759d.m14156a(f, 0.0d, 0.30000001192092896d, 0.0d, this.f27090n);
        } else {
            this.f27096t = this.f27090n;
        }
        float f2 = this.f27092p;
        if (f2 == 0.0f) {
            this.f27095s = 0.0f;
        } else if (f2 < 0.2d) {
            this.f27095s = this.f27091o;
        } else if (f2 < 0.5d) {
            double d = f2;
            float f3 = this.f27091o;
            this.f27095s = (float) C4759d.m14156a(d, 0.20000000298023224d, 0.5d, f3, f3 * 0.3d);
        } else {
            this.f27095s = (float) C4759d.m14156a(f2, 0.5d, 1.0d, this.f27091o * 0.3f, 0.0d);
        }
    }

    /* renamed from: c */
    private void m14183c() {
        float f;
        float f2 = this.f27092p;
        if (f2 < 0.3f) {
            this.f27093q = (float) C4759d.m14156a(f2, 0.0d, 0.30000001192092896d, 0.0d, this.f27089m * 0.8f);
        } else {
            this.f27093q = (float) C4759d.m14156a(f2, 0.30000001192092896d, 1.0d, 0.8f * f, this.f27089m);
        }
        float f3 = this.f27092p;
        if (f3 == 0.0f) {
            this.f27094r = 0.0f;
        } else if (f3 < 0.7d) {
            this.f27094r = this.f27091o;
        } else {
            this.f27094r = (float) C4759d.m14156a(f3, 0.699999988079071d, 1.0d, this.f27091o, 0.0d);
        }
    }

    /* renamed from: d */
    private void m14182d() {
        float f = this.f27092p;
        if (f < 0.5f) {
            float a = (float) C4759d.m14156a(f, 0.0d, 0.5d, 0.0d, 1.0d);
            this.f27086j[0].setColor(((Integer) this.f27097u.evaluate(a, Integer.valueOf(this.f27080d), Integer.valueOf(this.f27081e))).intValue());
            this.f27086j[1].setColor(((Integer) this.f27097u.evaluate(a, Integer.valueOf(this.f27081e), Integer.valueOf(this.f27082f))).intValue());
            this.f27086j[2].setColor(((Integer) this.f27097u.evaluate(a, Integer.valueOf(this.f27082f), Integer.valueOf(this.f27083g))).intValue());
            this.f27086j[3].setColor(((Integer) this.f27097u.evaluate(a, Integer.valueOf(this.f27083g), Integer.valueOf(this.f27080d))).intValue());
            return;
        }
        float a2 = (float) C4759d.m14156a(f, 0.5d, 1.0d, 0.0d, 1.0d);
        this.f27086j[0].setColor(((Integer) this.f27097u.evaluate(a2, Integer.valueOf(this.f27081e), Integer.valueOf(this.f27082f))).intValue());
        this.f27086j[1].setColor(((Integer) this.f27097u.evaluate(a2, Integer.valueOf(this.f27082f), Integer.valueOf(this.f27083g))).intValue());
        this.f27086j[2].setColor(((Integer) this.f27097u.evaluate(a2, Integer.valueOf(this.f27083g), Integer.valueOf(this.f27080d))).intValue());
        this.f27086j[3].setColor(((Integer) this.f27097u.evaluate(a2, Integer.valueOf(this.f27080d), Integer.valueOf(this.f27081e))).intValue());
    }

    /* renamed from: a */
    public void m14188a(@ColorInt int i, @ColorInt int i2) {
        this.f27080d = i;
        this.f27081e = i2;
        this.f27082f = i;
        this.f27083g = i2;
        invalidate();
    }

    /* renamed from: e */
    private void m14181e() {
        int a = (int) C4759d.m14156a((float) C4759d.m14157a(this.f27092p, 0.6000000238418579d, 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        this.f27086j[0].setAlpha(a);
        this.f27086j[1].setAlpha(a);
        this.f27086j[2].setAlpha(a);
        this.f27086j[3].setAlpha(a);
    }

    /* renamed from: b */
    public void m14185b(int i, int i2) {
        this.f27084h = i;
        this.f27085i = i2;
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.f27084h;
        if (i4 != 0 && (i3 = this.f27085i) != 0) {
            setMeasuredDimension(i4, i3);
        }
    }
}
