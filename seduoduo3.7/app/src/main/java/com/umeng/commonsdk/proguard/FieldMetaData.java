package com.umeng.commonsdk.proguard;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.proguard.u */
/* loaded from: classes2.dex */
public class FieldMetaData implements Serializable {

    /* renamed from: a */
    public static Map<Class<? extends TBase>, Map<? extends TFieldIdEnum, FieldMetaData>> f34612a = new HashMap();

    /* renamed from: b */
    public final String f34613b;

    /* renamed from: c */
    public final byte f34614c;

    /* renamed from: d */
    public final FieldValueMetaData f34615d;

    public FieldMetaData(String str, byte b, FieldValueMetaData vVar) {
        this.f34613b = str;
        this.f34614c = b;
        this.f34615d = vVar;
    }

    /* renamed from: a */
    public static void m6798a(Class<? extends TBase> cls, Map<? extends TFieldIdEnum, FieldMetaData> map) {
        f34612a.put(cls, map);
    }
}
