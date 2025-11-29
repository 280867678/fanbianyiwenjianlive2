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
import p006b.p019c.C0904b;
import p006b.p019c.C0905c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.cardview.widget.g */
/* loaded from: classes.dex */
public class C0293g extends Drawable {

    /* renamed from: a */
    private static final double f1366a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: b */
    static AbstractC0294a f1367b;

    /* renamed from: c */
    private final int f1368c;

    /* renamed from: e */
    private Paint f1370e;

    /* renamed from: f */
    private Paint f1371f;

    /* renamed from: h */
    private float f1373h;

    /* renamed from: i */
    private Path f1374i;

    /* renamed from: j */
    private float f1375j;

    /* renamed from: k */
    private float f1376k;

    /* renamed from: l */
    private float f1377l;

    /* renamed from: m */
    private ColorStateList f1378m;

    /* renamed from: o */
    private final int f1380o;

    /* renamed from: p */
    private final int f1381p;

    /* renamed from: n */
    private boolean f1379n = true;

    /* renamed from: q */
    private boolean f1382q = true;

    /* renamed from: r */
    private boolean f1383r = false;

    /* renamed from: d */
    private Paint f1369d = new Paint(5);

    /* renamed from: g */
    private final RectF f1372g = new RectF();

    /* renamed from: androidx.cardview.widget.g$a */
    /* loaded from: classes.dex */
    interface AbstractC0294a {
        /* renamed from: a */
        void mo1981a(Canvas canvas, RectF rectF, float f, Paint paint);
    }

    public C0293g(Resources resources, ColorStateList colorStateList, float f, float f2, float f3) {
        this.f1380o = resources.getColor(C0904b.f4865d);
        this.f1381p = resources.getColor(C0904b.f4864c);
        this.f1368c = resources.getDimensionPixelSize(C0905c.f4866a);
        m1593n(colorStateList);
        Paint paint = new Paint(5);
        this.f1370e = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f1373h = (int) (f + 0.5f);
        Paint paint2 = new Paint(this.f1370e);
        this.f1371f = paint2;
        paint2.setAntiAlias(false);
        m1594s(f2, f3);
    }

    /* renamed from: a */
    private void m1588a(Rect rect) {
        float f = this.f1375j;
        float f2 = 1.5f * f;
        this.f1372g.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
        m1589b();
    }

