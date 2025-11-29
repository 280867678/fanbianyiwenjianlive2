package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.google.android.gms.ads.internal.zzt;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final class zzevy implements zzevn<zzevw> {
    public final zzfxb zza;
    public final Context zzb;

    public zzevy(zzfxb zzfxbVar, Context context) {
        this.zza = zzfxbVar;
        this.zzb = context;
    }

    public final /* synthetic */ zzevw zza() throws Exception {
        int i;
        boolean z;
        int i2;
        TelephonyManager telephonyManager = (TelephonyManager) this.zzb.getSystemService("phone");
        String networkOperator = telephonyManager.getNetworkOperator();
        int phoneType = telephonyManager.getPhoneType();
        zzt.zzp();
        int i3 = -1;
        if (com.google.android.gms.ads.internal.util.zzt.zzF(this.zzb, DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.zzb.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                int type = activeNetworkInfo.getType();
                i3 = activeNetworkInfo.getDetailedState().ordinal();
                i2 = type;
            } else {
                i2 = -1;
            }
            z = connectivityManager.isActiveNetworkMetered();
            i = i3;
        } else {
            i2 = -2;
            z = false;
            i = -1;
        }
        zzt.zzp();
        return new zzevw(networkOperator, i2, com.google.android.gms.ads.internal.util.zzt.zzC(this.zzb), phoneType, z, i);
    }

    @Override // com.google.android.gms.internal.ads.zzevn
    public final zzfxa<zzevw> zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzevx
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzevy.this.zza();
            }
        });
    }
}
