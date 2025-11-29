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
import com.shuyu.gsyvideoplayer.C5633R;

/* loaded from: classes2.dex */
public class ENPlayView extends View {

    /* renamed from: a */
    public static int f32816a = 0;

    /* renamed from: b */
    public static int f32817b = 1;

    /* renamed from: c */
    public static int f32818c = -1;

    /* renamed from: d */
    public static int f32819d = -328966;

    /* renamed from: e */
    public static int f32820e = 4;

    /* renamed from: f */
    public static int f32821f = 4;

    /* renamed from: g */
    public static int f32822g = 1200;

    /* renamed from: h */
    private int f32823h;

    /* renamed from: i */
    private Paint f32824i;

    /* renamed from: j */
    private Paint f32825j;

    /* renamed from: k */
    private int f32826k;

    /* renamed from: l */
    private int f32827l;

    /* renamed from: m */
    private int f32828m;

    /* renamed from: n */
    private int f32829n;

    /* renamed from: o */
    private int f32830o;

    /* renamed from: p */
    private RectF f32831p;

    /* renamed from: q */
    private RectF f32832q;

    /* renamed from: r */
    private float f32833r;

    /* renamed from: s */
    private Path f32834s;

    /* renamed from: t */
    private Path f32835t;

    /* renamed from: u */
    private PathMeasure f32836u;

    /* renamed from: v */
    private float f32837v;

    /* renamed from: w */
    private int f32838w;

