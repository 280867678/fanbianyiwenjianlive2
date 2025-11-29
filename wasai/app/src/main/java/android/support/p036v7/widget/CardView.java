package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p036v7.p038b.C0571a;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* renamed from: android.support.v7.widget.CardView */
/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: e */
    private static final int[] f3440e = {16842801};

    /* renamed from: f */
    private static final CardViewImpl f3441f;

    /* renamed from: a */
    int f3442a;

    /* renamed from: b */
    int f3443b;

    /* renamed from: c */
    final Rect f3444c;

    /* renamed from: d */
    final Rect f3445d;

    /* renamed from: g */
    private boolean f3446g;

    /* renamed from: h */
    private boolean f3447h;

    /* renamed from: i */
    private final CardViewDelegate f3448i;

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f3441f = new CardViewApi21Impl();
        } else if (Build.VERSION.SDK_INT >= 17) {
            f3441f = new CardViewApi17Impl();
        } else {
            f3441f = new CardViewBaseImpl();
        }
        f3441f.mo22380a();
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0571a.C0572a.cardViewStyle);
    }

    public CardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ColorStateList colorStateList;
        int i2;
        this.f3444c = new Rect();
        this.f3445d = new Rect();
        this.f3448i = new CardViewDelegate() { // from class: android.support.v7.widget.CardView.1

            /* renamed from: b */
            private Drawable f3450b;

            @Override // android.support.p036v7.widget.CardViewDelegate
            /* renamed from: a */
            public void mo22384a(Drawable drawable) {
                this.f3450b = drawable;
                CardView.this.setBackgroundDrawable(drawable);
            }

            @Override // android.support.p036v7.widget.CardViewDelegate
            /* renamed from: a */
            public boolean mo22387a() {
                return CardView.this.getUseCompatPadding();
            }

            @Override // android.support.p036v7.widget.CardViewDelegate
            /* renamed from: b */
            public boolean mo22383b() {
                return CardView.this.getPreventCornerOverlap();
            }

            @Override // android.support.p036v7.widget.CardViewDelegate
            /* renamed from: a */
            public void mo22385a(int i3, int i4, int i5, int i6) {
                CardView.this.f3445d.set(i3, i4, i5, i6);
                CardView cardView = CardView.this;
                CardView.super.setPadding(i3 + cardView.f3444c.left, i4 + CardView.this.f3444c.top, i5 + CardView.this.f3444c.right, i6 + CardView.this.f3444c.bottom);
            }

            @Override // android.support.p036v7.widget.CardViewDelegate
            /* renamed from: a */
            public void mo22386a(int i3, int i4) {
                if (i3 > CardView.this.f3442a) {
                    CardView.super.setMinimumWidth(i3);
                }
                if (i4 > CardView.this.f3443b) {
                    CardView.super.setMinimumHeight(i4);
                }
            }

            @Override // android.support.p036v7.widget.CardViewDelegate
            /* renamed from: c */
            public Drawable mo22382c() {
                return this.f3450b;
            }

            @Override // android.support.p036v7.widget.CardViewDelegate
            /* renamed from: d */
            public View mo22381d() {
                return CardView.this;
            }
        };
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0571a.C0576e.CardView, i, C0571a.C0575d.CardView);
        if (obtainStyledAttributes.hasValue(C0571a.C0576e.CardView_cardBackgroundColor)) {
            colorStateList = obtainStyledAttributes.getColorStateList(C0571a.C0576e.CardView_cardBackgroundColor);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f3440e);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                i2 = getResources().getColor(C0571a.C0573b.cardview_light_background);
            } else {
                i2 = getResources().getColor(C0571a.C0573b.cardview_dark_background);
            }
            colorStateList = ColorStateList.valueOf(i2);
        }
        float dimension = obtainStyledAttributes.getDimension(C0571a.C0576e.CardView_cardCornerRadius, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(C0571a.C0576e.CardView_cardElevation, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(C0571a.C0576e.CardView_cardMaxElevation, 0.0f);
        this.f3446g = obtainStyledAttributes.getBoolean(C0571a.C0576e.CardView_cardUseCompatPadding, false);
        this.f3447h = obtainStyledAttributes.getBoolean(C0571a.C0576e.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0571a.C0576e.CardView_contentPadding, 0);
        this.f3444c.left = obtainStyledAttributes.getDimensionPixelSize(C0571a.C0576e.CardView_contentPaddingLeft, dimensionPixelSize);
        this.f3444c.top = obtainStyledAttributes.getDimensionPixelSize(C0571a.C0576e.CardView_contentPaddingTop, dimensionPixelSize);
        this.f3444c.right = obtainStyledAttributes.getDimensionPixelSize(C0571a.C0576e.CardView_contentPaddingRight, dimensionPixelSize);
        this.f3444c.bottom = obtainStyledAttributes.getDimensionPixelSize(C0571a.C0576e.CardView_contentPaddingBottom, dimensionPixelSize);
        float f = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f3442a = obtainStyledAttributes.getDimensionPixelSize(C0571a.C0576e.CardView_android_minWidth, 0);
        this.f3443b = obtainStyledAttributes.getDimensionPixelSize(C0571a.C0576e.CardView_android_minHeight, 0);
        obtainStyledAttributes.recycle();
        f3441f.mo22377a(this.f3448i, context, colorStateList, dimension, dimension2, f);
    }

    public boolean getUseCompatPadding() {
        return this.f3446g;
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f3446g != z) {
            this.f3446g = z;
            f3441f.mo22369g(this.f3448i);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!(f3441f instanceof CardViewApi21Impl)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f3441f.mo22375b(this.f3448i)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f3441f.mo22373c(this.f3448i)), View.MeasureSpec.getSize(i2)), mode2);
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.f3442a = i;
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.f3443b = i;
        super.setMinimumHeight(i);
    }

    public void setCardBackgroundColor(int i) {
        f3441f.mo22376a(this.f3448i, ColorStateList.valueOf(i));
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f3441f.mo22376a(this.f3448i, colorStateList);
    }

    public ColorStateList getCardBackgroundColor() {
        return f3441f.mo22367i(this.f3448i);
    }

    public int getContentPaddingLeft() {
        return this.f3444c.left;
    }

    public int getContentPaddingRight() {
        return this.f3444c.right;
    }

    public int getContentPaddingTop() {
        return this.f3444c.top;
    }

    public int getContentPaddingBottom() {
        return this.f3444c.bottom;
    }

    public void setRadius(float f) {
        f3441f.mo22378a(this.f3448i, f);
    }

    public float getRadius() {
        return f3441f.mo22371d(this.f3448i);
    }

    public void setCardElevation(float f) {
        f3441f.mo22372c(this.f3448i, f);
    }

    public float getCardElevation() {
        return f3441f.mo22370e(this.f3448i);
    }

    public void setMaxCardElevation(float f) {
        f3441f.mo22374b(this.f3448i, f);
    }

    public float getMaxCardElevation() {
        return f3441f.mo22379a(this.f3448i);
    }

    public boolean getPreventCornerOverlap() {
        return this.f3447h;
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f3447h) {
            this.f3447h = z;
            f3441f.mo22368h(this.f3448i);
        }
    }
}
