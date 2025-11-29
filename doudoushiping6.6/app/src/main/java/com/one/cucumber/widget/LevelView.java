package com.one.cucumber.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class LevelView extends View {

    /* renamed from: a */
    private int f37391a;

    /* renamed from: b */
    private Context f37392b;

    /* renamed from: c */
    private int f37393c;

    /* renamed from: d */
    private int f37394d;

    /* renamed from: f */
    private Paint f37396f;

    /* renamed from: g */
    private Paint f37397g;

    /* renamed from: h */
    private int f37398h;

    /* renamed from: i */
    private Paint f37399i;

    /* renamed from: o */
    private RectF f37405o;

    /* renamed from: p */
    private ValueAnimator f37406p;

    /* renamed from: q */
    private ValueAnimator f37407q;

    /* renamed from: t */
    private boolean f37410t;

    /* renamed from: e */
    private int[] f37395e = new int[2];

    /* renamed from: j */
    private float f37400j = 2.333f;

    /* renamed from: k */
    private int f37401k = 154;

    /* renamed from: l */
    private int f37402l = 5;

    /* renamed from: m */
    private int f37403m = 2;

    /* renamed from: n */
    private int f37404n = (180 - this.f37401k) / 2;

    /* renamed from: r */
    private float f37408r = 0.0f;

    /* renamed from: s */
    private float f37409s = 0.0f;

    /* renamed from: a */
    private float m35277a(float f, float f2, float f3) {
        return (f2 * f3) / f;
    }

    /* renamed from: b */
    private float m35272b(float f, float f2, float f3) {
        return (f * f3) / f2;
    }

    public LevelView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f37392b = context;
        m35268c();
        m35273b();
    }

    /* renamed from: b */
    private void m35273b() {
        this.f37396f = new Paint(1);
        float f = this.f37405o.left;
        float f2 = this.f37405o.top;
        float f3 = this.f37405o.right;
        float f4 = this.f37405o.left;
        int[] iArr = this.f37395e;
        this.f37396f.setShader(new LinearGradient(f, f2, f3, f4, iArr[0], iArr[1], Shader.TileMode.CLAMP));
        this.f37396f.setStyle(Paint.Style.STROKE);
        this.f37396f.setStrokeWidth(m35276a(this.f37392b, 2.0f));
        this.f37396f.setStrokeCap(Paint.Cap.ROUND);
        this.f37397g = new Paint(1);
        this.f37397g.setStyle(Paint.Style.STROKE);
        this.f37397g.setStrokeWidth(m35276a(this.f37392b, 5.0f));
        this.f37397g.setStrokeCap(Paint.Cap.ROUND);
        this.f37397g.setColor(-1);
        this.f37399i = new Paint(1);
        this.f37399i.setTextAlign(Paint.Align.CENTER);
        this.f37399i.setTextSize(m35276a(this.f37392b, 12.0f));
        this.f37406p = new ValueAnimator();
        this.f37406p.setFloatValues(0.0f, 1.0f);
        this.f37406p.setDuration(700L);
        this.f37406p.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.widget.LevelView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LevelView.this.f37408r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                LevelView.this.invalidate();
            }
        });
        this.f37407q = new ValueAnimator();
        this.f37407q.setFloatValues(0.0f, 1.2f, 0.8f, 1.1f, 0.9f, 1.0f);
        this.f37407q.setDuration(900L);
        this.f37407q.setInterpolator(new LinearInterpolator());
        this.f37407q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.widget.LevelView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LevelView.this.f37409s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                LevelView.this.invalidate();
            }
        });
    }

    /* renamed from: c */
    private void m35268c() {
        this.f37395e[0] = this.f37392b.getResources().getColor(C8607R.color.theme);
        this.f37395e[1] = this.f37392b.getResources().getColor(C8607R.color.level_num);
        this.f37391a = ((WindowManager) this.f37392b.getSystemService("window")).getDefaultDisplay().getWidth();
        this.f37393c = (int) m35272b(229.0f, 375.0f, this.f37391a);
        this.f37394d = (int) m35272b(121.0f, 229.0f, this.f37393c);
        this.f37398h = (int) m35272b(29.0f, 229.0f, this.f37394d);
        this.f37398h = m35276a(this.f37392b, this.f37398h);
        int b = (int) m35272b(73.0f, 375.0f, this.f37391a);
        int i = this.f37391a - b;
        int i2 = this.f37398h;
        this.f37405o = new RectF(b, i2, i, (i - b) + i2);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.f37391a, (int) this.f37405o.centerY());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m35275a(canvas);
        m35270b(canvas);
    }

    /* renamed from: a */
    private void m35275a(Canvas canvas) {
        this.f37396f.setStyle(Paint.Style.STROKE);
        canvas.drawArc(this.f37405o, this.f37404n + 180, this.f37401k, false, this.f37397g);
        this.f37396f.setStrokeWidth(m35276a(this.f37392b, 5.0f));
        float f = this.f37400j;
        if (f != 0.0f) {
            canvas.drawArc(this.f37405o, this.f37404n + 180, ((this.f37408r * (f - 1.0f)) * this.f37401k) / (this.f37402l - 1), false, this.f37396f);
        }
        this.f37396f.setStrokeWidth(m35276a(this.f37392b, 8.0f));
        float f2 = this.f37400j;
        if (f2 != 0.0f) {
            canvas.drawArc(this.f37405o, this.f37404n + 180 + ((((f2 - 1.0f) * this.f37401k) / (this.f37402l - 1)) * this.f37408r), 0.1f, false, this.f37396f);
        }
    }

    /* renamed from: b */
    private void m35270b(Canvas canvas) {
        int i;
        float f;
        canvas.save();
        float f2 = (this.f37402l - 1) * (this.f37403m + 1);
        float f3 = this.f37401k / f2;
        canvas.rotate(((this.f37404n + 180) + 90) - f3, this.f37405o.centerX(), this.f37405o.centerY());
        int i2 = 0;
        for (int i3 = 0; i3 <= f2; i3++) {
            canvas.rotate(f3, this.f37405o.centerX(), this.f37405o.centerY());
            float f4 = (i3 / (i + 1)) + 1 + (((i3 % (i + 1)) * 1.0f) / (i + 1));
            if (i3 % (this.f37403m + 1) == 0) {
                i2++;
                this.f37396f.setStyle(Paint.Style.STROKE);
                float f5 = this.f37400j;
                float f6 = this.f37408r;
                float f7 = i2;
                if (f5 * f6 > f7) {
                    this.f37399i.setColor(this.f37395e[1]);
                    canvas.drawText("" + i2, this.f37405o.centerX(), this.f37405o.top - m35276a(this.f37392b, 12.0f), this.f37399i);
                } else if (f5 * f6 < f7) {
                    this.f37399i.setColor(getResources().getColor(C8607R.color.desc));
                    canvas.drawText("" + i2, this.f37405o.centerX(), this.f37405o.top - m35276a(this.f37392b, 12.0f), this.f37399i);
                }
                if (this.f37408r * this.f37400j >= ((int) f) && ((int) f) == f4) {
                    if (!this.f37407q.isRunning() && this.f37410t) {
                        this.f37410t = false;
                        this.f37407q.start();
                    }
                    this.f37396f.setStyle(Paint.Style.FILL);
                    this.f37399i.setColor(getResources().getColor(C8607R.color.pic_text));
                    canvas.drawCircle(this.f37405o.centerX(), this.f37405o.top - m35276a(this.f37392b, 17.0f), m35276a(this.f37392b, 12.0f) * this.f37409s, this.f37396f);
                    canvas.drawText("" + i2, this.f37405o.centerX(), this.f37405o.top - m35276a(this.f37392b, 12.0f), this.f37399i);
                }
            } else {
                int i4 = this.f37395e[1];
                if (this.f37400j * this.f37408r < f4) {
                    i4 = getResources().getColor(C8607R.color.desc);
                }
                this.f37399i.setColor(i4);
                canvas.drawCircle(this.f37405o.centerX(), this.f37405o.top - m35276a(this.f37392b, 12.0f), m35276a(this.f37392b, 1.0f), this.f37399i);
            }
        }
        canvas.restore();
    }

    public void setProgress(float f) {
        this.f37400j = f;
        int i = this.f37402l;
        if (f >= i) {
            this.f37400j = i;
        }
    }

    /* renamed from: a */
    public static int m35276a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public static int m35271b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMaxLevel(int i) {
        this.f37402l = i;
    }

    public void setDegressCount(int i) {
        this.f37403m = i;
    }

    /* renamed from: a */
    public void m35278a() {
        this.f37410t = true;
        this.f37406p.start();
    }
}
