package android.support.p036v7.widget;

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
import android.support.p036v7.p038b.C0571a;

/* renamed from: android.support.v7.widget.be */
/* loaded from: classes.dex */
class RoundRectDrawableWithShadow extends Drawable {

    /* renamed from: a */
    static AbstractC0760a f4039a;

    /* renamed from: b */
    private static final double f4040b = Math.cos(Math.toRadians(45.0d));

    /* renamed from: c */
    private final int f4041c;

    /* renamed from: h */
    private float f4046h;

    /* renamed from: i */
    private Path f4047i;

    /* renamed from: j */
    private float f4048j;

    /* renamed from: k */
    private float f4049k;

    /* renamed from: l */
    private float f4050l;

    /* renamed from: m */
    private ColorStateList f4051m;

    /* renamed from: o */
    private final int f4053o;

    /* renamed from: p */
    private final int f4054p;

    /* renamed from: n */
    private boolean f4052n = true;

    /* renamed from: q */
    private boolean f4055q = true;

    /* renamed from: r */
    private boolean f4056r = false;

    /* renamed from: d */
    private Paint f4042d = new Paint(5);

    /* renamed from: e */
    private Paint f4043e = new Paint(5);

    /* renamed from: g */
    private final RectF f4045g = new RectF();

    /* renamed from: f */
    private Paint f4044f = new Paint(this.f4043e);

    /* compiled from: RoundRectDrawableWithShadow.java */
    /* renamed from: android.support.v7.widget.be$a */
    /* loaded from: classes.dex */
    interface AbstractC0760a {
        /* renamed from: a */
        void mo22098a(Canvas canvas, RectF rectF, float f, Paint paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RoundRectDrawableWithShadow(Resources resources, ColorStateList colorStateList, float f, float f2, float f3) {
        this.f4053o = resources.getColor(C0571a.C0573b.cardview_shadow_start_color);
        this.f4054p = resources.getColor(C0571a.C0573b.cardview_shadow_end_color);
        this.f4041c = resources.getDimensionPixelSize(C0571a.C0574c.cardview_compat_inset_shadow);
        m22107b(colorStateList);
        this.f4043e.setStyle(Paint.Style.FILL);
        this.f4046h = (int) (f + 0.5f);
        this.f4044f.setAntiAlias(false);
        m22116a(f2, f3);
    }

    /* renamed from: b */
    private void m22107b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f4051m = colorStateList;
        this.f4042d.setColor(this.f4051m.getColorForState(getState(), this.f4051m.getDefaultColor()));
    }

