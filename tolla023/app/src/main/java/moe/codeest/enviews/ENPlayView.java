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
import com.shuyu.gsyvideoplayer.C6572j;

/* loaded from: classes2.dex */
public class ENPlayView extends View {

    /* renamed from: a */
    public static int f31587a = 0;

    /* renamed from: b */
    public static int f31588b = 1;

    /* renamed from: c */
    public static int f31589c = -1;

    /* renamed from: d */
    public static int f31590d = -328966;

    /* renamed from: e */
    public static int f31591e = 4;

    /* renamed from: f */
    public static int f31592f = 4;

    /* renamed from: g */
    public static int f31593g = 1200;

    /* renamed from: h */
    private int f31594h;

    /* renamed from: i */
    private Paint f31595i;

    /* renamed from: j */
    private Paint f31596j;

    /* renamed from: k */
    private int f31597k;

    /* renamed from: l */
    private int f31598l;

    /* renamed from: m */
    private int f31599m;

    /* renamed from: n */
    private int f31600n;

    /* renamed from: o */
    private int f31601o;

    /* renamed from: p */
    private RectF f31602p;

    /* renamed from: q */
    private RectF f31603q;

    /* renamed from: r */
    private float f31604r;

    /* renamed from: s */
    private Path f31605s;

    /* renamed from: t */
    private Path f31606t;

    /* renamed from: u */
    private PathMeasure f31607u;

    /* renamed from: v */
    private float f31608v;

    /* renamed from: w */
    private int f31609w;

    /* renamed from: moe.codeest.enviews.ENPlayView$a */
    /* loaded from: classes2.dex */
    class C8156a implements ValueAnimator.AnimatorUpdateListener {
        C8156a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f31604r = 1.0f - valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    /* renamed from: moe.codeest.enviews.ENPlayView$b */
    /* loaded from: classes2.dex */
    class C8157b implements ValueAnimator.AnimatorUpdateListener {
        C8157b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f31604r = valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    public ENPlayView(Context context) {
        super(context);
        this.f31594h = f31588b;
        this.f31604r = 1.0f;
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31594h = f31588b;
        this.f31604r = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6572j.f26010Y);
        int color = obtainStyledAttributes.getColor(C6572j.f26015b0, f31589c);
        int color2 = obtainStyledAttributes.getColor(C6572j.f26011Z, f31590d);
        int integer = obtainStyledAttributes.getInteger(C6572j.f26017c0, m194b(f31591e));
        int integer2 = obtainStyledAttributes.getInteger(C6572j.f26013a0, m194b(f31592f));
        obtainStyledAttributes.recycle();
        setLayerType(1, null);
        Paint paint = new Paint(1);
        this.f31595i = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f31595i.setStrokeCap(Paint.Cap.ROUND);
        this.f31595i.setColor(color);
        this.f31595i.setStrokeWidth(integer);
        this.f31595i.setPathEffect(new CornerPathEffect(1.0f));
        Paint paint2 = new Paint(1);
        this.f31596j = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f31596j.setStrokeCap(Paint.Cap.ROUND);
        this.f31596j.setColor(color2);
        this.f31596j.setStrokeWidth(integer2);
        this.f31605s = new Path();
        this.f31606t = new Path();
        this.f31607u = new PathMeasure();
        this.f31609w = f31593g;
    }

