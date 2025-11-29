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
    public static int r = 0;
    public static int s = 1;
    public static int t = -1;
    public static int u = -328966;
    public static int v = 4;
    public static int w = 4;
    public static int x = 1200;

    /* renamed from: b  reason: collision with root package name */
    public int f14954b;

    /* renamed from: c  reason: collision with root package name */
    public Paint f14955c;

    /* renamed from: d  reason: collision with root package name */
    public Paint f14956d;

    /* renamed from: e  reason: collision with root package name */
    public int f14957e;

    /* renamed from: f  reason: collision with root package name */
    public int f14958f;

    /* renamed from: g  reason: collision with root package name */
    public int f14959g;

    /* renamed from: h  reason: collision with root package name */
    public int f14960h;

    /* renamed from: i  reason: collision with root package name */
    public int f14961i;
    public RectF j;
    public RectF k;
    public float l;
    public Path m;
    public Path n;
    public PathMeasure o;
    public float p;
    public int q;

    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.l = 1.0f - valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.l = valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    public ENPlayView(Context context) {
        super(context);
        this.f14954b = s;
        this.l = 1.0f;
    }

    public void b() {
        int i2 = this.f14954b;
        int i3 = r;
        if (i2 != i3) {
            this.f14954b = i3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.q);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new a());
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public int getCurrentState() {
        return this.f14954b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f14959g, this.f14960h, this.f14957e / 2, this.f14956d);
        float f2 = this.l;
        if (f2 < 0.0f) {
            int i2 = this.f14959g;
            int i3 = this.f14961i;
            int i4 = this.f14960h;
            canvas.drawLine(i2 + i3, (i4 - (i3 * 1.6f)) + (i3 * 10 * f2), i2 + i3, i4 + (i3 * 1.6f) + (i3 * 10 * f2), this.f14955c);
            int i5 = this.f14959g;
            int i6 = this.f14961i;
            int i7 = this.f14960h;
            canvas.drawLine(i5 - i6, i7 - (i6 * 1.6f), i5 - i6, i7 + (i6 * 1.6f), this.f14955c);
            canvas.drawArc(this.k, -105.0f, 360.0f, false, this.f14955c);
        } else if (f2 <= 0.3d) {
            int i8 = this.f14959g;
            int i9 = this.f14961i;
            int i10 = this.f14960h;
            canvas.drawLine(i8 + i9, (i10 - (i9 * 1.6f)) + (((i9 * 3.2f) / 0.3f) * f2), i8 + i9, i10 + (i9 * 1.6f), this.f14955c);
            int i11 = this.f14959g;
            int i12 = this.f14961i;
            int i13 = this.f14960h;
            canvas.drawLine(i11 - i12, i13 - (i12 * 1.6f), i11 - i12, i13 + (i12 * 1.6f), this.f14955c);
            float f3 = this.l;
            if (f3 != 0.0f) {
                canvas.drawArc(this.j, 0.0f, f3 * 600.0f, false, this.f14955c);
            }
            RectF rectF = this.k;
            float f4 = this.l;
            canvas.drawArc(rectF, (f4 * 360.0f) - 105.0f, (1.0f - f4) * 360.0f, false, this.f14955c);
        } else if (f2 <= 0.6d) {
            canvas.drawArc(this.j, (f2 - 0.3f) * 600.0f, 180.0f - ((f2 - 0.3f) * 600.0f), false, this.f14955c);
            this.n.reset();
            PathMeasure pathMeasure = this.o;
            float f5 = this.p;
            pathMeasure.getSegment(0.02f * f5, (0.38f * f5) + (((f5 * 0.42f) / 0.3f) * (this.l - 0.3f)), this.n, true);
            canvas.drawPath(this.n, this.f14955c);
            RectF rectF2 = this.k;
            float f6 = this.l;
            canvas.drawArc(rectF2, (f6 * 360.0f) - 105.0f, (1.0f - f6) * 360.0f, false, this.f14955c);
        } else if (f2 <= 0.8d) {
            this.n.reset();
            PathMeasure pathMeasure2 = this.o;
            float f7 = this.p;
            float f8 = this.l;
            pathMeasure2.getSegment((0.02f * f7) + (((f7 * 0.2f) / 0.2f) * (f8 - 0.6f)), (0.8f * f7) + (((f7 * 0.2f) / 0.2f) * (f8 - 0.6f)), this.n, true);
            canvas.drawPath(this.n, this.f14955c);
            RectF rectF3 = this.k;
            float f9 = this.l;
            canvas.drawArc(rectF3, (f9 * 360.0f) - 105.0f, (1.0f - f9) * 360.0f, false, this.f14955c);
        } else {
            this.n.reset();
            this.o.getSegment(this.f14961i * 10 * (this.l - 1.0f), this.p, this.n, true);
            canvas.drawPath(this.n, this.f14955c);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f14957e = (i2 * 9) / 10;
        this.f14958f = (i3 * 9) / 10;
        this.f14961i = this.f14957e / a(4);
        this.f14959g = i2 / 2;
        this.f14960h = i3 / 2;
        int i6 = this.f14959g;
        int i7 = this.f14961i;
        int i8 = this.f14960h;
        this.j = new RectF(i6 - i7, i8 + (i7 * 0.6f), i6 + i7, i8 + (i7 * 2.6f));
        int i9 = this.f14959g;
        int i10 = this.f14957e;
        int i11 = this.f14960h;
        int i12 = this.f14958f;
        this.k = new RectF(i9 - (i10 / 2), i11 - (i12 / 2), i9 + (i10 / 2), i11 + (i12 / 2));
        Path path = this.m;
        int i13 = this.f14959g;
        int i14 = this.f14961i;
        path.moveTo(i13 - i14, this.f14960h + (i14 * 1.8f));
        Path path2 = this.m;
        int i15 = this.f14959g;
        int i16 = this.f14961i;
        path2.lineTo(i15 - i16, this.f14960h - (i16 * 1.8f));
        this.m.lineTo(this.f14959g + this.f14961i, this.f14960h);
        this.m.close();
        this.o.setPath(this.m, false);
        this.p = this.o.getLength();
    }

    public void setDuration(int i2) {
        this.q = i2;
    }

    public void a() {
        int i2 = this.f14954b;
        int i3 = s;
        if (i2 != i3) {
            this.f14954b = i3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.q);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new b());
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14954b = s;
        this.l = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.play);
        int color = obtainStyledAttributes.getColor(R$styleable.play_play_line_color, t);
        int color2 = obtainStyledAttributes.getColor(R$styleable.play_play_bg_line_color, u);
        int integer = obtainStyledAttributes.getInteger(R$styleable.play_play_line_width, a(v));
        int integer2 = obtainStyledAttributes.getInteger(R$styleable.play_play_bg_line_width, a(w));
        obtainStyledAttributes.recycle();
        setLayerType(1, null);
        this.f14955c = new Paint(1);
        this.f14955c.setStyle(Paint.Style.STROKE);
        this.f14955c.setStrokeCap(Paint.Cap.ROUND);
        this.f14955c.setColor(color);
        this.f14955c.setStrokeWidth(integer);
        this.f14955c.setPathEffect(new CornerPathEffect(1.0f));
        this.f14956d = new Paint(1);
        this.f14956d.setStyle(Paint.Style.STROKE);
        this.f14956d.setStrokeCap(Paint.Cap.ROUND);
        this.f14956d.setColor(color2);
        this.f14956d.setStrokeWidth(integer2);
        this.m = new Path();
        this.n = new Path();
        this.o = new PathMeasure();
        this.q = x;
    }

    public final int a(int i2) {
        return (int) TypedValue.applyDimension(1, i2, getContext().getResources().getDisplayMetrics());
    }
}
