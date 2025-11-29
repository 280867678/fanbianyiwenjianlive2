package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.drawable.a;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R;
import com.google.android.material.internal.k;
import com.google.android.material.internal.l;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton {
    private static final String A0 = "MaterialButton";
    public static final int y0 = 1;
    public static final int z0 = 2;
    @Nullable
    private final b q0;
    @Px
    private int r0;
    private PorterDuff.Mode s0;
    private ColorStateList t0;
    private Drawable u0;
    @Px
    private int v0;
    @Px
    private int w0;
    private int x0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface IconGravity {
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    private boolean a() {
        return ViewCompat.y(this) == 1;
    }

    private boolean b() {
        b bVar = this.q0;
        return bVar != null && !bVar.g();
    }

    private void c() {
        Drawable drawable = this.u0;
        if (drawable != null) {
            this.u0 = drawable.mutate();
            a.a(this.u0, this.t0);
            PorterDuff.Mode mode = this.s0;
            if (mode != null) {
                a.a(this.u0, mode);
            }
            int i = this.v0;
            if (i == 0) {
                i = this.u0.getIntrinsicWidth();
            }
            int i2 = this.v0;
            if (i2 == 0) {
                i2 = this.u0.getIntrinsicHeight();
            }
            Drawable drawable2 = this.u0;
            int i3 = this.w0;
            drawable2.setBounds(i3, 0, i + i3, i2);
        }
        TextViewCompat.a(this, this.u0, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    @Px
    public int getCornerRadius() {
        if (b()) {
            return this.q0.a();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.u0;
    }

    public int getIconGravity() {
        return this.x0;
    }

    @Px
    public int getIconPadding() {
        return this.r0;
    }

    @Px
    public int getIconSize() {
        return this.v0;
    }

    public ColorStateList getIconTint() {
        return this.t0;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.s0;
    }

    public ColorStateList getRippleColor() {
        if (b()) {
            return this.q0.b();
        }
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (b()) {
            return this.q0.c();
        }
        return null;
    }

    @Px
    public int getStrokeWidth() {
        if (b()) {
            return this.q0.d();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.d0
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ColorStateList getSupportBackgroundTintList() {
        if (b()) {
            return this.q0.e();
        }
        return super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.d0
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (b()) {
            return this.q0.f();
        }
        return super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (Build.VERSION.SDK_INT < 21 && b()) {
            this.q0.a(canvas);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        b bVar;
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT == 21 && (bVar = this.q0) != null) {
            bVar.a(i4 - i2, i3 - i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.u0 != null && this.x0 == 2) {
            int measureText = (int) getPaint().measureText(getText().toString());
            int i3 = this.v0;
            if (i3 == 0) {
                i3 = this.u0.getIntrinsicWidth();
            }
            int measuredWidth = (((((getMeasuredWidth() - measureText) - ViewCompat.I(this)) - i3) - this.r0) - ViewCompat.J(this)) / 2;
            if (a()) {
                measuredWidth = -measuredWidth;
            }
            if (this.w0 != measuredWidth) {
                this.w0 = measuredWidth;
                c();
            }
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i) {
        if (b()) {
            this.q0.a(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!b()) {
            super.setBackgroundDrawable(drawable);
        } else if (drawable != getBackground()) {
            Log.i(A0, "Setting a custom background is not supported.");
            this.q0.h();
            super.setBackgroundDrawable(drawable);
        } else {
            getBackground().setState(drawable.getState());
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        setBackgroundDrawable(i != 0 ? androidx.appcompat.a.a.a.c(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCornerRadius(@Px int i) {
        if (b()) {
            this.q0.b(i);
        }
    }

    public void setCornerRadiusResource(@DimenRes int i) {
        if (b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.u0 != drawable) {
            this.u0 = drawable;
            c();
        }
    }

    public void setIconGravity(int i) {
        this.x0 = i;
    }

    public void setIconPadding(@Px int i) {
        if (this.r0 != i) {
            this.r0 = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(@DrawableRes int i) {
        setIcon(i != 0 ? androidx.appcompat.a.a.a.c(getContext(), i) : null);
    }

    public void setIconSize(@Px int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.v0 != i) {
            this.v0 = i;
            c();
        }
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.t0 != colorStateList) {
            this.t0 = colorStateList;
            c();
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.s0 != mode) {
            this.s0 = mode;
            c();
        }
    }

    public void setIconTintResource(@ColorRes int i) {
        setIconTint(androidx.appcompat.a.a.a.b(getContext(), i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (b()) {
            this.q0.a(colorStateList);
        }
    }

    public void setRippleColorResource(@ColorRes int i) {
        if (b()) {
            setRippleColor(androidx.appcompat.a.a.a.b(getContext(), i));
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (b()) {
            this.q0.b(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i) {
        if (b()) {
            setStrokeColor(androidx.appcompat.a.a.a.b(getContext(), i));
        }
    }

    public void setStrokeWidth(@Px int i) {
        if (b()) {
            this.q0.c(i);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i) {
        if (b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.d0
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (b()) {
            this.q0.c(colorStateList);
        } else if (this.q0 != null) {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.d0
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (b()) {
            this.q0.a(mode);
        } else if (this.q0 != null) {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray c2 = k.c(context, attributeSet, R.styleable.MaterialButton, i, R.style.Widget_MaterialComponents_Button, new int[0]);
        this.r0 = c2.getDimensionPixelSize(R.styleable.MaterialButton_iconPadding, 0);
        this.s0 = l.a(c2.getInt(R.styleable.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.t0 = com.google.android.material.f.a.a(getContext(), c2, R.styleable.MaterialButton_iconTint);
        this.u0 = com.google.android.material.f.a.b(getContext(), c2, R.styleable.MaterialButton_icon);
        this.x0 = c2.getInteger(R.styleable.MaterialButton_iconGravity, 1);
        this.v0 = c2.getDimensionPixelSize(R.styleable.MaterialButton_iconSize, 0);
        this.q0 = new b(this);
        this.q0.a(c2);
        c2.recycle();
        setCompoundDrawablePadding(this.r0);
        c();
    }
}
