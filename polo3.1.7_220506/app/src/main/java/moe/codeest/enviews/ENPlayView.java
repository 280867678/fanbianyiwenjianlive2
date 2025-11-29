package moe.codeest.enviews;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AnticipateInterpolator;
import com.shuyu.gsyvideoplayer.R$styleable;

/* loaded from: classes2.dex */
public class ENPlayView extends View {

    /* renamed from: r */
    public static int f21299r = 0;

    /* renamed from: s */
    public static int f21300s = 1;

    /* renamed from: t */
    public static int f21301t = -1;

    /* renamed from: u */
    public static int f21302u = -328966;

    /* renamed from: v */
    public static int f21303v = 4;

    /* renamed from: w */
    public static int f21304w = 4;

    /* renamed from: x */
    public static int f21305x = 1200;

    /* renamed from: b */
    public int f21306b;

    /* renamed from: c */
    public Paint f21307c;

    /* renamed from: d */
    public Paint f21308d;

    /* renamed from: e */
    public int f21309e;

    /* renamed from: f */
    public int f21310f;

    /* renamed from: g */
    public int f21311g;

    /* renamed from: h */
    public int f21312h;

    /* renamed from: i */
    public int f21313i;

    /* renamed from: j */
    public RectF f21314j;

    /* renamed from: k */
    public RectF f21315k;

    /* renamed from: l */
    public float f21316l;

    /* renamed from: m */
    public Path f21317m;

    /* renamed from: n */
    public Path f21318n;

    /* renamed from: o */
    public PathMeasure f21319o;

    /* renamed from: p */
    public float f21320p;

    /* renamed from: q */
    public int f21321q;

    /* renamed from: moe.codeest.enviews.ENPlayView$a */
    /* loaded from: classes2.dex */
    public class C6364a implements ValueAnimator.AnimatorUpdateListener {
        public C6364a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f21316l = 1.0f - valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    /* renamed from: moe.codeest.enviews.ENPlayView$b */
    /* loaded from: classes2.dex */
    public class C6365b implements ValueAnimator.AnimatorUpdateListener {
        public C6365b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f21316l = valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    public ENPlayView(Context context) {
        super(context);
        this.f21306b = f21300s;
        this.f21316l = 1.0f;
    }

