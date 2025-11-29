package com.efs.sdk.base.core.p299b;

import com.efs.sdk.base.core.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.efs.sdk.base.core.b.b */
/* loaded from: classes.dex */
public final class C4059b {

    /* renamed from: a */
    private ConcurrentHashMap<Byte, AbstractC4063e> f15168a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public final AbstractC4063e m12671a(byte b) {
        ConcurrentHashMap<Byte, AbstractC4063e> concurrentHashMap;
        Byte valueOf;
        AbstractC4063e handlerC4065g;
        if (!this.f15168a.containsKey(Byte.valueOf(b))) {
            if (b == 1) {
                concurrentHashMap = this.f15168a;
                valueOf = Byte.valueOf(b);
                handlerC4065g = new HandlerC4065g();
            } else if (b != 2) {
                Log.m12563w("efs.cache", "Cache module not support protocol ".concat(String.valueOf((int) b)));
            } else {
                concurrentHashMap = this.f15168a;
                valueOf = Byte.valueOf(b);
                handlerC4065g = new C4062d();
            }
            concurrentHashMap.putIfAbsent(valueOf, handlerC4065g);
        }
        return this.f15168a.get(Byte.valueOf(b));
    }
}
