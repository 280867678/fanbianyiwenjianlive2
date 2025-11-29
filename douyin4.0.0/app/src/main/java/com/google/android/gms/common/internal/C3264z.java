package com.google.android.gms.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC3090k;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.C3098o;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4190l;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.z */
/* loaded from: classes.dex */
public class C3264z {

    /* renamed from: a */
    private static final AbstractC3266b f21622a = new C3174ap();

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.z$a */
    /* loaded from: classes.dex */
    public interface AbstractC3265a<R extends AbstractC3099p, T> {
        @KeepForSdk
        /* renamed from: a */
        T mo21255a(R r);
    }

    /* renamed from: com.google.android.gms.common.internal.z$b */
    /* loaded from: classes.dex */
    public interface AbstractC3266b {
        /* renamed from: a */
        ApiException mo21254a(Status status);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <R extends AbstractC3099p, T> AbstractC4189k<T> m21256a(AbstractC3090k<R> kVar, AbstractC3265a<R, T> aVar) {
        AbstractC3266b bVar = f21622a;
        C4190l lVar = new C4190l();
        kVar.mo21924a(new C3175aq(kVar, lVar, aVar, bVar));
        return lVar.m18152a();
    }

    @KeepForSdk
    /* renamed from: a */
    public static <R extends AbstractC3099p, T extends C3098o<R>> AbstractC4189k<T> m21257a(AbstractC3090k<R> kVar, T t) {
        return m21256a(kVar, new C3176ar(t));
    }

    @KeepForSdk
    /* renamed from: a */
    public static <R extends AbstractC3099p> AbstractC4189k<Void> m21258a(AbstractC3090k<R> kVar) {
        return m21256a(kVar, new C3177as());
    }
}
