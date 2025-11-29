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
import androidx.cardview.C0296R;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: e */
    private static final int[] f1867e = {16842801};

    /* renamed from: f */
    private static final CardViewImpl f1868f;

    /* renamed from: a */
    int f1869a;

    /* renamed from: b */
    int f1870b;

    /* renamed from: c */
    final Rect f1871c;

    /* renamed from: d */
    final Rect f1872d;

    /* renamed from: g */
    private boolean f1873g;

    /* renamed from: h */
    private boolean f1874h;

    /* renamed from: i */
    private final CardViewDelegate f1875i;

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f1868f = new CardViewApi21Impl();
        } else if (Build.VERSION.SDK_INT >= 17) {
            f1868f = new CardViewApi17Impl();
        } else {
            f1868f = new CardViewBaseImpl();
        }
        f1868f.mo37209a();
    }

    public CardView(@NonNull Context context) {
        this(context, null);
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0296R.attr.cardViewStyle);
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ColorStateList colorStateList;
        int i2;
        this.f1871c = new Rect();
        this.f1872d = new Rect();
        this.f1875i = new CardViewDelegate() { // from class: androidx.cardview.widget.CardView.1

            /* renamed from: b */
            private Drawable f1877b;

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: a */
            public void mo37213a(Drawable drawable) {
                this.f1877b = drawable;
                CardView.this.setBackgroundDrawable(drawable);
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: a */
            public boolean mo37216a() {
                return CardView.this.getUseCompatPadding();
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: b */
            public boolean mo37212b() {
                return CardView.this.getPreventCornerOverlap();
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: a */
            public void mo37214a(int i3, int i4, int i5, int i6) {
                CardView.this.f1872d.set(i3, i4, i5, i6);
                CardView cardView = CardView.this;
                CardView.super.setPadding(i3 + cardView.f1871c.left, i4 + CardView.this.f1871c.top, i5 + CardView.this.f1871c.right, i6 + CardView.this.f1871c.bottom);
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: a */
            public void mo37215a(int i3, int i4) {
                if (i3 > CardView.this.f1869a) {
                    CardView.super.setMinimumWidth(i3);
                }
                if (i4 > CardView.this.f1870b) {
                    CardView.super.setMinimumHeight(i4);
                }
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: c */
            public Drawable mo37211c() {
                return this.f1877b;
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: d */
            public View mo37210d() {
                return CardView.this;
            }
        };
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0296R.styleable.CardView, i, C0296R.style.CardView);
        if (obtainStyledAttributes.hasValue(C0296R.styleable.CardView_cardBackgroundColor)) {
            colorStateList = obtainStyledAttributes.getColorStateList(C0296R.styleable.CardView_cardBackgroundColor);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f1867e);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                i2 = getResources().getColor(C0296R.color.cardview_light_background);
            } else {
                i2 = getResources().getColor(C0296R.color.cardview_dark_background);
            }
            colorStateList = ColorStateList.valueOf(i2);
        }
        float dimension = obtainStyledAttributes.getDimension(C0296R.styleable.CardView_cardCornerRadius, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(C0296R.styleable.CardView_cardElevation, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(C0296R.styleable.CardView_cardMaxElevation, 0.0f);
        this.f1873g = obtainStyledAttributes.getBoolean(C0296R.styleable.CardView_cardUseCompatPadding, false);
        this.f1874h = obtainStyledAttributes.getBoolean(C0296R.styleable.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0296R.styleable.CardView_contentPadding, 0);
        this.f1871c.left = obtainStyledAttributes.getDimensionPixelSize(C0296R.styleable.CardView_contentPaddingLeft, dimensionPixelSize);
        this.f1871c.top = obtainStyledAttributes.getDimensionPixelSize(C0296R.styleable.CardView_contentPaddingTop, dimensionPixelSize);
        this.f1871c.right = obtainStyledAttributes.getDimensionPixelSize(C0296R.styleable.CardView_contentPaddingRight, dimensionPixelSize);
        this.f1871c.bottom = obtainStyledAttributes.getDimensionPixelSize(C0296R.styleable.CardView_contentPaddingBottom, dimensionPixelSize);
        float f = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f1869a = obtainStyledAttributes.getDimensionPixelSize(C0296R.styleable.CardView_android_minWidth, 0);
        this.f1870b = obtainStyledAttributes.getDimensionPixelSize(C0296R.styleable.CardView_android_minHeight, 0);
        obtainStyledAttributes.recycle();
        f1868f.mo37206a(this.f1875i, context, colorStateList, dimension, dimension2, f);
    }

    public boolean getUseCompatPadding() {
        return this.f1873g;
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f1873g != z) {
            this.f1873g = z;
            f1868f.mo37197g(this.f1875i);
        }
    }

    /* renamed from: a */
    public void m37223a(@AbstractC0059Px int i, @AbstractC0059Px int i2, @AbstractC0059Px int i3, @AbstractC0059Px int i4) {
        this.f1871c.set(i, i2, i3, i4);
        f1868f.mo37198f(this.f1875i);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!(f1868f instanceof CardViewApi21Impl)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f1868f.mo37204b(this.f1875i)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f1868f.mo37202c(this.f1875i)), View.MeasureSpec.getSize(i2)), mode2);
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.f1869a = i;
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.f1870b = i;
        super.setMinimumHeight(i);
    }

    public void setCardBackgroundColor(@ColorInt int i) {
        f1868f.mo37205a(this.f1875i, ColorStateList.valueOf(i));
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        f1868f.mo37205a(this.f1875i, colorStateList);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return f1868f.mo37195i(this.f1875i);
    }

    @AbstractC0059Px
    public int getContentPaddingLeft() {
        return this.f1871c.left;
    }

    @AbstractC0059Px
    public int getContentPaddingRight() {
        return this.f1871c.right;
    }

    @AbstractC0059Px
    public int getContentPaddingTop() {
        return this.f1871c.top;
    }

    @AbstractC0059Px
    public int getContentPaddingBottom() {
        return this.f1871c.bottom;
    }

    public void setRadius(float f) {
        f1868f.mo37207a(this.f1875i, f);
    }

    public float getRadius() {
        return f1868f.mo37200d(this.f1875i);
    }

    public void setCardElevation(float f) {
        f1868f.mo37201c(this.f1875i, f);
    }

    public float getCardElevation() {
        return f1868f.mo37199e(this.f1875i);
    }

    public void setMaxCardElevation(float f) {
        f1868f.mo37203b(this.f1875i, f);
    }

    public float getMaxCardElevation() {
        return f1868f.mo37208a(this.f1875i);
    }

    public boolean getPreventCornerOverlap() {
        return this.f1874h;
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f1874h) {
            this.f1874h = z;
            f1868f.mo37196h(this.f1875i);
        }
    }
}