    /* renamed from: d */
    private int m22102d(float f) {
        int i = (int) (f + 0.5f);
        return i % 2 == 1 ? i - 1 : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22111a(boolean z) {
        this.f4055q = z;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f4042d.setAlpha(i);
        this.f4043e.setAlpha(i);
        this.f4044f.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f4052n = true;
    }

    /* renamed from: a */
    private void m22116a(float f, float f2) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f + ". Must be >= 0");
        } else if (f2 >= 0.0f) {
            float d = m22102d(f);
            float d2 = m22102d(f2);
            if (d > d2) {
                if (!this.f4056r) {
                    this.f4056r = true;
                }
                d = d2;
            }
            if (this.f4050l != d || this.f4048j != d2) {
                this.f4050l = d;
                this.f4048j = d2;
                this.f4049k = (int) ((d * 1.5f) + this.f4041c + 0.5f);
                this.f4052n = true;
                invalidateSelf();
            }
        } else {
            throw new IllegalArgumentException("Invalid max shadow size " + f2 + ". Must be >= 0");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(m22115a(this.f4048j, this.f4046h, this.f4055q));
        int ceil2 = (int) Math.ceil(m22108b(this.f4048j, this.f4046h, this.f4055q));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static float m22115a(float f, float f2, boolean z) {
        return z ? (float) ((f * 1.5f) + ((1.0d - f4040b) * f2)) : f * 1.5f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static float m22108b(float f, float f2, boolean z) {
        return z ? (float) (f + ((1.0d - f4040b) * f2)) : f;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f4051m;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f4042d.getColor() == colorForState) {
            return false;
        }
        this.f4042d.setColor(colorForState);
        this.f4052n = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f4051m;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4042d.setColorFilter(colorFilter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22117a(float f) {
        if (f >= 0.0f) {
            float f2 = (int) (f + 0.5f);
            if (this.f4046h != f2) {
                this.f4046h = f2;
                this.f4052n = true;
                invalidateSelf();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid radius " + f + ". Must be >= 0");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f4052n) {
            m22106b(getBounds());
            this.f4052n = false;
        }
        canvas.translate(0.0f, this.f4050l / 2.0f);
        m22113a(canvas);
        canvas.translate(0.0f, (-this.f4050l) / 2.0f);
        f4039a.mo22098a(canvas, this.f4045g, this.f4046h, this.f4042d);
    }

    /* renamed from: a */
    private void m22113a(Canvas canvas) {
        float f = this.f4046h;
        float f2 = (-f) - this.f4049k;
        float f3 = f + this.f4041c + (this.f4050l / 2.0f);
        float f4 = f3 * 2.0f;
        boolean z = this.f4045g.width() - f4 > 0.0f;
        boolean z2 = this.f4045g.height() - f4 > 0.0f;
        int save = canvas.save();
        canvas.translate(this.f4045g.left + f3, this.f4045g.top + f3);
        canvas.drawPath(this.f4047i, this.f4043e);
        if (z) {
            canvas.drawRect(0.0f, f2, this.f4045g.width() - f4, -this.f4046h, this.f4044f);
        }
        canvas.restoreToCount(save);
        int save2 = canvas.save();
        canvas.translate(this.f4045g.right - f3, this.f4045g.bottom - f3);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f4047i, this.f4043e);
        if (z) {
            canvas.drawRect(0.0f, f2, this.f4045g.width() - f4, (-this.f4046h) + this.f4049k, this.f4044f);
        }
        canvas.restoreToCount(save2);
        int save3 = canvas.save();
        canvas.translate(this.f4045g.left + f3, this.f4045g.bottom - f3);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f4047i, this.f4043e);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.f4045g.height() - f4, -this.f4046h, this.f4044f);
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        canvas.translate(this.f4045g.right - f3, this.f4045g.top + f3);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f4047i, this.f4043e);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.f4045g.height() - f4, -this.f4046h, this.f4044f);
        }
        canvas.restoreToCount(save4);
    }

    /* renamed from: g */
    private void m22099g() {
        float f = this.f4046h;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.f4049k;
        rectF2.inset(-f2, -f2);
        Path path = this.f4047i;
        if (path == null) {
            this.f4047i = new Path();
        } else {
            path.reset();
        }
        this.f4047i.setFillType(Path.FillType.EVEN_ODD);
        this.f4047i.moveTo(-this.f4046h, 0.0f);
        this.f4047i.rLineTo(-this.f4049k, 0.0f);
        this.f4047i.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f4047i.arcTo(rectF, 270.0f, -90.0f, false);
        this.f4047i.close();
        float f3 = this.f4046h;
        float f4 = this.f4049k;
        Paint paint = this.f4043e;
        float f5 = f3 + f4;
        int i = this.f4053o;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f5, new int[]{i, i, this.f4054p}, new float[]{0.0f, f3 / (f3 + f4), 1.0f}, Shader.TileMode.CLAMP));
        Paint paint2 = this.f4044f;
        float f6 = this.f4046h;
        float f7 = this.f4049k;
        int i2 = this.f4053o;
        paint2.setShader(new LinearGradient(0.0f, (-f6) + f7, 0.0f, (-f6) - f7, new int[]{i2, i2, this.f4054p}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f4044f.setAntiAlias(false);
    }

    /* renamed from: b */
    private void m22106b(Rect rect) {
        float f = this.f4048j * 1.5f;
        this.f4045g.set(rect.left + this.f4048j, rect.top + f, rect.right - this.f4048j, rect.bottom - f);
        m22099g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m22118a() {
        return this.f4046h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22112a(Rect rect) {
        getPadding(rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m22109b(float f) {
        m22116a(f, this.f4048j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m22104c(float f) {
        m22116a(this.f4050l, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public float m22110b() {
        return this.f4050l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m22105c() {
        return this.f4048j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float m22103d() {
        float f = this.f4048j;
        return (Math.max(f, this.f4046h + this.f4041c + (f / 2.0f)) * 2.0f) + ((this.f4048j + this.f4041c) * 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public float m22101e() {
        float f = this.f4048j;
        return (Math.max(f, this.f4046h + this.f4041c + ((f * 1.5f) / 2.0f)) * 2.0f) + (((this.f4048j * 1.5f) + this.f4041c) * 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22114a(ColorStateList colorStateList) {
        m22107b(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public ColorStateList m22100f() {
        return this.f4051m;
    }
}
