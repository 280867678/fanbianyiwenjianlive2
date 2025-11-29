package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3550ed;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dq */
/* loaded from: classes.dex */
public class C3535dq {

    /* renamed from: a */
    private static volatile boolean f22102a = false;

    /* renamed from: b */
    private static boolean f22103b = true;

    /* renamed from: d */
    private static volatile C3535dq f22105d;

    /* renamed from: e */
    private static volatile C3535dq f22106e;

    /* renamed from: g */
    private final Map<C3536a, AbstractC3550ed.C3556f<?, ?>> f22108g;

    /* renamed from: c */
    private static final Class<?> f22104c = m20621c();

    /* renamed from: f */
    private static final C3535dq f22107f = new C3535dq(true);

    /* renamed from: c */
    private static Class<?> m20621c() {
        try {
            return Class.forName("com.google.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.dq$a */
    /* loaded from: classes.dex */
    static final class C3536a {

        /* renamed from: a */
        private final Object f22109a;

        /* renamed from: b */
        private final int f22110b;

        C3536a(Object obj, int i) {
            this.f22109a = obj;
            this.f22110b = i;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f22109a) * 65535) + this.f22110b;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof C3536a)) {
                return false;
            }
            C3536a aVar = (C3536a) obj;
            return this.f22109a == aVar.f22109a && this.f22110b == aVar.f22110b;
        }
    }

    /* renamed from: a */
    public static C3535dq m20624a() {
        C3535dq dqVar = f22105d;
        if (dqVar == null) {
            synchronized (C3535dq.class) {
                dqVar = f22105d;
                if (dqVar == null) {
                    dqVar = f22107f;
                    f22105d = dqVar;
                }
            }
        }
        return dqVar;
    }

    /* renamed from: b */
    public static C3535dq m20622b() {
        C3535dq dqVar = f22106e;
        if (dqVar == null) {
            synchronized (C3535dq.class) {
                dqVar = f22106e;
                if (dqVar == null) {
                    dqVar = AbstractC3548eb.m20586a(C3535dq.class);
                    f22106e = dqVar;
                }
            }
        }
        return dqVar;
    }

    /* renamed from: a */
    public final <ContainingType extends AbstractC3591fl> AbstractC3550ed.C3556f<ContainingType, ?> m20623a(ContainingType containingtype, int i) {
        return (AbstractC3550ed.C3556f<ContainingType, ?>) this.f22108g.get(new C3536a(containingtype, i));
    }

    C3535dq() {
        this.f22108g = new HashMap();
    }

    private C3535dq(boolean z) {
        this.f22108g = Collections.emptyMap();
    }
}
