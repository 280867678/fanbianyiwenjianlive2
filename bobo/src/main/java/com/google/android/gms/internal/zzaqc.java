package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.util.zzd;
import com.google.android.gms.common.util.zzh;

public class zzaqc {
    private static volatile zzaqc zzdtd;
    private final Context mContext;
    private final zzd zzata = zzh.zzamg();
    private final Context zzdte;
    private final zzard zzdtf = new zzard(this);
    private final zzarv zzdtg;
    private final zzj zzdth;
    private final zzapr zzdti;
    private final zzari zzdtj;
    private final zzasm zzdtk;
    private final zzarz zzdtl;
    private final GoogleAnalytics zzdtm;
    private final zzaqu zzdtn;
    private final zzapq zzdto;
    private final zzaqn zzdtp;
    private final zzarh zzdtq;

    private zzaqc(zzaqe zzaqe) {
        Context applicationContext = zzaqe.getApplicationContext();
        zzbq.checkNotNull(applicationContext, "Application context can't be null");
        Context zzxg = zzaqe.zzxg();
        zzbq.checkNotNull(zzxg);
        this.mContext = applicationContext;
        this.zzdte = zzxg;
        zzarv zzarv = new zzarv(this);
        zzarv.initialize();
        this.zzdtg = zzarv;
        zzarv zzwt = zzwt();
        String str = zzaqb.VERSION;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 134);
        sb.append("Google Analytics ");
        sb.append(str);
        sb.append(" is starting up. To enable debug logging on a device run:\n  adb shell setprop log.tag.GAv4 DEBUG\n  adb logcat -s GAv4");
        zzwt.zzdw(sb.toString());
        zzarz zzarz = new zzarz(this);
        zzarz.initialize();
        this.zzdtl = zzarz;
        zzasm zzasm = new zzasm(this);
        zzasm.initialize();
        this.zzdtk = zzasm;
        zzapr zzapr = new zzapr(this, zzaqe);
        zzaqu zzaqu = new zzaqu(this);
        zzapq zzapq = new zzapq(this);
        zzaqn zzaqn = new zzaqn(this);
        zzarh zzarh = new zzarh(this);
        zzj zzbl = zzj.zzbl(applicationContext);
        zzbl.zza(new zzaqd(this));
        this.zzdth = zzbl;
        GoogleAnalytics googleAnalytics = new GoogleAnalytics(this);
        zzaqu.initialize();
        this.zzdtn = zzaqu;
        zzapq.initialize();
        this.zzdto = zzapq;
        zzaqn.initialize();
        this.zzdtp = zzaqn;
        zzarh.initialize();
        this.zzdtq = zzarh;
        zzari zzari = new zzari(this);
        zzari.initialize();
        this.zzdtj = zzari;
        zzapr.initialize();
        this.zzdti = zzapr;
        googleAnalytics.initialize();
        this.zzdtm = googleAnalytics;
        zzapr.start();
    }

    private static void zza(zzaqa zzaqa) {
        zzbq.checkNotNull(zzaqa, "Analytics service not created/initialized");
        zzbq.checkArgument(zzaqa.isInitialized(), "Analytics service not initialized");
    }

    public static zzaqc zzbm(Context context) {
        zzbq.checkNotNull(context);
        if (zzdtd == null) {
            synchronized (zzaqc.class) {
                if (zzdtd == null) {
                    zzd zzamg = zzh.zzamg();
                    long elapsedRealtime = zzamg.elapsedRealtime();
                    zzaqc zzaqc = new zzaqc(new zzaqe(context));
                    zzdtd = zzaqc;
                    GoogleAnalytics.zzur();
                    long elapsedRealtime2 = zzamg.elapsedRealtime() - elapsedRealtime;
                    long longValue = zzarl.zzdxm.get().longValue();
                    if (elapsedRealtime2 > longValue) {
                        zzaqc.zzwt().zzc("Slow initialization (ms)", Long.valueOf(elapsedRealtime2), Long.valueOf(longValue));
                    }
                }
            }
        }
        return zzdtd;
    }

    public final Context getContext() {
        return this.mContext;
    }

    public final zzd zzws() {
        return this.zzata;
    }

    public final zzarv zzwt() {
        zza(this.zzdtg);
        return this.zzdtg;
    }

    public final zzard zzwu() {
        return this.zzdtf;
    }

    public final zzj zzwv() {
        zzbq.checkNotNull(this.zzdth);
        return this.zzdth;
    }

    public final zzapr zzwx() {
        zza(this.zzdti);
        return this.zzdti;
    }

    public final zzari zzwy() {
        zza(this.zzdtj);
        return this.zzdtj;
    }

    public final zzasm zzwz() {
        zza(this.zzdtk);
        return this.zzdtk;
    }

    public final zzarz zzxa() {
        zza(this.zzdtl);
        return this.zzdtl;
    }

    public final zzaqn zzxd() {
        zza(this.zzdtp);
        return this.zzdtp;
    }

    public final zzarh zzxe() {
        return this.zzdtq;
    }

    public final Context zzxg() {
        return this.zzdte;
    }

    public final zzarv zzxh() {
        return this.zzdtg;
    }

    public final GoogleAnalytics zzxi() {
        zzbq.checkNotNull(this.zzdtm);
        zzbq.checkArgument(this.zzdtm.isInitialized(), "Analytics instance not initialized");
        return this.zzdtm;
    }

    public final zzarz zzxj() {
        zzarz zzarz = this.zzdtl;
        if (zzarz == null || !zzarz.isInitialized()) {
            return null;
        }
        return this.zzdtl;
    }

    public final zzapq zzxk() {
        zza(this.zzdto);
        return this.zzdto;
    }

    public final zzaqu zzxl() {
        zza(this.zzdtn);
        return this.zzdtn;
    }
}
