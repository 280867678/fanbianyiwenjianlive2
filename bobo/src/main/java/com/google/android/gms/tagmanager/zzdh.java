package com.google.android.gms.tagmanager;

import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.util.zzd;

/* access modifiers changed from: package-private */
public final class zzdh implements zzek {
    private final zzd zzata;
    private final String zzdrp;
    private final long zzdxz = 900000;
    private final int zzdya = 5;
    private double zzdyb = ((double) Math.min(1, 5));
    private long zzdyc;
    private final Object zzdyd = new Object();
    private final long zzkgv = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;

    public zzdh(int i, int i2, long j, long j2, String str, zzd zzd) {
        this.zzdrp = str;
        this.zzata = zzd;
    }

    @Override // com.google.android.gms.tagmanager.zzek
    public final boolean zzzn() {
        synchronized (this.zzdyd) {
            long currentTimeMillis = this.zzata.currentTimeMillis();
            if (currentTimeMillis - this.zzdyc < this.zzkgv) {
                String str = this.zzdrp;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 34);
                sb.append("Excessive ");
                sb.append(str);
                sb.append(" detected; call ignored.");
                zzdj.zzcu(sb.toString());
                return false;
            }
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
            String str2 = this.zzdrp;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 34);
            sb2.append("Excessive ");
            sb2.append(str2);
            sb2.append(" detected; call ignored.");
            zzdj.zzcu(sb2.toString());
            return false;
        }
    }
}
