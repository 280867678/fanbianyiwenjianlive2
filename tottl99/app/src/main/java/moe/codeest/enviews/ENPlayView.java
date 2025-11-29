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
import com.shuyu.gsyvideoplayer.C6203j;

/* loaded from: classes2.dex */
public class ENPlayView extends View {

    /* renamed from: a */
    public static int f27840a = 0;

    /* renamed from: b */
    public static int f27841b = 1;

    /* renamed from: c */
    public static int f27842c = -1;

    /* renamed from: d */
    public static int f27843d = -328966;

    /* renamed from: e */
    public static int f27844e = 4;

    /* renamed from: f */
    public static int f27845f = 4;

    /* renamed from: g */
    public static int f27846g = 1200;

    /* renamed from: h */
    private int f27847h;

    /* renamed from: i */
    private Paint f27848i;

    /* renamed from: j */
    private Paint f27849j;

    /* renamed from: k */
    private int f27850k;

    /* renamed from: l */
    private int f27851l;

    /* renamed from: m */
    private int f27852m;

    /* renamed from: n */
    private int f27853n;

    /* renamed from: o */
    private int f27854o;

    /* renamed from: p */
    private RectF f27855p;

    /* renamed from: q */
    private RectF f27856q;

    /* renamed from: r */
    private float f27857r;

    /* renamed from: s */
    private Path f27858s;

    /* renamed from: t */
    private Path f27859t;

    /* renamed from: u */
    private PathMeasure f27860u;

    /* renamed from: v */
    private float f27861v;

    /* renamed from: w */
    private int f27862w;

    /* renamed from: moe.codeest.enviews.ENPlayView$a */
    /* loaded from: classes2.dex */
    class C7753a implements ValueAnimator.AnimatorUpdateListener {
        C7753a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f27857r = 1.0f - valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    /* renamed from: moe.codeest.enviews.ENPlayView$b */
    /* loaded from: classes2.dex */
    class C7754b implements ValueAnimator.AnimatorUpdateListener {
        C7754b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f27857r = valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    public ENPlayView(Context context) {
        super(context);
        this.f27847h = f27841b;
        this.f27857r = 1.0f;
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27847h = f27841b;
        this.f27857r = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6203j.f23100Y);
        int color = obtainStyledAttributes.getColor(C6203j.f23105b0, f27842c);
        int color2 = obtainStyledAttributes.getColor(C6203j.f23101Z, f27843d);
        int integer = obtainStyledAttributes.getInteger(C6203j.f23107c0, m32664b(f27844e));
        int integer2 = obtainStyledAttributes.getInteger(C6203j.f23103a0, m32664b(f27845f));
        obtainStyledAttributes.recycle();
        setLayerType(1, null);
        Paint paint = new Paint(1);
        this.f27848i = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f27848i.setStrokeCap(Paint.Cap.ROUND);
        this.f27848i.setColor(color);
        this.f27848i.setStrokeWidth(integer);
        this.f27848i.setPathEffect(new CornerPathEffect(1.0f));
        Paint paint2 = new Paint(1);
        this.f27849j = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f27849j.setStrokeCap(Paint.Cap.ROUND);
        this.f27849j.setColor(color2);
        this.f27849j.setStrokeWidth(integer2);
        this.f27858s = new Path();
        this.f27859t = new Path();
        this.f27860u = new PathMeasure();
        this.f27862w = f27846g;
    }

