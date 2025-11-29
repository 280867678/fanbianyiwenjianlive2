package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TintableCompoundButton;

/* loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox implements TintableCompoundButton, TintableBackgroundView {

    /* renamed from: a */
    public final AppCompatCompoundButtonHelper f950a;

    /* renamed from: b */
    public final AppCompatBackgroundHelper f951b;

    /* renamed from: c */
    public final AppCompatTextHelper f952c;

    public AppCompatCheckBox(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f951b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m42080a();
        }
        AppCompatTextHelper appCompatTextHelper = this.f952c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m41997a();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.f950a;
        return appCompatCompoundButtonHelper != null ? appCompatCompoundButtonHelper.m42068a(compoundPaddingLeft) : compoundPaddingLeft;
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f951b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m42074b();
        }
        return null;
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f951b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m42071c();
        }
        return null;
    }

    @Override // androidx.core.widget.TintableCompoundButton
    @Nullable
    public ColorStateList getSupportButtonTintList() {
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.f950a;
        if (appCompatCompoundButtonHelper != null) {
            return appCompatCompoundButtonHelper.m42064b();
        }
        return null;
    }

    @Nullable
    public PorterDuff.Mode getSupportButtonTintMode() {
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.f950a;
        if (appCompatCompoundButtonHelper != null) {
            return appCompatCompoundButtonHelper.m42063c();
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f951b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m42072b(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f951b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m42079a(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.f950a;
        if (appCompatCompoundButtonHelper != null) {
            appCompatCompoundButtonHelper.m42062d();
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f951b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m42073b(colorStateList);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f951b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m42077a(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundButton
    public void setSupportButtonTintList(@Nullable ColorStateList colorStateList) {
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.f950a;
        if (appCompatCompoundButtonHelper != null) {
            appCompatCompoundButtonHelper.m42067a(colorStateList);
        }
    }

    @Override // androidx.core.widget.TintableCompoundButton
    public void setSupportButtonTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.f950a;
        if (appCompatCompoundButtonHelper != null) {
            appCompatCompoundButtonHelper.m42066a(mode);
        }
    }

    public AppCompatCheckBox(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0072R.attr.checkboxStyle);
    }

    public AppCompatCheckBox(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m41689b(context), attributeSet, i);
        ThemeUtils.m41693a(this, getContext());
        this.f950a = new AppCompatCompoundButtonHelper(this);
        this.f950a.m42065a(attributeSet, i);
        this.f951b = new AppCompatBackgroundHelper(this);
        this.f951b.m42075a(attributeSet, i);
        this.f952c = new AppCompatTextHelper(this);
        this.f952c.m41986a(attributeSet, i);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(@DrawableRes int i) {
        setButtonDrawable(AppCompatResources.m42475c(getContext(), i));
    }
}
