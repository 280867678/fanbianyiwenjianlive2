package com.alipay.sdk.data;

import android.content.Context;
import com.alipay.sdk.sys.a;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class d implements Callable<String> {
    final /* synthetic */ a a;
    final /* synthetic */ Context b;
    final /* synthetic */ HashMap c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(a aVar, Context context, HashMap hashMap) {
        this.a = aVar;
        this.b = context;
        this.c = hashMap;
    }

    /* renamed from: a */
    public String call() throws Exception {
        String b;
        b = c.b(this.a, this.b, this.c);
        return b;
    }
}
