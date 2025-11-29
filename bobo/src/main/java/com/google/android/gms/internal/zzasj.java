package com.google.android.gms.internal;

/* access modifiers changed from: package-private */
public final class zzasj extends zzapz implements zzarc<zzask> {
    private final zzask zzdzc = new zzask();

    public zzasj(zzaqc zzaqc) {
        super(zzaqc);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.zzarc
    public final void zzc(String str, boolean z) {
        if ("ga_autoActivityTracking".equals(str)) {
            this.zzdzc.zzdzf = z;
        } else if ("ga_anonymizeIp".equals(str)) {
            this.zzdzc.zzdzg = z;
        } else if ("ga_reportUncaughtExceptions".equals(str)) {
            this.zzdzc.zzdzh = z ? 1 : 0;
        } else {
            zzd("bool configuration name not recognized", str);
        }
    }

    @Override // com.google.android.gms.internal.zzarc
    public final void zzd(String str, int i) {
        if ("ga_sessionTimeout".equals(str)) {
            this.zzdzc.zzdze = i;
        } else {
            zzd("int configuration name not recognized", str);
        }
    }

    @Override // com.google.android.gms.internal.zzarc
    public final void zzi(String str, String str2) {
        this.zzdzc.zzdzi.put(str, str2);
    }

    @Override // com.google.android.gms.internal.zzarc
    public final void zzj(String str, String str2) {
        if ("ga_trackingId".equals(str)) {
            this.zzdzc.zzdom = str2;
        } else if ("ga_sampleFrequency".equals(str)) {
            try {
                this.zzdzc.zzdzd = Double.parseDouble(str2);
            } catch (NumberFormatException e) {
                zzc("Error parsing ga_sampleFrequency value", str2, e);
            }
        } else {
            zzd("string configuration name not recognized", str);
        }
    }

    /* Return type fixed from 'com.google.android.gms.internal.zzara' to match base method */
    @Override // com.google.android.gms.internal.zzarc
    public final /* synthetic */ zzask zzyo() {
        return this.zzdzc;
    }
}
