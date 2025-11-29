package com.alipay.sdk.app;

import com.alipay.sdk.app.OpenAuthTask;

/* loaded from: classes.dex */
/* synthetic */ class e {
    static final /* synthetic */ int[] a = new int[OpenAuthTask.BizType.values().length];

    static {
        try {
            a[OpenAuthTask.BizType.Deduct.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[OpenAuthTask.BizType.AccountAuth.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[OpenAuthTask.BizType.Invoice.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
