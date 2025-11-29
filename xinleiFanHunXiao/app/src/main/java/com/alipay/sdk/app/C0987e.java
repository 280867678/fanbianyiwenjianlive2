package com.alipay.sdk.app;

import com.alipay.sdk.app.OpenAuthTask;

/* renamed from: com.alipay.sdk.app.e */
/* loaded from: classes.dex */
/* synthetic */ class C0987e {

    /* renamed from: a */
    static final /* synthetic */ int[] f299a = new int[OpenAuthTask.BizType.values().length];

    static {
        try {
            f299a[OpenAuthTask.BizType.Deduct.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f299a[OpenAuthTask.BizType.AccountAuth.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f299a[OpenAuthTask.BizType.Invoice.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
