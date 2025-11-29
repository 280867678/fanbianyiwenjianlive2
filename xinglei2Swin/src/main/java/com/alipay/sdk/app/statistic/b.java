package com.alipay.sdk.app.statistic;

import android.content.Context;
import android.text.TextUtils;

final class b implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Context b;

    b(String str, Context context) {
        this.a = str;
        this.b = context;
    }

    public void run() {
        if (TextUtils.isEmpty(this.a) || b.b(this.b, this.a)) {
            int i = 0;
            while (i < 4) {
                Object a = a.a(this.b);
                if (TextUtils.isEmpty(a)) {
                    break;
                } else if (!b.b(this.b, a)) {
                    break;
                } else {
                    i++;
                }
            }
        }
    }
}
