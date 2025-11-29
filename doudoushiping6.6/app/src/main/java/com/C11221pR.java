package com;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: ۢۢۢۢۢۢۖۖۖۢۢۖۢۢۖۢۖۢۢۢۢۖۖۖۖۢۖۖۢۖ */
/* renamed from: com.pR */
/* loaded from: classes6.dex */
public class C11221pR extends FrameLayout {

    /* renamed from: h */
    public static final AbstractC8521nH f38364h;

    /* renamed from: a */
    public boolean f38365a;

    /* renamed from: b */
    public boolean f38366b;

    /* renamed from: c */
    public int f38367c;

    /* renamed from: d */
    public int f38368d;

    /* renamed from: e */
    public final Rect f38369e = new Rect();

    /* renamed from: f */
    public final Rect f38370f = new Rect();

    /* renamed from: g */
    public final AbstractC11194or f38371g = new C11220pQ(this);

    static {
        AbstractC8521nH nIVar = Build.VERSION.SDK_INT >= 21 ? new C8522nI() : new C11450rd();
        f38364h = nIVar;
        nIVar.mo33534a();
    }

    public C11221pR(Context context) {
        super(context);
        m34219a(context);
    }

    public C11221pR(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m34219a(context);
    }

    public C11221pR(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m34219a(context);
    }

    /* renamed from: a */
    public final void m34219a(Context context) {
        ColorStateList valueOf = ColorStateList.valueOf(Color.parseColor("#FFFFFFFF"));
        this.f38365a = false;
        this.f38366b = false;
        Rect rect = this.f38369e;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        this.f38367c = 0;
        this.f38368d = 1;
        f38364h.mo34073a(this.f38371g, context, valueOf, 2.0f, 2.0f, 2.0f);
    }

    public ColorStateList getCardBackgroundColor() {
        return f38364h.mo34066e(this.f38371g);
    }

    public float getCardElevation() {
        return f38364h.mo34065f(this.f38371g);
    }

    public int getContentPaddingBottom() {
        return this.f38369e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f38369e.left;
    }

    public int getContentPaddingRight() {
        return this.f38369e.right;
    }

    public int getContentPaddingTop() {
        return this.f38369e.top;
    }

    public float getMaxCardElevation() {
        return f38364h.mo34063h(this.f38371g);
    }

    public boolean getPreventCornerOverlap() {
        return this.f38366b;
    }

    public float getRadius() {
        return f38364h.mo34067d(this.f38371g);
    }

    public boolean getUseCompatPadding() {
        return this.f38365a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (!(f38364h instanceof C8522nI)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f38364h.mo34075a(this.f38371g)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f38364h.mo34071b(this.f38371g)), View.MeasureSpec.getSize(i2)), mode2);
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        f38364h.mo34072a(this.f38371g, ColorStateList.valueOf(i));
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f38364h.mo34072a(this.f38371g, colorStateList);
    }

    public void setCardElevation(float f) {
        f38364h.mo34074a(this.f38371g, f);
    }

    public void setMaxCardElevation(float f) {
        f38364h.mo34068c(this.f38371g, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.f38368d = i;
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.f38367c = i;
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f38366b) {
            this.f38366b = z;
            f38364h.mo34064g(this.f38371g);
        }
    }

    public void setRadius(float f) {
        f38364h.mo34070b(this.f38371g, f);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f38365a != z) {
            this.f38365a = z;
            f38364h.mo34069c(this.f38371g);
        }
    }
}
