package android.support.p019v4.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.support.annotation.AbstractC0209ag;

/* renamed from: android.support.v4.view.TintableBackgroundView */
/* loaded from: classes3.dex */
public interface TintableBackgroundView {
    @AbstractC0209ag
    ColorStateList getSupportBackgroundTintList();

    @AbstractC0209ag
    PorterDuff.Mode getSupportBackgroundTintMode();

    void setSupportBackgroundTintList(@AbstractC0209ag ColorStateList colorStateList);

    void setSupportBackgroundTintMode(@AbstractC0209ag PorterDuff.Mode mode);
}
