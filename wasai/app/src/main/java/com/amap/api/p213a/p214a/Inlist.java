package com.amap.api.p213a.p214a;

import com.amap.api.p213a.p214a.Inlist;

/* renamed from: com.amap.api.a.a.ev */
/* loaded from: classes.dex */
public class Inlist<T extends Inlist<T>> {

    /* renamed from: f */
    public T f9495f;

    /* renamed from: a */
    public static <T extends Inlist<?>> T m15293a(T t, T t2) {
        if (t2.f9495f == null) {
            t2.f9495f = t;
            return t2;
        }
        throw new IllegalArgumentException("'item' is a list");
    }
}
