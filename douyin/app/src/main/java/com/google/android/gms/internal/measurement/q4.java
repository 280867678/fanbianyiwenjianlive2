package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public class q4 {

    /* renamed from: d  reason: collision with root package name */
    private static final q3 f6295d = q3.a();

    /* renamed from: a  reason: collision with root package name */
    private zzdu f6296a;

    /* renamed from: b  reason: collision with root package name */
    private volatile l5 f6297b;

    /* renamed from: c  reason: collision with root package name */
    private volatile zzdu f6298c;

    private final l5 b(l5 l5Var) {
        if (this.f6297b == null) {
            synchronized (this) {
                if (this.f6297b == null) {
                    try {
                        this.f6297b = l5Var;
                        this.f6298c = zzdu.zza;
                    } catch (zzfo unused) {
                        this.f6297b = l5Var;
                        this.f6298c = zzdu.zza;
                    }
                }
            }
        }
        return this.f6297b;
    }

    public final l5 a(l5 l5Var) {
        l5 l5Var2 = this.f6297b;
        this.f6296a = null;
        this.f6298c = null;
        this.f6297b = l5Var;
        return l5Var2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q4)) {
            return false;
        }
        q4 q4Var = (q4) obj;
        l5 l5Var = this.f6297b;
        l5 l5Var2 = q4Var.f6297b;
        if (l5Var == null && l5Var2 == null) {
            return b().equals(q4Var.b());
        }
        if (l5Var != null && l5Var2 != null) {
            return l5Var.equals(l5Var2);
        }
        if (l5Var != null) {
            return l5Var.equals(q4Var.b(l5Var.b()));
        }
        return b(l5Var2.b()).equals(l5Var2);
    }

    public int hashCode() {
        return 1;
    }

    public final int a() {
        if (this.f6298c != null) {
            return this.f6298c.zza();
        }
        if (this.f6297b != null) {
            return this.f6297b.f();
        }
        return 0;
    }

    public final zzdu b() {
        if (this.f6298c != null) {
            return this.f6298c;
        }
        synchronized (this) {
            if (this.f6298c != null) {
                return this.f6298c;
            }
            if (this.f6297b == null) {
                this.f6298c = zzdu.zza;
            } else {
                this.f6298c = this.f6297b.e();
            }
            return this.f6298c;
        }
    }
}
