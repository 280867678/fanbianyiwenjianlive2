package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.p025v4.widget.TintableCompoundButton;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.util.AttributeSet;
import android.widget.RadioButton;

/* renamed from: android.support.v7.widget.u */
/* loaded from: classes.dex */
public class AppCompatRadioButton extends RadioButton implements TintableCompoundButton {

    /* renamed from: a */
    private final AppCompatCompoundButtonHelper f4308a;

    /* renamed from: b */
    private final AppCompatTextHelper f4309b;

    public AppCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0512a.C0513a.radioButtonStyle);
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m22016a(context), attributeSet, i);
        this.f4308a = new AppCompatCompoundButtonHelper(this);
        this.f4308a.m21784a(attributeSet, i);
        this.f4309b = new AppCompatTextHelper(this);
        this.f4309b.m21705a(attributeSet, i);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        AppCompatCompoundButtonHelper kVar = this.f4308a;
        if (kVar != null) {
            kVar.m21782c();
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(AppCompatResources.m23187b(getContext(), i));
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        AppCompatCompoundButtonHelper kVar = this.f4308a;
        return kVar != null ? kVar.m21787a(compoundPaddingLeft) : compoundPaddingLeft;
    }

    @Override // android.support.p025v4.widget.TintableCompoundButton
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        AppCompatCompoundButtonHelper kVar = this.f4308a;
        if (kVar != null) {
            kVar.m21786a(colorStateList);
        }
    }

    public ColorStateList getSupportButtonTintList() {
        AppCompatCompoundButtonHelper kVar = this.f4308a;
        if (kVar != null) {
            return kVar.m21788a();
        }
        return null;
    }

    @Override // android.support.p025v4.widget.TintableCompoundButton
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        AppCompatCompoundButtonHelper kVar = this.f4308a;
        if (kVar != null) {
            kVar.m21785a(mode);
        }
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        AppCompatCompoundButtonHelper kVar = this.f4308a;
        if (kVar != null) {
            return kVar.m21783b();
        }
        return null;
    }
}
