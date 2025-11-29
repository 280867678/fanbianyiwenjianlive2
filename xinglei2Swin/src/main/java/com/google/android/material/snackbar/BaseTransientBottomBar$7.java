package com.google.android.material.snackbar;

import android.view.View;
import com.google.android.material.snackbar.BaseTransientBottomBar.OnLayoutChangeListener;

class BaseTransientBottomBar$7 implements OnLayoutChangeListener {
    final /* synthetic */ BaseTransientBottomBar this$0;

    BaseTransientBottomBar$7(BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    public void onLayoutChange(View view, int i, int i2, int i3, int i4) {
        this.this$0.view.setOnLayoutChangeListener(0);
        BaseTransientBottomBar.access$900(this.this$0);
    }
}
