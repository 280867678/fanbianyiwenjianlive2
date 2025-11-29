package android.support.p019v4.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.support.annotation.AbstractC0209ag;

/* renamed from: android.support.v4.widget.TintableCompoundButton */
/* loaded from: classes2.dex */
public interface TintableCompoundButton {
    @AbstractC0209ag
    ColorStateList getSupportButtonTintList();

    @AbstractC0209ag
    PorterDuff.Mode getSupportButtonTintMode();

    void setSupportButtonTintList(@AbstractC0209ag ColorStateList colorStateList);

    void setSupportButtonTintMode(@AbstractC0209ag PorterDuff.Mode mode);
}
