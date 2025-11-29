package android.support.design.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.support.design.C0318R;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.graphics.drawable.DrawableWrapper;

/* renamed from: android.support.design.widget.h */
/* loaded from: classes3.dex */
class C0442h extends DrawableWrapper {

    /* renamed from: a */
    static final double f1583a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: b */
    static final float f1584b = 1.5f;

    /* renamed from: c */
    static final float f1585c = 0.25f;

    /* renamed from: d */
    static final float f1586d = 0.5f;

    /* renamed from: e */
    static final float f1587e = 1.0f;

    /* renamed from: i */
    float f1591i;

    /* renamed from: j */
    Path f1592j;

    /* renamed from: k */
    float f1593k;

    /* renamed from: l */
    float f1594l;

    /* renamed from: m */
    float f1595m;

    /* renamed from: n */
    float f1596n;

    /* renamed from: p */
    private final int f1598p;

    /* renamed from: q */
    private final int f1599q;

    /* renamed from: r */
    private final int f1600r;

    /* renamed from: t */
    private float f1602t;

    /* renamed from: o */
    private boolean f1597o = true;

    /* renamed from: s */
    private boolean f1601s = true;

    /* renamed from: u */
    private boolean f1603u = false;

    /* renamed from: f */
    final Paint f1588f = new Paint(5);

    /* renamed from: h */
    final RectF f1590h = new RectF();

    /* renamed from: g */
    final Paint f1589g = new Paint(this.f1588f);

