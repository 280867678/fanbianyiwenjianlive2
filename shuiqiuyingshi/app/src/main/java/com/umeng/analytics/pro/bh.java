package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FieldMetaData.java */
/* loaded from: classes6.dex */
public class bh implements Serializable {
    private static Map<Class<? extends av>, Map<? extends bc, bh>> d = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final String f4996a;

    /* renamed from: b  reason: collision with root package name */
    public final byte f4997b;
    public final bi c;

    public bh(String str, byte b2, bi biVar) {
        this.f4996a = str;
        this.f4997b = b2;
        this.c = biVar;
    }

    public static void a(Class<? extends av> cls, Map<? extends bc, bh> map) {
        d.put(cls, map);
    }

    public static Map<? extends bc, bh> a(Class<? extends av> cls) {
        if (!d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e.getMessage());
            } catch (InstantiationException e2) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e2.getMessage());
            }
        }
        return d.get(cls);
    }
}
