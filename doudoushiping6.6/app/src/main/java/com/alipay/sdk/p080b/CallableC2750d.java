package com.alipay.sdk.p080b;

import android.content.Context;
import com.alipay.sdk.p086g.C2773a;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.b.d */
/* loaded from: classes2.dex */
public final class CallableC2750d implements Callable<String> {

    /* renamed from: a */
    final /* synthetic */ C2773a f5612a;

    /* renamed from: b */
    final /* synthetic */ Context f5613b;

    /* renamed from: c */
    final /* synthetic */ HashMap f5614c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC2750d(C2773a aVar, Context context, HashMap hashMap) {
        this.f5612a = aVar;
        this.f5613b = context;
        this.f5614c = hashMap;
    }

    /* renamed from: a */
    public String call() throws Exception {
        String b;
        b = C2749c.m66748b(this.f5612a, this.f5613b, this.f5614c);
        return b;
    }
}
