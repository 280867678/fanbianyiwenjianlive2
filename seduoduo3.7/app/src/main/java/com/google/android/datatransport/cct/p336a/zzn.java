package com.google.android.datatransport.cct.p336a;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.p336a.zzt;

/* renamed from: com.google.android.datatransport.cct.a.zzn */
/* loaded from: classes.dex */
public final class zzn extends zzt {

    /* renamed from: a */
    public final zzt.zzc f13371a;

    /* renamed from: b */
    public final zzt.zzb f13372b;

    /* renamed from: com.google.android.datatransport.cct.a.zzn$zza */
    /* loaded from: classes.dex */
    static final class zza extends zzt.zza {

        /* renamed from: a */
        public zzt.zzc f13373a;

        /* renamed from: b */
        public zzt.zzb f13374b;

        @Override // com.google.android.datatransport.cct.p336a.zzt.zza
        /* renamed from: a */
        public zzt.zza mo31105a(@Nullable zzt.zzc zzcVar) {
            this.f13373a = zzcVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzt.zza
        /* renamed from: a */
        public zzt.zza mo31106a(@Nullable zzt.zzb zzbVar) {
            this.f13374b = zzbVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.p336a.zzt.zza
        /* renamed from: a */
        public zzt mo31107a() {
            return new zzn(this.f13373a, this.f13374b, null);
        }
    }

    public /* synthetic */ zzn(zzt.zzc zzcVar, zzt.zzb zzbVar, zzm zzmVar) {
        this.f13371a = zzcVar;
        this.f13372b = zzbVar;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzt
    @Nullable
    /* renamed from: b */
    public zzt.zzb mo31109b() {
        return this.f13372b;
    }

    @Override // com.google.android.datatransport.cct.p336a.zzt
    @Nullable
    /* renamed from: c */
    public zzt.zzc mo31108c() {
        return this.f13371a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzt)) {
            return false;
        }
        zzt.zzc zzcVar = this.f13371a;
        if (zzcVar != null ? zzcVar.equals(((zzn) obj).f13371a) : ((zzn) obj).f13371a == null) {
            zzt.zzb zzbVar = this.f13372b;
            if (zzbVar == null) {
                if (((zzn) obj).f13372b == null) {
                    return true;
                }
            } else if (zzbVar.equals(((zzn) obj).f13372b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        zzt.zzc zzcVar = this.f13371a;
        int i = 0;
        int hashCode = ((zzcVar == null ? 0 : zzcVar.hashCode()) ^ 1000003) * 1000003;
        zzt.zzb zzbVar = this.f13372b;
        if (zzbVar != null) {
            i = zzbVar.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f13371a + ", mobileSubtype=" + this.f13372b + "}";
    }
}
