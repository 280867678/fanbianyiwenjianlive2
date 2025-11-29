package com.umeng.commonsdk.proguard;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.proguard.x */
/* loaded from: classes3.dex */
public class C16090x implements Serializable {

    /* renamed from: d */
    private static Map<Class<? extends AbstractC16073l>, Map<? extends AbstractC16053ax, C16090x>> f50018d = new HashMap();

    /* renamed from: a */
    public final String f50019a;

    /* renamed from: b */
    public final byte f50020b;

    /* renamed from: c */
    public final C16091y f50021c;

    public C16090x(String str, byte b, C16091y yVar) {
        this.f50019a = str;
        this.f50020b = b;
        this.f50021c = yVar;
    }

    /* renamed from: a */
    public static void m24169a(Class<? extends AbstractC16073l> cls, Map<? extends AbstractC16053ax, C16090x> map) {
        f50018d.put(cls, map);
    }

    /* renamed from: a */
    public static Map<? extends AbstractC16053ax, C16090x> m24170a(Class<? extends AbstractC16073l> cls) {
        if (!f50018d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e.getMessage());
            } catch (InstantiationException e2) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e2.getMessage());
            }
        }
        return f50018d.get(cls);
    }
}
