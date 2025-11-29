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
import tencent.p583s1.outline;
import tencent.p670uq.C5660e;

/* loaded from: classes.dex */
public class ENPlayView extends View {

    /* renamed from: a */
    public int f4985a;

    /* renamed from: b */
    public Paint f4986b;

    /* renamed from: c */
    public Paint f4987c;

    /* renamed from: d */
    public int f4988d;

    /* renamed from: e */
    public int f4989e;

    /* renamed from: f */
    public int f4990f;

    /* renamed from: g */
    public int f4991g;

    /* renamed from: h */
    public int f4992h;

    /* renamed from: i */
    public RectF f4993i;

    /* renamed from: j */
    public RectF f4994j;

    /* renamed from: k */
    public float f4995k;

    /* renamed from: l */
    public Path f4996l;

    /* renamed from: m */
    public Path f4997m;

    /* renamed from: n */
    public PathMeasure f4998n;

    /* renamed from: o */
    public float f4999o;

    /* renamed from: p */
    public int f5000p;

    /* renamed from: moe.codeest.enviews.ENPlayView$a */
    /* loaded from: classes.dex */
    public class C0800a implements ValueAnimator.AnimatorUpdateListener {
        public C0800a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f4995k = valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    public ENPlayView(Context context) {
        super(context);
        this.f4985a = 1;
        this.f4995k = 1.0f;
    }

