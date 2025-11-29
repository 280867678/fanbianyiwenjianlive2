package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.IntentFilter;

/* access modifiers changed from: package-private */
public final class zzfo extends zzfn {
    private static final Object zzkjj = new Object();
    private static zzfo zzkjv;
    private boolean connected = true;
    private Context zzkjk;
    private zzcc zzkjl;
    private volatile zzbz zzkjm;
    private int zzkjn = 1800000;
    private boolean zzkjo = true;
    private boolean zzkjp = false;
    private boolean zzkjq = true;
    private zzcd zzkjr = new zzfp(this);
    private zzfr zzkjs;
    private zzdo zzkjt;
    private boolean zzkju = false;

    private zzfo() {
    }

    /* access modifiers changed from: private */
    public final boolean isPowerSaveMode() {
        return this.zzkju || !this.connected || this.zzkjn <= 0;
    }

    public static zzfo zzbgg() {
        if (zzkjv == null) {
            zzkjv = new zzfo();
        }
        return zzkjv;
    }

    @Override // com.google.android.gms.tagmanager.zzfn
    public final synchronized void dispatch() {
        if (!this.zzkjp) {
            zzdj.v("Dispatch call queued. Dispatch will run once initialization is complete.");
            this.zzkjo = true;
            return;
        }
        this.zzkjm.zzl(new zzfq(this));
    }

    /* access modifiers changed from: package-private */
    public final synchronized void zza(Context context, zzbz zzbz) {
        if (this.zzkjk == null) {
            this.zzkjk = context.getApplicationContext();
            if (this.zzkjm == null) {
                this.zzkjm = zzbz;
            }
        }
    }

    @Override // com.google.android.gms.tagmanager.zzfn
    public final synchronized void zzbgf() {
        if (!isPowerSaveMode()) {
            this.zzkjs.zzbgj();
        }
    }

    /* access modifiers changed from: package-private */
    public final synchronized zzcc zzbgh() {
        if (this.zzkjl == null) {
            if (this.zzkjk != null) {
                this.zzkjl = new zzec(this.zzkjr, this.zzkjk);
            } else {
                throw new IllegalStateException("Cant get a store unless we have a context");
            }
        }
        if (this.zzkjs == null) {
            this.zzkjs = new zzfs(this, null);
            if (this.zzkjn > 0) {
                this.zzkjs.zzs((long) this.zzkjn);
            }
        }
        this.zzkjp = true;
        if (this.zzkjo) {
            dispatch();
            this.zzkjo = false;
        }
        if (this.zzkjt == null && this.zzkjq) {
            this.zzkjt = new zzdo(this);
            zzdo zzdo = this.zzkjt;
            Context context = this.zzkjk;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            context.registerReceiver(zzdo, intentFilter);
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("com.google.analytics.RADIO_POWERED");
            intentFilter2.addCategory(context.getPackageName());
            context.registerReceiver(zzdo, intentFilter2);
        }
        return this.zzkjl;
    }

    @Override // com.google.android.gms.tagmanager.zzfn
    public final synchronized void zzbv(boolean z) {
        zzd(this.zzkju, z);
    }

    /* access modifiers changed from: package-private */
    public final synchronized void zzd(boolean z, boolean z2) {
        boolean isPowerSaveMode = isPowerSaveMode();
        this.zzkju = z;
        this.connected = z2;
        if (isPowerSaveMode() != isPowerSaveMode) {
            if (isPowerSaveMode()) {
                this.zzkjs.cancel();
                zzdj.v("PowerSaveMode initiated.");
                return;
            }
            this.zzkjs.zzs((long) this.zzkjn);
            zzdj.v("PowerSaveMode terminated.");
        }
    }
}
