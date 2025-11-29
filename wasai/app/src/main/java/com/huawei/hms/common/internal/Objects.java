package com.huawei.hms.common.internal;

import java.util.Arrays;

/* renamed from: com.huawei.hms.common.internal.h */
/* loaded from: classes.dex */
public final class Objects {
    /* renamed from: a */
    public static boolean m9095a(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        return obj != null && obj.equals(obj2);
    }

    /* renamed from: a */
    public static int m9094a(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
