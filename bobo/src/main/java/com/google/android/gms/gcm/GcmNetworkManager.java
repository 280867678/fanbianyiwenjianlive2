package com.google.android.gms.gcm;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.UserManager;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.zzp;
import com.google.android.gms.iid.zzl;
import com.slzhibo.library.utils.LogConstants;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class GcmNetworkManager {
    public static final int RESULT_FAILURE = 2;
    public static final int RESULT_RESCHEDULE = 1;
    public static final int RESULT_SUCCESS = 0;
    private static GcmNetworkManager zzibt;
    private Context mContext;
    private final PendingIntent zzeeo;
    private Boolean zzibu;
    private final Map<String, Map<String, Boolean>> zzibv = new ArrayMap();

    private GcmNetworkManager(Context context) {
        this.mContext = context;
        this.zzeeo = PendingIntent.getBroadcast(this.mContext, 0, new Intent().setPackage("com.google.example.invalidpackage"), 0);
    }

    public static GcmNetworkManager getInstance(Context context) {
        GcmNetworkManager gcmNetworkManager;
        synchronized (GcmNetworkManager.class) {
            if (zzibt == null) {
                zzibt = new GcmNetworkManager(context.getApplicationContext());
            }
            gcmNetworkManager = zzibt;
        }
        return gcmNetworkManager;
    }

    private static List<ResolveInfo> zza(PackageManager packageManager, Intent intent, int i) {
        List<ResolveInfo> list = null;
        int i2 = 0;
        while (true) {
            if (i2 >= 2) {
                break;
            }
            list = packageManager.queryIntentServices(intent, 0);
            if (list == null ? true : list.isEmpty()) {
                i2++;
            } else if (i2 > 0) {
                StringBuilder sb = new StringBuilder(46);
                sb.append("validation query succeeded on try #2");
                Log.i("GcmNetworkManager", sb.toString());
            }
        }
        return list;
    }

    private final Intent zzaus() {
        String zzdp = zzl.zzdp(this.mContext);
        int zzdl = zzdp != null ? GoogleCloudMessaging.zzdl(this.mContext) : -1;
        if (zzdp == null || zzdl < 5000000) {
            StringBuilder sb = new StringBuilder(91);
            sb.append("Google Play Services is not available, dropping GcmNetworkManager request. code=");
            sb.append(zzdl);
            Log.e("GcmNetworkManager", sb.toString());
            return null;
        }
        Intent intent = new Intent("com.google.android.gms.gcm.ACTION_SCHEDULE");
        intent.setPackage(zzdp);
        intent.putExtra("app", this.zzeeo);
        intent.putExtra(LogConstants.ENTER_SOURCE, 4);
        intent.putExtra("source_version", zzp.GOOGLE_PLAY_SERVICES_VERSION_CODE);
        return intent;
    }

    private final synchronized boolean zzaut() {
        if (this.zzibu == null) {
            this.zzibu = Boolean.valueOf(this.mContext.checkPermission("android.permission.INTERACT_ACROSS_USERS", Process.myPid(), Process.myUid()) == 0);
        }
        return this.zzibu.booleanValue();
    }

    static void zzhv(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must provide a valid tag.");
        } else if (100 < str.length()) {
            throw new IllegalArgumentException("Tag is larger than max permissible tag length (100)");
        }
    }

    private final boolean zzhw(String str) {
        UserManager userManager;
        zzbq.checkNotNull(str, "GcmTaskService must not be null.");
        PackageManager packageManager = this.mContext.getPackageManager();
        List<ResolveInfo> list = null;
        if (packageManager != null) {
            if (!((Build.VERSION.SDK_INT < 17) || ((Build.VERSION.SDK_INT < 24) && !zzaut()) || (userManager = (UserManager) this.mContext.getSystemService("user")) == null || userManager.isUserRunning(Process.myUserHandle()))) {
                String str2 = str == null ? "unknown service" : str;
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 51);
                sb.append("Dropping request for ");
                sb.append(str2);
                sb.append(" because user is shutting down");
                Log.w("GcmNetworkManager", sb.toString());
            } else {
                list = zza(packageManager, str != null ? new Intent(GcmTaskService.SERVICE_ACTION_EXECUTE_TASK).setClassName(this.mContext, str) : new Intent(GcmTaskService.SERVICE_ACTION_EXECUTE_TASK).setPackage(this.mContext.getPackageName()), 0);
                if (list == null) {
                    list = Collections.emptyList();
                }
            }
        }
        if (list == null) {
            return false;
        }
        for (ResolveInfo resolveInfo : list) {
            if (resolveInfo.serviceInfo.name.equals(str)) {
                return true;
            }
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 118);
        sb2.append("The GcmTaskService class you provided ");
        sb2.append(str);
        sb2.append(" does not seem to support receiving com.google.android.gms.gcm.ACTION_TASK_READY");
        throw new IllegalArgumentException(sb2.toString());
    }

    @WorkerThread
    public void cancelAllTasks(Class<? extends GcmTaskService> cls) {
        Intent zzaus;
        ComponentName componentName = new ComponentName(this.mContext, cls);
        if (zzhw(componentName.getClassName()) && (zzaus = zzaus()) != null) {
            zzaus.putExtra("scheduler_action", "CANCEL_ALL");
            zzaus.putExtra("component", componentName);
            this.mContext.sendBroadcast(zzaus);
        }
    }

    @WorkerThread
    public void cancelTask(String str, Class<? extends GcmTaskService> cls) {
        Intent zzaus;
        ComponentName componentName = new ComponentName(this.mContext, cls);
        zzhv(str);
        if (zzhw(componentName.getClassName()) && (zzaus = zzaus()) != null) {
            zzaus.putExtra("scheduler_action", "CANCEL_TASK");
            zzaus.putExtra("tag", str);
            zzaus.putExtra("component", componentName);
            this.mContext.sendBroadcast(zzaus);
        }
    }

    @WorkerThread
    public synchronized void schedule(Task task) {
        if (zzhw(task.getServiceName())) {
            Intent zzaus = zzaus();
            if (zzaus != null) {
                Bundle extras = zzaus.getExtras();
                extras.putString("scheduler_action", "SCHEDULE_TASK");
                task.toBundle(extras);
                zzaus.putExtras(extras);
                this.mContext.sendBroadcast(zzaus);
                Map<String, Boolean> map = this.zzibv.get(task.getServiceName());
                if (map != null && map.containsKey(task.getTag())) {
                    map.put(task.getTag(), true);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final synchronized boolean zzaa(String str, String str2) {
        Map<String, Boolean> map = this.zzibv.get(str2);
        if (map == null) {
            map = new ArrayMap<>();
            this.zzibv.put(str2, map);
        }
        return map.put(str, false) == null;
    }

    /* access modifiers changed from: package-private */
    public final synchronized void zzab(String str, String str2) {
        Map<String, Boolean> map = this.zzibv.get(str2);
        if (map != null) {
            if ((map.remove(str) != null) && map.isEmpty()) {
                this.zzibv.remove(str2);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final synchronized boolean zzac(String str, String str2) {
        Map<String, Boolean> map = this.zzibv.get(str2);
        if (map == null) {
            return false;
        }
        Boolean bool = map.get(str);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* access modifiers changed from: package-private */
    public final synchronized boolean zzhx(String str) {
        return this.zzibv.containsKey(str);
    }
}
