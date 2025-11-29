package com.alipay.sdk.p202c;

import android.content.Context;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* renamed from: com.alipay.sdk.c.d */
/* loaded from: classes.dex */
final class CallableC1896d implements Callable<String> {

    /* renamed from: a */
    final /* synthetic */ Context f8262a;

    /* renamed from: b */
    final /* synthetic */ HashMap f8263b;

    /* renamed from: c */
    final /* synthetic */ C1895c f8264c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC1896d(C1895c cVar, Context context, HashMap hashMap) {
        this.f8264c = cVar;
        this.f8262a = context;
        this.f8263b = hashMap;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        return C1895c.m16452a(this.f8262a, this.f8263b);
    }
}
