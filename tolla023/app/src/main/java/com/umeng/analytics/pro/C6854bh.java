package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.analytics.pro.bh */
/* loaded from: classes2.dex */
public class C6854bh implements Serializable {

    /* renamed from: d */
    private static Map<Class<? extends AbstractC6832av>, Map<? extends AbstractC6844bc, C6854bh>> f27086d = new HashMap();

    /* renamed from: a */
    public final String f27087a;

    /* renamed from: b */
    public final byte f27088b;

    /* renamed from: c */
    public final C6855bi f27089c;

    public C6854bh(String str, byte b, C6855bi c6855bi) {
        this.f27087a = str;
        this.f27088b = b;
        this.f27089c = c6855bi;
    }

    /* renamed from: a */
    public static Map<? extends AbstractC6844bc, C6854bh> m3932a(Class<? extends AbstractC6832av> cls) {
        if (!f27086d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e.getMessage());
            } catch (InstantiationException e2) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e2.getMessage());
            }
        }
        return f27086d.get(cls);
    }

    /* renamed from: a */
    public static void m3931a(Class<? extends AbstractC6832av> cls, Map<? extends AbstractC6844bc, C6854bh> map) {
        f27086d.put(cls, map);
    }
}
