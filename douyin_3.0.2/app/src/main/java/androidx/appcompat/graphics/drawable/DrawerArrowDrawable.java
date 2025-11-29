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
import androidx.appcompat.C0060R;
import androidx.core.graphics.drawable.DrawableCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class DrawerArrowDrawable extends Drawable {

    /* renamed from: a */
    public static final int f455a = 0;

    /* renamed from: b */
    public static final int f456b = 1;

    /* renamed from: c */
    public static final int f457c = 2;

    /* renamed from: d */
    public static final int f458d = 3;

    /* renamed from: f */
    private static final float f459f = (float) Math.toRadians(45.0d);

    /* renamed from: g */
    private float f461g;

    /* renamed from: h */
    private float f462h;

    /* renamed from: i */
    private float f463i;

    /* renamed from: j */
    private float f464j;

    /* renamed from: k */
    private boolean f465k;

    /* renamed from: m */
    private final int f467m;

    /* renamed from: o */
    private float f469o;

    /* renamed from: p */
    private float f470p;

    /* renamed from: e */
    private final Paint f460e = new Paint();

    /* renamed from: l */
    private final Path f466l = new Path();

    /* renamed from: n */
    private boolean f468n = false;

    /* renamed from: q */
    private int f471q = 2;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface ArrowDirection {
    }

    /* renamed from: a */
    private static float m38520a(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public DrawerArrowDrawable(Context context) {
        this.f460e.setStyle(Paint.Style.STROKE);
        this.f460e.setStrokeJoin(Paint.Join.MITER);
        this.f460e.setStrokeCap(Paint.Cap.BUTT);
        this.f460e.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, C0060R.styleable.DrawerArrowToggle, C0060R.attr.drawerArrowStyle, C0060R.style.Base_Widget_AppCompat_DrawerArrowToggle);
        m38519a(obtainStyledAttributes.getColor(C0060R.styleable.DrawerArrowToggle_color, 0));
        m38510d(obtainStyledAttributes.getDimension(C0060R.styleable.DrawerArrowToggle_thickness, 0.0f));
        m38518a(obtainStyledAttributes.getBoolean(C0060R.styleable.DrawerArrowToggle_spinBars, true));
        m38508e(Math.round(obtainStyledAttributes.getDimension(C0060R.styleable.DrawerArrowToggle_gapBetweenBars, 0.0f)));
        this.f467m = obtainStyledAttributes.getDimensionPixelSize(C0060R.styleable.DrawerArrowToggle_drawableSize, 0);
        this.f462h = Math.round(obtainStyledAttributes.getDimension(C0060R.styleable.DrawerArrowToggle_barLength, 0.0f));
        this.f461g = Math.round(obtainStyledAttributes.getDimension(C0060R.styleable.DrawerArrowToggle_arrowHeadLength, 0.0f));
        this.f463i = obtainStyledAttributes.getDimension(C0060R.styleable.DrawerArrowToggle_arrowShaftLength, 0.0f);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public void m38521a(float f) {
        if (this.f461g != f) {
            this.f461g = f;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public float m38522a() {
        return this.f461g;
    }

    /* renamed from: b */
    public void m38516b(float f) {
        if (this.f463i != f) {
            this.f463i = f;
            invalidateSelf();
        }
    }

    /* renamed from: b */
    public float m38517b() {
        return this.f463i;
    }

    /* renamed from: c */
    public float m38513c() {
        return this.f462h;
    }

    /* renamed from: c */
    public void m38512c(float f) {
        if (this.f462h != f) {
            this.f462h = f;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public void m38519a(@ColorInt int i) {
        if (i != this.f460e.getColor()) {
            this.f460e.setColor(i);
            invalidateSelf();
        }
    }

    @ColorInt
    /* renamed from: d */
    public int m38511d() {
        return this.f460e.getColor();
    }

    /* renamed from: d */
    public void m38510d(float f) {
        if (this.f460e.getStrokeWidth() != f) {
            this.f460e.setStrokeWidth(f);
            this.f470p = (float) ((f / 2.0f) * Math.cos(f459f));
            invalidateSelf();
        }
    }

    /* renamed from: e */
    public float m38509e() {
        return this.f460e.getStrokeWidth();
    }

    /* renamed from: f */
    public float m38507f() {
        return this.f464j;
    }

    /* renamed from: e */
    public void m38508e(float f) {
        if (f != this.f464j) {
            this.f464j = f;
            invalidateSelf();
        }
    }

    /* renamed from: b */
    public void m38515b(int i) {
        if (i != this.f471q) {
            this.f471q = i;
            invalidateSelf();
        }
    }

    /* renamed from: g */
    public boolean m38505g() {
        return this.f465k;
    }

    /* renamed from: a */
    public void m38518a(boolean z) {
        if (this.f465k != z) {
            this.f465k = z;
            invalidateSelf();
        }
    }

    /* renamed from: h */
    public int m38504h() {
        return this.f471q;
    }

    /* renamed from: b */
    public void m38514b(boolean z) {
        if (this.f468n != z) {
            this.f468n = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        Rect bounds = getBounds();
        int i = this.f471q;
        boolean z = false;
        if (i != 3) {
            switch (i) {
                case 0:
                    break;
                case 1:
                    z = true;
                    break;
                default:
                    if (DrawableCompat.m35675i(this) == 1) {
                        z = true;
                        break;
                    }
                    break;
            }
        } else if (DrawableCompat.m35675i(this) == 0) {
            z = true;
        }
        float f2 = this.f461g;
        float a = m38520a(this.f462h, (float) Math.sqrt(f2 * f2 * 2.0f), this.f469o);
        float a2 = m38520a(this.f462h, this.f463i, this.f469o);
        float round = Math.round(m38520a(0.0f, this.f470p, this.f469o));
        float a3 = m38520a(0.0f, f459f, this.f469o);
        float a4 = m38520a(z ? 0.0f : -180.0f, z ? 180.0f : 0.0f, this.f469o);
        double d = a;
        double d2 = a3;
        float round2 = (float) Math.round(Math.cos(d2) * d);
        float round3 = (float) Math.round(d * Math.sin(d2));
        this.f466l.rewind();
        float a5 = m38520a(this.f464j + this.f460e.getStrokeWidth(), -this.f470p, this.f469o);
        float f3 = (-a2) / 2.0f;
        this.f466l.moveTo(f3 + round, 0.0f);
        this.f466l.rLineTo(a2 - (round * 2.0f), 0.0f);
        this.f466l.moveTo(f3, a5);
        this.f466l.rLineTo(round2, round3);
        this.f466l.moveTo(f3, -a5);
        this.f466l.rLineTo(round2, -round3);
        this.f466l.close();
        canvas.save();
        float strokeWidth = this.f460e.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (height - (2.0f * f))) / 4) * 2) + (strokeWidth * 1.5f) + this.f464j);
        if (this.f465k) {
            canvas.rotate(a4 * (this.f468n ^ z ? -1 : 1));
        } else if (z) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f466l, this.f460e);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f460e.getAlpha()) {
            this.f460e.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f460e.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f467m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f467m;
    }

    @FloatRange(from = 0.0d, m38906to = 1.0d)
    /* renamed from: i */
    public float m38503i() {
        return this.f469o;
    }

    /* renamed from: f */
    public void m38506f(@FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        if (this.f469o != f) {
            this.f469o = f;
            invalidateSelf();
        }
    }

    /* renamed from: j */
    public final Paint m38502j() {
        return this.f460e;
    }
}
