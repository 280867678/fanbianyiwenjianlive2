package com.google.android.material.internal;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.internal.ViewUtils.RelativePadding;

class ViewUtils$3 implements OnApplyWindowInsetsListener {
    final /* synthetic */ RelativePadding val$initialPadding;
    final /* synthetic */ ViewUtils.OnApplyWindowInsetsListener val$listener;

    ViewUtils$3(ViewUtils.OnApplyWindowInsetsListener onApplyWindowInsetsListener, RelativePadding relativePadding) {
        this.val$listener = onApplyWindowInsetsListener;
        this.val$initialPadding = relativePadding;
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return this.val$listener.onApplyWindowInsets(view, windowInsetsCompat, new RelativePadding(this.val$initialPadding));
    }
}
