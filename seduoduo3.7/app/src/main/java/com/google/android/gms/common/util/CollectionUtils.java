package com.google.android.gms.common.util;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@KeepForSdk
/* loaded from: classes.dex */
public final class CollectionUtils {
    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static <T> List<T> m24762a() {
        return Collections.emptyList();
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static <T> List<T> m24761a(T t) {
        return Collections.singletonList(t);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static <T> List<T> m24760a(T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return m24762a();
        }
        if (length != 1) {
            return Collections.unmodifiableList(Arrays.asList(tArr));
        }
        return m24761a(tArr[0]);
    }
}
