package com.alipay.sdk.data;

import android.content.Context;
import com.alipay.sdk.sys.a;
import java.util.HashMap;
import java.util.concurrent.Callable;

final class d implements Callable<String> {
    final /* synthetic */ a a;
    final /* synthetic */ Context b;
    final /* synthetic */ HashMap c;

    d(a aVar, Context context, HashMap hashMap) {
        this.a = aVar;
        this.b = context;
        this.c = hashMap;
    }

    public /* synthetic */ Object call() throws Exception {
        return a();
    }

    public String a() throws Exception {
        return c.b(this.a, this.b, this.c);
    }
}
