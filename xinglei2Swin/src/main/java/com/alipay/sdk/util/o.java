package com.alipay.sdk.util;

import android.app.Activity;

final class o implements Runnable {
    final /* synthetic */ Activity a;

    o(Activity activity) {
        this.a = activity;
    }

    public void run() {
        this.a.finish();
    }
}