    /* renamed from: b */
    private int m32664b(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public void mo26404c() {
        int i = this.f27847h;
        int i2 = f27841b;
        if (i == i2) {
            return;
        }
        this.f27847h = i2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        ofFloat.setDuration(this.f27862w);
        ofFloat.setInterpolator(new AnticipateInterpolator());
        ofFloat.addUpdateListener(new C7754b());
        if (ofFloat.isRunning()) {
            return;
        }
        ofFloat.start();
    }

    /* renamed from: d */
    public void mo26405d() {
        int i = this.f27847h;
        int i2 = f27840a;
        if (i == i2) {
            return;
        }
        this.f27847h = i2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        ofFloat.setDuration(this.f27862w);
        ofFloat.setInterpolator(new AnticipateInterpolator());
        ofFloat.addUpdateListener(new C7753a());
        if (ofFloat.isRunning()) {
            return;
        }
        ofFloat.start();
    }

    public int getCurrentState() {
        return this.f27847h;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        boolean z;
        RectF rectF;
        float f;
        float f2;
        Paint paint;
        Canvas canvas2;
        super.onDraw(canvas);
        canvas.drawCircle(this.f27852m, this.f27853n, this.f27850k / 2, this.f27849j);
        float f3 = this.f27857r;
        if (f3 < 0.0f) {
            int i = this.f27852m;
            int i2 = this.f27854o;
            int i3 = this.f27853n;
            canvas.drawLine(i + i2, (i3 - (i2 * 1.6f)) + (i2 * 10 * f3), i + i2, i3 + (i2 * 1.6f) + (i2 * 10 * f3), this.f27848i);
            int i4 = this.f27852m;
            int i5 = this.f27854o;
            int i6 = this.f27853n;
            canvas2 = canvas;
            canvas2.drawLine(i4 - i5, i6 - (i5 * 1.6f), i4 - i5, i6 + (i5 * 1.6f), this.f27848i);
            rectF = this.f27856q;
            f = -105.0f;
            f2 = 360.0f;
            z = false;
            paint = this.f27848i;
        } else {
            if (f3 <= 0.3d) {
                int i7 = this.f27852m;
                int i8 = this.f27854o;
                int i9 = this.f27853n;
                canvas.drawLine(i7 + i8, (i9 - (i8 * 1.6f)) + (((i8 * 3.2f) / 0.3f) * f3), i7 + i8, i9 + (i8 * 1.6f), this.f27848i);
                int i10 = this.f27852m;
                int i11 = this.f27854o;
                int i12 = this.f27853n;
                canvas.drawLine(i10 - i11, i12 - (i11 * 1.6f), i10 - i11, i12 + (i11 * 1.6f), this.f27848i);
                float f4 = this.f27857r;
                if (f4 != 0.0f) {
                    canvas.drawArc(this.f27855p, 0.0f, f4 * 600.0f, false, this.f27848i);
                }
            } else if (f3 <= 0.6d) {
                z = false;
                canvas.drawArc(this.f27855p, (f3 - 0.3f) * 600.0f, 180.0f - ((f3 - 0.3f) * 600.0f), false, this.f27848i);
                this.f27859t.reset();
                PathMeasure pathMeasure = this.f27860u;
                float f5 = this.f27861v;
                pathMeasure.getSegment(0.02f * f5, (0.38f * f5) + (((f5 * 0.42f) / 0.3f) * (this.f27857r - 0.3f)), this.f27859t, true);
                canvas.drawPath(this.f27859t, this.f27848i);
                rectF = this.f27856q;
                float f6 = this.f27857r;
                f = (f6 * 360.0f) - 105.0f;
                f2 = (1.0f - f6) * 360.0f;
                paint = this.f27848i;
                canvas2 = canvas;
            } else {
                int i13 = (f3 > 0.8d ? 1 : (f3 == 0.8d ? 0 : -1));
                this.f27859t.reset();
                PathMeasure pathMeasure2 = this.f27860u;
                if (i13 > 0) {
                    pathMeasure2.getSegment(this.f27854o * 10 * (this.f27857r - 1.0f), this.f27861v, this.f27859t, true);
                    canvas.drawPath(this.f27859t, this.f27848i);
                    return;
                }
                float f7 = this.f27861v;
                float f8 = this.f27857r;
                pathMeasure2.getSegment((0.02f * f7) + (((f7 * 0.2f) / 0.2f) * (f8 - 0.6f)), (0.8f * f7) + (((f7 * 0.2f) / 0.2f) * (f8 - 0.6f)), this.f27859t, true);
                canvas.drawPath(this.f27859t, this.f27848i);
            }
            rectF = this.f27856q;
            float f9 = this.f27857r;
            f = (f9 * 360.0f) - 105.0f;
            f2 = (1.0f - f9) * 360.0f;
            z = false;
            paint = this.f27848i;
            canvas2 = canvas;
        }
        canvas2.drawArc(rectF, f, f2, z, paint);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = (i * 9) / 10;
        this.f27850k = i5;
        this.f27851l = (i2 * 9) / 10;
        this.f27854o = i5 / m32664b(4);
        this.f27852m = i / 2;
        this.f27853n = i2 / 2;
        int i6 = this.f27852m;
        int i7 = this.f27854o;
        int i8 = this.f27853n;
        this.f27855p = new RectF(i6 - i7, i8 + (i7 * 0.6f), i6 + i7, i8 + (i7 * 2.6f));
        int i9 = this.f27852m;
        int i10 = this.f27850k;
        int i11 = this.f27853n;
        int i12 = this.f27851l;
        this.f27856q = new RectF(i9 - (i10 / 2), i11 - (i12 / 2), i9 + (i10 / 2), i11 + (i12 / 2));
        Path path = this.f27858s;
        int i13 = this.f27852m;
        int i14 = this.f27854o;
        path.moveTo(i13 - i14, this.f27853n + (i14 * 1.8f));
        Path path2 = this.f27858s;
        int i15 = this.f27852m;
        int i16 = this.f27854o;
        path2.lineTo(i15 - i16, this.f27853n - (i16 * 1.8f));
        this.f27858s.lineTo(this.f27852m + this.f27854o, this.f27853n);
        this.f27858s.close();
        this.f27860u.setPath(this.f27858s, false);
        this.f27861v = this.f27860u.getLength();
    }

    public void setDuration(int i) {
        this.f27862w = i;
    }
}
