package cd;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: cd.̗̗̗̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22839 extends Drawable {

    /* renamed from: ̗̖̖̖̖̖̖  reason: not valid java name and contains not printable characters */
    public static final int f69299 = 0;

    /* renamed from: ̗̖̖̙̙̖̙  reason: not valid java name and contains not printable characters */
    public static final int f69300 = 3;

    /* renamed from: ̗̖̙̙̖̙̖  reason: not valid java name and contains not printable characters */
    public static final int f69301 = 2;

    /* renamed from: ̗̙̖̖̙̗̖  reason: not valid java name and contains not printable characters */
    public static final int f69302 = 1;

    /* renamed from: ̗̙̙̙̙̗̖  reason: not valid java name and contains not printable characters */
    private static final float f69303 = (float) Math.toRadians(45.0d);
    private final int mSize;

    /* renamed from: ̗̖̖̖̙̖̗  reason: not valid java name and contains not printable characters */
    private float f69305;

    /* renamed from: ̗̖̖̖̙̗̗  reason: not valid java name and contains not printable characters */
    private float f69306;

    /* renamed from: ̗̖̙̖̖̗̙  reason: not valid java name and contains not printable characters */
    private boolean f69308;

    /* renamed from: ̗̖̙̙̖̗̙  reason: not valid java name and contains not printable characters */
    private float f69309;

    /* renamed from: ̗̖̙̙̙̙̖  reason: not valid java name and contains not printable characters */
    private float f69310;

    /* renamed from: ̗̙̖̙̖̗̗  reason: not valid java name and contains not printable characters */
    private float f69312;

    /* renamed from: ̗̙̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    private float f69313;
    private final Paint mPaint = new Paint();

    /* renamed from: ̖̙̙̗̗̖  reason: not valid java name and contains not printable characters */
    private final Path f69304 = new Path();

    /* renamed from: ̗̖̖̙̙̖̗  reason: not valid java name and contains not printable characters */
    private boolean f69307 = false;

    /* renamed from: ̗̙̖̖̖̙̗  reason: not valid java name and contains not printable characters */
    private int f69311 = 2;

    /* renamed from: ̗ */
    private static float m68951(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C22839(Context context) {
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeJoin(Paint.Join.MITER);
        this.mPaint.setStrokeCap(Paint.Cap.BUTT);
        this.mPaint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, C22830.DrawerArrowToggle, C22897.drawerArrowStyle, C22831.Base_Widget_AppCompat_DrawerArrowToggle);
        setColor(obtainStyledAttributes.getColor(C22830.DrawerArrowToggle_color, 0));
        m68953(obtainStyledAttributes.getDimension(C22830.DrawerArrowToggle_thickness, 0.0f));
        m73283(obtainStyledAttributes.getBoolean(C22830.DrawerArrowToggle_spinBars, true));
        m68954(Math.round(obtainStyledAttributes.getDimension(C22830.DrawerArrowToggle_gapBetweenBars, 0.0f)));
        this.mSize = obtainStyledAttributes.getDimensionPixelSize(C22830.DrawerArrowToggle_drawableSize, 0);
        this.f69310 = Math.round(obtainStyledAttributes.getDimension(C22830.DrawerArrowToggle_barLength, 0.0f));
        this.f69306 = Math.round(obtainStyledAttributes.getDimension(C22830.DrawerArrowToggle_arrowHeadLength, 0.0f));
        this.f69312 = obtainStyledAttributes.getDimension(C22830.DrawerArrowToggle_arrowShaftLength, 0.0f);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ̖̙ */
    public void m68952(float f) {
        if (this.f69306 != f) {
            this.f69306 = f;
            invalidateSelf();
        }
    }

    /* renamed from: ̖̗̖̖̗  reason: not valid java name and contains not printable characters */
    public float m73278() {
        return this.f69306;
    }

    /* renamed from: ̙̗ */
    public void m68949(float f) {
        if (this.f69312 != f) {
            this.f69312 = f;
            invalidateSelf();
        }
    }

    /* renamed from: ̖̖̗̙̖  reason: not valid java name and contains not printable characters */
    public float m73277() {
        return this.f69312;
    }

    /* renamed from: ̖̗̙̖̗  reason: not valid java name and contains not printable characters */
    public float m73280() {
        return this.f69310;
    }

    /* renamed from: ̙̖ */
    public void m68950(float f) {
        if (this.f69310 != f) {
            this.f69310 = f;
            invalidateSelf();
        }
    }

    public void setColor(@AbstractC22390 int i) {
        if (i != this.mPaint.getColor()) {
            this.mPaint.setColor(i);
            invalidateSelf();
        }
    }

    @AbstractC22390
    public int getColor() {
        return this.mPaint.getColor();
    }

    /* renamed from: ̖̗ */
    public void m68953(float f) {
        if (this.mPaint.getStrokeWidth() != f) {
            this.mPaint.setStrokeWidth(f);
            double d = f / 2.0f;
            double cos = Math.cos(f69303);
            Double.isNaN(d);
            this.f69305 = (float) (d * cos);
            invalidateSelf();
        }
    }

    /* renamed from: ̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    public float m73281() {
        return this.mPaint.getStrokeWidth();
    }

    /* renamed from: ̖̗̙̖̖  reason: not valid java name and contains not printable characters */
    public float m73279() {
        return this.f69313;
    }

    /* renamed from: ̖̖ */
    public void m68954(float f) {
        if (f != this.f69313) {
            this.f69313 = f;
            invalidateSelf();
        }
    }

    public void setDirection(int i) {
        if (i != this.f69311) {
            this.f69311 = i;
            invalidateSelf();
        }
    }

    /* renamed from: ̙̙̗̗̖  reason: not valid java name and contains not printable characters */
    public boolean m73284() {
        return this.f69308;
    }

    /* renamed from: ̙̙̖  reason: not valid java name and contains not printable characters */
    public void m73283(boolean z) {
        if (this.f69308 != z) {
            this.f69308 = z;
            invalidateSelf();
        }
    }

    public int getDirection() {
        return this.f69311;
    }

    /* renamed from: ̙̖̗  reason: not valid java name and contains not printable characters */
    public void m73282(boolean z) {
        if (this.f69307 != z) {
            this.f69307 = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        Rect bounds = getBounds();
        int i = this.f69311;
        boolean z = false;
        if (i != 3) {
            switch (i) {
                case 0:
                    break;
                case 1:
                    z = true;
                    break;
                default:
                    if (DrawableCompat.getLayoutDirection(this) == 1) {
                        z = true;
                        break;
                    }
                    break;
            }
        } else if (DrawableCompat.getLayoutDirection(this) == 0) {
            z = true;
        }
        float f2 = this.f69306;
        float f3 = m68951(this.f69310, (float) Math.sqrt(f2 * f2 * 2.0f), this.f69309);
        float f4 = m68951(this.f69310, this.f69312, this.f69309);
        float round = Math.round(m68951(0.0f, this.f69305, this.f69309));
        float f5 = m68951(0.0f, f69303, this.f69309);
        float f6 = m68951(z ? 0.0f : -180.0f, z ? 180.0f : 0.0f, this.f69309);
        double d = f3;
        double d2 = f5;
        double cos = Math.cos(d2);
        Double.isNaN(d);
        float round2 = (float) Math.round(cos * d);
        double sin = Math.sin(d2);
        Double.isNaN(d);
        float round3 = (float) Math.round(d * sin);
        this.f69304.rewind();
        float f7 = m68951(this.f69313 + this.mPaint.getStrokeWidth(), -this.f69305, this.f69309);
        float f8 = (-f4) / 2.0f;
        this.f69304.moveTo(f8 + round, 0.0f);
        this.f69304.rLineTo(f4 - (round * 2.0f), 0.0f);
        this.f69304.moveTo(f8, f7);
        this.f69304.rLineTo(round2, round3);
        this.f69304.moveTo(f8, -f7);
        this.f69304.rLineTo(round2, -round3);
        this.f69304.close();
        canvas.save();
        float strokeWidth = this.mPaint.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (height - (2.0f * f))) / 4) * 2) + (strokeWidth * 1.5f) + this.f69313);
        if (this.f69308) {
            canvas.rotate(f6 * (this.f69307 ^ z ? -1 : 1));
        } else if (z) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f69304, this.mPaint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.mPaint.getAlpha()) {
            this.mPaint.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mSize;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mSize;
    }

    @AbstractC22468(m72867 = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION, m72868 = 0.0d)
    public float getProgress() {
        return this.f69309;
    }

    public void setProgress(@AbstractC22468(m72867 = 1.0d, m72868 = 0.0d) float f) {
        if (this.f69309 != f) {
            this.f69309 = f;
            invalidateSelf();
        }
    }

    public final Paint getPaint() {
        return this.mPaint;
    }
}