    @Override // android.support.p022v7.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C0442h(Context context, Drawable drawable, float f, float f2, float f3) {
        super(drawable);
        this.f1598p = ContextCompat.getColor(context, C0318R.color.design_fab_shadow_start_color);
        this.f1599q = ContextCompat.getColor(context, C0318R.color.design_fab_shadow_mid_color);
        this.f1600r = ContextCompat.getColor(context, C0318R.color.design_fab_shadow_end_color);
        this.f1588f.setStyle(Paint.Style.FILL);
        this.f1591i = Math.round(f);
        this.f1589g.setAntiAlias(false);
        m71184a(f2, f3);
    }

    /* renamed from: e */
    private static int m71171e(float f) {
        int round = Math.round(f);
        return round % 2 == 1 ? round - 1 : round;
    }

    /* renamed from: a */
    public void m71180a(boolean z) {
        this.f1601s = z;
        invalidateSelf();
    }

    @Override // android.support.p022v7.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        this.f1588f.setAlpha(i);
        this.f1589g.setAlpha(i);
    }

    @Override // android.support.p022v7.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f1597o = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71184a(float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            throw new IllegalArgumentException("invalid shadow size");
        }
        float e = m71171e(f);
        float e2 = m71171e(f2);
        if (e > e2) {
            if (!this.f1603u) {
                this.f1603u = true;
            }
            e = e2;
        }
        if (this.f1596n != e || this.f1594l != e2) {
            this.f1596n = e;
            this.f1594l = e2;
            this.f1595m = Math.round(e * f1584b);
            this.f1593k = e2;
            this.f1597o = true;
            invalidateSelf();
        }
    }

    @Override // android.support.p022v7.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(m71183a(this.f1594l, this.f1591i, this.f1601s));
        int ceil2 = (int) Math.ceil(m71177b(this.f1594l, this.f1591i, this.f1601s));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    /* renamed from: a */
    public static float m71183a(float f, float f2, boolean z) {
        if (!z) {
            return f * f1584b;
        }
        double d = f * f1584b;
        double d2 = f2;
        Double.isNaN(d2);
        Double.isNaN(d);
        return (float) (d + ((1.0d - f1583a) * d2));
    }

    /* renamed from: b */
    public static float m71177b(float f, float f2, boolean z) {
        if (!z) {
            return f;
        }
        double d = f;
        double d2 = f2;
        Double.isNaN(d2);
        Double.isNaN(d);
        return (float) (d + ((1.0d - f1583a) * d2));
    }

    /* renamed from: a */
    public void m71185a(float f) {
        float round = Math.round(f);
        if (this.f1591i != round) {
            this.f1591i = round;
            this.f1597o = true;
            invalidateSelf();
        }
    }

    @Override // android.support.p022v7.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f1597o) {
            m71181a(getBounds());
            this.f1597o = false;
        }
        m71182a(canvas);
        super.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m71178b(float f) {
        if (this.f1602t != f) {
            this.f1602t = f;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    private void m71182a(Canvas canvas) {
        float f;
        int i;
        int i2;
        float f2;
        float f3;
        float f4;
        int save = canvas.save();
        canvas.rotate(this.f1602t, this.f1590h.centerX(), this.f1590h.centerY());
        float f5 = this.f1591i;
        float f6 = (-f5) - this.f1595m;
        float f7 = f5 * 2.0f;
        boolean z = this.f1590h.width() - f7 > 0.0f;
        boolean z2 = this.f1590h.height() - f7 > 0.0f;
        float f8 = this.f1596n;
        float f9 = f5 / ((f8 - (0.5f * f8)) + f5);
        float f10 = f5 / ((f8 - (f1585c * f8)) + f5);
        float f11 = f5 / ((f8 - (f8 * 1.0f)) + f5);
        int save2 = canvas.save();
        canvas.translate(this.f1590h.left + f5, this.f1590h.top + f5);
        canvas.scale(f9, f10);
        canvas.drawPath(this.f1592j, this.f1588f);
        if (z) {
            canvas.scale(1.0f / f9, 1.0f);
            i2 = save2;
            f = f11;
            i = save;
            f2 = f10;
            canvas.drawRect(0.0f, f6, this.f1590h.width() - f7, -this.f1591i, this.f1589g);
        } else {
            i2 = save2;
            f = f11;
            i = save;
            f2 = f10;
        }
        canvas.restoreToCount(i2);
        int save3 = canvas.save();
        canvas.translate(this.f1590h.right - f5, this.f1590h.bottom - f5);
        float f12 = f;
        canvas.scale(f9, f12);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f1592j, this.f1588f);
        if (z) {
            canvas.scale(1.0f / f9, 1.0f);
            f3 = f2;
            f4 = f12;
            canvas.drawRect(0.0f, f6, this.f1590h.width() - f7, (-this.f1591i) + this.f1595m, this.f1589g);
        } else {
            f3 = f2;
            f4 = f12;
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        canvas.translate(this.f1590h.left + f5, this.f1590h.bottom - f5);
        canvas.scale(f9, f4);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f1592j, this.f1588f);
        if (z2) {
            canvas.scale(1.0f / f4, 1.0f);
            canvas.drawRect(0.0f, f6, this.f1590h.height() - f7, -this.f1591i, this.f1589g);
        }
        canvas.restoreToCount(save4);
        int save5 = canvas.save();
        canvas.translate(this.f1590h.right - f5, this.f1590h.top + f5);
        float f13 = f3;
        canvas.scale(f9, f13);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f1592j, this.f1588f);
        if (z2) {
            canvas.scale(1.0f / f13, 1.0f);
            canvas.drawRect(0.0f, f6, this.f1590h.height() - f7, -this.f1591i, this.f1589g);
        }
        canvas.restoreToCount(save5);
        canvas.restoreToCount(i);
    }

    /* renamed from: f */
    private void m71170f() {
        float f = this.f1591i;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.f1595m;
        rectF2.inset(-f2, -f2);
        Path path = this.f1592j;
        if (path == null) {
            this.f1592j = new Path();
        } else {
            path.reset();
        }
        this.f1592j.setFillType(Path.FillType.EVEN_ODD);
        this.f1592j.moveTo(-this.f1591i, 0.0f);
        this.f1592j.rLineTo(-this.f1595m, 0.0f);
        this.f1592j.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f1592j.arcTo(rectF, 270.0f, -90.0f, false);
        this.f1592j.close();
        float f3 = -rectF2.top;
        if (f3 > 0.0f) {
            float f4 = this.f1591i / f3;
            this.f1588f.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.f1598p, this.f1599q, this.f1600r}, new float[]{0.0f, f4, ((1.0f - f4) / 2.0f) + f4, 1.0f}, Shader.TileMode.CLAMP));
        }
        this.f1589g.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, new int[]{this.f1598p, this.f1599q, this.f1600r}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f1589g.setAntiAlias(false);
    }

    /* renamed from: a */
    private void m71181a(Rect rect) {
        float f = this.f1594l * f1584b;
        this.f1590h.set(rect.left + this.f1594l, rect.top + f, rect.right - this.f1594l, rect.bottom - f);
        getWrappedDrawable().setBounds((int) this.f1590h.left, (int) this.f1590h.top, (int) this.f1590h.right, (int) this.f1590h.bottom);
        m71170f();
    }

    /* renamed from: a */
    public float m71186a() {
        return this.f1591i;
    }

    /* renamed from: c */
    public void m71175c(float f) {
        m71184a(f, this.f1594l);
    }

    /* renamed from: d */
    public void m71173d(float f) {
        m71184a(this.f1596n, f);
    }

    /* renamed from: b */
    public float m71179b() {
        return this.f1596n;
    }

    /* renamed from: c */
    public float m71176c() {
        return this.f1594l;
    }

    /* renamed from: d */
    public float m71174d() {
        float f = this.f1594l;
        return (Math.max(f, this.f1591i + (f / 2.0f)) * 2.0f) + (this.f1594l * 2.0f);
    }

    /* renamed from: e */
    public float m71172e() {
        float f = this.f1594l;
        return (Math.max(f, this.f1591i + ((f * f1584b) / 2.0f)) * 2.0f) + (this.f1594l * f1584b * 2.0f);
    }
}
