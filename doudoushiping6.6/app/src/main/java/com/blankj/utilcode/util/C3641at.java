package com.blankj.utilcode.util;

import android.app.ActivityManager;
import android.content.Intent;
import android.content.ServiceConnection;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.blankj.utilcode.util.at */
/* loaded from: classes2.dex */
public final class C3641at {
    private C3641at() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static Set m59041a() {
        List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) Utils.m59791a().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningServices(Integer.MAX_VALUE);
        HashSet hashSet = new HashSet();
        if (runningServices == null || runningServices.size() == 0) {
            return null;
        }
        for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
            hashSet.add(runningServiceInfo.service.getClassName());
        }
        return hashSet;
    }

    /* renamed from: a */
    public static void m59037a(String str) {
        try {
            m59039a(Class.forName(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m59039a(Class<?> cls) {
        Utils.m59791a().startService(new Intent(Utils.m59791a(), cls));
    }

    /* renamed from: b */
    public static boolean m59034b(String str) {
        try {
            return m59035b(Class.forName(str));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m59035b(Class<?> cls) {
        return Utils.m59791a().stopService(new Intent(Utils.m59791a(), cls));
    }

    /* renamed from: a */
    public static void m59036a(String str, ServiceConnection serviceConnection, int i) {
        try {
            m59038a(Class.forName(str), serviceConnection, i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m59038a(Class<?> cls, ServiceConnection serviceConnection, int i) {
        Utils.m59791a().bindService(new Intent(Utils.m59791a(), cls), serviceConnection, i);
    }

    /* renamed from: a */
    public static void m59040a(ServiceConnection serviceConnection) {
        Utils.m59791a().unbindService(serviceConnection);
    }

    /* renamed from: c */
    public static boolean m59033c(Class<?> cls) {
        return m59032c(cls.getName());
    }

    /* renamed from: c */
    public static boolean m59032c(String str) {
        List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) Utils.m59791a().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningServices(Integer.MAX_VALUE);
        if (!(runningServices == null || runningServices.size() == 0)) {
            for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
                if (str.equals(runningServiceInfo.service.getClassName())) {
                    return true;
                }
            }
        }
        return false;
    }
}
