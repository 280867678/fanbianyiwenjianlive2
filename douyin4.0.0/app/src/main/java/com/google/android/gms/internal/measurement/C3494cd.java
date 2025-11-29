package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cd */
/* loaded from: classes.dex */
public final class C3494cd {
    /* renamed from: a */
    public static <T> AbstractC3489bz<T> m20711a(AbstractC3489bz<T> bzVar) {
        if ((bzVar instanceof C3496cf) || (bzVar instanceof C3493cc)) {
            return bzVar;
        }
        if (bzVar instanceof Serializable) {
            return new C3493cc(bzVar);
        }
        return new C3496cf(bzVar);
    }

    /* renamed from: a */
    public static <T> AbstractC3489bz<T> m20710a(@NullableDecl T t) {
        return new C3495ce(t);
    }
}
