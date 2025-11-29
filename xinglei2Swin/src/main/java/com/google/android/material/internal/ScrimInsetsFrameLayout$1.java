package com.google.android.material.internal;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

class ScrimInsetsFrameLayout$1 implements OnApplyWindowInsetsListener {
    final /* synthetic */ ScrimInsetsFrameLayout this$0;

    ScrimInsetsFrameLayout$1(ScrimInsetsFrameLayout scrimInsetsFrameLayout) {
        this.this$0 = scrimInsetsFrameLayout;
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
        boolean z;
        view = this.this$0;
        if (view.insets == null) {
            view.insets = new Rect();
        }
        this.this$0.insets.set(windowInsetsCompat.getSystemWindowInsetLeft(), windowInsetsCompat.getSystemWindowInsetTop(), windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
        this.this$0.onInsetsChanged(windowInsetsCompat);
        view = this.this$0;
        if (windowInsetsCompat.hasSystemWindowInsets()) {
            if (this.this$0.insetForeground != null) {
                z = false;
                view.setWillNotDraw(z);
                ViewCompat.postInvalidateOnAnimation(this.this$0);
                return windowInsetsCompat.consumeSystemWindowInsets();
            }
        }
        z = true;
        view.setWillNotDraw(z);
        ViewCompat.postInvalidateOnAnimation(this.this$0);
        return windowInsetsCompat.consumeSystemWindowInsets();
    }
}