    /* renamed from: b */
    private int m194b(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public void m193c() {
        int i = this.f31594h;
        int i2 = f31588b;
        if (i == i2) {
            return;
        }
        this.f31594h = i2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        ofFloat.setDuration(this.f31609w);
        ofFloat.setInterpolator(new AnticipateInterpolator());
        ofFloat.addUpdateListener(new C8157b());
        if (ofFloat.isRunning()) {
            return;
        }
        ofFloat.start();
    }

    /* renamed from: d */
    public void m192d() {
        int i = this.f31594h;
        int i2 = f31587a;
        if (i == i2) {
            return;
        }
        this.f31594h = i2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        ofFloat.setDuration(this.f31609w);
        ofFloat.setInterpolator(new AnticipateInterpolator());
        ofFloat.addUpdateListener(new C8156a());
        if (ofFloat.isRunning()) {
            return;
        }
        ofFloat.start();
    }

    public int getCurrentState() {
        return this.f31594h;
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
        canvas.drawCircle(this.f31599m, this.f31600n, this.f31597k / 2, this.f31596j);
        float f3 = this.f31604r;
        if (f3 < 0.0f) {
            int i = this.f31599m;
            int i2 = this.f31601o;
            int i3 = this.f31600n;
            canvas.drawLine(i + i2, (i3 - (i2 * 1.6f)) + (i2 * 10 * f3), i + i2, i3 + (i2 * 1.6f) + (i2 * 10 * f3), this.f31595i);
            int i4 = this.f31599m;
            int i5 = this.f31601o;
            int i6 = this.f31600n;
            canvas2 = canvas;
            canvas2.drawLine(i4 - i5, i6 - (i5 * 1.6f), i4 - i5, i6 + (i5 * 1.6f), this.f31595i);
            rectF = this.f31603q;
            f = -105.0f;
            f2 = 360.0f;
            z = false;
            paint = this.f31595i;
        } else {
            if (f3 <= 0.3d) {
                int i7 = this.f31599m;
                int i8 = this.f31601o;
                int i9 = this.f31600n;
                canvas.drawLine(i7 + i8, (i9 - (i8 * 1.6f)) + (((i8 * 3.2f) / 0.3f) * f3), i7 + i8, i9 + (i8 * 1.6f), this.f31595i);
                int i10 = this.f31599m;
                int i11 = this.f31601o;
                int i12 = this.f31600n;
                canvas.drawLine(i10 - i11, i12 - (i11 * 1.6f), i10 - i11, i12 + (i11 * 1.6f), this.f31595i);
                float f4 = this.f31604r;
                if (f4 != 0.0f) {
                    canvas.drawArc(this.f31602p, 0.0f, f4 * 600.0f, false, this.f31595i);
                }
            } else if (f3 <= 0.6d) {
                z = false;
                canvas.drawArc(this.f31602p, (f3 - 0.3f) * 600.0f, 180.0f - ((f3 - 0.3f) * 600.0f), false, this.f31595i);
                this.f31606t.reset();
                PathMeasure pathMeasure = this.f31607u;
                float f5 = this.f31608v;
                pathMeasure.getSegment(0.02f * f5, (0.38f * f5) + (((f5 * 0.42f) / 0.3f) * (this.f31604r - 0.3f)), this.f31606t, true);
                canvas.drawPath(this.f31606t, this.f31595i);
                rectF = this.f31603q;
                float f6 = this.f31604r;
                f = (f6 * 360.0f) - 105.0f;
                f2 = (1.0f - f6) * 360.0f;
                paint = this.f31595i;
                canvas2 = canvas;
            } else {
                int i13 = (f3 > 0.8d ? 1 : (f3 == 0.8d ? 0 : -1));
                this.f31606t.reset();
                PathMeasure pathMeasure2 = this.f31607u;
                if (i13 > 0) {
                    pathMeasure2.getSegment(this.f31601o * 10 * (this.f31604r - 1.0f), this.f31608v, this.f31606t, true);
                    canvas.drawPath(this.f31606t, this.f31595i);
                    return;
                }
                float f7 = this.f31608v;
                float f8 = this.f31604r;
                pathMeasure2.getSegment((0.02f * f7) + (((f7 * 0.2f) / 0.2f) * (f8 - 0.6f)), (0.8f * f7) + (((f7 * 0.2f) / 0.2f) * (f8 - 0.6f)), this.f31606t, true);
                canvas.drawPath(this.f31606t, this.f31595i);
            }
            rectF = this.f31603q;
            float f9 = this.f31604r;
            f = (f9 * 360.0f) - 105.0f;
            f2 = (1.0f - f9) * 360.0f;
            z = false;
            paint = this.f31595i;
            canvas2 = canvas;
        }
        canvas2.drawArc(rectF, f, f2, z, paint);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = (i * 9) / 10;
        this.f31597k = i5;
        this.f31598l = (i2 * 9) / 10;
        this.f31601o = i5 / m194b(4);
        this.f31599m = i / 2;
        this.f31600n = i2 / 2;
        int i6 = this.f31599m;
        int i7 = this.f31601o;
        int i8 = this.f31600n;
        this.f31602p = new RectF(i6 - i7, i8 + (i7 * 0.6f), i6 + i7, i8 + (i7 * 2.6f));
        int i9 = this.f31599m;
        int i10 = this.f31597k;
        int i11 = this.f31600n;
        int i12 = this.f31598l;
        this.f31603q = new RectF(i9 - (i10 / 2), i11 - (i12 / 2), i9 + (i10 / 2), i11 + (i12 / 2));
        Path path = this.f31605s;
        int i13 = this.f31599m;
        int i14 = this.f31601o;
        path.moveTo(i13 - i14, this.f31600n + (i14 * 1.8f));
        Path path2 = this.f31605s;
        int i15 = this.f31599m;
        int i16 = this.f31601o;
        path2.lineTo(i15 - i16, this.f31600n - (i16 * 1.8f));
        this.f31605s.lineTo(this.f31599m + this.f31601o, this.f31600n);
        this.f31605s.close();
        this.f31607u.setPath(this.f31605s, false);
        this.f31608v = this.f31607u.getLength();
    }

    public void setDuration(int i) {
        this.f31609w = i;
    }
}
