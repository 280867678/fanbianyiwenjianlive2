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
import android.support.p025v4.graphics.ColorUtils;

/* renamed from: android.support.design.widget.b */
/* loaded from: classes.dex */
public class CircularBorderDrawable extends Drawable {

    /* renamed from: a */
    final Paint f1344a;

    /* renamed from: b */
    final Rect f1345b;

    /* renamed from: c */
    final RectF f1346c;

    /* renamed from: d */
    final C0206a f1347d;

    /* renamed from: e */
    float f1348e;

    /* renamed from: f */
    private int f1349f;

    /* renamed from: g */
    private int f1350g;

    /* renamed from: h */
    private int f1351h;

    /* renamed from: i */
    private int f1352i;

    /* renamed from: j */
    private ColorStateList f1353j;

    /* renamed from: k */
    private int f1354k;

    /* renamed from: l */
    private boolean f1355l;

    /* renamed from: m */
    private float f1356m;

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f1347d;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f1355l) {
            this.f1344a.setShader(m25097a());
            this.f1355l = false;
        }
        float strokeWidth = this.f1344a.getStrokeWidth() / 2.0f;
        RectF rectF = this.f1346c;
        copyBounds(this.f1345b);
        rectF.set(this.f1345b);
        rectF.left += strokeWidth;
        rectF.top += strokeWidth;
        rectF.right -= strokeWidth;
        rectF.bottom -= strokeWidth;
        canvas.save();
        canvas.rotate(this.f1356m, rectF.centerX(), rectF.centerY());
        canvas.drawOval(rectF, this.f1344a);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int round = Math.round(this.f1348e);
        rect.set(round, round, round, round);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f1344a.setAlpha(i);
        invalidateSelf();
    }

    /* renamed from: a */
    public void m25095a(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f1354k = colorStateList.getColorForState(getState(), this.f1354k);
        }
        this.f1353j = colorStateList;
        this.f1355l = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1344a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f1348e > 0.0f ? -3 : -2;
    }

    /* renamed from: a */
    public final void m25096a(float f) {
        if (f != this.f1356m) {
            this.f1356m = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f1355l = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f1353j;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f1353j;
        if (!(colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, this.f1354k)) == this.f1354k)) {
            this.f1355l = true;
            this.f1354k = colorForState;
        }
        if (this.f1355l) {
            invalidateSelf();
        }
        return this.f1355l;
    }

    /* renamed from: a */
    private Shader m25097a() {
        Rect rect = this.f1345b;
        copyBounds(rect);
        float height = this.f1348e / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{ColorUtils.m24234a(this.f1349f, this.f1354k), ColorUtils.m24234a(this.f1350g, this.f1354k), ColorUtils.m24234a(ColorUtils.m24231b(this.f1350g, 0), this.f1354k), ColorUtils.m24234a(ColorUtils.m24231b(this.f1352i, 0), this.f1354k), ColorUtils.m24234a(this.f1352i, this.f1354k), ColorUtils.m24234a(this.f1351h, this.f1354k)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }

    /* compiled from: CircularBorderDrawable.java */
    /* renamed from: android.support.design.widget.b$a */
    /* loaded from: classes.dex */
    private class C0206a extends Drawable.ConstantState {

        /* renamed from: a */
        final /* synthetic */ CircularBorderDrawable f1357a;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return this.f1357a;
        }
    }
}
