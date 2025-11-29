package com.google.android.gms.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.RequiresPermission;
import android.text.TextUtils;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.internal.zzaqc;
import com.google.android.gms.internal.zzard;
import com.google.android.gms.internal.zzarv;
import com.google.android.gms.internal.zzasl;
import com.slzhibo.library.analytics.AopConstants;

public class CampaignTrackingReceiver extends BroadcastReceiver {
    private static Boolean zzdoo;

    public static boolean zzbk(Context context) {
        zzbq.checkNotNull(context);
        Boolean bool = zzdoo;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zzb = zzasl.zzb(context, "com.google.android.gms.analytics.CampaignTrackingReceiver", true);
        zzdoo = Boolean.valueOf(zzb);
        return zzb;
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void onReceive(Context context, Intent intent) {
        zzaqc zzbm = zzaqc.zzbm(context);
        zzarv zzwt = zzbm.zzwt();
        if (intent == null) {
            zzwt.zzdx("CampaignTrackingReceiver received null intent");
            return;
        }
        String stringExtra = intent.getStringExtra(AopConstants.REFERRER);
        String action = intent.getAction();
        zzwt.zza("CampaignTrackingReceiver received", action);
        if (!"com.android.vending.INSTALL_REFERRER".equals(action) || TextUtils.isEmpty(stringExtra)) {
            zzwt.zzdx("CampaignTrackingReceiver received unexpected intent without referrer extra");
            return;
        }
        zzr(context, stringExtra);
        int zzyr = zzard.zzyr();
        if (stringExtra.length() > zzyr) {
            zzwt.zzc("Campaign data exceed the maximum supported size and will be clipped. size, limit", Integer.valueOf(stringExtra.length()), Integer.valueOf(zzyr));
            stringExtra = stringExtra.substring(0, zzyr);
        }
        zzbm.zzwx().zza(stringExtra, (Runnable) new zzc(this, goAsync()));
    }

    /* access modifiers changed from: protected */
    public void zzr(Context context, String str) {
    }
}
