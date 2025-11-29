package com.blankj.utilcode.util;

import android.os.Bundle;
import android.os.ResultReceiver;

/* loaded from: classes.dex */
final class KeyboardUtils$2 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    protected void onReceiveResult(int i, Bundle bundle) {
        if (i == 0 || i == 2) {
            g.a();
        }
    }
}