    /* renamed from: b */
    private void m1589b() {
        float f = this.f1373h;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.f1376k;
        rectF2.inset(-f2, -f2);
        Path path = this.f1374i;
        if (path == null) {
            this.f1374i = new Path();
        } else {
            path.reset();
        }
        this.f1374i.setFillType(Path.FillType.EVEN_ODD);
        this.f1374i.moveTo(-this.f1373h, 0.0f);
        this.f1374i.rLineTo(-this.f1376k, 0.0f);
        this.f1374i.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f1374i.arcTo(rectF, 270.0f, -90.0f, false);
        this.f1374i.close();
        float f3 = this.f1373h;
        float f4 = f3 / (this.f1376k + f3);
        Paint paint = this.f1370e;
        float f5 = this.f1373h + this.f1376k;
        int i = this.f1380o;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f5, new int[]{i, i, this.f1381p}, new float[]{0.0f, f4, 1.0f}, Shader.TileMode.CLAMP));
        Paint paint2 = this.f1371f;
        float f6 = this.f1373h;
        float f7 = this.f1376k;
        int i2 = this.f1380o;
        paint2.setShader(new LinearGradient(0.0f, (-f6) + f7, 0.0f, (-f6) - f7, new int[]{i2, i2, this.f1381p}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f1371f.setAntiAlias(false);
    }

    /* renamed from: c */
    public static float m1590c(float f, float f2, boolean z) {
        return z ? (float) (f + ((1.0d - f1366a) * f2)) : f;
    }

    /* renamed from: d */
    public static float m1591d(float f, float f2, boolean z) {
        float f3 = f * 1.5f;
        return z ? (float) (f3 + ((1.0d - f1366a) * f2)) : f3;
    }

    /* renamed from: e */
    private void m1592e(Canvas canvas) {
        float f = this.f1373h;
        float f2 = (-f) - this.f1376k;
        float f3 = f + this.f1368c + (this.f1377l / 2.0f);
        float f4 = f3 * 2.0f;
        boolean z = this.f1372g.width() - f4 > 0.0f;
        boolean z2 = this.f1372g.height() - f4 > 0.0f;
        int save = canvas.save();
        RectF rectF = this.f1372g;
        canvas.translate(rectF.left + f3, rectF.top + f3);
        canvas.drawPath(this.f1374i, this.f1370e);
        if (z) {
            canvas.drawRect(0.0f, f2, this.f1372g.width() - f4, -this.f1373h, this.f1371f);
        }
        canvas.restoreToCount(save);
        int save2 = canvas.save();
        RectF rectF2 = this.f1372g;
        canvas.translate(rectF2.right - f3, rectF2.bottom - f3);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f1374i, this.f1370e);
        if (z) {
            canvas.drawRect(0.0f, f2, this.f1372g.width() - f4, (-this.f1373h) + this.f1376k, this.f1371f);
        }
        canvas.restoreToCount(save2);
        int save3 = canvas.save();
        RectF rectF3 = this.f1372g;
        canvas.translate(rectF3.left + f3, rectF3.bottom - f3);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f1374i, this.f1370e);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.f1372g.height() - f4, -this.f1373h, this.f1371f);
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        RectF rectF4 = this.f1372g;
        canvas.translate(rectF4.right - f3, rectF4.top + f3);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f1374i, this.f1370e);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.f1372g.height() - f4, -this.f1373h, this.f1371f);
        }
        canvas.restoreToCount(save4);
    }

    /* renamed from: n */
    private void m1593n(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f1378m = colorStateList;
        this.f1369d.setColor(colorStateList.getColorForState(getState(), this.f1378m.getDefaultColor()));
    }

    /* renamed from: s */
    private void m1594s(float f, float f2) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f + ". Must be >= 0");
        } else if (f2 < 0.0f) {
            throw new IllegalArgumentException("Invalid max shadow size " + f2 + ". Must be >= 0");
        } else {
            float m1595t = m1595t(f);
            float m1595t2 = m1595t(f2);
            if (m1595t > m1595t2) {
                if (!this.f1383r) {
                    this.f1383r = true;
                }
                m1595t = m1595t2;
            }
            if (this.f1377l == m1595t && this.f1375j == m1595t2) {
                return;
            }
            this.f1377l = m1595t;
            this.f1375j = m1595t2;
            this.f1376k = (int) ((m1595t * 1.5f) + this.f1368c + 0.5f);
            this.f1379n = true;
            invalidateSelf();
        }
    }

    /* renamed from: t */
    private int m1595t(float f) {
        int i = (int) (f + 0.5f);
        return i % 2 == 1 ? i - 1 : i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f1379n) {
            m1588a(getBounds());
            this.f1379n = false;
        }
        canvas.translate(0.0f, this.f1377l / 2.0f);
        m1592e(canvas);
        canvas.translate(0.0f, (-this.f1377l) / 2.0f);
        f1367b.mo1981a(canvas, this.f1372g, this.f1373h, this.f1369d);
    }

    /* renamed from: f */
    public ColorStateList mo2013f() {
        return this.f1378m;
    }

    /* renamed from: g */
    public float mo2014g() {
        return this.f1373h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(m1591d(this.f1375j, this.f1373h, this.f1382q));
        int ceil2 = (int) Math.ceil(m1590c(this.f1375j, this.f1373h, this.f1382q));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    /* renamed from: h */
    public void mo2017h(Rect rect) {
        getPadding(rect);
    }

    /* renamed from: i */
    public float mo2018i() {
        return this.f1375j;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f1378m;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    /* renamed from: j */
    public float mo2020j() {
        float f = this.f1375j;
        return (Math.max(f, this.f1373h + this.f1368c + ((f * 1.5f) / 2.0f)) * 2.0f) + (((this.f1375j * 1.5f) + this.f1368c) * 2.0f);
    }

    /* renamed from: k */
    public float mo2021k() {
        float f = this.f1375j;
        return (Math.max(f, this.f1373h + this.f1368c + (f / 2.0f)) * 2.0f) + ((this.f1375j + this.f1368c) * 2.0f);
    }

    /* renamed from: l */
    public float mo2022l() {
        return this.f1377l;
    }

    /* renamed from: m */
    public void mo2023m(boolean z) {
        this.f1382q = z;
        invalidateSelf();
    }

    /* renamed from: o */
    public void mo2024o(ColorStateList colorStateList) {
        m1593n(colorStateList);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f1379n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f1378m;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f1369d.getColor() == colorForState) {
            return false;
        }
        this.f1369d.setColor(colorForState);
        this.f1379n = true;
        invalidateSelf();
        return true;
    }

    /* renamed from: p */
    public void mo2027p(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid radius " + f + ". Must be >= 0");
        }
        float f2 = (int) (f + 0.5f);
        if (this.f1373h == f2) {
            return;
        }
        this.f1373h = f2;
        this.f1379n = true;
        invalidateSelf();
    }

    /* renamed from: q */
    public void mo2028q(float f) {
        m1594s(this.f1377l, f);
    }

    /* renamed from: r */
    public void mo2029r(float f) {
        m1594s(f, this.f1375j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f1369d.setAlpha(i);
        this.f1370e.setAlpha(i);
        this.f1371f.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1369d.setColorFilter(colorFilter);
    }
}
