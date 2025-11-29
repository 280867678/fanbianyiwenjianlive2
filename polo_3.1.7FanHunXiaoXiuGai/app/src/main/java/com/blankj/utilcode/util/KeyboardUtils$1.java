package com.blankj.utilcode.util;

import android.os.Bundle;
import android.os.ResultReceiver;
import p067e.blankj.utilcode.util.KeyboardUtils;

/* loaded from: classes.dex */
public final class KeyboardUtils$1 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i, Bundle bundle) {
        if (i == 1 || i == 3) {
            KeyboardUtils.m10331a();
        }
    }
}
