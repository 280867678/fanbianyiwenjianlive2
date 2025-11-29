package com.google.android.material.snackbar;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.behavior.SwipeDismissBehavior$OnDismissListener;

class BaseTransientBottomBar$8 implements SwipeDismissBehavior$OnDismissListener {
    final /* synthetic */ BaseTransientBottomBar this$0;

    BaseTransientBottomBar$8(BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    public void onDismiss(@NonNull View view) {
        view.setVisibility(8);
        this.this$0.dispatchDismiss(0);
    }

    public void onDragStateChanged(int i) {
        if (i == 0) {
            SnackbarManager.getInstance().restoreTimeoutIfPaused(this.this$0.managerCallback);
        } else if (i == 1 || i == 2) {
            SnackbarManager.getInstance().pauseTimeout(this.this$0.managerCallback);
        }
    }
}
