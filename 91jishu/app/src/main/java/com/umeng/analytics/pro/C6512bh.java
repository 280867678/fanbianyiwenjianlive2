package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.analytics.pro.bh */
/* loaded from: classes.dex */
public class C6512bh implements Serializable {

    /* renamed from: d */
    private static Map<Class<? extends AbstractC6490av>, Map<? extends AbstractC6502bc, C6512bh>> f26328d = new HashMap();

    /* renamed from: a */
    public final String f26329a;

    /* renamed from: b */
    public final byte f26330b;

    /* renamed from: c */
    public final C6513bi f26331c;

    public C6512bh(String str, byte b, C6513bi c6513bi) {
        this.f26329a = str;
        this.f26330b = b;
        this.f26331c = c6513bi;
    }

    /* renamed from: a */
    public static Map<? extends AbstractC6502bc, C6512bh> m3803a(Class<? extends AbstractC6490av> cls) {
        if (!f26328d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e.getMessage());
            } catch (InstantiationException e2) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e2.getMessage());
            }
        }
        return f26328d.get(cls);
    }

    /* renamed from: a */
    public static void m3802a(Class<? extends AbstractC6490av> cls, Map<? extends AbstractC6502bc, C6512bh> map) {
        f26328d.put(cls, map);
    }
}
