package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.eq */
/* loaded from: classes.dex */
public class C3206eq {

    /* renamed from: a */
    private static final C3172dq f20135a = C3172dq.m18039a();

    /* renamed from: b */
    private zzdu f20136b;

    /* renamed from: c */
    private volatile AbstractC3228fl f20137c;

    /* renamed from: d */
    private volatile zzdu f20138d;

    public int hashCode() {
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3206eq)) {
            return false;
        }
        C3206eq eqVar = (C3206eq) obj;
        AbstractC3228fl flVar = this.f20137c;
        AbstractC3228fl flVar2 = eqVar.f20137c;
        if (flVar == null && flVar2 == null) {
            return m17938c().equals(eqVar.m17938c());
        }
        if (flVar != null && flVar2 != null) {
            return flVar.equals(flVar2);
        }
        if (flVar != null) {
            return flVar.equals(eqVar.m17939b(flVar.mo17888as()));
        }
        return m17939b(flVar2.mo17888as()).equals(flVar2);
    }

    /* renamed from: b */
    private final AbstractC3228fl m17939b(AbstractC3228fl flVar) {
        if (this.f20137c == null) {
            synchronized (this) {
                if (this.f20137c == null) {
                    try {
                        this.f20137c = flVar;
                        this.f20138d = zzdu.zza;
                    } catch (zzfo unused) {
                        this.f20137c = flVar;
                        this.f20138d = zzdu.zza;
                    }
                }
            }
        }
        return this.f20137c;
    }

    /* renamed from: a */
    public final AbstractC3228fl m17941a(AbstractC3228fl flVar) {
        AbstractC3228fl flVar2 = this.f20137c;
        this.f20136b = null;
        this.f20138d = null;
        this.f20137c = flVar;
        return flVar2;
    }

    /* renamed from: b */
    public final int m17940b() {
        if (this.f20138d != null) {
            return this.f20138d.zza();
        }
        if (this.f20137c != null) {
            return this.f20137c.mo17896am();
        }
        return 0;
    }

    /* renamed from: c */
    public final zzdu m17938c() {
        if (this.f20138d != null) {
            return this.f20138d;
        }
        synchronized (this) {
            if (this.f20138d != null) {
                return this.f20138d;
            }
            if (this.f20137c == null) {
                this.f20138d = zzdu.zza;
            } else {
                this.f20138d = this.f20137c.mo17897ag();
            }
            return this.f20138d;
        }
    }
}
