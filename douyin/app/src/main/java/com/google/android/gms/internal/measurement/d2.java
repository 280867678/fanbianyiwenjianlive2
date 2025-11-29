package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class d2 {
    public static <T> z1<T> a(z1<T> z1Var) {
        if ((z1Var instanceof f2) || (z1Var instanceof c2)) {
            return z1Var;
        }
        if (z1Var instanceof Serializable) {
            return new c2(z1Var);
        }
        return new f2(z1Var);
    }

    public static <T> z1<T> a(@NullableDecl T t) {
        return new e2(t);
    }
}
