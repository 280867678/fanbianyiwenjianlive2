package com.tencent.wxop.stat.common;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.tencent.wxop.stat.common.e */
/* loaded from: classes5.dex */
public class C13397e {

    /* renamed from: a */
    ExecutorService f46878a;

    public C13397e() {
        this.f46878a = null;
        this.f46878a = Executors.newSingleThreadExecutor();
    }

    /* renamed from: a */
    public void m26273a(Runnable runnable) {
        this.f46878a.execute(runnable);
    }
}
