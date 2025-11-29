package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.core.graphics.drawable.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class DrawerArrowDrawable extends Drawable {
    public static final int m = 0;
    public static final int n = 1;
    public static final int o = 2;
    public static final int p = 3;
    private static final float q = (float) Math.toRadians(45.0d);

    /* renamed from: b  reason: collision with root package name */
    private float f150b;

    /* renamed from: c  reason: collision with root package name */
    private float f151c;

    /* renamed from: d  reason: collision with root package name */
    private float f152d;
    private float e;
    private boolean f;
    private final int h;
    private float j;
    private float k;

    /* renamed from: a  reason: collision with root package name */
    private final Paint f149a = new Paint();
    private final Path g = new Path();
    private boolean i = false;
    private int l = 2;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface ArrowDirection {
    }

    public DrawerArrowDrawable(Context context) {
        this.f149a.setStyle(Paint.Style.STROKE);
        this.f149a.setStrokeJoin(Paint.Join.MITER);
        this.f149a.setStrokeCap(Paint.Cap.BUTT);
        this.f149a.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, R.styleable.DrawerArrowToggle, R.attr.drawerArrowStyle, R.style.Base_Widget_AppCompat_DrawerArrowToggle);
        a(obtainStyledAttributes.getColor(R.styleable.DrawerArrowToggle_color, 0));
        d(obtainStyledAttributes.getDimension(R.styleable.DrawerArrowToggle_thickness, 0.0f));
        a(obtainStyledAttributes.getBoolean(R.styleable.DrawerArrowToggle_spinBars, true));
        e(Math.round(obtainStyledAttributes.getDimension(R.styleable.DrawerArrowToggle_gapBetweenBars, 0.0f)));
        this.h = obtainStyledAttributes.getDimensionPixelSize(R.styleable.DrawerArrowToggle_drawableSize, 0);
        this.f151c = Math.round(obtainStyledAttributes.getDimension(R.styleable.DrawerArrowToggle_barLength, 0.0f));
        this.f150b = Math.round(obtainStyledAttributes.getDimension(R.styleable.DrawerArrowToggle_arrowHeadLength, 0.0f));
        this.f152d = obtainStyledAttributes.getDimension(R.styleable.DrawerArrowToggle_arrowShaftLength, 0.0f);
        obtainStyledAttributes.recycle();
    }

    private static float a(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    public void a(float f) {
        if (this.f150b != f) {
            this.f150b = f;
            invalidateSelf();
        }
    }

    public void b(float f) {
        if (this.f152d != f) {
            this.f152d = f;
            invalidateSelf();
        }
    }

    public float c() {
        return this.f151c;
    }

    public void d(float f) {
        if (this.f149a.getStrokeWidth() != f) {
            this.f149a.setStrokeWidth(f);
            this.k = (float) ((f / 2.0f) * Math.cos(q));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        Rect bounds = getBounds();
        int i = this.l;
        boolean z = false;
        if (i != 0 && (i == 1 || (i == 3 ? a.e(this) == 0 : a.e(this) == 1))) {
            z = true;
        }
        float f2 = this.f150b;
        float a2 = a(this.f151c, (float) Math.sqrt(f2 * f2 * 2.0f), this.j);
        float a3 = a(this.f151c, this.f152d, this.j);
        float round = Math.round(a(0.0f, this.k, this.j));
        float a4 = a(0.0f, q, this.j);
        float a5 = a(z ? 0.0f : -180.0f, z ? 180.0f : 0.0f, this.j);
        double d2 = a2;
        double d3 = a4;
        float round2 = (float) Math.round(Math.cos(d3) * d2);
        float round3 = (float) Math.round(d2 * Math.sin(d3));
        this.g.rewind();
        float a6 = a(this.e + this.f149a.getStrokeWidth(), -this.k, this.j);
        float f3 = (-a3) / 2.0f;
        this.g.moveTo(f3 + round, 0.0f);
        this.g.rLineTo(a3 - (round * 2.0f), 0.0f);
        this.g.moveTo(f3, a6);
        this.g.rLineTo(round2, round3);
        this.g.moveTo(f3, -a6);
        this.g.rLineTo(round2, -round3);
        this.g.close();
        canvas.save();
        float strokeWidth = this.f149a.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (height - (2.0f * f))) / 4) * 2) + (strokeWidth * 1.5f) + this.e);
        if (this.f) {
            canvas.rotate(a5 * (this.i ^ z ? -1 : 1));
        } else if (z) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.g, this.f149a);
        canvas.restore();
    }

    @ColorInt
    public int e() {
        return this.f149a.getColor();
    }

    public int f() {
        return this.l;
    }

    public float g() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final Paint h() {
        return this.f149a;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float i() {
        return this.j;
    }

    public boolean j() {
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f149a.getAlpha()) {
            this.f149a.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f149a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void c(float f) {
        if (this.f151c != f) {
            this.f151c = f;
            invalidateSelf();
        }
    }

    public void e(float f) {
        if (f != this.e) {
            this.e = f;
            invalidateSelf();
        }
    }

    public void f(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (this.j != f) {
            this.j = f;
            invalidateSelf();
        }
    }

    public float a() {
        return this.f150b;
    }

    public float b() {
        return this.f152d;
    }

    public void a(@ColorInt int i) {
        if (i != this.f149a.getColor()) {
            this.f149a.setColor(i);
            invalidateSelf();
        }
    }

    public void b(int i) {
        if (i != this.l) {
            this.l = i;
            invalidateSelf();
        }
    }

    public float d() {
        return this.f149a.getStrokeWidth();
    }

    public void a(boolean z) {
        if (this.f != z) {
            this.f = z;
            invalidateSelf();
        }
    }

    public void b(boolean z) {
        if (this.i != z) {
            this.i = z;
            invalidateSelf();
        }
    }
}
