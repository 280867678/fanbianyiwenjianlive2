package com.blankj.utilcode.util;

import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.inputmethod.InputMethodManager;

public final class KeyboardUtils {

    /* renamed from: com.blankj.utilcode.util.KeyboardUtils$1 */
    final class ResultReceiverC11031 extends ResultReceiver {
        /* access modifiers changed from: protected */
        public void onReceiveResult(int i, Bundle bundle) {
            if (i == 1 || i == 3) {
                KeyboardUtils.toggleSoftInput();
            }
        }
    }

    public static void toggleSoftInput() {
        InputMethodManager inputMethodManager = (InputMethodManager) Utils.getApp().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(0, 0);
        }
    }
}
