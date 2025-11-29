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
    public static final int f454a = 0;

    /* renamed from: b */
    public static final int f455b = 1;

    /* renamed from: c */
    public static final int f456c = 2;

    /* renamed from: d */
    public static final int f457d = 3;

    /* renamed from: f */
    private static final float f458f = (float) Math.toRadians(45.0d);

    /* renamed from: g */
    private float f460g;

    /* renamed from: h */
    private float f461h;

    /* renamed from: i */
    private float f462i;

    /* renamed from: j */
    private float f463j;

    /* renamed from: k */
    private boolean f464k;

    /* renamed from: m */
    private final int f466m;

    /* renamed from: o */
    private float f468o;

    /* renamed from: p */
    private float f469p;

    /* renamed from: e */
    private final Paint f459e = new Paint();

    /* renamed from: l */
    private final Path f465l = new Path();

    /* renamed from: n */
    private boolean f467n = false;

    /* renamed from: q */
    private int f470q = 2;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface ArrowDirection {
    }

    /* renamed from: a */
    private static float m43444a(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public DrawerArrowDrawable(Context context) {
        this.f459e.setStyle(Paint.Style.STROKE);
        this.f459e.setStrokeJoin(Paint.Join.MITER);
        this.f459e.setStrokeCap(Paint.Cap.BUTT);
        this.f459e.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, C0060R.styleable.DrawerArrowToggle, C0060R.attr.drawerArrowStyle, C0060R.style.Base_Widget_AppCompat_DrawerArrowToggle);
        m43443a(obtainStyledAttributes.getColor(C0060R.styleable.DrawerArrowToggle_color, 0));
        m43434d(obtainStyledAttributes.getDimension(C0060R.styleable.DrawerArrowToggle_thickness, 0.0f));
        m43442a(obtainStyledAttributes.getBoolean(C0060R.styleable.DrawerArrowToggle_spinBars, true));
        m43432e(Math.round(obtainStyledAttributes.getDimension(C0060R.styleable.DrawerArrowToggle_gapBetweenBars, 0.0f)));
        this.f466m = obtainStyledAttributes.getDimensionPixelSize(C0060R.styleable.DrawerArrowToggle_drawableSize, 0);
        this.f461h = Math.round(obtainStyledAttributes.getDimension(C0060R.styleable.DrawerArrowToggle_barLength, 0.0f));
        this.f460g = Math.round(obtainStyledAttributes.getDimension(C0060R.styleable.DrawerArrowToggle_arrowHeadLength, 0.0f));
        this.f462i = obtainStyledAttributes.getDimension(C0060R.styleable.DrawerArrowToggle_arrowShaftLength, 0.0f);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public void m43445a(float f) {
        if (this.f460g != f) {
            this.f460g = f;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public float m43446a() {
        return this.f460g;
    }

    /* renamed from: b */
    public void m43440b(float f) {
        if (this.f462i != f) {
            this.f462i = f;
            invalidateSelf();
        }
    }

    /* renamed from: b */
    public float m43441b() {
        return this.f462i;
    }

    /* renamed from: c */
    public float m43437c() {
        return this.f461h;
    }

    /* renamed from: c */
    public void m43436c(float f) {
        if (this.f461h != f) {
            this.f461h = f;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public void m43443a(@ColorInt int i) {
        if (i != this.f459e.getColor()) {
            this.f459e.setColor(i);
            invalidateSelf();
        }
    }

    @ColorInt
    /* renamed from: d */
    public int m43435d() {
        return this.f459e.getColor();
    }

    /* renamed from: d */
    public void m43434d(float f) {
        if (this.f459e.getStrokeWidth() != f) {
            this.f459e.setStrokeWidth(f);
            this.f469p = (float) ((f / 2.0f) * Math.cos(f458f));
            invalidateSelf();
        }
    }

    /* renamed from: e */
    public float m43433e() {
        return this.f459e.getStrokeWidth();
    }

    /* renamed from: f */
    public float m43431f() {
        return this.f463j;
    }

    /* renamed from: e */
    public void m43432e(float f) {
        if (f != this.f463j) {
            this.f463j = f;
            invalidateSelf();
        }
    }

    /* renamed from: b */
    public void m43439b(int i) {
        if (i != this.f470q) {
            this.f470q = i;
            invalidateSelf();
        }
    }

    /* renamed from: g */
    public boolean m43429g() {
        return this.f464k;
    }

    /* renamed from: a */
    public void m43442a(boolean z) {
        if (this.f464k != z) {
            this.f464k = z;
            invalidateSelf();
        }
    }

    /* renamed from: h */
    public int m43428h() {
        return this.f470q;
    }

    /* renamed from: b */
    public void m43438b(boolean z) {
        if (this.f467n != z) {
            this.f467n = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        Rect bounds = getBounds();
        int i = this.f470q;
        boolean z = false;
        if (i != 3) {
            switch (i) {
                case 0:
                    break;
                case 1:
                    z = true;
                    break;
                default:
                    if (DrawableCompat.m39474i(this) == 1) {
                        z = true;
                        break;
                    }
                    break;
            }
        } else if (DrawableCompat.m39474i(this) == 0) {
            z = true;
        }
        float f2 = this.f460g;
        float a = m43444a(this.f461h, (float) Math.sqrt(f2 * f2 * 2.0f), this.f468o);
        float a2 = m43444a(this.f461h, this.f462i, this.f468o);
        float round = Math.round(m43444a(0.0f, this.f469p, this.f468o));
        float a3 = m43444a(0.0f, f458f, this.f468o);
        float a4 = m43444a(z ? 0.0f : -180.0f, z ? 180.0f : 0.0f, this.f468o);
        double d = a;
        double d2 = a3;
        float round2 = (float) Math.round(Math.cos(d2) * d);
        float round3 = (float) Math.round(d * Math.sin(d2));
        this.f465l.rewind();
        float a5 = m43444a(this.f463j + this.f459e.getStrokeWidth(), -this.f469p, this.f468o);
        float f3 = (-a2) / 2.0f;
        this.f465l.moveTo(f3 + round, 0.0f);
        this.f465l.rLineTo(a2 - (round * 2.0f), 0.0f);
        this.f465l.moveTo(f3, a5);
        this.f465l.rLineTo(round2, round3);
        this.f465l.moveTo(f3, -a5);
        this.f465l.rLineTo(round2, -round3);
        this.f465l.close();
        canvas.save();
        float strokeWidth = this.f459e.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (height - (2.0f * f))) / 4) * 2) + (strokeWidth * 1.5f) + this.f463j);
        if (this.f464k) {
            canvas.rotate(a4 * (this.f467n ^ z ? -1 : 1));
        } else if (z) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f465l, this.f459e);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f459e.getAlpha()) {
            this.f459e.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f459e.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f466m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f466m;
    }

    @FloatRange(from = 0.0d, m43839to = 1.0d)
    /* renamed from: i */
    public float m43427i() {
        return this.f468o;
    }

    /* renamed from: f */
    public void m43430f(@FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        if (this.f468o != f) {
            this.f468o = f;
            invalidateSelf();
        }
    }

    /* renamed from: j */
    public final Paint m43426j() {
        return this.f459e;
    }
}
