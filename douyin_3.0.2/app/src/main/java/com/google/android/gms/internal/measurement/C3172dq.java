package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3187ed;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dq */
/* loaded from: classes.dex */
public class C3172dq {

    /* renamed from: a */
    private static volatile boolean f20076a = false;

    /* renamed from: b */
    private static boolean f20077b = true;

    /* renamed from: d */
    private static volatile C3172dq f20079d;

    /* renamed from: e */
    private static volatile C3172dq f20080e;

    /* renamed from: g */
    private final Map<C3173a, AbstractC3187ed.C3193f<?, ?>> f20082g;

    /* renamed from: c */
    private static final Class<?> f20078c = m18036c();

    /* renamed from: f */
    private static final C3172dq f20081f = new C3172dq(true);

    /* renamed from: c */
    private static Class<?> m18036c() {
        try {
            return Class.forName("com.google.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.dq$a */
    /* loaded from: classes.dex */
    static final class C3173a {

        /* renamed from: a */
        private final Object f20083a;

        /* renamed from: b */
        private final int f20084b;

        C3173a(Object obj, int i) {
            this.f20083a = obj;
            this.f20084b = i;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f20083a) * 65535) + this.f20084b;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof C3173a)) {
                return false;
            }
            C3173a aVar = (C3173a) obj;
            return this.f20083a == aVar.f20083a && this.f20084b == aVar.f20084b;
        }
    }

    /* renamed from: a */
    public static C3172dq m18039a() {
        C3172dq dqVar = f20079d;
        if (dqVar == null) {
            synchronized (C3172dq.class) {
                dqVar = f20079d;
                if (dqVar == null) {
                    dqVar = f20081f;
                    f20079d = dqVar;
                }
            }
        }
        return dqVar;
    }

    /* renamed from: b */
    public static C3172dq m18037b() {
        C3172dq dqVar = f20080e;
        if (dqVar == null) {
            synchronized (C3172dq.class) {
                dqVar = f20080e;
                if (dqVar == null) {
                    dqVar = AbstractC3185eb.m18001a(C3172dq.class);
                    f20080e = dqVar;
                }
            }
        }
        return dqVar;
    }

    /* renamed from: a */
    public final <ContainingType extends AbstractC3228fl> AbstractC3187ed.C3193f<ContainingType, ?> m18038a(ContainingType containingtype, int i) {
        return (AbstractC3187ed.C3193f<ContainingType, ?>) this.f20082g.get(new C3173a(containingtype, i));
    }

    C3172dq() {
        this.f20082g = new HashMap();
    }

    private C3172dq(boolean z) {
        this.f20082g = Collections.emptyMap();
    }
}
