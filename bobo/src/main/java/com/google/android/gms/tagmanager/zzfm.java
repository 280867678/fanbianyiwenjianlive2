package com.google.android.gms.tagmanager;

import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.gms.common.util.zzd;
import com.google.android.gms.common.util.zzh;

final class zzfm implements zzek {
    private final zzd zzata;
    private final long zzdxz;
    private final int zzdya;
    private double zzdyb;
    private final Object zzdyd;
    private long zzkji;

    public zzfm() {
        this(60, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
    }

    private zzfm(int i, long j) {
        this.zzdyd = new Object();
        this.zzdya = 60;
        this.zzdyb = (double) this.zzdya;
        this.zzdxz = AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
        this.zzata = zzh.zzamg();
    }

    @Override // com.google.android.gms.tagmanager.zzek
    public final boolean zzzn() {
        synchronized (this.zzdyd) {
            long currentTimeMillis = this.zzata.currentTimeMillis();
            if (this.zzdyb < ((double) this.zzdya)) {
                double d = (double) (currentTimeMillis - this.zzkji);
                double d2 = (double) this.zzdxz;
                Double.isNaN(d);
                Double.isNaN(d2);
                double d3 = d / d2;
                if (d3 > 0.0d) {
                    this.zzdyb = Math.min((double) this.zzdya, this.zzdyb + d3);
                }
            }
            this.zzkji = currentTimeMillis;
            if (this.zzdyb >= 1.0d) {
                this.zzdyb -= 1.0d;
                return true;
            }
            zzdj.zzcu("No more tokens available.");
            return false;
        }
    }
}
