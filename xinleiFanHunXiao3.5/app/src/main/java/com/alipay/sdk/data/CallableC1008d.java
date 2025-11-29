package com.alipay.sdk.data;

import android.content.Context;
import com.alipay.sdk.sys.C1031a;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.data.d */
/* loaded from: classes.dex */
public final class CallableC1008d implements Callable<String> {

    /* renamed from: a */
    final /* synthetic */ C1031a f502a;

    /* renamed from: b */
    final /* synthetic */ Context f503b;

    /* renamed from: c */
    final /* synthetic */ HashMap f504c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC1008d(C1031a aVar, Context context, HashMap hashMap) {
        this.f502a = aVar;
        this.f503b = context;
        this.f504c = hashMap;
    }

    /* renamed from: a */
    public String call() throws Exception {
        String b;
        b = C1007c.m2178b(this.f502a, this.f503b, this.f504c);
        return b;
    }
}
