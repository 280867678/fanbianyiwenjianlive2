package com.google.android.material.snackbar;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;

class BaseTransientBottomBar$3 implements OnApplyWindowInsetsListener {
    final /* synthetic */ BaseTransientBottomBar this$0;

    BaseTransientBottomBar$3(BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    @NonNull
    public WindowInsetsCompat onApplyWindowInsets(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
        BaseTransientBottomBar.access$502(this.this$0, windowInsetsCompat.getSystemWindowInsetBottom());
        BaseTransientBottomBar.access$602(this.this$0, windowInsetsCompat.getSystemWindowInsetLeft());
        BaseTransientBottomBar.access$702(this.this$0, windowInsetsCompat.getSystemWindowInsetRight());
        BaseTransientBottomBar.access$800(this.this$0);
        return windowInsetsCompat;
    }
}
