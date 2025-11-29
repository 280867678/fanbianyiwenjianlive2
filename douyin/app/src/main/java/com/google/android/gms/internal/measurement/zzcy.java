package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public abstract class zzcy<T> implements Serializable {
    public static <T> zzcy<T> zza(T t) {
        return new b2(y1.a(t));
    }

    public static <T> zzcy<T> zzc() {
        return x1.o0;
    }

    public abstract boolean zza();

    public abstract T zzb();
}
