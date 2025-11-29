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
import com.shuyu.gsyvideoplayer.R;

/* loaded from: classes2.dex */
public class ENPlayView extends View {
    public static int E0 = 0;
    public static int F0 = 1;
    public static int G0 = -1;
    public static int H0 = -328966;
    public static int I0 = 4;
    public static int J0 = 4;
    public static int K0 = 1200;
    private Path A0;
    private PathMeasure B0;
    private float C0;
    private int D0;
    private int o0;
    private Paint p0;
    private Paint q0;
    private int r0;
    private int s0;
    private int t0;
    private int u0;
    private int v0;
    private RectF w0;
    private RectF x0;
    private float y0;
    private Path z0;

    /* loaded from: classes2.dex */
    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.y0 = 1.0f - valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    /* loaded from: classes2.dex */
    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.y0 = valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    public ENPlayView(Context context) {
        super(context);
        this.o0 = F0;
        this.y0 = 1.0f;
    }

    public void b() {
        int i = this.o0;
        int i2 = E0;
        if (i != i2) {
            this.o0 = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.D0);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new a());
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public int getCurrentState() {
        return this.o0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.t0, this.u0, this.r0 / 2, this.q0);
        float f = this.y0;
        if (f < 0.0f) {
            int i = this.t0;
            int i2 = this.v0;
            int i3 = this.u0;
            canvas.drawLine(i + i2, (i3 - (i2 * 1.6f)) + (i2 * 10 * f), i + i2, i3 + (i2 * 1.6f) + (i2 * 10 * f), this.p0);
            int i4 = this.t0;
            int i5 = this.v0;
            int i6 = this.u0;
            canvas.drawLine(i4 - i5, i6 - (i5 * 1.6f), i4 - i5, i6 + (i5 * 1.6f), this.p0);
            canvas.drawArc(this.x0, -105.0f, 360.0f, false, this.p0);
        } else if (f <= 0.3d) {
            int i7 = this.t0;
            int i8 = this.v0;
            int i9 = this.u0;
            canvas.drawLine(i7 + i8, (i9 - (i8 * 1.6f)) + (((i8 * 3.2f) / 0.3f) * f), i7 + i8, i9 + (i8 * 1.6f), this.p0);
            int i10 = this.t0;
            int i11 = this.v0;
            int i12 = this.u0;
            canvas.drawLine(i10 - i11, i12 - (i11 * 1.6f), i10 - i11, i12 + (i11 * 1.6f), this.p0);
            float f2 = this.y0;
            if (f2 != 0.0f) {
                canvas.drawArc(this.w0, 0.0f, f2 * 600.0f, false, this.p0);
            }
            RectF rectF = this.x0;
            float f3 = this.y0;
            canvas.drawArc(rectF, (f3 * 360.0f) - 105.0f, (1.0f - f3) * 360.0f, false, this.p0);
        } else if (f <= 0.6d) {
            canvas.drawArc(this.w0, (f - 0.3f) * 600.0f, 180.0f - ((f - 0.3f) * 600.0f), false, this.p0);
            this.A0.reset();
            PathMeasure pathMeasure = this.B0;
            float f4 = this.C0;
            pathMeasure.getSegment(0.02f * f4, (0.38f * f4) + (((f4 * 0.42f) / 0.3f) * (this.y0 - 0.3f)), this.A0, true);
            canvas.drawPath(this.A0, this.p0);
            RectF rectF2 = this.x0;
            float f5 = this.y0;
            canvas.drawArc(rectF2, (f5 * 360.0f) - 105.0f, (1.0f - f5) * 360.0f, false, this.p0);
        } else if (f <= 0.8d) {
            this.A0.reset();
            PathMeasure pathMeasure2 = this.B0;
            float f6 = this.C0;
            float f7 = this.y0;
            pathMeasure2.getSegment((0.02f * f6) + (((f6 * 0.2f) / 0.2f) * (f7 - 0.6f)), (0.8f * f6) + (((f6 * 0.2f) / 0.2f) * (f7 - 0.6f)), this.A0, true);
            canvas.drawPath(this.A0, this.p0);
            RectF rectF3 = this.x0;
            float f8 = this.y0;
            canvas.drawArc(rectF3, (f8 * 360.0f) - 105.0f, (1.0f - f8) * 360.0f, false, this.p0);
        } else {
            this.A0.reset();
            this.B0.getSegment(this.v0 * 10 * (this.y0 - 1.0f), this.C0, this.A0, true);
            canvas.drawPath(this.A0, this.p0);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r0 = (i * 9) / 10;
        this.s0 = (i2 * 9) / 10;
        this.v0 = this.r0 / a(4);
        this.t0 = i / 2;
        this.u0 = i2 / 2;
        int i5 = this.t0;
        int i6 = this.v0;
        int i7 = this.u0;
        this.w0 = new RectF(i5 - i6, i7 + (i6 * 0.6f), i5 + i6, i7 + (i6 * 2.6f));
        int i8 = this.t0;
        int i9 = this.r0;
        int i10 = this.u0;
        int i11 = this.s0;
        this.x0 = new RectF(i8 - (i9 / 2), i10 - (i11 / 2), i8 + (i9 / 2), i10 + (i11 / 2));
        Path path = this.z0;
        int i12 = this.t0;
        int i13 = this.v0;
        path.moveTo(i12 - i13, this.u0 + (i13 * 1.8f));
        Path path2 = this.z0;
        int i14 = this.t0;
        int i15 = this.v0;
        path2.lineTo(i14 - i15, this.u0 - (i15 * 1.8f));
        this.z0.lineTo(this.t0 + this.v0, this.u0);
        this.z0.close();
        this.B0.setPath(this.z0, false);
        this.C0 = this.B0.getLength();
    }

    public void setDuration(int i) {
        this.D0 = i;
    }

    public void a() {
        int i = this.o0;
        int i2 = F0;
        if (i != i2) {
            this.o0 = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.D0);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new b());
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0 = F0;
        this.y0 = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.play);
        int color = obtainStyledAttributes.getColor(R.styleable.play_play_line_color, G0);
        int color2 = obtainStyledAttributes.getColor(R.styleable.play_play_bg_line_color, H0);
        int integer = obtainStyledAttributes.getInteger(R.styleable.play_play_line_width, a(I0));
        int integer2 = obtainStyledAttributes.getInteger(R.styleable.play_play_bg_line_width, a(J0));
        obtainStyledAttributes.recycle();
        setLayerType(1, null);
        this.p0 = new Paint(1);
        this.p0.setStyle(Paint.Style.STROKE);
        this.p0.setStrokeCap(Paint.Cap.ROUND);
        this.p0.setColor(color);
        this.p0.setStrokeWidth(integer);
        this.p0.setPathEffect(new CornerPathEffect(1.0f));
        this.q0 = new Paint(1);
        this.q0.setStyle(Paint.Style.STROKE);
        this.q0.setStrokeCap(Paint.Cap.ROUND);
        this.q0.setColor(color2);
        this.q0.setStrokeWidth(integer2);
        this.z0 = new Path();
        this.A0 = new Path();
        this.B0 = new PathMeasure();
        this.D0 = K0;
    }

    private int a(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }
}
