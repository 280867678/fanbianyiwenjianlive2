package a.d.a;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class a extends FrameLayout {

    /* renamed from: d  reason: collision with root package name */
    public static final f f540d;

    /* renamed from: b  reason: collision with root package name */
    public boolean f541b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f542c;

    static {
        f cVar = Build.VERSION.SDK_INT >= 21 ? new c() : new b();
        f540d = cVar;
        cVar.m();
    }

    public ColorStateList getCardBackgroundColor() {
        return f540d.f(null);
    }

    public float getCardElevation() {
        return f540d.k(null);
    }

    public int getContentPaddingBottom() {
        throw null;
    }

    public int getContentPaddingLeft() {
        throw null;
    }

    public int getContentPaddingRight() {
        throw null;
    }

    public int getContentPaddingTop() {
        throw null;
    }

    public float getMaxCardElevation() {
        return f540d.a(null);
    }

    public boolean getPreventCornerOverlap() {
        return this.f542c;
    }

    public float getRadius() {
        return f540d.b(null);
    }

    public boolean getUseCompatPadding() {
        return this.f541b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        f fVar = f540d;
        if (!(fVar instanceof c)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(fVar.d(null)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(fVar.c(null)), View.MeasureSpec.getSize(i2)), mode2);
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        f540d.j(null, ColorStateList.valueOf(i));
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f540d.j(null, colorStateList);
    }

    public void setCardElevation(float f2) {
        f540d.g(null, f2);
    }

    public void setMaxCardElevation(float f2) {
        f540d.l(null, f2);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f542c) {
            this.f542c = z;
            f540d.i(null);
        }
    }

    public void setRadius(float f2) {
        f540d.h(null, f2);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f541b != z) {
            this.f541b = z;
            f540d.e(null);
        }
    }
}
