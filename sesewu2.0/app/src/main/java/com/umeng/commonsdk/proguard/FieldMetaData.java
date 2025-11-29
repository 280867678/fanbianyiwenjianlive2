package com.umeng.commonsdk.proguard;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.proguard.u */
/* loaded from: classes.dex */
public class FieldMetaData implements Serializable {

    /* renamed from: d */
    private static Map<Class<? extends TBase>, Map<? extends TFieldIdEnum, FieldMetaData>> f4462d = new HashMap();

    /* renamed from: a */
    public final String f4463a;

    /* renamed from: b */
    public final byte f4464b;

    /* renamed from: c */
    public final FieldValueMetaData f4465c;

    public FieldMetaData(String str, byte b, FieldValueMetaData vVar) {
        this.f4463a = str;
        this.f4464b = b;
        this.f4465c = vVar;
    }

    /* renamed from: a */
    public static void m10501a(Class<? extends TBase> cls, Map<? extends TFieldIdEnum, FieldMetaData> map) {
        f4462d.put(cls, map);
    }

    /* renamed from: a */
    public static Map<? extends TFieldIdEnum, FieldMetaData> m10502a(Class<? extends TBase> cls) {
        if (!f4462d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e) {
                StringBuilder T = outline.m3646T("IllegalAccessException for TBase class: ");
                T.append(cls.getName());
                T.append(", message: ");
                T.append(e.getMessage());
                throw new RuntimeException(T.toString());
            } catch (InstantiationException e2) {
                StringBuilder T2 = outline.m3646T("InstantiationException for TBase class: ");
                T2.append(cls.getName());
                T2.append(", message: ");
                T2.append(e2.getMessage());
                throw new RuntimeException(T2.toString());
            }
        }
        return f4462d.get(cls);
    }
}
