package com.google.android.gms.common.util;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes6.dex */
public interface Predicate<T> {
    @KeepForSdk
    boolean apply(@RecentlyNonNull T t);
}
