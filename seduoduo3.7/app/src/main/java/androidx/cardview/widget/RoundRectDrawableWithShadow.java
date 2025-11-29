package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.cardview.C0187R;

/* loaded from: classes.dex */
public class RoundRectDrawableWithShadow extends Drawable {

    /* renamed from: a */
    public static final double f1504a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: b */
    public static RoundRectHelper f1505b;

    /* renamed from: c */
    public final int f1506c;

    /* renamed from: h */
    public float f1511h;

    /* renamed from: i */
    public Path f1512i;

    /* renamed from: j */
    public float f1513j;

    /* renamed from: k */
    public float f1514k;

    /* renamed from: l */
    public float f1515l;

    /* renamed from: m */
    public ColorStateList f1516m;

    /* renamed from: o */
    public final int f1518o;

    /* renamed from: p */
    public final int f1519p;

    /* renamed from: n */
    public boolean f1517n = true;

    /* renamed from: q */
    public boolean f1520q = true;

    /* renamed from: r */
    public boolean f1521r = false;

    /* renamed from: d */
    public Paint f1507d = new Paint(5);

    /* renamed from: e */
    public Paint f1508e = new Paint(5);

    /* renamed from: g */
    public final RectF f1510g = new RectF();

    /* renamed from: f */
    public Paint f1509f = new Paint(this.f1508e);

    /* loaded from: classes.dex */
    interface RoundRectHelper {
        /* renamed from: a */
        void mo41487a(Canvas canvas, RectF rectF, float f, Paint paint);
    }

    public RoundRectDrawableWithShadow(Resources resources, ColorStateList colorStateList, float f, float f2, float f3) {
        this.f1518o = resources.getColor(C0187R.C0188color.cardview_shadow_start_color);
        this.f1519p = resources.getColor(C0187R.C0188color.cardview_shadow_end_color);
        this.f1506c = resources.getDimensionPixelSize(C0187R.dimen.cardview_compat_inset_shadow);
        m41503a(colorStateList);
        this.f1508e.setStyle(Paint.Style.FILL);
        this.f1511h = (int) (f + 0.5f);
        this.f1509f.setAntiAlias(false);
        m41505a(f2, f3);
    }

    /* renamed from: b */
    public static float m41497b(float f, float f2, boolean z) {
        return z ? (float) ((f * 1.5f) + ((1.0d - f1504a) * f2)) : f * 1.5f;
    }

    /* renamed from: a */
    public final void m41503a(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f1516m = colorStateList;
        this.f1507d.setColor(this.f1516m.getColorForState(getState(), this.f1516m.getDefaultColor()));
    }

    /* renamed from: c */
    public float m41494c() {
        return this.f1511h;
    }

