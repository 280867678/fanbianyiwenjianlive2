package com.alipay.sdk.app;

import com.alipay.sdk.app.OpenAuthTask;

/* renamed from: com.alipay.sdk.app.e */
/* loaded from: classes2.dex */
/* synthetic */ class C2738e {

    /* renamed from: a */
    static final /* synthetic */ int[] f5535a = new int[OpenAuthTask.BizType.values().length];

    static {
        try {
            f5535a[OpenAuthTask.BizType.Deduct.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f5535a[OpenAuthTask.BizType.AccountAuth.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f5535a[OpenAuthTask.BizType.Invoice.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
