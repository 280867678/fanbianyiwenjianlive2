package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.d4;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public class q3 {

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f6289b = false;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f6290c = true;
    private static volatile q3 e;
    private static volatile q3 f;

    /* renamed from: a  reason: collision with root package name */
    private final Map<a, d4.f<?, ?>> f6292a;

    /* renamed from: d  reason: collision with root package name */
    private static final Class<?> f6291d = c();
    private static final q3 g = new q3(true);

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* loaded from: classes.dex */
    static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Object f6293a;

        /* renamed from: b  reason: collision with root package name */
        private final int f6294b;

        a(Object obj, int i) {
            this.f6293a = obj;
            this.f6294b = i;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f6293a == aVar.f6293a && this.f6294b == aVar.f6294b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f6293a) * 65535) + this.f6294b;
        }
    }

    q3() {
        this.f6292a = new HashMap();
    }

    public static q3 a() {
        q3 q3Var = e;
        if (q3Var == null) {
            synchronized (q3.class) {
                q3Var = e;
                if (q3Var == null) {
                    q3Var = g;
                    e = q3Var;
                }
            }
        }
        return q3Var;
    }

    public static q3 b() {
        q3 q3Var = f;
        if (q3Var == null) {
            synchronized (q3.class) {
                q3Var = f;
                if (q3Var == null) {
                    q3Var = b4.a(q3.class);
                    f = q3Var;
                }
            }
        }
        return q3Var;
    }

    private static Class<?> c() {
        try {
            return Class.forName("com.google.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private q3(boolean z) {
        this.f6292a = Collections.emptyMap();
    }

    public final <ContainingType extends l5> d4.f<ContainingType, ?> a(ContainingType containingtype, int i) {
        return (d4.f<ContainingType, ?>) this.f6292a.get(new a(containingtype, i));
    }
}
