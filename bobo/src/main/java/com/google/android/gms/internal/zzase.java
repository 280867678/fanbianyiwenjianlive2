package com.google.android.gms.internal;

import android.app.job.JobParameters;

/* access modifiers changed from: package-private */
public final class zzase implements zzarj {
    final /* synthetic */ Integer zzdyw;
    private /* synthetic */ zzaqc zzdyx;
    final /* synthetic */ zzarv zzdyy;
    final /* synthetic */ JobParameters zzdyz;
    final /* synthetic */ zzasd zzdza;

    zzase(zzasd zzasd, Integer num, zzaqc zzaqc, zzarv zzarv, JobParameters jobParameters) {
        this.zzdza = zzasd;
        this.zzdyw = num;
        this.zzdyx = zzaqc;
        this.zzdyy = zzarv;
        this.zzdyz = jobParameters;
    }

    @Override // com.google.android.gms.internal.zzarj
    public final void zzd(Throwable th) {
        this.zzdza.mHandler.post(new zzasf(this));
    }
}
