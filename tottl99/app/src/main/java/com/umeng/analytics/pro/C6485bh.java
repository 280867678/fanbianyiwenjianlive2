package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.analytics.pro.bh */
/* loaded from: classes.dex */
public class C6485bh implements Serializable {

    /* renamed from: d */
    private static Map<Class<? extends AbstractC6463av>, Map<? extends AbstractC6475bc, C6485bh>> f24167d = new HashMap();

    /* renamed from: a */
    public final String f24168a;

    /* renamed from: b */
    public final byte f24169b;

    /* renamed from: c */
    public final C6486bi f24170c;

    public C6485bh(String str, byte b, C6486bi c6486bi) {
        this.f24168a = str;
        this.f24169b = b;
        this.f24170c = c6486bi;
    }

    /* renamed from: a */
    public static Map<? extends AbstractC6475bc, C6485bh> m28348a(Class<? extends AbstractC6463av> cls) {
        if (!f24167d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e.getMessage());
            } catch (InstantiationException e2) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e2.getMessage());
            }
        }
        return f24167d.get(cls);
    }

    /* renamed from: a */
    public static void m28349a(Class<? extends AbstractC6463av> cls, Map<? extends AbstractC6475bc, C6485bh> map) {
        f24167d.put(cls, map);
    }
}
