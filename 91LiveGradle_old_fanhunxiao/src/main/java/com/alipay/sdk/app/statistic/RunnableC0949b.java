package com.alipay.sdk.app.statistic;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0944a;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.app.statistic.b */
public final class RunnableC0949b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f960a;

    /* renamed from: b */
    final /* synthetic */ Context f961b;

    RunnableC0949b(String str, Context context) {
        this.f960a = str;
        this.f961b = context;
    }

    public void run() {
        if (TextUtils.isEmpty(this.f960a) || (C0944a.C0947b.m1122b(this.f961b, this.f960a))) {
            for (int i = 0; i < 4; i++) {
                String a = C0944a.C0945a.m1114a(this.f961b);
                if (TextUtils.isEmpty(a) || !(C0944a.C0947b.m1122b(this.f961b, a))) {
                    return;
                }
            }
        }
    }
}
