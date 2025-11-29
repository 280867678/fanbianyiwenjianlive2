package com.blankj.utilcode.util;

import android.app.ActivityManager;
import android.content.Intent;
import android.content.ServiceConnection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.blankj.utilcode.util.ar */
/* loaded from: classes.dex */
public final class ServiceUtils {
    private ServiceUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static Set m26813a() {
        List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) Utils.m27424a().getSystemService("activity")).getRunningServices(Integer.MAX_VALUE);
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
    public static void m26809a(String str) {
        try {
            m26811a(Class.forName(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m26811a(Class<?> cls) {
        Utils.m27424a().startService(new Intent(Utils.m27424a(), cls));
    }

    /* renamed from: b */
    public static boolean m26806b(String str) {
        try {
            return m26807b(Class.forName(str));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m26807b(Class<?> cls) {
        return Utils.m27424a().stopService(new Intent(Utils.m27424a(), cls));
    }

    /* renamed from: a */
    public static void m26808a(String str, ServiceConnection serviceConnection, int i) {
        try {
            m26810a(Class.forName(str), serviceConnection, i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m26810a(Class<?> cls, ServiceConnection serviceConnection, int i) {
        Utils.m27424a().bindService(new Intent(Utils.m27424a(), cls), serviceConnection, i);
    }

    /* renamed from: a */
    public static void m26812a(ServiceConnection serviceConnection) {
        Utils.m27424a().unbindService(serviceConnection);
    }

    /* renamed from: c */
    public static boolean m26805c(Class<?> cls) {
        return m26804c(cls.getName());
    }

    /* renamed from: c */
    public static boolean m26804c(String str) {
        List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) Utils.m27424a().getSystemService("activity")).getRunningServices(Integer.MAX_VALUE);
        if (runningServices == null || runningServices.size() == 0) {
            return false;
        }
        for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
            if (str.equals(runningServiceInfo.service.getClassName())) {
                return true;
            }
        }
        return false;
    }
}
