package android.support.design.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.support.p019v4.graphics.ColorUtils;

/* renamed from: android.support.design.widget.b */
/* loaded from: classes3.dex */
class C0427b extends Drawable {

    /* renamed from: e */
    private static final float f1479e = 1.3333f;

    /* renamed from: d */
    float f1483d;

    /* renamed from: f */
    private int f1484f;

    /* renamed from: g */
    private int f1485g;

    /* renamed from: h */
    private int f1486h;

    /* renamed from: i */
    private int f1487i;

    /* renamed from: j */
    private ColorStateList f1488j;

    /* renamed from: k */
    private int f1489k;

    /* renamed from: m */
    private float f1491m;

    /* renamed from: b */
    final Rect f1481b = new Rect();

    /* renamed from: c */
    final RectF f1482c = new RectF();

    /* renamed from: l */
    private boolean f1490l = true;

    /* renamed from: a */
    final Paint f1480a = new Paint(1);

    public C0427b() {
        this.f1480a.setStyle(Paint.Style.STROKE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71275a(int i, int i2, int i3, int i4) {
        this.f1484f = i;
        this.f1485g = i2;
        this.f1486h = i3;
        this.f1487i = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71276a(float f) {
        if (this.f1483d != f) {
            this.f1483d = f;
            this.f1480a.setStrokeWidth(f * f1479e);
            this.f1490l = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f1490l) {
            this.f1480a.setShader(m71277a());
            this.f1490l = false;
        }
        float strokeWidth = this.f1480a.getStrokeWidth() / 2.0f;
        RectF rectF = this.f1482c;
        copyBounds(this.f1481b);
        rectF.set(this.f1481b);
        rectF.left += strokeWidth;
        rectF.top += strokeWidth;
        rectF.right -= strokeWidth;
        rectF.bottom -= strokeWidth;
        canvas.save();
        canvas.rotate(this.f1491m, rectF.centerX(), rectF.centerY());
        canvas.drawOval(rectF, this.f1480a);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int round = Math.round(this.f1483d);
        rect.set(round, round, round, round);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f1480a.setAlpha(i);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71274a(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f1489k = colorStateList.getColorForState(getState(), this.f1489k);
        }
        this.f1488j = colorStateList;
        this.f1490l = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1480a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f1483d > 0.0f ? -3 : -2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m71273b(float f) {
        if (f != this.f1491m) {
            this.f1491m = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f1490l = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f1488j;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f1488j;
        if (!(colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, this.f1489k)) == this.f1489k)) {
            this.f1490l = true;
            this.f1489k = colorForState;
        }
        if (this.f1490l) {
            invalidateSelf();
        }
        return this.f1490l;
    }

    /* renamed from: a */
    private Shader m71277a() {
        Rect rect = this.f1481b;
        copyBounds(rect);
        float height = this.f1483d / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{ColorUtils.compositeColors(this.f1484f, this.f1489k), ColorUtils.compositeColors(this.f1485g, this.f1489k), ColorUtils.compositeColors(ColorUtils.setAlphaComponent(this.f1485g, 0), this.f1489k), ColorUtils.compositeColors(ColorUtils.setAlphaComponent(this.f1487i, 0), this.f1489k), ColorUtils.compositeColors(this.f1487i, this.f1489k), ColorUtils.compositeColors(this.f1486h, this.f1489k)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }
}
