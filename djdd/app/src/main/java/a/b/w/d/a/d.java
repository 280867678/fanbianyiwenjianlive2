package a.b.w.d.a;

import a.b.a.k;
import a.b.a.o0;
import a.b.a.q;
import a.b.w.a.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: DrawerArrowDrawable.java */
/* loaded from: classes.dex */
public class d extends Drawable {
    public static final int ARROW_DIRECTION_END = 3;
    public static final int ARROW_DIRECTION_LEFT = 0;
    public static final int ARROW_DIRECTION_RIGHT = 1;
    public static final int ARROW_DIRECTION_START = 2;
    private static final float m = (float) Math.toRadians(45.0d);

    /* renamed from: b  reason: collision with root package name */
    private float f710b;

    /* renamed from: c  reason: collision with root package name */
    private float f711c;

    /* renamed from: d  reason: collision with root package name */
    private float f712d;

    /* renamed from: e  reason: collision with root package name */
    private float f713e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f714f;

    /* renamed from: h  reason: collision with root package name */
    private final int f716h;

    /* renamed from: j  reason: collision with root package name */
    private float f718j;

    /* renamed from: k  reason: collision with root package name */
    private float f719k;

    /* renamed from: a  reason: collision with root package name */
    private final Paint f709a = new Paint();

    /* renamed from: g  reason: collision with root package name */
    private final Path f715g = new Path();

    /* renamed from: i  reason: collision with root package name */
    private boolean f717i = false;
    private int l = 2;

