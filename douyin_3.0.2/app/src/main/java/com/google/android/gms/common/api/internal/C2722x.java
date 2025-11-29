package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.AbstractC3826k;
import com.google.android.gms.tasks.C3827l;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.x */
/* loaded from: classes.dex */
public class C2722x {
    @KeepForSdk
    /* renamed from: a */
    public static void m19363a(Status status, C3827l<Void> lVar) {
        m19362a(status, null, lVar);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <TResult> void m19362a(Status status, TResult tresult, C3827l<TResult> lVar) {
        if (status.m19865d()) {
            lVar.m15564a((C3827l<TResult>) tresult);
        } else {
            lVar.m15565a((Exception) new ApiException(status));
        }
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static AbstractC3826k<Void> m19361a(AbstractC3826k<Boolean> kVar) {
        return kVar.mo15586a(new C2655cm());
    }
}
