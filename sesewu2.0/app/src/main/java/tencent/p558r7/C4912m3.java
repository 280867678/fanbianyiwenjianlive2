package tencent.p558r7;

import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.m3 */
/* loaded from: classes.dex */
public final class C4912m3 {

    /* renamed from: g */
    public static final Object f19089g = new Object();

    /* renamed from: a */
    public final String f19090a;

    /* renamed from: b */
    public final AbstractC4900l3 f19091b;

    /* renamed from: c */
    public final Object f19092c;

    /* renamed from: d */
    public final Object f19093d;

    /* renamed from: e */
    public final Object f19094e = new Object();

    /* renamed from: f */
    public volatile Object f19095f = null;

    public /* synthetic */ C4912m3(String str, Object obj, Object obj2, AbstractC4900l3 l3Var) {
        this.f19090a = str;
        this.f19092c = obj;
        this.f19093d = obj2;
        this.f19091b = l3Var;
    }

    /* renamed from: a */
    public final Object m4056a(Object obj) {
        synchronized (this.f19094e) {
        }
        if (obj != null) {
            return obj;
        }
        if (C5817h0.f22365f == null) {
            return this.f19092c;
        }
        synchronized (f19089g) {
            if (C4776b.m4335a()) {
                return this.f19095f == null ? this.f19092c : this.f19095f;
            }
            try {
                for (C4912m3 m3Var : C4924n3.f19158a) {
                    if (!C4776b.m4335a()) {
                        Object obj2 = null;
                        try {
                            AbstractC4900l3 l3Var = m3Var.f19091b;
                            if (l3Var != null) {
                                obj2 = l3Var.mo3897c();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f19089g) {
                            m3Var.f19095f = obj2;
                        }
                    } else {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                }
            } catch (SecurityException unused2) {
            }
            AbstractC4900l3 l3Var2 = this.f19091b;
            if (l3Var2 == null) {
                return this.f19092c;
            }
            try {
                return l3Var2.mo3897c();
            } catch (IllegalStateException unused3) {
                return this.f19092c;
            } catch (SecurityException unused4) {
                return this.f19092c;
            }
        }
    }
}
