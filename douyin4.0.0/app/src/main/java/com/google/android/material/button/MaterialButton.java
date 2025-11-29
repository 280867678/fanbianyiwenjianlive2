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
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.C4209R;
import com.google.android.material.internal.C4310l;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p227f.MaterialResources;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton {

    /* renamed from: a */
    public static final int f24008a = 1;

    /* renamed from: b */
    public static final int f24009b = 2;

    /* renamed from: c */
    private static final String f24010c = "MaterialButton";
    @Nullable

    /* renamed from: e */
    private final MaterialButtonHelper f24011e;
    @AbstractC0059Px

    /* renamed from: f */
    private int f24012f;

    /* renamed from: g */
    private PorterDuff.Mode f24013g;

    /* renamed from: h */
    private ColorStateList f24014h;

    /* renamed from: i */
    private Drawable f24015i;
    @AbstractC0059Px

    /* renamed from: j */
    private int f24016j;
    @AbstractC0059Px

    /* renamed from: k */
    private int f24017k;

    /* renamed from: l */
    private int f24018l;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface IconGravity {
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4209R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray a = ThemeEnforcement.m17220a(context, attributeSet, C4209R.styleable.MaterialButton, i, C4209R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f24012f = a.getDimensionPixelSize(C4209R.styleable.MaterialButton_iconPadding, 0);
        this.f24013g = C4310l.m17211a(a.getInt(C4209R.styleable.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f24014h = MaterialResources.m17558a(getContext(), a, C4209R.styleable.MaterialButton_iconTint);
        this.f24015i = MaterialResources.m17556b(getContext(), a, C4209R.styleable.MaterialButton_icon);
        this.f24018l = a.getInteger(C4209R.styleable.MaterialButton_iconGravity, 1);
        this.f24016j = a.getDimensionPixelSize(C4209R.styleable.MaterialButton_iconSize, 0);
        this.f24011e = new MaterialButtonHelper(this);
        this.f24011e.m17825a(a);
        a.recycle();
        setCompoundDrawablePadding(this.f24012f);
        m17831b();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (Build.VERSION.SDK_INT < 21 && m17830c()) {
            this.f24011e.m17824a(canvas);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (m17830c()) {
            this.f24011e.m17826a(colorStateList);
        } else if (this.f24011e != null) {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ColorStateList getSupportBackgroundTintList() {
        if (m17830c()) {
            return this.f24011e.m17818c();
        }
        return super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (m17830c()) {
            this.f24011e.m17823a(mode);
        } else if (this.f24011e != null) {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (m17830c()) {
            return this.f24011e.m17815d();
        }
        return super.getSupportBackgroundTintMode();
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i) {
        if (m17830c()) {
            this.f24011e.m17828a(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        setBackgroundDrawable(i != 0 ? AppCompatResources.m43834b(getContext(), i) : null);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m17830c()) {
            super.setBackgroundDrawable(drawable);
        } else if (drawable != getBackground()) {
            Log.i(f24010c, "Setting a custom background is not supported.");
            this.f24011e.m17829a();
            super.setBackgroundDrawable(drawable);
        } else {
            getBackground().setState(drawable.getState());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        MaterialButtonHelper bVar;
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT == 21 && (bVar = this.f24011e) != null) {
            bVar.m17827a(i4 - i2, i3 - i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f24015i != null && this.f24018l == 2) {
            int measureText = (int) getPaint().measureText(getText().toString());
            int i3 = this.f24016j;
            if (i3 == 0) {
                i3 = this.f24015i.getIntrinsicWidth();
            }
            int measuredWidth = (((((getMeasuredWidth() - measureText) - ViewCompat.m38940x(this)) - i3) - this.f24012f) - ViewCompat.m38941w(this)) / 2;
            if (m17832a()) {
                measuredWidth = -measuredWidth;
            }
            if (this.f24017k != measuredWidth) {
                this.f24017k = measuredWidth;
                m17831b();
            }
        }
    }

    /* renamed from: a */
    private boolean m17832a() {
        return ViewCompat.m38953p(this) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setIconPadding(@AbstractC0059Px int i) {
        if (this.f24012f != i) {
            this.f24012f = i;
            setCompoundDrawablePadding(i);
        }
    }

    @AbstractC0059Px
    public int getIconPadding() {
        return this.f24012f;
    }

    public void setIconSize(@AbstractC0059Px int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.f24016j != i) {
            this.f24016j = i;
            m17831b();
        }
    }

    @AbstractC0059Px
    public int getIconSize() {
        return this.f24016j;
    }

    public void setIcon(Drawable drawable) {
        if (this.f24015i != drawable) {
            this.f24015i = drawable;
            m17831b();
        }
    }

    public void setIconResource(@DrawableRes int i) {
        setIcon(i != 0 ? AppCompatResources.m43834b(getContext(), i) : null);
    }

    public Drawable getIcon() {
        return this.f24015i;
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f24014h != colorStateList) {
            this.f24014h = colorStateList;
            m17831b();
        }
    }

    public void setIconTintResource(@ColorRes int i) {
        setIconTint(AppCompatResources.m43836a(getContext(), i));
    }

    public ColorStateList getIconTint() {
        return this.f24014h;
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f24013g != mode) {
            this.f24013g = mode;
            m17831b();
        }
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f24013g;
    }

    /* renamed from: b */
    private void m17831b() {
        Drawable drawable = this.f24015i;
        if (drawable != null) {
            this.f24015i = drawable.mutate();
            DrawableCompat.m39487a(this.f24015i, this.f24014h);
            PorterDuff.Mode mode = this.f24013g;
            if (mode != null) {
                DrawableCompat.m39484a(this.f24015i, mode);
            }
            int i = this.f24016j;
            if (i == 0) {
                i = this.f24015i.getIntrinsicWidth();
            }
            int i2 = this.f24016j;
            if (i2 == 0) {
                i2 = this.f24015i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f24015i;
            int i3 = this.f24017k;
            drawable2.setBounds(i3, 0, i + i3, i2);
        }
        TextViewCompat.m38261a(this, this.f24015i, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (m17830c()) {
            this.f24011e.m17819b(colorStateList);
        }
    }

    public void setRippleColorResource(@ColorRes int i) {
        if (m17830c()) {
            setRippleColor(AppCompatResources.m43836a(getContext(), i));
        }
    }

    public ColorStateList getRippleColor() {
        if (m17830c()) {
            return this.f24011e.m17814e();
        }
        return null;
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (m17830c()) {
            this.f24011e.m17816c(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i) {
        if (m17830c()) {
            setStrokeColor(AppCompatResources.m43836a(getContext(), i));
        }
    }

    public ColorStateList getStrokeColor() {
        if (m17830c()) {
            return this.f24011e.m17813f();
        }
        return null;
    }

    public void setStrokeWidth(@AbstractC0059Px int i) {
        if (m17830c()) {
            this.f24011e.m17820b(i);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i) {
        if (m17830c()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @AbstractC0059Px
    public int getStrokeWidth() {
        if (m17830c()) {
            return this.f24011e.m17812g();
        }
        return 0;
    }

    public void setCornerRadius(@AbstractC0059Px int i) {
        if (m17830c()) {
            this.f24011e.m17817c(i);
        }
    }

    public void setCornerRadiusResource(@DimenRes int i) {
        if (m17830c()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @AbstractC0059Px
    public int getCornerRadius() {
        if (m17830c()) {
            return this.f24011e.m17811h();
        }
        return 0;
    }

    public int getIconGravity() {
        return this.f24018l;
    }

    public void setIconGravity(int i) {
        this.f24018l = i;
    }

    /* renamed from: c */
    private boolean m17830c() {
        MaterialButtonHelper bVar = this.f24011e;
        return bVar != null && !bVar.m17821b();
    }
}
