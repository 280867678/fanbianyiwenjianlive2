package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cd */
/* loaded from: classes.dex */
public final class C3131cd {
    /* renamed from: a */
    public static <T> AbstractC3126bz<T> m18126a(AbstractC3126bz<T> bzVar) {
        if ((bzVar instanceof C3133cf) || (bzVar instanceof C3130cc)) {
            return bzVar;
        }
        if (bzVar instanceof Serializable) {
            return new C3130cc(bzVar);
        }
        return new C3133cf(bzVar);
    }

    /* renamed from: a */
    public static <T> AbstractC3126bz<T> m18125a(@NullableDecl T t) {
        return new C3132ce(t);
    }
}
