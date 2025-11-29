package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.c */
/* loaded from: classes.dex */
public class C3213c {
    @NonNull
    @KeepForSdk
    /* renamed from: a */
    public static ApiException m21584a(@NonNull Status status) {
        if (status.m22451c()) {
            return new ResolvableApiException(status);
        }
        return new ApiException(status);
    }
}
