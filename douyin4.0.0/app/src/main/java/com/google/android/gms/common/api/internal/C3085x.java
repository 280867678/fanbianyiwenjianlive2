package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4190l;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.x */
/* loaded from: classes.dex */
public class C3085x {
    @KeepForSdk
    /* renamed from: a */
    public static void m21948a(Status status, C4190l<Void> lVar) {
        m21947a(status, null, lVar);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <TResult> void m21947a(Status status, TResult tresult, C4190l<TResult> lVar) {
        if (status.m22450d()) {
            lVar.m18149a((C4190l<TResult>) tresult);
        } else {
            lVar.m18150a((Exception) new ApiException(status));
        }
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static AbstractC4189k<Void> m21946a(AbstractC4189k<Boolean> kVar) {
        return kVar.mo18171a(new C3018cm());
    }
}
