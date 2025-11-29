package com.huawei.hms.aaid.p309c;

import android.content.Context;
import android.content.pm.PackageManager;
import com.huawei.hms.p321f.AutoInitRunnable;
import com.huawei.hms.p321f.PushPreferences;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.aaid.c.a */
/* loaded from: classes.dex */
public class AutoInitHelper {
    /* renamed from: a */
    public static boolean m9309a(Context context) {
        PushPreferences pVar = new PushPreferences(context, "push_client_self_info");
        if (pVar.m8966c("push_kit_auto_init_enabled")) {
            return pVar.m8970a("push_kit_auto_init_enabled");
        }
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("push_kit_auto_init_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static void m9308b(Context context) {
        try {
            if (m9309a(context)) {
                HMSLog.m7977b("AutoInit", "Push init start");
                new Thread(new AutoInitRunnable(context)).start();
            }
        } catch (Exception e) {
            HMSLog.m7978a("AutoInit", "Push init failed", e);
        }
    }
}
