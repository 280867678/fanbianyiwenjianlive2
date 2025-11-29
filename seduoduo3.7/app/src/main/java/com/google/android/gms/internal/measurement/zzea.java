package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzea {
    /* renamed from: a */
    public static <T> zzeb<T> m23884a(zzeb<T> zzebVar) {
        if ((zzebVar instanceof zzec) || (zzebVar instanceof zzed)) {
            return zzebVar;
        }
        if (zzebVar instanceof Serializable) {
            return new zzed(zzebVar);
        }
        return new zzec(zzebVar);
    }

    /* renamed from: a */
    public static <T> zzeb<T> m23883a(T t) {
        return new zzef(t);
    }
}
