package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.eq */
/* loaded from: classes.dex */
public class C3569eq {

    /* renamed from: a */
    private static final C3535dq f22161a = C3535dq.m20624a();

    /* renamed from: b */
    private zzdu f22162b;

    /* renamed from: c */
    private volatile AbstractC3591fl f22163c;

    /* renamed from: d */
    private volatile zzdu f22164d;

    public int hashCode() {
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3569eq)) {
            return false;
        }
        C3569eq eqVar = (C3569eq) obj;
        AbstractC3591fl flVar = this.f22163c;
        AbstractC3591fl flVar2 = eqVar.f22163c;
        if (flVar == null && flVar2 == null) {
            return m20523c().equals(eqVar.m20523c());
        }
        if (flVar != null && flVar2 != null) {
            return flVar.equals(flVar2);
        }
        if (flVar != null) {
            return flVar.equals(eqVar.m20524b(flVar.mo20473as()));
        }
        return m20524b(flVar2.mo20473as()).equals(flVar2);
    }

    /* renamed from: b */
    private final AbstractC3591fl m20524b(AbstractC3591fl flVar) {
        if (this.f22163c == null) {
            synchronized (this) {
                if (this.f22163c == null) {
                    try {
                        this.f22163c = flVar;
                        this.f22164d = zzdu.zza;
                    } catch (zzfo unused) {
                        this.f22163c = flVar;
                        this.f22164d = zzdu.zza;
                    }
                }
            }
        }
        return this.f22163c;
    }

    /* renamed from: a */
    public final AbstractC3591fl m20526a(AbstractC3591fl flVar) {
        AbstractC3591fl flVar2 = this.f22163c;
        this.f22162b = null;
        this.f22164d = null;
        this.f22163c = flVar;
        return flVar2;
    }

    /* renamed from: b */
    public final int m20525b() {
        if (this.f22164d != null) {
            return this.f22164d.zza();
        }
        if (this.f22163c != null) {
            return this.f22163c.mo20481am();
        }
        return 0;
    }

    /* renamed from: c */
    public final zzdu m20523c() {
        if (this.f22164d != null) {
            return this.f22164d;
        }
        synchronized (this) {
            if (this.f22164d != null) {
                return this.f22164d;
            }
            if (this.f22163c == null) {
                this.f22164d = zzdu.zza;
            } else {
                this.f22164d = this.f22163c.mo20482ag();
            }
            return this.f22164d;
        }
    }
}
