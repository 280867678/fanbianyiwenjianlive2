package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public class zzil {

    /* renamed from: a */
    public static final zzhi f20690a = zzhi.m23624a();

    /* renamed from: b */
    public zzgm f20691b;

    /* renamed from: c */
    public volatile zzjg f20692c;

    /* renamed from: d */
    public volatile zzgm f20693d;

    /* renamed from: a */
    public final zzjg m23513a(zzjg zzjgVar) {
        zzjg zzjgVar2 = this.f20692c;
        this.f20691b = null;
        this.f20693d = null;
        this.f20692c = zzjgVar;
        return zzjgVar2;
    }

    /* renamed from: b */
    public final zzjg m23511b(zzjg zzjgVar) {
        if (this.f20692c == null) {
            synchronized (this) {
                if (this.f20692c == null) {
                    try {
                        this.f20692c = zzjgVar;
                        this.f20693d = zzgm.f20515a;
                    } catch (zzig unused) {
                        this.f20692c = zzjgVar;
                        this.f20693d = zzgm.f20515a;
                    }
                }
            }
        }
        return this.f20692c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzil)) {
            return false;
        }
        zzil zzilVar = (zzil) obj;
        zzjg zzjgVar = this.f20692c;
        zzjg zzjgVar2 = zzilVar.f20692c;
        if (zzjgVar == null && zzjgVar2 == null) {
            return m23512b().equals(zzilVar.m23512b());
        }
        if (zzjgVar != null && zzjgVar2 != null) {
            return zzjgVar.equals(zzjgVar2);
        }
        if (zzjgVar != null) {
            return zzjgVar.equals(zzilVar.m23511b(zzjgVar.mo23456c()));
        }
        return m23511b(zzjgVar2.mo23456c()).equals(zzjgVar2);
    }

    public int hashCode() {
        return 1;
    }

    /* renamed from: a */
    public final int m23514a() {
        if (this.f20693d != null) {
            return this.f20693d.mo23767b();
        }
        if (this.f20692c != null) {
            return this.f20692c.mo23464e();
        }
        return 0;
    }

    /* renamed from: b */
    public final zzgm m23512b() {
        if (this.f20693d != null) {
            return this.f20693d;
        }
        synchronized (this) {
            if (this.f20693d != null) {
                return this.f20693d;
            }
            if (this.f20692c == null) {
                this.f20693d = zzgm.f20515a;
            } else {
                this.f20693d = this.f20692c.mo23465d();
            }
            return this.f20693d;
        }
    }
}