    /* renamed from: b */
    public void m47b() {
        int i = this.f21306b;
        int i2 = f21299r;
        if (i != i2) {
            this.f21306b = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.f21321q);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new C6364a());
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public int getCurrentState() {
        return this.f21306b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f21311g, this.f21312h, this.f21309e / 2, this.f21308d);
        float f = this.f21316l;
        if (f < 0.0f) {
            int i = this.f21311g;
            int i2 = this.f21313i;
            int i3 = this.f21312h;
            canvas.drawLine(i + i2, (i3 - (i2 * 1.6f)) + (i2 * 10 * f), i + i2, i3 + (i2 * 1.6f) + (i2 * 10 * f), this.f21307c);
            int i4 = this.f21311g;
            int i5 = this.f21313i;
            int i6 = this.f21312h;
            canvas.drawLine(i4 - i5, i6 - (i5 * 1.6f), i4 - i5, i6 + (i5 * 1.6f), this.f21307c);
            canvas.drawArc(this.f21315k, -105.0f, 360.0f, false, this.f21307c);
        } else if (f <= 0.3d) {
            int i7 = this.f21311g;
            int i8 = this.f21313i;
            int i9 = this.f21312h;
            canvas.drawLine(i7 + i8, (i9 - (i8 * 1.6f)) + (((i8 * 3.2f) / 0.3f) * f), i7 + i8, i9 + (i8 * 1.6f), this.f21307c);
            int i10 = this.f21311g;
            int i11 = this.f21313i;
            int i12 = this.f21312h;
            canvas.drawLine(i10 - i11, i12 - (i11 * 1.6f), i10 - i11, i12 + (i11 * 1.6f), this.f21307c);
            float f2 = this.f21316l;
            if (f2 != 0.0f) {
                canvas.drawArc(this.f21314j, 0.0f, f2 * 600.0f, false, this.f21307c);
            }
            RectF rectF = this.f21315k;
            float f3 = this.f21316l;
            canvas.drawArc(rectF, (f3 * 360.0f) - 105.0f, (1.0f - f3) * 360.0f, false, this.f21307c);
        } else if (f <= 0.6d) {
            canvas.drawArc(this.f21314j, (f - 0.3f) * 600.0f, 180.0f - ((f - 0.3f) * 600.0f), false, this.f21307c);
            this.f21318n.reset();
            PathMeasure pathMeasure = this.f21319o;
            float f4 = this.f21320p;
            pathMeasure.getSegment(0.02f * f4, (0.38f * f4) + (((f4 * 0.42f) / 0.3f) * (this.f21316l - 0.3f)), this.f21318n, true);
            canvas.drawPath(this.f21318n, this.f21307c);
            RectF rectF2 = this.f21315k;
            float f5 = this.f21316l;
            canvas.drawArc(rectF2, (f5 * 360.0f) - 105.0f, (1.0f - f5) * 360.0f, false, this.f21307c);
        } else if (f <= 0.8d) {
            this.f21318n.reset();
            PathMeasure pathMeasure2 = this.f21319o;
            float f6 = this.f21320p;
            float f7 = this.f21316l;
            pathMeasure2.getSegment((0.02f * f6) + (((f6 * 0.2f) / 0.2f) * (f7 - 0.6f)), (0.8f * f6) + (((f6 * 0.2f) / 0.2f) * (f7 - 0.6f)), this.f21318n, true);
            canvas.drawPath(this.f21318n, this.f21307c);
            RectF rectF3 = this.f21315k;
            float f8 = this.f21316l;
            canvas.drawArc(rectF3, (f8 * 360.0f) - 105.0f, (1.0f - f8) * 360.0f, false, this.f21307c);
        } else {
            this.f21318n.reset();
            this.f21319o.getSegment(this.f21313i * 10 * (this.f21316l - 1.0f), this.f21320p, this.f21318n, true);
            canvas.drawPath(this.f21318n, this.f21307c);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f21309e = (i * 9) / 10;
        this.f21310f = (i2 * 9) / 10;
        this.f21313i = this.f21309e / m49a(4);
        this.f21311g = i / 2;
        this.f21312h = i2 / 2;
        int i5 = this.f21311g;
        int i6 = this.f21313i;
        int i7 = this.f21312h;
        this.f21314j = new RectF(i5 - i6, i7 + (i6 * 0.6f), i5 + i6, i7 + (i6 * 2.6f));
        int i8 = this.f21311g;
        int i9 = this.f21309e;
        int i10 = this.f21312h;
        int i11 = this.f21310f;
        this.f21315k = new RectF(i8 - (i9 / 2), i10 - (i11 / 2), i8 + (i9 / 2), i10 + (i11 / 2));
        Path path = this.f21317m;
        int i12 = this.f21311g;
        int i13 = this.f21313i;
        path.moveTo(i12 - i13, this.f21312h + (i13 * 1.8f));
        Path path2 = this.f21317m;
        int i14 = this.f21311g;
        int i15 = this.f21313i;
        path2.lineTo(i14 - i15, this.f21312h - (i15 * 1.8f));
        this.f21317m.lineTo(this.f21311g + this.f21313i, this.f21312h);
        this.f21317m.close();
        this.f21319o.setPath(this.f21317m, false);
        this.f21320p = this.f21319o.getLength();
    }

    public void setDuration(int i) {
        this.f21321q = i;
    }

    /* renamed from: a */
    public void m50a() {
        int i = this.f21306b;
        int i2 = f21300s;
        if (i != i2) {
            this.f21306b = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.f21321q);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new C6365b());
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21306b = f21300s;
        this.f21316l = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.play);
        int color = obtainStyledAttributes.getColor(R$styleable.play_play_line_color, f21301t);
        int color2 = obtainStyledAttributes.getColor(R$styleable.play_play_bg_line_color, f21302u);
        int integer = obtainStyledAttributes.getInteger(R$styleable.play_play_line_width, m49a(f21303v));
        int integer2 = obtainStyledAttributes.getInteger(R$styleable.play_play_bg_line_width, m49a(f21304w));
        obtainStyledAttributes.recycle();
        setLayerType(1, null);
        this.f21307c = new Paint(1);
        this.f21307c.setStyle(Paint.Style.STROKE);
        this.f21307c.setStrokeCap(Paint.Cap.ROUND);
        this.f21307c.setColor(color);
        this.f21307c.setStrokeWidth(integer);
        this.f21307c.setPathEffect(new CornerPathEffect(1.0f));
        this.f21308d = new Paint(1);
        this.f21308d.setStyle(Paint.Style.STROKE);
        this.f21308d.setStrokeCap(Paint.Cap.ROUND);
        this.f21308d.setColor(color2);
        this.f21308d.setStrokeWidth(integer2);
        this.f21317m = new Path();
        this.f21318n = new Path();
        this.f21319o = new PathMeasure();
        this.f21321q = f21305x;
    }

    /* renamed from: a */
    public final int m49a(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }
}
