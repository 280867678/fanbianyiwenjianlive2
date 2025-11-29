package android.support.p019v4.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.RestrictTo;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.support.v4.widget.TintableImageSourceView */
/* loaded from: classes2.dex */
public interface TintableImageSourceView {
    @AbstractC0209ag
    ColorStateList getSupportImageTintList();

    @AbstractC0209ag
    PorterDuff.Mode getSupportImageTintMode();

    void setSupportImageTintList(@AbstractC0209ag ColorStateList colorStateList);

    void setSupportImageTintMode(@AbstractC0209ag PorterDuff.Mode mode);
}
