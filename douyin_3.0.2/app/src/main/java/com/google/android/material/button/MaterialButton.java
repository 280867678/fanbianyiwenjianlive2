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
import com.google.android.material.C3846R;
import com.google.android.material.internal.C3947l;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p207f.MaterialResources;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton {

    /* renamed from: a */
    public static final int f21982a = 1;

    /* renamed from: b */
    public static final int f21983b = 2;

    /* renamed from: c */
    private static final String f21984c = "MaterialButton";
    @Nullable

    /* renamed from: e */
    private final MaterialButtonHelper f21985e;
    @AbstractC0059Px

    /* renamed from: f */
    private int f21986f;

    /* renamed from: g */
    private PorterDuff.Mode f21987g;

    /* renamed from: h */
    private ColorStateList f21988h;

    /* renamed from: i */
    private Drawable f21989i;
    @AbstractC0059Px

    /* renamed from: j */
    private int f21990j;
    @AbstractC0059Px

    /* renamed from: k */
    private int f21991k;

    /* renamed from: l */
    private int f21992l;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface IconGravity {
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3846R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray a = ThemeEnforcement.m14635a(context, attributeSet, C3846R.styleable.MaterialButton, i, C3846R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f21986f = a.getDimensionPixelSize(C3846R.styleable.MaterialButton_iconPadding, 0);
        this.f21987g = C3947l.m14626a(a.getInt(C3846R.styleable.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f21988h = MaterialResources.m14973a(getContext(), a, C3846R.styleable.MaterialButton_iconTint);
        this.f21989i = MaterialResources.m14971b(getContext(), a, C3846R.styleable.MaterialButton_icon);
        this.f21992l = a.getInteger(C3846R.styleable.MaterialButton_iconGravity, 1);
        this.f21990j = a.getDimensionPixelSize(C3846R.styleable.MaterialButton_iconSize, 0);
        this.f21985e = new MaterialButtonHelper(this);
        this.f21985e.m15240a(a);
        a.recycle();
        setCompoundDrawablePadding(this.f21986f);
        m15246b();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (Build.VERSION.SDK_INT < 21 && m15245c()) {
            this.f21985e.m15239a(canvas);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (m15245c()) {
            this.f21985e.m15241a(colorStateList);
        } else if (this.f21985e != null) {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ColorStateList getSupportBackgroundTintList() {
        if (m15245c()) {
            return this.f21985e.m15233c();
        }
        return super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (m15245c()) {
            this.f21985e.m15238a(mode);
        } else if (this.f21985e != null) {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (m15245c()) {
            return this.f21985e.m15230d();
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
        if (m15245c()) {
            this.f21985e.m15243a(i);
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
        setBackgroundDrawable(i != 0 ? AppCompatResources.m38901b(getContext(), i) : null);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m15245c()) {
            super.setBackgroundDrawable(drawable);
        } else if (drawable != getBackground()) {
            Log.i(f21984c, "Setting a custom background is not supported.");
            this.f21985e.m15244a();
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
        if (Build.VERSION.SDK_INT == 21 && (bVar = this.f21985e) != null) {
            bVar.m15242a(i4 - i2, i3 - i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f21989i != null && this.f21992l == 2) {
            int measureText = (int) getPaint().measureText(getText().toString());
            int i3 = this.f21990j;
            if (i3 == 0) {
                i3 = this.f21989i.getIntrinsicWidth();
            }
            int measuredWidth = (((((getMeasuredWidth() - measureText) - ViewCompat.m35178x(this)) - i3) - this.f21986f) - ViewCompat.m35179w(this)) / 2;
            if (m15247a()) {
                measuredWidth = -measuredWidth;
            }
            if (this.f21991k != measuredWidth) {
                this.f21991k = measuredWidth;
                m15246b();
            }
        }
    }

    /* renamed from: a */
    private boolean m15247a() {
        return ViewCompat.m35191p(this) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setIconPadding(@AbstractC0059Px int i) {
        if (this.f21986f != i) {
            this.f21986f = i;
            setCompoundDrawablePadding(i);
        }
    }

    @AbstractC0059Px
    public int getIconPadding() {
        return this.f21986f;
    }

    public void setIconSize(@AbstractC0059Px int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.f21990j != i) {
            this.f21990j = i;
            m15246b();
        }
    }

    @AbstractC0059Px
    public int getIconSize() {
        return this.f21990j;
    }

    public void setIcon(Drawable drawable) {
        if (this.f21989i != drawable) {
            this.f21989i = drawable;
            m15246b();
        }
    }

    public void setIconResource(@DrawableRes int i) {
        setIcon(i != 0 ? AppCompatResources.m38901b(getContext(), i) : null);
    }

    public Drawable getIcon() {
        return this.f21989i;
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f21988h != colorStateList) {
            this.f21988h = colorStateList;
            m15246b();
        }
    }

    public void setIconTintResource(@ColorRes int i) {
        setIconTint(AppCompatResources.m38903a(getContext(), i));
    }

    public ColorStateList getIconTint() {
        return this.f21988h;
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f21987g != mode) {
            this.f21987g = mode;
            m15246b();
        }
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f21987g;
    }

    /* renamed from: b */
    private void m15246b() {
        Drawable drawable = this.f21989i;
        if (drawable != null) {
            this.f21989i = drawable.mutate();
            DrawableCompat.m35688a(this.f21989i, this.f21988h);
            PorterDuff.Mode mode = this.f21987g;
            if (mode != null) {
                DrawableCompat.m35685a(this.f21989i, mode);
            }
            int i = this.f21990j;
            if (i == 0) {
                i = this.f21989i.getIntrinsicWidth();
            }
            int i2 = this.f21990j;
            if (i2 == 0) {
                i2 = this.f21989i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f21989i;
            int i3 = this.f21991k;
            drawable2.setBounds(i3, 0, i + i3, i2);
        }
        TextViewCompat.m34557a(this, this.f21989i, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (m15245c()) {
            this.f21985e.m15234b(colorStateList);
        }
    }

    public void setRippleColorResource(@ColorRes int i) {
        if (m15245c()) {
            setRippleColor(AppCompatResources.m38903a(getContext(), i));
        }
    }

    public ColorStateList getRippleColor() {
        if (m15245c()) {
            return this.f21985e.m15229e();
        }
        return null;
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (m15245c()) {
            this.f21985e.m15231c(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i) {
        if (m15245c()) {
            setStrokeColor(AppCompatResources.m38903a(getContext(), i));
        }
    }

    public ColorStateList getStrokeColor() {
        if (m15245c()) {
            return this.f21985e.m15228f();
        }
        return null;
    }

    public void setStrokeWidth(@AbstractC0059Px int i) {
        if (m15245c()) {
            this.f21985e.m15235b(i);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i) {
        if (m15245c()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @AbstractC0059Px
    public int getStrokeWidth() {
        if (m15245c()) {
            return this.f21985e.m15227g();
        }
        return 0;
    }

    public void setCornerRadius(@AbstractC0059Px int i) {
        if (m15245c()) {
            this.f21985e.m15232c(i);
        }
    }

    public void setCornerRadiusResource(@DimenRes int i) {
        if (m15245c()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @AbstractC0059Px
    public int getCornerRadius() {
        if (m15245c()) {
            return this.f21985e.m15226h();
        }
        return 0;
    }

    public int getIconGravity() {
        return this.f21992l;
    }

    public void setIconGravity(int i) {
        this.f21992l = i;
    }

    /* renamed from: c */
    private boolean m15245c() {
        MaterialButtonHelper bVar = this.f21985e;
        return bVar != null && !bVar.m15236b();
    }
}
