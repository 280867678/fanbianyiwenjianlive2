package com.google.android.gms.internal;

import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.gms.common.util.zzd;

public final class zzart {
    private final zzd zzata;
    private final String zzdrp;
    private final long zzdxz;
    private final int zzdya;
    private double zzdyb;
    private long zzdyc;
    private final Object zzdyd;

    private zzart(int i, long j, String str, zzd zzd) {
        this.zzdyd = new Object();
        this.zzdya = 60;
        this.zzdyb = (double) this.zzdya;
        this.zzdxz = AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
        this.zzdrp = str;
        this.zzata = zzd;
    }

    public zzart(String str, zzd zzd) {
        this(60, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS, str, zzd);
    }

    public final boolean zzzn() {
        synchronized (this.zzdyd) {
            long currentTimeMillis = this.zzata.currentTimeMillis();
            if (this.zzdyb < ((double) this.zzdya)) {
                double d = (double) (currentTimeMillis - this.zzdyc);
                double d2 = (double) this.zzdxz;
                Double.isNaN(d);
                Double.isNaN(d2);
                double d3 = d / d2;
                if (d3 > 0.0d) {
                    this.zzdyb = Math.min((double) this.zzdya, this.zzdyb + d3);
                }
            }
            this.zzdyc = currentTimeMillis;
            if (this.zzdyb >= 1.0d) {
                this.zzdyb -= 1.0d;
                return true;
            }
            String str = this.zzdrp;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 34);
            sb.append("Excessive ");
            sb.append(str);
            sb.append(" detected; call ignored.");
            zzaru.zzcu(sb.toString());
            return false;
        }
    }
}
