package com.google.android.material.snackbar;

import android.os.Build.VERSION;
import android.view.View;
import com.google.android.material.snackbar.BaseTransientBottomBar.OnAttachStateChangeListener;

class BaseTransientBottomBar$6 implements OnAttachStateChangeListener {
    final /* synthetic */ BaseTransientBottomBar this$0;

    BaseTransientBottomBar$6(BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    public void onViewAttachedToWindow(View view) {
        if (VERSION.SDK_INT >= 29) {
            view = this.this$0.view.getRootWindowInsets();
            if (view != null) {
                BaseTransientBottomBar.access$302(this.this$0, view.getMandatorySystemGestureInsets().bottom);
                BaseTransientBottomBar.access$800(this.this$0);
            }
        }
    }

    public void onViewDetachedFromWindow(View view) {
        if (this.this$0.isShownOrQueued() != null) {
            BaseTransientBottomBar.handler.post(new BaseTransientBottomBar$6$1(this));
        }
    }
}
