package com.google.android.gms.tagmanager;

import android.content.Context;
import android.os.Process;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.util.zzd;
import com.google.android.gms.common.util.zzh;
import com.slzhibo.library.utils.DateUtils;

public final class zza {
    private static Object zzkcr = new Object();
    private static zza zzkcs;
    private volatile boolean mClosed;
    private final Context mContext;
    private final zzd zzata;
    private final Thread zzdac;
    private volatile AdvertisingIdClient.Info zzdsn;
    private volatile long zzkcl;
    private volatile long zzkcm;
    private volatile long zzkcn;
    private volatile long zzkco;
    private final Object zzkcp;
    private zzd zzkcq;

    private zza(Context context) {
        this(context, null, zzh.zzamg());
    }

    private zza(Context context, zzd zzd, zzd zzd2) {
        this.zzkcl = 900000;
        this.zzkcm = 30000;
        this.mClosed = false;
        this.zzkcp = new Object();
        this.zzkcq = new zzb(this);
        this.zzata = zzd2;
        this.mContext = context != null ? context.getApplicationContext() : context;
        this.zzkcn = this.zzata.currentTimeMillis();
        this.zzdac = new Thread(new zzc(this));
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0010 */
    private final void zzbdk() {
        synchronized (this) {
            if (!this.mClosed) {
                zzbdl();
                wait(500);
            }
        }
    }

    private final void zzbdl() {
        if (this.zzata.currentTimeMillis() - this.zzkcn > this.zzkcm) {
            synchronized (this.zzkcp) {
                this.zzkcp.notify();
            }
            this.zzkcn = this.zzata.currentTimeMillis();
        }
    }

    private final void zzbdm() {
        if (this.zzata.currentTimeMillis() - this.zzkco > DateUtils.ONE_HOUR_MILLIONS) {
            this.zzdsn = null;
        }
    }

    /* access modifiers changed from: private */
    public final void zzbdn() {
        Process.setThreadPriority(10);
        while (!this.mClosed) {
            AdvertisingIdClient.Info zzbdo = this.zzkcq.zzbdo();
            if (zzbdo != null) {
                this.zzdsn = zzbdo;
                this.zzkco = this.zzata.currentTimeMillis();
                zzdj.zzct("Obtained fresh AdvertisingId info from GmsCore.");
            }
            synchronized (this) {
                notifyAll();
            }
            try {
                synchronized (this.zzkcp) {
                    this.zzkcp.wait(this.zzkcl);
                }
            } catch (InterruptedException unused) {
                zzdj.zzct("sleep interrupted in AdvertiserDataPoller thread; continuing");
            }
        }
    }

    public static zza zzeb(Context context) {
        if (zzkcs == null) {
            synchronized (zzkcr) {
                if (zzkcs == null) {
                    zza zza = new zza(context);
                    zzkcs = zza;
                    zza.zzdac.start();
                }
            }
        }
        return zzkcs;
    }

    public final void close() {
        this.mClosed = true;
        this.zzdac.interrupt();
    }

    public final boolean isLimitAdTrackingEnabled() {
        if (this.zzdsn == null) {
            zzbdk();
        } else {
            zzbdl();
        }
        zzbdm();
        if (this.zzdsn == null) {
            return true;
        }
        return this.zzdsn.isLimitAdTrackingEnabled();
    }

    public final String zzbdj() {
        if (this.zzdsn == null) {
            zzbdk();
        } else {
            zzbdl();
        }
        zzbdm();
        if (this.zzdsn == null) {
            return null;
        }
        return this.zzdsn.getId();
    }
}
