package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;

@KeepForSdk
/* loaded from: classes.dex */
public class c {
    @NonNull
    @KeepForSdk
    public static ApiException a(@NonNull Status status) {
        if (status.a0()) {
            return new ResolvableApiException(status);
        }
        return new ApiException(status);
    }
}
