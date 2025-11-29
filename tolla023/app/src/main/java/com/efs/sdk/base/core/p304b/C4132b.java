package com.efs.sdk.base.core.p304b;

import com.efs.sdk.base.core.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.efs.sdk.base.core.b.b */
/* loaded from: classes.dex */
public final class C4132b {

    /* renamed from: a */
    private ConcurrentHashMap<Byte, AbstractC4136e> f15341a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public final AbstractC4136e m13582a(byte b) {
        ConcurrentHashMap<Byte, AbstractC4136e> concurrentHashMap;
        Byte valueOf;
        AbstractC4136e handlerC4138g;
        if (!this.f15341a.containsKey(Byte.valueOf(b))) {
            if (b == 1) {
                concurrentHashMap = this.f15341a;
                valueOf = Byte.valueOf(b);
                handlerC4138g = new HandlerC4138g();
            } else if (b != 2) {
                Log.m13474w("efs.cache", "Cache module not support protocol ".concat(String.valueOf((int) b)));
            } else {
                concurrentHashMap = this.f15341a;
                valueOf = Byte.valueOf(b);
                handlerC4138g = new C4135d();
            }
            concurrentHashMap.putIfAbsent(valueOf, handlerC4138g);
        }
        return this.f15341a.get(Byte.valueOf(b));
    }
}
