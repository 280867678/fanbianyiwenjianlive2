package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public abstract class zzcy<T> implements Serializable {
    public static <T> zzcy<T> zzc() {
        return C3124bx.f20017a;
    }

    public abstract boolean zza();

    public abstract T zzb();

    public static <T> zzcy<T> zza(T t) {
        return new C3129cb(C3125by.m18127a(t));
    }
}
