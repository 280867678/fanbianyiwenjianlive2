package com.google.android.gms.internal;

final class zzaro implements zzarc<zzarp> {
    private final zzaqc zzdta;
    private final zzarp zzdxp = new zzarp();

    public zzaro(zzaqc zzaqc) {
        this.zzdta = zzaqc;
    }

    @Override // com.google.android.gms.internal.zzarc
    public final void zzc(String str, boolean z) {
        if ("ga_dryRun".equals(str)) {
            this.zzdxp.zzdxs = z ? 1 : 0;
            return;
        }
        this.zzdta.zzwt().zzd("Bool xml configuration name not recognized", str);
    }

    @Override // com.google.android.gms.internal.zzarc
    public final void zzd(String str, int i) {
        if ("ga_dispatchPeriod".equals(str)) {
            this.zzdxp.zzdxr = i;
        } else {
            this.zzdta.zzwt().zzd("Int xml configuration name not recognized", str);
        }
    }

    @Override // com.google.android.gms.internal.zzarc
    public final void zzi(String str, String str2) {
    }

    @Override // com.google.android.gms.internal.zzarc
    public final void zzj(String str, String str2) {
        if ("ga_appName".equals(str)) {
            this.zzdxp.zzdqz = str2;
        } else if ("ga_appVersion".equals(str)) {
            this.zzdxp.zzdra = str2;
        } else if ("ga_logLevel".equals(str)) {
            this.zzdxp.zzdxq = str2;
        } else {
            this.zzdta.zzwt().zzd("String xml configuration name not recognized", str);
        }
    }

    /* Return type fixed from 'com.google.android.gms.internal.zzara' to match base method */
    @Override // com.google.android.gms.internal.zzarc
    public final /* synthetic */ zzarp zzyo() {
        return this.zzdxp;
    }
}
