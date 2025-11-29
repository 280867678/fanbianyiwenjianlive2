package com.google.android.gms.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2727k;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.C2735o;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.AbstractC3826k;
import com.google.android.gms.tasks.C3827l;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.z */
/* loaded from: classes.dex */
public class C2901z {

    /* renamed from: a */
    private static final AbstractC2903b f19596a = new C2811ap();

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.z$a */
    /* loaded from: classes.dex */
    public interface AbstractC2902a<R extends AbstractC2736p, T> {
        @KeepForSdk
        /* renamed from: a */
        T mo18670a(R r);
    }

    /* renamed from: com.google.android.gms.common.internal.z$b */
    /* loaded from: classes.dex */
    public interface AbstractC2903b {
        /* renamed from: a */
        ApiException mo18669a(Status status);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <R extends AbstractC2736p, T> AbstractC3826k<T> m18671a(AbstractC2727k<R> kVar, AbstractC2902a<R, T> aVar) {
        AbstractC2903b bVar = f19596a;
        C3827l lVar = new C3827l();
        kVar.mo19339a(new C2812aq(kVar, lVar, aVar, bVar));
        return lVar.m15567a();
    }

    @KeepForSdk
    /* renamed from: a */
    public static <R extends AbstractC2736p, T extends C2735o<R>> AbstractC3826k<T> m18672a(AbstractC2727k<R> kVar, T t) {
        return m18671a(kVar, new C2813ar(t));
    }

    @KeepForSdk
    /* renamed from: a */
    public static <R extends AbstractC2736p> AbstractC3826k<Void> m18673a(AbstractC2727k<R> kVar) {
        return m18671a(kVar, new C2814as());
    }
}
