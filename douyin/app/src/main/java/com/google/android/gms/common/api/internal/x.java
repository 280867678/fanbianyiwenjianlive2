package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.k;
import com.google.android.gms.tasks.l;

@KeepForSdk
/* loaded from: classes.dex */
public class x {
    @KeepForSdk
    public static void a(Status status, l<Void> lVar) {
        a(status, null, lVar);
    }

    @KeepForSdk
    public static <TResult> void a(Status status, TResult tresult, l<TResult> lVar) {
        if (status.d0()) {
            lVar.a((l<TResult>) tresult);
        } else {
            lVar.a((Exception) new ApiException(status));
        }
    }

    @KeepForSdk
    @Deprecated
    public static k<Void> a(k<Boolean> kVar) {
        return kVar.a(new m2());
    }
}
