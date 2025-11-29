package com.google.android.material.snackbar;

import android.os.Handler;
import com.google.android.material.snackbar.SnackbarManager.Callback;

class BaseTransientBottomBar$5 implements Callback {
    final /* synthetic */ BaseTransientBottomBar this$0;

    BaseTransientBottomBar$5(BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    public void show() {
        Handler handler = BaseTransientBottomBar.handler;
        handler.sendMessage(handler.obtainMessage(0, this.this$0));
    }

    public void dismiss(int i) {
        Handler handler = BaseTransientBottomBar.handler;
        handler.sendMessage(handler.obtainMessage(1, i, 0, this.this$0));
    }
}