    /* renamed from: d */
    public final int m41491d(float f) {
        int i = (int) (f + 0.5f);
        return i % 2 == 1 ? i - 1 : i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f1517n) {
            m41501a(getBounds());
            this.f1517n = false;
        }
        canvas.translate(0.0f, this.f1515l / 2.0f);
        m41502a(canvas);
        canvas.translate(0.0f, (-this.f1515l) / 2.0f);
        f1505b.mo41487a(canvas, this.f1510g, this.f1511h, this.f1507d);
    }

    /* renamed from: e */
    public float m41490e() {
        float f = this.f1513j;
        return (Math.max(f, this.f1511h + this.f1506c + ((f * 1.5f) / 2.0f)) * 2.0f) + (((this.f1513j * 1.5f) + this.f1506c) * 2.0f);
    }

    /* renamed from: f */
    public float m41489f() {
        float f = this.f1513j;
        return (Math.max(f, this.f1511h + this.f1506c + (f / 2.0f)) * 2.0f) + ((this.f1513j + this.f1506c) * 2.0f);
    }

    /* renamed from: g */
    public float m41488g() {
        return this.f1515l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(m41497b(this.f1513j, this.f1511h, this.f1520q));
        int ceil2 = (int) Math.ceil(m41504a(this.f1513j, this.f1511h, this.f1520q));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f1516m;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f1517n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f1516m;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f1507d.getColor() == colorForState) {
            return false;
        }
        this.f1507d.setColor(colorForState);
        this.f1517n = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f1507d.setAlpha(i);
        this.f1508e.setAlpha(i);
        this.f1509f.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1507d.setColorFilter(colorFilter);
    }

    /* renamed from: b */
    public void m41495b(Rect rect) {
        getPadding(rect);
    }

    /* renamed from: c */
    public void m41493c(float f) {
        m41505a(f, this.f1513j);
    }

    /* renamed from: d */
    public float m41492d() {
        return this.f1513j;
    }

    /* renamed from: a */
    public void m41500a(boolean z) {
        this.f1520q = z;
        invalidateSelf();
    }

    /* renamed from: b */
    public void m41498b(float f) {
        m41505a(this.f1515l, f);
    }

    /* renamed from: b */
    public void m41496b(@Nullable ColorStateList colorStateList) {
        m41503a(colorStateList);
        invalidateSelf();
    }

    /* renamed from: a */
    public final void m41505a(float f, float f2) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f + ". Must be >= 0");
        } else if (f2 >= 0.0f) {
            float d = m41491d(f);
            float d2 = m41491d(f2);
            if (d > d2) {
                if (!this.f1521r) {
                    this.f1521r = true;
                }
                d = d2;
            }
            if (this.f1515l != d || this.f1513j != d2) {
                this.f1515l = d;
                this.f1513j = d2;
                this.f1514k = (int) ((d * 1.5f) + this.f1506c + 0.5f);
                this.f1517n = true;
                invalidateSelf();
            }
        } else {
            throw new IllegalArgumentException("Invalid max shadow size " + f2 + ". Must be >= 0");
        }
    }

    /* renamed from: b */
    public ColorStateList m41499b() {
        return this.f1516m;
    }

    /* renamed from: a */
    public static float m41504a(float f, float f2, boolean z) {
        return z ? (float) (f + ((1.0d - f1504a) * f2)) : f;
    }

    /* renamed from: a */
    public void m41506a(float f) {
        if (f >= 0.0f) {
            float f2 = (int) (f + 0.5f);
            if (this.f1511h != f2) {
                this.f1511h = f2;
                this.f1517n = true;
                invalidateSelf();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid radius " + f + ". Must be >= 0");
    }

    /* renamed from: a */
    public final void m41502a(Canvas canvas) {
        float f = this.f1511h;
        float f2 = (-f) - this.f1514k;
        float f3 = f + this.f1506c + (this.f1515l / 2.0f);
        float f4 = f3 * 2.0f;
        boolean z = this.f1510g.width() - f4 > 0.0f;
        boolean z2 = this.f1510g.height() - f4 > 0.0f;
        int save = canvas.save();
        RectF rectF = this.f1510g;
        canvas.translate(rectF.left + f3, rectF.top + f3);
        canvas.drawPath(this.f1512i, this.f1508e);
        if (z) {
            canvas.drawRect(0.0f, f2, this.f1510g.width() - f4, -this.f1511h, this.f1509f);
        }
        canvas.restoreToCount(save);
        int save2 = canvas.save();
        RectF rectF2 = this.f1510g;
        canvas.translate(rectF2.right - f3, rectF2.bottom - f3);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f1512i, this.f1508e);
        if (z) {
            canvas.drawRect(0.0f, f2, this.f1510g.width() - f4, (-this.f1511h) + this.f1514k, this.f1509f);
        }
        canvas.restoreToCount(save2);
        int save3 = canvas.save();
        RectF rectF3 = this.f1510g;
        canvas.translate(rectF3.left + f3, rectF3.bottom - f3);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f1512i, this.f1508e);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.f1510g.height() - f4, -this.f1511h, this.f1509f);
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        RectF rectF4 = this.f1510g;
        canvas.translate(rectF4.right - f3, rectF4.top + f3);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f1512i, this.f1508e);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.f1510g.height() - f4, -this.f1511h, this.f1509f);
        }
        canvas.restoreToCount(save4);
    }

    /* renamed from: a */
    public final void m41507a() {
        float f = this.f1511h;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.f1514k;
        rectF2.inset(-f2, -f2);
        Path path = this.f1512i;
        if (path == null) {
            this.f1512i = new Path();
        } else {
            path.reset();
        }
        this.f1512i.setFillType(Path.FillType.EVEN_ODD);
        this.f1512i.moveTo(-this.f1511h, 0.0f);
        this.f1512i.rLineTo(-this.f1514k, 0.0f);
        this.f1512i.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f1512i.arcTo(rectF, 270.0f, -90.0f, false);
        this.f1512i.close();
        float f3 = this.f1511h;
        float f4 = this.f1514k;
        Paint paint = this.f1508e;
        float f5 = f3 + f4;
        int i = this.f1518o;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f5, new int[]{i, i, this.f1519p}, new float[]{0.0f, f3 / (f3 + f4), 1.0f}, Shader.TileMode.CLAMP));
        Paint paint2 = this.f1509f;
        float f6 = this.f1511h;
        float f7 = this.f1514k;
        int i2 = this.f1518o;
        paint2.setShader(new LinearGradient(0.0f, (-f6) + f7, 0.0f, (-f6) - f7, new int[]{i2, i2, this.f1519p}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f1509f.setAntiAlias(false);
    }

    /* renamed from: a */
    public final void m41501a(Rect rect) {
        float f = this.f1513j;
        float f2 = 1.5f * f;
        this.f1510g.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
        m41507a();
    }
}
