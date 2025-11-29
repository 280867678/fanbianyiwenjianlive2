package com.efs.sdk.base.core.p300b;

import com.efs.sdk.base.core.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.efs.sdk.base.core.b.b */
/* loaded from: classes.dex */
public final class C4038b {

    /* renamed from: a */
    private ConcurrentHashMap<Byte, AbstractC4042e> f15157a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public final AbstractC4042e mo14417a(byte b) {
        ConcurrentHashMap<Byte, AbstractC4042e> concurrentHashMap;
        Byte valueOf;
        AbstractC4042e handlerC4044g;
        if (!this.f15157a.containsKey(Byte.valueOf(b))) {
            if (b == 1) {
                concurrentHashMap = this.f15157a;
                valueOf = Byte.valueOf(b);
                handlerC4044g = new HandlerC4044g();
            } else if (b != 2) {
                Log.m17872w("efs.cache", "Cache module not support protocol ".concat(String.valueOf((int) b)));
            } else {
                concurrentHashMap = this.f15157a;
                valueOf = Byte.valueOf(b);
                handlerC4044g = new C4041d();
            }
            concurrentHashMap.putIfAbsent(valueOf, handlerC4044g);
        }
        return this.f15157a.get(Byte.valueOf(b));
    }
}