    /* renamed from: a */
    public final int m9980a(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public void m9979b() {
        if (this.f4985a != 1) {
            this.f4985a = 1;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.f5000p);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new C0800a());
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public int getCurrentState() {
        return this.f4985a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f4990f, this.f4991g, this.f4988d / 2, this.f4987c);
        float f = this.f4995k;
        if (f < 0.0f) {
            int i = this.f4990f;
            int i2 = this.f4992h;
            int i3 = this.f4991g;
            canvas.drawLine(i + i2, (i3 - (i2 * 1.6f)) + (i2 * 10 * f), i + i2, (i2 * 1.6f) + i3 + (i2 * 10 * f), this.f4986b);
            int i4 = this.f4990f;
            int i5 = this.f4992h;
            int i6 = this.f4991g;
            canvas.drawLine(i4 - i5, i6 - (i5 * 1.6f), i4 - i5, (i5 * 1.6f) + i6, this.f4986b);
            canvas.drawArc(this.f4994j, -105.0f, 360.0f, false, this.f4986b);
        } else if (f <= 0.3d) {
            int i7 = this.f4990f;
            int i8 = this.f4992h;
            int i9 = this.f4991g;
            canvas.drawLine(i7 + i8, (i9 - (i8 * 1.6f)) + (((i8 * 3.2f) / 0.3f) * f), i7 + i8, (i8 * 1.6f) + i9, this.f4986b);
            int i10 = this.f4990f;
            int i11 = this.f4992h;
            int i12 = this.f4991g;
            canvas.drawLine(i10 - i11, i12 - (i11 * 1.6f), i10 - i11, (i11 * 1.6f) + i12, this.f4986b);
            float f2 = this.f4995k;
            if (f2 != 0.0f) {
                canvas.drawArc(this.f4993i, 0.0f, f2 * 600.0f, false, this.f4986b);
            }
            RectF rectF = this.f4994j;
            float f3 = this.f4995k;
            canvas.drawArc(rectF, (f3 * 360.0f) - 105.0f, (1.0f - f3) * 360.0f, false, this.f4986b);
        } else if (f <= 0.6d) {
            canvas.drawArc(this.f4993i, (f - 0.3f) * 600.0f, 180.0f - ((f - 0.3f) * 600.0f), false, this.f4986b);
            this.f4997m.reset();
            PathMeasure pathMeasure = this.f4998n;
            float f4 = this.f4999o;
            float f5 = this.f4995k;
            pathMeasure.getSegment(0.02f * f4, outline.m3639a(f5, 0.3f, (f4 * 0.42f) / 0.3f, 0.38f * f4), this.f4997m, true);
            canvas.drawPath(this.f4997m, this.f4986b);
            RectF rectF2 = this.f4994j;
            float f6 = this.f4995k;
            canvas.drawArc(rectF2, (f6 * 360.0f) - 105.0f, (1.0f - f6) * 360.0f, false, this.f4986b);
        } else if (f <= 0.8d) {
            this.f4997m.reset();
            PathMeasure pathMeasure2 = this.f4998n;
            float f7 = this.f4999o;
            float f8 = this.f4995k;
            pathMeasure2.getSegment(outline.m3639a(f8, 0.6f, (f7 * 0.2f) / 0.2f, 0.02f * f7), outline.m3639a(f8, 0.6f, (f7 * 0.2f) / 0.2f, 0.8f * f7), this.f4997m, true);
            canvas.drawPath(this.f4997m, this.f4986b);
            RectF rectF3 = this.f4994j;
            float f9 = this.f4995k;
            canvas.drawArc(rectF3, (f9 * 360.0f) - 105.0f, (1.0f - f9) * 360.0f, false, this.f4986b);
        } else {
            this.f4997m.reset();
            this.f4998n.getSegment((this.f4995k - 1.0f) * this.f4992h * 10, this.f4999o, this.f4997m, true);
            canvas.drawPath(this.f4997m, this.f4986b);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = (i * 9) / 10;
        this.f4988d = i5;
        this.f4989e = (i2 * 9) / 10;
        this.f4992h = i5 / m9980a(4);
        this.f4990f = i / 2;
        this.f4991g = i2 / 2;
        int i6 = this.f4990f;
        int i7 = this.f4992h;
        int i8 = this.f4991g;
        this.f4993i = new RectF(i6 - i7, (i7 * 0.6f) + i8, i6 + i7, (i7 * 2.6f) + i8);
        int i9 = this.f4990f;
        int i10 = this.f4988d;
        int i11 = this.f4991g;
        int i12 = this.f4989e;
        this.f4994j = new RectF(i9 - (i10 / 2), i11 - (i12 / 2), (i10 / 2) + i9, (i12 / 2) + i11);
        Path path = this.f4996l;
        int i13 = this.f4990f;
        int i14 = this.f4992h;
        path.moveTo(i13 - i14, (i14 * 1.8f) + this.f4991g);
        Path path2 = this.f4996l;
        int i15 = this.f4990f;
        int i16 = this.f4992h;
        path2.lineTo(i15 - i16, this.f4991g - (i16 * 1.8f));
        this.f4996l.lineTo(this.f4990f + this.f4992h, this.f4991g);
        this.f4996l.close();
        this.f4998n.setPath(this.f4996l, false);
        this.f4999o = this.f4998n.getLength();
    }

    public void setDuration(int i) {
        this.f5000p = i;
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4985a = 1;
        this.f4995k = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5660e.f21573b);
        int color = obtainStyledAttributes.getColor(2, -1);
        int color2 = obtainStyledAttributes.getColor(0, -328966);
        int integer = obtainStyledAttributes.getInteger(3, m9980a(4));
        int integer2 = obtainStyledAttributes.getInteger(1, m9980a(4));
        obtainStyledAttributes.recycle();
        setLayerType(1, null);
        Paint paint = new Paint(1);
        this.f4986b = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f4986b.setStrokeCap(Paint.Cap.ROUND);
        this.f4986b.setColor(color);
        this.f4986b.setStrokeWidth(integer);
        this.f4986b.setPathEffect(new CornerPathEffect(1.0f));
        Paint paint2 = new Paint(1);
        this.f4987c = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f4987c.setStrokeCap(Paint.Cap.ROUND);
        this.f4987c.setColor(color2);
        this.f4987c.setStrokeWidth(integer2);
        this.f4996l = new Path();
        this.f4997m = new Path();
        this.f4998n = new PathMeasure();
        this.f5000p = 1200;
    }
}