    public ENPlayView(Context context) {
        super(context);
        this.f32823h = f32817b;
        this.f32833r = 1.0f;
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32823h = f32817b;
        this.f32833r = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5633R.styleable.play);
        int color = obtainStyledAttributes.getColor(C5633R.styleable.play_play_line_color, f32818c);
        int color2 = obtainStyledAttributes.getColor(C5633R.styleable.play_play_bg_line_color, f32819d);
        int integer = obtainStyledAttributes.getInteger(C5633R.styleable.play_play_line_width, m1927a(f32820e));
        int integer2 = obtainStyledAttributes.getInteger(C5633R.styleable.play_play_bg_line_width, m1927a(f32821f));
        obtainStyledAttributes.recycle();
        setLayerType(1, null);
        this.f32824i = new Paint(1);
        this.f32824i.setStyle(Paint.Style.STROKE);
        this.f32824i.setStrokeCap(Paint.Cap.ROUND);
        this.f32824i.setColor(color);
        this.f32824i.setStrokeWidth(integer);
        this.f32824i.setPathEffect(new CornerPathEffect(1.0f));
        this.f32825j = new Paint(1);
        this.f32825j.setStyle(Paint.Style.STROKE);
        this.f32825j.setStrokeCap(Paint.Cap.ROUND);
        this.f32825j.setColor(color2);
        this.f32825j.setStrokeWidth(integer2);
        this.f32834s = new Path();
        this.f32835t = new Path();
        this.f32836u = new PathMeasure();
        this.f32838w = f32822g;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f32826k = (i * 9) / 10;
        this.f32827l = (i2 * 9) / 10;
        this.f32830o = this.f32826k / m1927a(4);
        this.f32828m = i / 2;
        this.f32829n = i2 / 2;
        int i5 = this.f32828m;
        int i6 = this.f32830o;
        int i7 = this.f32829n;
        this.f32831p = new RectF(i5 - i6, i7 + (i6 * 0.6f), i5 + i6, i7 + (i6 * 2.6f));
        int i8 = this.f32828m;
        int i9 = this.f32826k;
        int i10 = this.f32829n;
        int i11 = this.f32827l;
        this.f32832q = new RectF(i8 - (i9 / 2), i10 - (i11 / 2), i8 + (i9 / 2), i10 + (i11 / 2));
        Path path = this.f32834s;
        int i12 = this.f32828m;
        int i13 = this.f32830o;
        path.moveTo(i12 - i13, this.f32829n + (i13 * 1.8f));
        Path path2 = this.f32834s;
        int i14 = this.f32828m;
        int i15 = this.f32830o;
        path2.lineTo(i14 - i15, this.f32829n - (i15 * 1.8f));
        this.f32834s.lineTo(this.f32828m + this.f32830o, this.f32829n);
        this.f32834s.close();
        this.f32836u.setPath(this.f32834s, false);
        this.f32837v = this.f32836u.getLength();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f32828m, this.f32829n, this.f32826k / 2, this.f32825j);
        float f = this.f32833r;
        if (f < 0.0f) {
            int i = this.f32828m;
            int i2 = this.f32830o;
            int i3 = this.f32829n;
            canvas.drawLine(i + i2, (i3 - (i2 * 1.6f)) + (i2 * 10 * f), i + i2, i3 + (i2 * 1.6f) + (i2 * 10 * f), this.f32824i);
            int i4 = this.f32828m;
            int i5 = this.f32830o;
            int i6 = this.f32829n;
            canvas.drawLine(i4 - i5, i6 - (i5 * 1.6f), i4 - i5, i6 + (i5 * 1.6f), this.f32824i);
            canvas.drawArc(this.f32832q, -105.0f, 360.0f, false, this.f32824i);
        } else if (f <= 0.3d) {
            int i7 = this.f32828m;
            int i8 = this.f32830o;
            int i9 = this.f32829n;
            canvas.drawLine(i7 + i8, (i9 - (i8 * 1.6f)) + (((i8 * 3.2f) / 0.3f) * f), i7 + i8, i9 + (i8 * 1.6f), this.f32824i);
            int i10 = this.f32828m;
            int i11 = this.f32830o;
            int i12 = this.f32829n;
            canvas.drawLine(i10 - i11, i12 - (i11 * 1.6f), i10 - i11, i12 + (i11 * 1.6f), this.f32824i);
            float f2 = this.f32833r;
            if (f2 != 0.0f) {
                canvas.drawArc(this.f32831p, 0.0f, f2 * 600.0f, false, this.f32824i);
            }
            RectF rectF = this.f32832q;
            float f3 = this.f32833r;
            canvas.drawArc(rectF, (f3 * 360.0f) - 105.0f, (1.0f - f3) * 360.0f, false, this.f32824i);
        } else if (f <= 0.6d) {
            canvas.drawArc(this.f32831p, (f - 0.3f) * 600.0f, 180.0f - ((f - 0.3f) * 600.0f), false, this.f32824i);
            this.f32835t.reset();
            PathMeasure pathMeasure = this.f32836u;
            float f4 = this.f32837v;
            pathMeasure.getSegment(0.02f * f4, (0.38f * f4) + (((f4 * 0.42f) / 0.3f) * (this.f32833r - 0.3f)), this.f32835t, true);
            canvas.drawPath(this.f32835t, this.f32824i);
            RectF rectF2 = this.f32832q;
            float f5 = this.f32833r;
            canvas.drawArc(rectF2, (f5 * 360.0f) - 105.0f, (1.0f - f5) * 360.0f, false, this.f32824i);
        } else if (f <= 0.8d) {
            this.f32835t.reset();
            PathMeasure pathMeasure2 = this.f32836u;
            float f6 = this.f32837v;
            float f7 = this.f32833r;
            pathMeasure2.getSegment((0.02f * f6) + (((f6 * 0.2f) / 0.2f) * (f7 - 0.6f)), (0.8f * f6) + (((f6 * 0.2f) / 0.2f) * (f7 - 0.6f)), this.f32835t, true);
            canvas.drawPath(this.f32835t, this.f32824i);
            RectF rectF3 = this.f32832q;
            float f8 = this.f32833r;
            canvas.drawArc(rectF3, (f8 * 360.0f) - 105.0f, (1.0f - f8) * 360.0f, false, this.f32824i);
        } else {
            this.f32835t.reset();
            this.f32836u.getSegment(this.f32830o * 10 * (this.f32833r - 1.0f), this.f32837v, this.f32835t, true);
            canvas.drawPath(this.f32835t, this.f32824i);
        }
    }

    /* renamed from: a */
    public void m1928a() {
        int i = this.f32823h;
        int i2 = f32816a;
        if (i != i2) {
            this.f32823h = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.f32838w);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENPlayView.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ENPlayView.this.f32833r = 1.0f - valueAnimator.getAnimatedFraction();
                    ENPlayView.this.invalidate();
                }
            });
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    /* renamed from: b */
    public void m1925b() {
        int i = this.f32823h;
        int i2 = f32817b;
        if (i != i2) {
            this.f32823h = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.f32838w);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENPlayView.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ENPlayView.this.f32833r = valueAnimator.getAnimatedFraction();
                    ENPlayView.this.invalidate();
                }
            });
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public int getCurrentState() {
        return this.f32823h;
    }

    public void setDuration(int i) {
        this.f32838w = i;
    }

    /* renamed from: a */
    private int m1927a(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }
}
