package cd;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.widget.CompoundButtonCompat;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* renamed from: cd.̗̖̖̖̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22668 {

    /* renamed from: ̗̗̖̙̖̙̗  reason: not valid java name and contains not printable characters */
    private final CompoundButton f68597;

    /* renamed from: ̗̗̙̙̖̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68599;

    /* renamed from: ̗̗̙̖̖̙̖  reason: not valid java name and contains not printable characters */
    private ColorStateList f68598 = null;

    /* renamed from: ̗̖̗̗̖̙̖  reason: not valid java name and contains not printable characters */
    private PorterDuff.Mode f68595 = null;

    /* renamed from: ̗̖̗̗̖̖̙  reason: not valid java name and contains not printable characters */
    private boolean f68594 = false;

    /* renamed from: ̗̗̖̖̖̖̖  reason: not valid java name and contains not printable characters */
    private boolean f68596 = false;

    public C22668(CompoundButton compoundButton) {
        this.f68597 = compoundButton;
    }

    /* renamed from: ̗ */
    public void m69233(AttributeSet attributeSet, int i) {
        int resourceId;
        TypedArray obtainStyledAttributes = this.f68597.getContext().obtainStyledAttributes(attributeSet, C22830.CompoundButton, i, 0);
        try {
            if (obtainStyledAttributes.hasValue(C22830.CompoundButton_android_button) && (resourceId = obtainStyledAttributes.getResourceId(C22830.CompoundButton_android_button, 0)) != 0) {
                this.f68597.setButtonDrawable(C22835.getDrawable(this.f68597.getContext(), resourceId));
            }
            if (obtainStyledAttributes.hasValue(C22830.CompoundButton_buttonTint)) {
                CompoundButtonCompat.setButtonTintList(this.f68597, obtainStyledAttributes.getColorStateList(C22830.CompoundButton_buttonTint));
            }
            if (obtainStyledAttributes.hasValue(C22830.CompoundButton_buttonTintMode)) {
                CompoundButtonCompat.setButtonTintMode(this.f68597, C22702.m69174(obtainStyledAttributes.getInt(C22830.CompoundButton_buttonTintMode, -1), null));
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        this.f68598 = colorStateList;
        this.f68594 = true;
        m73008();
    }

    public ColorStateList getSupportButtonTintList() {
        return this.f68598;
    }

    public void setSupportButtonTintMode(@AbstractC22926 PorterDuff.Mode mode) {
        this.f68595 = mode;
        this.f68596 = true;
        m73008();
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        return this.f68595;
    }

    /* renamed from: ̗̖̙̗̖̙  reason: not valid java name and contains not printable characters */
    public void m73007() {
        if (this.f68599) {
            this.f68599 = false;
            return;
        }
        this.f68599 = true;
        m73008();
    }

    /* renamed from: ̗̙̙̖̙̗  reason: not valid java name and contains not printable characters */
    void m73008() {
        Drawable buttonDrawable = CompoundButtonCompat.getButtonDrawable(this.f68597);
        if (buttonDrawable == null) {
            return;
        }
        if (this.f68594 || this.f68596) {
            Drawable mutate = DrawableCompat.wrap(buttonDrawable).mutate();
            if (this.f68594) {
                DrawableCompat.setTintList(mutate, this.f68598);
            }
            if (this.f68596) {
                DrawableCompat.setTintMode(mutate, this.f68595);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.f68597.getDrawableState());
            }
            this.f68597.setButtonDrawable(mutate);
        }
    }

    /* renamed from: ̖̗̖̗  reason: not valid java name and contains not printable characters */
    public int m73006(int i) {
        Drawable buttonDrawable;
        return (Build.VERSION.SDK_INT >= 17 || (buttonDrawable = CompoundButtonCompat.getButtonDrawable(this.f68597)) == null) ? i : i + buttonDrawable.getIntrinsicWidth();
    }
}
