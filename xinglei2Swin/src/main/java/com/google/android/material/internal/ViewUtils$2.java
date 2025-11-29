package com.google.android.material.internal;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener;
import com.google.android.material.internal.ViewUtils.RelativePadding;

class ViewUtils$2 implements OnApplyWindowInsetsListener {
    final /* synthetic */ OnApplyWindowInsetsListener val$listener;
    final /* synthetic */ boolean val$paddingBottomSystemWindowInsets;
    final /* synthetic */ boolean val$paddingLeftSystemWindowInsets;
    final /* synthetic */ boolean val$paddingRightSystemWindowInsets;

    ViewUtils$2(boolean z, boolean z2, boolean z3, OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.val$paddingBottomSystemWindowInsets = z;
        this.val$paddingLeftSystemWindowInsets = z2;
        this.val$paddingRightSystemWindowInsets = z3;
        this.val$listener = onApplyWindowInsetsListener;
    }

    @NonNull
    public WindowInsetsCompat onApplyWindowInsets(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull RelativePadding relativePadding) {
        if (this.val$paddingBottomSystemWindowInsets) {
            relativePadding.bottom += windowInsetsCompat.getSystemWindowInsetBottom();
        }
        boolean isLayoutRtl = ViewUtils.isLayoutRtl(view);
        if (this.val$paddingLeftSystemWindowInsets) {
            if (isLayoutRtl) {
                relativePadding.end += windowInsetsCompat.getSystemWindowInsetLeft();
            } else {
                relativePadding.start += windowInsetsCompat.getSystemWindowInsetLeft();
            }
        }
        if (this.val$paddingRightSystemWindowInsets) {
            if (isLayoutRtl) {
                relativePadding.start += windowInsetsCompat.getSystemWindowInsetRight();
            } else {
                relativePadding.end += windowInsetsCompat.getSystemWindowInsetRight();
            }
        }
        relativePadding.applyToView(view);
        OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.val$listener;
        return onApplyWindowInsetsListener != null ? onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsetsCompat, relativePadding) : windowInsetsCompat;
    }
}
