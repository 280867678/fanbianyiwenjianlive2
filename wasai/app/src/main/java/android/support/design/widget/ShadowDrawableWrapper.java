package android.support.design.widget;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.support.p036v7.p041d.p042a.DrawableWrapper;

/* renamed from: android.support.design.widget.j */
/* loaded from: classes.dex */
public class ShadowDrawableWrapper extends DrawableWrapper {

    /* renamed from: a */
    static final double f1472a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: b */
    final Paint f1473b;

    /* renamed from: c */
    final Paint f1474c;

    /* renamed from: d */
    final RectF f1475d;

    /* renamed from: e */
    float f1476e;

    /* renamed from: f */
    Path f1477f;

    /* renamed from: g */
    float f1478g;

    /* renamed from: h */
    float f1479h;

    /* renamed from: i */
    float f1480i;

    /* renamed from: j */
    float f1481j;

    /* renamed from: k */
    private boolean f1482k;

    /* renamed from: l */
    private final int f1483l;

    /* renamed from: m */
    private final int f1484m;

    /* renamed from: n */
    private final int f1485n;

    /* renamed from: o */
    private boolean f1486o;

    /* renamed from: p */
    private float f1487p;

    /* renamed from: q */
    private boolean f1488q;

    @Override // android.support.p036v7.p041d.p042a.DrawableWrapper, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: c */
    private static int m24970c(float f) {
        int round = Math.round(f);
        return round % 2 == 1 ? round - 1 : round;
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableWrapper, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        this.f1473b.setAlpha(i);
        this.f1474c.setAlpha(i);
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableWrapper, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f1482k = true;
    }

    /* renamed from: a */
    public void m24977a(float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            throw new IllegalArgumentException("invalid shadow size");
        }
        float c = m24970c(f);
        float c2 = m24970c(f2);
        if (c > c2) {
            if (!this.f1488q) {
                this.f1488q = true;
            }
            c = c2;
        }
        if (this.f1481j != c || this.f1479h != c2) {
            this.f1481j = c;
            this.f1479h = c2;
            this.f1480i = Math.round(c * 1.5f);
            this.f1478g = c2;
            this.f1482k = true;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public void m24978a(float f) {
        m24977a(f, this.f1479h);
    }

    /* renamed from: a */
    public float m24979a() {
        return this.f1481j;
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(m24976a(this.f1479h, this.f1476e, this.f1486o));
        int ceil2 = (int) Math.ceil(m24972b(this.f1479h, this.f1476e, this.f1486o));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    /* renamed from: a */
    public static float m24976a(float f, float f2, boolean z) {
        return z ? (float) ((f * 1.5f) + ((1.0d - f1472a) * f2)) : f * 1.5f;
    }

    /* renamed from: b */
    public static float m24972b(float f, float f2, boolean z) {
        return z ? (float) (f + ((1.0d - f1472a) * f2)) : f;
    }

    @Override // android.support.p036v7.p041d.p042a.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f1482k) {
            m24974a(getBounds());
            this.f1482k = false;
        }
        m24975a(canvas);
        super.draw(canvas);
    }

    /* renamed from: b */
    public final void m24973b(float f) {
        if (this.f1487p != f) {
            this.f1487p = f;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    private void m24975a(Canvas canvas) {
        float f;
        int i;
        int i2;
        float f2;
        float f3;
        float f4;
        int save = canvas.save();
        canvas.rotate(this.f1487p, this.f1475d.centerX(), this.f1475d.centerY());
        float f5 = this.f1476e;
        float f6 = (-f5) - this.f1480i;
        float f7 = f5 * 2.0f;
        boolean z = this.f1475d.width() - f7 > 0.0f;
        boolean z2 = this.f1475d.height() - f7 > 0.0f;
        float f8 = this.f1481j;
        float f9 = f5 / ((f8 - (0.5f * f8)) + f5);
        float f10 = f5 / ((f8 - (0.25f * f8)) + f5);
        float f11 = f5 / ((f8 - (f8 * 1.0f)) + f5);
        int save2 = canvas.save();
        canvas.translate(this.f1475d.left + f5, this.f1475d.top + f5);
        canvas.scale(f9, f10);
        canvas.drawPath(this.f1477f, this.f1473b);
        if (z) {
            canvas.scale(1.0f / f9, 1.0f);
            i2 = save2;
            f = f11;
            i = save;
            f2 = f10;
            canvas.drawRect(0.0f, f6, this.f1475d.width() - f7, -this.f1476e, this.f1474c);
        } else {
            i2 = save2;
            f = f11;
            i = save;
            f2 = f10;
        }
        canvas.restoreToCount(i2);
        int save3 = canvas.save();
        canvas.translate(this.f1475d.right - f5, this.f1475d.bottom - f5);
        canvas.scale(f9, f);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f1477f, this.f1473b);
        if (z) {
            canvas.scale(1.0f / f9, 1.0f);
            f3 = f2;
            f4 = f;
            canvas.drawRect(0.0f, f6, this.f1475d.width() - f7, (-this.f1476e) + this.f1480i, this.f1474c);
        } else {
            f3 = f2;
            f4 = f;
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        canvas.translate(this.f1475d.left + f5, this.f1475d.bottom - f5);
        canvas.scale(f9, f4);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f1477f, this.f1473b);
        if (z2) {
            canvas.scale(1.0f / f4, 1.0f);
            canvas.drawRect(0.0f, f6, this.f1475d.height() - f7, -this.f1476e, this.f1474c);
        }
        canvas.restoreToCount(save4);
        int save5 = canvas.save();
        canvas.translate(this.f1475d.right - f5, this.f1475d.top + f5);
        canvas.scale(f9, f3);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f1477f, this.f1473b);
        if (z2) {
            canvas.scale(1.0f / f3, 1.0f);
            canvas.drawRect(0.0f, f6, this.f1475d.height() - f7, -this.f1476e, this.f1474c);
        }
        canvas.restoreToCount(save5);
        canvas.restoreToCount(i);
    }

    /* renamed from: c */
    private void m24971c() {
        float f = this.f1476e;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.f1480i;
        rectF2.inset(-f2, -f2);
        Path path = this.f1477f;
        if (path == null) {
            this.f1477f = new Path();
        } else {
            path.reset();
        }
        this.f1477f.setFillType(Path.FillType.EVEN_ODD);
        this.f1477f.moveTo(-this.f1476e, 0.0f);
        this.f1477f.rLineTo(-this.f1480i, 0.0f);
        this.f1477f.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f1477f.arcTo(rectF, 270.0f, -90.0f, false);
        this.f1477f.close();
        float f3 = -rectF2.top;
        if (f3 > 0.0f) {
            float f4 = this.f1476e / f3;
            this.f1473b.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.f1483l, this.f1484m, this.f1485n}, new float[]{0.0f, f4, ((1.0f - f4) / 2.0f) + f4, 1.0f}, Shader.TileMode.CLAMP));
        }
        this.f1474c.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, new int[]{this.f1483l, this.f1484m, this.f1485n}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f1474c.setAntiAlias(false);
    }

    /* renamed from: a */
    private void m24974a(Rect rect) {
        float f = this.f1479h * 1.5f;
        this.f1475d.set(rect.left + this.f1479h, rect.top + f, rect.right - this.f1479h, rect.bottom - f);
        m23127b().setBounds((int) this.f1475d.left, (int) this.f1475d.top, (int) this.f1475d.right, (int) this.f1475d.bottom);
        m24971c();
    }
}
