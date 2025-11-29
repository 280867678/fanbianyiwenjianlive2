package com.google.android.gms.ads.internal.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.internal.ads.zzbgo;
import com.google.android.gms.internal.ads.zzbgq;
import com.google.android.gms.internal.ads.zzblj;
import com.google.android.gms.internal.ads.zzcis;

@TargetApi(24)
/* loaded from: classes6.dex */
public class zzz extends zzy {
    @VisibleForTesting
    public static final boolean zzp(int i, int i2, int i3) {
        return Math.abs(i - i2) <= i3;
    }

    @Override // com.google.android.gms.ads.internal.util.zzae
    public final boolean zzo(Activity activity, Configuration configuration) {
        if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzdr)).booleanValue()) {
            return false;
        }
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzdt)).booleanValue()) {
            return activity.isInMultiWindowMode();
        }
        zzbgo.zzb();
        int zzs = zzcis.zzs(activity, configuration.screenHeightDp);
        int zzs2 = zzcis.zzs(activity, configuration.screenWidthDp);
        zzt.zzp();
        DisplayMetrics zzy = zzt.zzy((WindowManager) activity.getApplicationContext().getSystemService("window"));
        int i = zzy.heightPixels;
        int i2 = zzy.widthPixels;
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
        int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
        int round = ((int) Math.round(activity.getResources().getDisplayMetrics().density + 0.5d)) * ((Integer) zzbgq.zzc().zzb(zzblj.zzdp)).intValue();
        return !zzp(i, zzs + dimensionPixelSize, round) || !zzp(i2, zzs2, round);
    }
}
