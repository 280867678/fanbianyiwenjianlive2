package com.google.android.gms.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

public final class zzasm extends zzaqa {
    private boolean zzdox;
    private String zzdqz;
    private String zzdra;
    private int zzdvo;
    protected int zzdxr;
    protected boolean zzdzk;
    private boolean zzdzl;

    public zzasm(zzaqc zzaqc) {
        super(zzaqc);
    }

    public final boolean zzaai() {
        zzxf();
        return false;
    }

    public final boolean zzaaj() {
        zzxf();
        return this.zzdzl;
    }

    public final boolean zzaak() {
        zzxf();
        return this.zzdox;
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzaqa
    public final void zzvf() {
        ApplicationInfo applicationInfo;
        int i;
        zzarp zzarp;
        Context context = getContext();
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 129);
        } catch (PackageManager.NameNotFoundException e) {
            zzd("PackageManager doesn't know about the app package", e);
            applicationInfo = null;
        }
        if (applicationInfo == null) {
            zzdx("Couldn't get ApplicationInfo to load global config");
            return;
        }
        Bundle bundle = applicationInfo.metaData;
        if (bundle != null && (i = bundle.getInt("com.google.android.gms.analytics.globalConfigResource")) > 0 && (zzarp = (zzarp) new zzarn(zzwr()).zzav(i)) != null) {
            zzdu("Loading global XML config values");
            boolean z = false;
            if (zzarp.zzdqz != null) {
                String str = zzarp.zzdqz;
                this.zzdqz = str;
                zzb("XML config - app name", str);
            }
            if (zzarp.zzdra != null) {
                String str2 = zzarp.zzdra;
                this.zzdra = str2;
                zzb("XML config - app version", str2);
            }
            if (zzarp.zzdxq != null) {
                String lowerCase = zzarp.zzdxq.toLowerCase();
                int i2 = "verbose".equals(lowerCase) ? 0 : "info".equals(lowerCase) ? 1 : "warning".equals(lowerCase) ? 2 : "error".equals(lowerCase) ? 3 : -1;
                if (i2 >= 0) {
                    this.zzdvo = i2;
                    zza("XML config - log level", Integer.valueOf(i2));
                }
            }
            if (zzarp.zzdxr >= 0) {
                int i3 = zzarp.zzdxr;
                this.zzdxr = i3;
                this.zzdzk = true;
                zzb("XML config - dispatch period (sec)", Integer.valueOf(i3));
            }
            if (zzarp.zzdxs != -1) {
                if (zzarp.zzdxs == 1) {
                    z = true;
                }
                this.zzdox = z;
                this.zzdzl = true;
                zzb("XML config - dry run", Boolean.valueOf(z));
            }
        }
    }

    public final String zzvi() {
        zzxf();
        return this.zzdqz;
    }

    public final String zzvj() {
        zzxf();
        return this.zzdra;
    }
}
