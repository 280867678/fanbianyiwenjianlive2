package com.alipay.sdk.data;

import android.content.Context;
import com.alipay.sdk.sys.C0978a;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* renamed from: com.alipay.sdk.data.d */
final class CallableC0956d implements Callable<String> {

    /* renamed from: a */
    final /* synthetic */ C0978a f996a;

    /* renamed from: b */
    final /* synthetic */ Context f997b;

    /* renamed from: c */
    final /* synthetic */ HashMap f998c;

    CallableC0956d(C0978a aVar, Context context, HashMap hashMap) {
        this.f996a = aVar;
        this.f997b = context;
        this.f998c = hashMap;
    }

    /* renamed from: a */
    public String call() throws Exception {
        return C0955c.m1167a(this.f996a, this.f997b, this.f998c);
    }
}
