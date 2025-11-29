package a.d.a;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public class h extends Drawable {

    /* renamed from: g  reason: collision with root package name */
    public static final double f551g = Math.cos(Math.toRadians(45.0d));
    public static a h;

    /* renamed from: a  reason: collision with root package name */
    public float f552a;

    /* renamed from: b  reason: collision with root package name */
    public float f553b;

    /* renamed from: c  reason: collision with root package name */
    public float f554c;

    /* renamed from: d  reason: collision with root package name */
    public ColorStateList f555d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f556e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f557f;

    /* loaded from: classes.dex */
    public interface a {
    }

    public static float a(float f2, float f3, boolean z) {
        if (!z) {
            return f2;
        }
        double d2 = f2;
        double d3 = f3;
        Double.isNaN(d3);
        Double.isNaN(d2);
        return (float) (((1.0d - f551g) * d3) + d2);
    }

    public static float b(float f2, float f3, boolean z) {
        float f4 = f2 * 1.5f;
        if (!z) {
            return f4;
        }
        double d2 = f4;
        double d3 = f3;
        Double.isNaN(d3);
        Double.isNaN(d2);
        return (float) (((1.0d - f551g) * d3) + d2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f556e) {
            int i = getBounds().left;
            throw null;
        } else {
            canvas.translate(0.0f, this.f554c / 2.0f);
            throw null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(b(this.f553b, this.f552a, this.f557f));
        int ceil2 = (int) Math.ceil(a(this.f553b, this.f552a, this.f557f));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f555d;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f556e = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f555d;
        colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw null;
    }
}
