package com.google.android.datatransport.cct.p336a;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.p336a.zzp;

/* renamed from: com.google.android.datatransport.cct.a.zzg */
/* loaded from: classes.dex */
public final class zzg extends zzp {

    /* renamed from: a */
    public final zzp.zzb f13338a;

    /* renamed from: b */
    public final com.google.android.datatransport.cct.p336a.zza f13339b;

    /* renamed from: com.google.android.datatransport.cct.a.zzg$zza */
    /* loaded from: classes.dex */
    static final class zza extends zzp.zza {

        /* renamed from: a */
        public zzp.zzb f13340a;

        /* renamed from: b */
        public com.google.android.datatransport.cct.p336a.zza f13341b;

        @Override // com.google.android.datatransport.cct.p336a.zzp.zza
        /* renamed from: a */
        public zzp.zza mo31146a(@Nullable zzp.zzb zzbVar) {
            this.f13340a = zzbVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzp.zza
        /* renamed from: a */
        public zzp.zza mo31147a(@Nullable com.google.android.datatransport.cct.p336a.zza zzaVar) {
            this.f13341b = zzaVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzp.zza
        /* renamed from: a */
        public zzp mo31148a() {
            return new zzg(this.f13340a, this.f13341b, null);
        }
    }

    public /* synthetic */ zzg(zzp.zzb zzbVar, com.google.android.datatransport.cct.p336a.zza zzaVar, zzf zzfVar) {
        this.f13338a = zzbVar;
        this.f13339b = zzaVar;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzp
    @Nullable
    /* renamed from: b */
    public com.google.android.datatransport.cct.p336a.zza mo31150b() {
        return this.f13339b;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzp
    @Nullable
    /* renamed from: c */
    public zzp.zzb mo31149c() {
        return this.f13338a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzp)) {
            return false;
        }
        zzp.zzb zzbVar = this.f13338a;
        if (zzbVar != null ? zzbVar.equals(((zzg) obj).f13338a) : ((zzg) obj).f13338a == null) {
            com.google.android.datatransport.cct.p336a.zza zzaVar = this.f13339b;
            if (zzaVar == null) {
                if (((zzg) obj).f13339b == null) {
                    return true;
                }
            } else if (zzaVar.equals(((zzg) obj).f13339b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        zzp.zzb zzbVar = this.f13338a;
        int i = 0;
        int hashCode = ((zzbVar == null ? 0 : zzbVar.hashCode()) ^ 1000003) * 1000003;
        com.google.android.datatransport.cct.p336a.zza zzaVar = this.f13339b;
        if (zzaVar != null) {
            i = zzaVar.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f13338a + ", androidClientInfo=" + this.f13339b + "}";
    }
}
