package com.google.android.gms.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.p;
import com.google.android.gms.tasks.k;
import com.google.android.gms.tasks.l;

@KeepForSdk
/* loaded from: classes.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    private static final b f6045a = new r0();

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface a<R extends p, T> {
        @KeepForSdk
        T a(R r);
    }

    /* loaded from: classes.dex */
    public interface b {
        ApiException a(Status status);
    }

    @KeepForSdk
    public static <R extends p, T> k<T> a(com.google.android.gms.common.api.k<R> kVar, a<R, T> aVar) {
        b bVar = f6045a;
        l lVar = new l();
        kVar.a(new s0(kVar, lVar, aVar, bVar));
        return lVar.a();
    }

    @KeepForSdk
    public static <R extends p, T extends o<R>> k<T> a(com.google.android.gms.common.api.k<R> kVar, T t) {
        return a(kVar, new t0(t));
    }

    @KeepForSdk
    public static <R extends p> k<Void> a(com.google.android.gms.common.api.k<R> kVar) {
        return a(kVar, new u0());
    }
}
