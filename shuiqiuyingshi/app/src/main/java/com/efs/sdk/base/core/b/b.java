package com.efs.sdk.base.core.b;

import com.efs.sdk.base.core.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private ConcurrentHashMap<Byte, e> f1168a = new ConcurrentHashMap<>();

    public final e a(byte b2) {
        if (!this.f1168a.containsKey(Byte.valueOf(b2))) {
            if (b2 == 1) {
                this.f1168a.putIfAbsent(Byte.valueOf(b2), new g());
            } else if (b2 == 2) {
                this.f1168a.putIfAbsent(Byte.valueOf(b2), new d());
            } else {
                Log.w("efs.cache", "Cache module not support protocol ".concat(String.valueOf((int) b2)));
            }
        }
        return this.f1168a.get(Byte.valueOf(b2));
    }
}
