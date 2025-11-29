package com.alipay.sdk.data;

import android.content.Context;
import com.alipay.sdk.sys.a;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class d implements Callable<String> {

    /* renamed from: a */
    final /* synthetic */ a f380a;

    /* renamed from: b */
    final /* synthetic */ Context f381b;
    final /* synthetic */ HashMap c;

    public d(a aVar, Context context, HashMap hashMap) {
        this.f380a = aVar;
        this.f381b = context;
        this.c = hashMap;
    }

    /* renamed from: a */
    public String call() throws Exception {
        String b2;
        b2 = c.b(this.f380a, this.f381b, this.c);
        return b2;
    }
}
