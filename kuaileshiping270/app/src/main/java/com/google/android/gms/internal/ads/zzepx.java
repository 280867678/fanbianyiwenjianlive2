package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.widget.ActivityChooserModel;
import com.google.android.gms.ads.internal.zzt;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzepx implements zzevm<Bundle> {
    public final Context zza;
    public final zzbfi zzb;
    public final List<Parcelable> zzc;

    public zzepx(Context context, zzbfi zzbfiVar, List<Parcelable> list) {
        this.zza = context;
        this.zzb = zzbfiVar;
        this.zzc = list;
    }

    @Override // com.google.android.gms.internal.ads.zzevm
    public final /* bridge */ /* synthetic */ void zza(Bundle bundle) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        Bundle bundle2 = bundle;
        if (zzbna.zza.zze().booleanValue()) {
            Bundle bundle3 = new Bundle();
            zzt.zzp();
            String str = null;
            try {
                ActivityManager activityManager = (ActivityManager) this.zza.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY);
                if (!(activityManager == null || (runningTasks = activityManager.getRunningTasks(1)) == null || runningTasks.isEmpty() || (runningTaskInfo = runningTasks.get(0)) == null || runningTaskInfo.topActivity == null)) {
                    str = runningTaskInfo.topActivity.getClassName();
                }
            } catch (Exception unused) {
            }
            bundle3.putString(ActivityChooserModel.ATTRIBUTE_ACTIVITY, str);
            Bundle bundle4 = new Bundle();
            bundle4.putInt("width", this.zzb.zze);
            bundle4.putInt("height", this.zzb.zzb);
            bundle3.putBundle("size", bundle4);
            if (this.zzc.size() > 0) {
                List<Parcelable> list = this.zzc;
                bundle3.putParcelableArray("parents", (Parcelable[]) list.toArray(new Parcelable[list.size()]));
            }
            bundle2.putBundle("view_hierarchy", bundle3);
        }
    }
}
