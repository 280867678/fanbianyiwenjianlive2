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
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.C0187R;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: a */
    public static final int[] f1482a = {16842801};

    /* renamed from: b */
    public static final CardViewImpl f1483b;

    /* renamed from: c */
    public boolean f1484c;

    /* renamed from: d */
    public boolean f1485d;

    /* renamed from: e */
    public int f1486e;

    /* renamed from: f */
    public int f1487f;

    /* renamed from: g */
    public final Rect f1488g;

    /* renamed from: h */
    public final Rect f1489h;

    /* renamed from: i */
    public final CardViewDelegate f1490i;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            f1483b = new CardViewApi21Impl();
        } else if (i >= 17) {
            f1483b = new CardViewApi17Impl();
        } else {
            f1483b = new CardViewBaseImpl();
        }
        f1483b.mo41531a();
    }

    public CardView(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return f1483b.mo41524c(this.f1490i);
    }

    public float getCardElevation() {
        return f1483b.mo41520f(this.f1490i);
    }

    @AbstractC0070Px
    public int getContentPaddingBottom() {
        return this.f1488g.bottom;
    }

    @AbstractC0070Px
    public int getContentPaddingLeft() {
        return this.f1488g.left;
    }

    @AbstractC0070Px
    public int getContentPaddingRight() {
        return this.f1488g.right;
    }

    @AbstractC0070Px
    public int getContentPaddingTop() {
        return this.f1488g.top;
    }

    public float getMaxCardElevation() {
        return f1483b.mo41526b(this.f1490i);
    }

    public boolean getPreventCornerOverlap() {
        return this.f1485d;
    }

    public float getRadius() {
        return f1483b.mo41530a(this.f1490i);
    }

    public boolean getUseCompatPadding() {
        return this.f1484c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (!(f1483b instanceof CardViewApi21Impl)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f1483b.mo41517i(this.f1490i)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f1483b.mo41522d(this.f1490i)), View.MeasureSpec.getSize(i2)), mode2);
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(@ColorInt int i) {
        f1483b.mo41527a(this.f1490i, ColorStateList.valueOf(i));
    }

    public void setCardElevation(float f) {
        f1483b.mo41525b(this.f1490i, f);
    }

    public void setMaxCardElevation(float f) {
        f1483b.mo41523c(this.f1490i, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.f1487f = i;
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.f1486e = i;
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f1485d) {
            this.f1485d = z;
            f1483b.mo41521e(this.f1490i);
        }
    }

    public void setRadius(float f) {
        f1483b.mo41529a(this.f1490i, f);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f1484c != z) {
            this.f1484c = z;
            f1483b.mo41519g(this.f1490i);
        }
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0187R.attr.cardViewStyle);
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        f1483b.mo41527a(this.f1490i, colorStateList);
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2;
        ColorStateList valueOf;
        this.f1488g = new Rect();
        this.f1489h = new Rect();
        this.f1490i = new CardViewDelegate() { // from class: androidx.cardview.widget.CardView.1

            /* renamed from: a */
            public Drawable f1491a;

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: a */
            public void mo41535a(Drawable drawable) {
                this.f1491a = drawable;
                CardView.this.setBackgroundDrawable(drawable);
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: b */
            public Drawable mo41534b() {
                return this.f1491a;
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: c */
            public boolean mo41533c() {
                return CardView.this.getPreventCornerOverlap();
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: d */
            public View mo41532d() {
                return CardView.this;
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: a */
            public boolean mo41538a() {
                return CardView.this.getUseCompatPadding();
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: a */
            public void mo41536a(int i3, int i4, int i5, int i6) {
                CardView.this.f1489h.set(i3, i4, i5, i6);
                CardView cardView = CardView.this;
                Rect rect = cardView.f1488g;
                CardView.super.setPadding(i3 + rect.left, i4 + rect.top, i5 + rect.right, i6 + rect.bottom);
            }

            @Override // androidx.cardview.widget.CardViewDelegate
            /* renamed from: a */
            public void mo41537a(int i3, int i4) {
                CardView cardView = CardView.this;
                if (i3 > cardView.f1486e) {
                    CardView.super.setMinimumWidth(i3);
                }
                CardView cardView2 = CardView.this;
                if (i4 > cardView2.f1487f) {
                    CardView.super.setMinimumHeight(i4);
                }
            }
        };
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0187R.styleable.CardView, i, C0187R.C0189style.CardView);
        if (obtainStyledAttributes.hasValue(C0187R.styleable.CardView_cardBackgroundColor)) {
            valueOf = obtainStyledAttributes.getColorStateList(C0187R.styleable.CardView_cardBackgroundColor);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f1482a);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                i2 = getResources().getColor(C0187R.C0188color.cardview_light_background);
            } else {
                i2 = getResources().getColor(C0187R.C0188color.cardview_dark_background);
            }
            valueOf = ColorStateList.valueOf(i2);
        }
        ColorStateList colorStateList = valueOf;
        float dimension = obtainStyledAttributes.getDimension(C0187R.styleable.CardView_cardCornerRadius, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(C0187R.styleable.CardView_cardElevation, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(C0187R.styleable.CardView_cardMaxElevation, 0.0f);
        this.f1484c = obtainStyledAttributes.getBoolean(C0187R.styleable.CardView_cardUseCompatPadding, false);
        this.f1485d = obtainStyledAttributes.getBoolean(C0187R.styleable.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0187R.styleable.CardView_contentPadding, 0);
        this.f1488g.left = obtainStyledAttributes.getDimensionPixelSize(C0187R.styleable.CardView_contentPaddingLeft, dimensionPixelSize);
        this.f1488g.top = obtainStyledAttributes.getDimensionPixelSize(C0187R.styleable.CardView_contentPaddingTop, dimensionPixelSize);
        this.f1488g.right = obtainStyledAttributes.getDimensionPixelSize(C0187R.styleable.CardView_contentPaddingRight, dimensionPixelSize);
        this.f1488g.bottom = obtainStyledAttributes.getDimensionPixelSize(C0187R.styleable.CardView_contentPaddingBottom, dimensionPixelSize);
        float f = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f1486e = obtainStyledAttributes.getDimensionPixelSize(C0187R.styleable.CardView_android_minWidth, 0);
        this.f1487f = obtainStyledAttributes.getDimensionPixelSize(C0187R.styleable.CardView_android_minHeight, 0);
        obtainStyledAttributes.recycle();
        f1483b.mo41528a(this.f1490i, context, colorStateList, dimension, dimension2, f);
    }

    /* renamed from: a */
    public void m41545a(@AbstractC0070Px int i, @AbstractC0070Px int i2, @AbstractC0070Px int i3, @AbstractC0070Px int i4) {
        this.f1488g.set(i, i2, i3, i4);
        f1483b.mo41518h(this.f1490i);
    }
}
