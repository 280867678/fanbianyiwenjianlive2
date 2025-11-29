package com.alipay.sdk.data;

import android.content.Context;
import com.alipay.sdk.sys.a;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class d implements Callable<String> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ a f364a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Context f365b;
    final /* synthetic */ HashMap c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(a aVar, Context context, HashMap hashMap) {
        this.f364a = aVar;
        this.f365b = context;
        this.c = hashMap;
    }

    /* renamed from: a */
    public String call() throws Exception {
        String b2;
        b2 = c.b(this.f364a, this.f365b, this.c);
        return b2;
    }
}
