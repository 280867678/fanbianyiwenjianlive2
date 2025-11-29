package com.jess.arms.integration;

import com.google.android.material.snackbar.Snackbar;
import com.jess.arms.base.Platform;
import com.jess.arms.utils.ArmsUtils;
import io.reactivex.functions.Action;

class AppManager$1 implements Action {
    final /* synthetic */ AppManager this$0;
    final /* synthetic */ boolean val$isLong;
    final /* synthetic */ String val$message;

    AppManager$1(AppManager appManager, String str, boolean z) {
        this.this$0 = appManager;
        this.val$message = str;
        this.val$isLong = z;
    }

    public void run() throws Exception {
        if (Platform.DEPENDENCY_SUPPORT_DESIGN) {
            Snackbar.make((this.this$0.getCurrentActivity() == null ? this.this$0.getTopActivity() : this.this$0.getCurrentActivity()).getWindow().getDecorView().findViewById(16908290), this.val$message, this.val$isLong ? 0 : -1).show();
        } else {
            ArmsUtils.makeText(AppManager.access$000(this.this$0), this.val$message);
        }
    }
}
