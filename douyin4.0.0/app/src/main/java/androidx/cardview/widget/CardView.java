package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.C0301R;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: e */
    private static final int[] f1859e = {16842801};

    /* renamed from: f */
    private static final CardViewImpl f1860f;

    /* renamed from: a */
    int f1861a;

    /* renamed from: b */
    int f1862b;

    /* renamed from: c */
    final Rect f1863c;

    /* renamed from: d */
    final Rect f1864d;

    /* renamed from: g */
    private boolean f1865g;

    /* renamed from: h */
    private boolean f1866h;

    /* renamed from: i */
    private final CardViewDelegate f1867i;

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f1860f = new CardViewApi21Impl();
        } else if (Build.VERSION.SDK_INT >= 17) {
            f1860f = new CardViewApi17Impl();
        } else {
            f1860f = new CardViewBaseImpl();
        }
        f1860f.mo42131a();
    }

    public CardView(@NonNull Context context) {
        this(context, null);
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0301R.attr.cardViewStyle);
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ColorStateList colorStateList;
        int i2;
        this.f1863c = new Rect();
        this.f1864d = new Rect();
        this.f1867i = new CardViewDelegate() { // from class: androidx.cardview.widget.CardView.1

            /* renamed from: b */
            private Drawable f1869b;

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: a */
            public void mo42135a(Drawable drawable) {
                this.f1869b = drawable;
                CardView.this.setBackgroundDrawable(drawable);
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: a */
            public boolean mo42138a() {
                return CardView.this.getUseCompatPadding();
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: b */
            public boolean mo42134b() {
                return CardView.this.getPreventCornerOverlap();
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: a */
            public void mo42136a(int i3, int i4, int i5, int i6) {
                CardView.this.f1864d.set(i3, i4, i5, i6);
                CardView cardView = CardView.this;
                CardView.super.setPadding(i3 + cardView.f1863c.left, i4 + CardView.this.f1863c.top, i5 + CardView.this.f1863c.right, i6 + CardView.this.f1863c.bottom);
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: a */
            public void mo42137a(int i3, int i4) {
                if (i3 > CardView.this.f1861a) {
                    CardView.super.setMinimumWidth(i3);
                }
                if (i4 > CardView.this.f1862b) {
                    CardView.super.setMinimumHeight(i4);
                }
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: c */
            public Drawable mo42133c() {
                return this.f1869b;
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: d */
            public View mo42132d() {
                return CardView.this;
            }
        };
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0301R.styleable.CardView, i, C0301R.style.CardView);
        if (obtainStyledAttributes.hasValue(C0301R.styleable.CardView_cardBackgroundColor)) {
            colorStateList = obtainStyledAttributes.getColorStateList(C0301R.styleable.CardView_cardBackgroundColor);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f1859e);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                i2 = getResources().getColor(C0301R.color.cardview_light_background);
            } else {
                i2 = getResources().getColor(C0301R.color.cardview_dark_background);
            }
            colorStateList = ColorStateList.valueOf(i2);
        }
        float dimension = obtainStyledAttributes.getDimension(C0301R.styleable.CardView_cardCornerRadius, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(C0301R.styleable.CardView_cardElevation, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(C0301R.styleable.CardView_cardMaxElevation, 0.0f);
        this.f1865g = obtainStyledAttributes.getBoolean(C0301R.styleable.CardView_cardUseCompatPadding, false);
        this.f1866h = obtainStyledAttributes.getBoolean(C0301R.styleable.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0301R.styleable.CardView_contentPadding, 0);
        this.f1863c.left = obtainStyledAttributes.getDimensionPixelSize(C0301R.styleable.CardView_contentPaddingLeft, dimensionPixelSize);
        this.f1863c.top = obtainStyledAttributes.getDimensionPixelSize(C0301R.styleable.CardView_contentPaddingTop, dimensionPixelSize);
        this.f1863c.right = obtainStyledAttributes.getDimensionPixelSize(C0301R.styleable.CardView_contentPaddingRight, dimensionPixelSize);
        this.f1863c.bottom = obtainStyledAttributes.getDimensionPixelSize(C0301R.styleable.CardView_contentPaddingBottom, dimensionPixelSize);
        float f = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f1861a = obtainStyledAttributes.getDimensionPixelSize(C0301R.styleable.CardView_android_minWidth, 0);
        this.f1862b = obtainStyledAttributes.getDimensionPixelSize(C0301R.styleable.CardView_android_minHeight, 0);
        obtainStyledAttributes.recycle();
        f1860f.mo42128a(this.f1867i, context, colorStateList, dimension, dimension2, f);
    }

    public boolean getUseCompatPadding() {
        return this.f1865g;
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f1865g != z) {
            this.f1865g = z;
            f1860f.mo42119g(this.f1867i);
        }
    }

    /* renamed from: a */
    public void m42145a(@AbstractC0059Px int i, @AbstractC0059Px int i2, @AbstractC0059Px int i3, @AbstractC0059Px int i4) {
        this.f1863c.set(i, i2, i3, i4);
        f1860f.mo42120f(this.f1867i);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!(f1860f instanceof CardViewApi21Impl)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f1860f.mo42126b(this.f1867i)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f1860f.mo42124c(this.f1867i)), View.MeasureSpec.getSize(i2)), mode2);
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.f1861a = i;
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.f1862b = i;
        super.setMinimumHeight(i);
    }

    public void setCardBackgroundColor(@ColorInt int i) {
        f1860f.mo42127a(this.f1867i, ColorStateList.valueOf(i));
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        f1860f.mo42127a(this.f1867i, colorStateList);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return f1860f.mo42117i(this.f1867i);
    }

    @AbstractC0059Px
    public int getContentPaddingLeft() {
        return this.f1863c.left;
    }

    @AbstractC0059Px
    public int getContentPaddingRight() {
        return this.f1863c.right;
    }

    @AbstractC0059Px
    public int getContentPaddingTop() {
        return this.f1863c.top;
    }

    @AbstractC0059Px
    public int getContentPaddingBottom() {
        return this.f1863c.bottom;
    }

    public void setRadius(float f) {
        f1860f.mo42129a(this.f1867i, f);
    }

    public float getRadius() {
        return f1860f.mo42122d(this.f1867i);
    }

    public void setCardElevation(float f) {
        f1860f.mo42123c(this.f1867i, f);
    }

    public float getCardElevation() {
        return f1860f.mo42121e(this.f1867i);
    }

    public void setMaxCardElevation(float f) {
        f1860f.mo42125b(this.f1867i, f);
    }

    public float getMaxCardElevation() {
        return f1860f.mo42130a(this.f1867i);
    }

    public boolean getPreventCornerOverlap() {
        return this.f1866h;
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f1866h) {
            this.f1866h = z;
            f1860f.mo42118h(this.f1867i);
        }
    }
}