    /* compiled from: DrawerArrowDrawable.java */
    @o0({o0.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface a {
    }

    public d(Context context) {
        this.f709a.setStyle(Paint.Style.STROKE);
        this.f709a.setStrokeJoin(Paint.Join.MITER);
        this.f709a.setStrokeCap(Paint.Cap.BUTT);
        this.f709a.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, a.l.DrawerArrowToggle, a.b.drawerArrowStyle, a.k.Base_Widget_AppCompat_DrawerArrowToggle);
        a(obtainStyledAttributes.getColor(a.l.DrawerArrowToggle_color, 0));
        d(obtainStyledAttributes.getDimension(a.l.DrawerArrowToggle_thickness, CropImageView.DEFAULT_ASPECT_RATIO));
        a(obtainStyledAttributes.getBoolean(a.l.DrawerArrowToggle_spinBars, true));
        e(Math.round(obtainStyledAttributes.getDimension(a.l.DrawerArrowToggle_gapBetweenBars, CropImageView.DEFAULT_ASPECT_RATIO)));
        this.f716h = obtainStyledAttributes.getDimensionPixelSize(a.l.DrawerArrowToggle_drawableSize, 0);
        this.f711c = Math.round(obtainStyledAttributes.getDimension(a.l.DrawerArrowToggle_barLength, CropImageView.DEFAULT_ASPECT_RATIO));
        this.f710b = Math.round(obtainStyledAttributes.getDimension(a.l.DrawerArrowToggle_arrowHeadLength, CropImageView.DEFAULT_ASPECT_RATIO));
        this.f712d = obtainStyledAttributes.getDimension(a.l.DrawerArrowToggle_arrowShaftLength, CropImageView.DEFAULT_ASPECT_RATIO);
        obtainStyledAttributes.recycle();
    }

    private static float a(float f2, float f3, float f4) {
        return f2 + ((f3 - f2) * f4);
    }

    public void a(float f2) {
        if (this.f710b != f2) {
            this.f710b = f2;
            invalidateSelf();
        }
    }

    public void b(float f2) {
        if (this.f712d != f2) {
            this.f712d = f2;
            invalidateSelf();
        }
    }

    public float c() {
        return this.f711c;
    }

    public void d(float f2) {
        if (this.f709a.getStrokeWidth() != f2) {
            this.f709a.setStrokeWidth(f2);
            double d2 = f2 / 2.0f;
            double cos = Math.cos(m);
            Double.isNaN(d2);
            this.f719k = (float) (d2 * cos);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f2;
        Rect bounds = getBounds();
        int i2 = this.l;
        boolean z = false;
        if (i2 != 0 && (i2 == 1 || (i2 == 3 ? android.support.v4.graphics.drawable.a.e(this) == 0 : android.support.v4.graphics.drawable.a.e(this) == 1))) {
            z = true;
        }
        float f3 = this.f710b;
        float a2 = a(this.f711c, (float) Math.sqrt(f3 * f3 * 2.0f), this.f718j);
        float a3 = a(this.f711c, this.f712d, this.f718j);
        float round = Math.round(a(CropImageView.DEFAULT_ASPECT_RATIO, this.f719k, this.f718j));
        float a4 = a(CropImageView.DEFAULT_ASPECT_RATIO, m, this.f718j);
        float a5 = a(z ? CropImageView.DEFAULT_ASPECT_RATIO : -180.0f, z ? 180.0f : CropImageView.DEFAULT_ASPECT_RATIO, this.f718j);
        double d2 = a2;
        double d3 = a4;
        double cos = Math.cos(d3);
        Double.isNaN(d2);
        float round2 = (float) Math.round(cos * d2);
        double sin = Math.sin(d3);
        Double.isNaN(d2);
        float round3 = (float) Math.round(d2 * sin);
        this.f715g.rewind();
        float a6 = a(this.f713e + this.f709a.getStrokeWidth(), -this.f719k, this.f718j);
        float f4 = (-a3) / 2.0f;
        this.f715g.moveTo(f4 + round, CropImageView.DEFAULT_ASPECT_RATIO);
        this.f715g.rLineTo(a3 - (round * 2.0f), CropImageView.DEFAULT_ASPECT_RATIO);
        this.f715g.moveTo(f4, a6);
        this.f715g.rLineTo(round2, round3);
        this.f715g.moveTo(f4, -a6);
        this.f715g.rLineTo(round2, -round3);
        this.f715g.close();
        canvas.save();
        float strokeWidth = this.f709a.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (height - (2.0f * f2))) / 4) * 2) + (strokeWidth * 1.5f) + this.f713e);
        if (this.f714f) {
            canvas.rotate(a5 * (this.f717i ^ z ? -1 : 1));
        } else if (z) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f715g, this.f709a);
        canvas.restore();
    }

    @k
    public int e() {
        return this.f709a.getColor();
    }

    public int f() {
        return this.l;
    }

    public float g() {
        return this.f713e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f716h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f716h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final Paint h() {
        return this.f709a;
    }

    @q(from = 0.0d, to = 1.0d)
    public float i() {
        return this.f718j;
    }

    public boolean j() {
        return this.f714f;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        if (i2 != this.f709a.getAlpha()) {
            this.f709a.setAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f709a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void c(float f2) {
        if (this.f711c != f2) {
            this.f711c = f2;
            invalidateSelf();
        }
    }

    public void e(float f2) {
        if (f2 != this.f713e) {
            this.f713e = f2;
            invalidateSelf();
        }
    }

    public void f(@q(from = 0.0d, to = 1.0d) float f2) {
        if (this.f718j != f2) {
            this.f718j = f2;
            invalidateSelf();
        }
    }

    public float a() {
        return this.f710b;
    }

    public float b() {
        return this.f712d;
    }

    public void a(@k int i2) {
        if (i2 != this.f709a.getColor()) {
            this.f709a.setColor(i2);
            invalidateSelf();
        }
    }

    public void b(int i2) {
        if (i2 != this.l) {
            this.l = i2;
            invalidateSelf();
        }
    }

    public float d() {
        return this.f709a.getStrokeWidth();
    }

    public void a(boolean z) {
        if (this.f714f != z) {
            this.f714f = z;
            invalidateSelf();
        }
    }

    public void b(boolean z) {
        if (this.f717i != z) {
            this.f717i = z;
            invalidateSelf();
        }
    }
}
