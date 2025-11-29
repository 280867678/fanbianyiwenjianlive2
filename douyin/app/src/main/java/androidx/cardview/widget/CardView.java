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
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.cardview.R;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {
    private static final int[] v0 = {16842801};
    private static final e w0;
    private boolean o0;
    private boolean p0;
    int q0;
    int r0;
    final Rect s0;
    final Rect t0;
    private final d u0;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            w0 = new b();
        } else if (i >= 17) {
            w0 = new androidx.cardview.widget.a();
        } else {
            w0 = new c();
        }
        w0.a();
    }

    public CardView(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return w0.e(this.u0);
    }

    public float getCardElevation() {
        return w0.a(this.u0);
    }

    @Px
    public int getContentPaddingBottom() {
        return this.s0.bottom;
    }

    @Px
    public int getContentPaddingLeft() {
        return this.s0.left;
    }

    @Px
    public int getContentPaddingRight() {
        return this.s0.right;
    }

    @Px
    public int getContentPaddingTop() {
        return this.s0.top;
    }

    public float getMaxCardElevation() {
        return w0.d(this.u0);
    }

    public boolean getPreventCornerOverlap() {
        return this.p0;
    }

    public float getRadius() {
        return w0.b(this.u0);
    }

    public boolean getUseCompatPadding() {
        return this.o0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!(w0 instanceof b)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(w0.h(this.u0)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(w0.g(this.u0)), View.MeasureSpec.getSize(i2)), mode2);
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(@ColorInt int i) {
        w0.a(this.u0, ColorStateList.valueOf(i));
    }

    public void setCardElevation(float f) {
        w0.b(this.u0, f);
    }

    public void setMaxCardElevation(float f) {
        w0.c(this.u0, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.r0 = i;
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.q0 = i;
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.p0) {
            this.p0 = z;
            w0.i(this.u0);
        }
    }

    public void setRadius(float f) {
        w0.a(this.u0, f);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            w0.c(this.u0);
        }
    }

    /* loaded from: classes.dex */
    class a implements d {

        /* renamed from: a  reason: collision with root package name */
        private Drawable f319a;

        a() {
        }

        @Override // androidx.cardview.widget.d
        public void a(Drawable drawable) {
            this.f319a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.d
        public boolean b() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.d
        public Drawable c() {
            return this.f319a;
        }

        @Override // androidx.cardview.widget.d
        public View d() {
            return CardView.this;
        }

        @Override // androidx.cardview.widget.d
        public boolean a() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.d
        public void a(int i, int i2, int i3, int i4) {
            CardView.this.t0.set(i, i2, i3, i4);
            CardView cardView = CardView.this;
            Rect rect = cardView.s0;
            CardView.super.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
        }

        @Override // androidx.cardview.widget.d
        public void a(int i, int i2) {
            CardView cardView = CardView.this;
            if (i > cardView.q0) {
                CardView.super.setMinimumWidth(i);
            }
            CardView cardView2 = CardView.this;
            if (i2 > cardView2.r0) {
                CardView.super.setMinimumHeight(i2);
            }
        }
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.cardViewStyle);
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        w0.a(this.u0, colorStateList);
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2;
        ColorStateList valueOf;
        this.s0 = new Rect();
        this.t0 = new Rect();
        this.u0 = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CardView, i, R.style.CardView);
        if (obtainStyledAttributes.hasValue(R.styleable.CardView_cardBackgroundColor)) {
            valueOf = obtainStyledAttributes.getColorStateList(R.styleable.CardView_cardBackgroundColor);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(v0);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                i2 = getResources().getColor(R.color.cardview_light_background);
            } else {
                i2 = getResources().getColor(R.color.cardview_dark_background);
            }
            valueOf = ColorStateList.valueOf(i2);
        }
        float dimension = obtainStyledAttributes.getDimension(R.styleable.CardView_cardCornerRadius, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(R.styleable.CardView_cardElevation, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(R.styleable.CardView_cardMaxElevation, 0.0f);
        this.o0 = obtainStyledAttributes.getBoolean(R.styleable.CardView_cardUseCompatPadding, false);
        this.p0 = obtainStyledAttributes.getBoolean(R.styleable.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.CardView_contentPadding, 0);
        this.s0.left = obtainStyledAttributes.getDimensionPixelSize(R.styleable.CardView_contentPaddingLeft, dimensionPixelSize);
        this.s0.top = obtainStyledAttributes.getDimensionPixelSize(R.styleable.CardView_contentPaddingTop, dimensionPixelSize);
        this.s0.right = obtainStyledAttributes.getDimensionPixelSize(R.styleable.CardView_contentPaddingRight, dimensionPixelSize);
        this.s0.bottom = obtainStyledAttributes.getDimensionPixelSize(R.styleable.CardView_contentPaddingBottom, dimensionPixelSize);
        float f = dimension2 > dimension3 ? dimension2 : dimension3;
        this.q0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.CardView_android_minWidth, 0);
        this.r0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.CardView_android_minHeight, 0);
        obtainStyledAttributes.recycle();
        w0.a(this.u0, context, valueOf, dimension, dimension2, f);
    }

    public void a(@Px int i, @Px int i2, @Px int i3, @Px int i4) {
        this.s0.set(i, i2, i3, i4);
        w0.f(this.u0);
    }
}
