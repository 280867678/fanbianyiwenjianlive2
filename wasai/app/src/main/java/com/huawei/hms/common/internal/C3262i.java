package com.huawei.hms.common.internal;

/* compiled from: Preconditions.java */
/* renamed from: com.huawei.hms.common.internal.i */
/* loaded from: classes.dex */
public final class C3262i {
    /* renamed from: a */
    public static <O> O m9093a(O o) {
        if (o != null) {
            return o;
        }
        throw new NullPointerException("must not refer to a null object");
    }

    /* renamed from: a */
    public static <O> O m9092a(O o, Object obj) {
        if (o != null) {
            return o;
        }
        throw new NullPointerException(String.valueOf(obj));
    }
}
