package com.umeng.commonsdk.internal.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.UMInternalConfig;
import com.umeng.commonsdk.internal.UMInternalData;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.utils.c */
/* loaded from: classes.dex */
public class BatteryUtils {

    /* renamed from: a */
    private static final String f4113a = "BatteryUtils";

    /* renamed from: b */
    private static boolean f4114b = false;

    /* renamed from: c */
    private static Context f4115c;

    /* renamed from: d */
    private BroadcastReceiver f4116d;

    /* compiled from: BatteryUtils.java */
    /* renamed from: com.umeng.commonsdk.internal.utils.c$a */
    /* loaded from: classes.dex */
    public static class C0682a {

        /* renamed from: a */
        private static final BatteryUtils f4118a = new BatteryUtils();

        private C0682a() {
        }
    }

    /* renamed from: a */
    public static BatteryUtils m10858a(Context context) {
        if (f4115c == null && context != null) {
            f4115c = context.getApplicationContext();
        }
        return C0682a.f4118a;
    }

    /* renamed from: b */
    public synchronized void m10857b() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            f4115c.registerReceiver(this.f4116d, intentFilter);
            f4114b = true;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f4115c, th);
        }
    }

    /* renamed from: c */
    public synchronized void m10856c() {
        try {
            f4115c.unregisterReceiver(this.f4116d);
            f4114b = false;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f4115c, th);
        }
    }

    private BatteryUtils() {
        this.f4116d = new BroadcastReceiver() { // from class: com.umeng.commonsdk.internal.utils.c.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    if (intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("le", intent.getIntExtra("level", 0));
                        } catch (Exception unused) {
                        }
                        try {
                            jSONObject.put("vol", intent.getIntExtra("voltage", 0));
                        } catch (Exception unused2) {
                        }
                        try {
                            jSONObject.put("temp", intent.getIntExtra("temperature", 0));
                            jSONObject.put("ts", System.currentTimeMillis());
                        } catch (Exception unused3) {
                        }
                        int intExtra = intent.getIntExtra("status", 0);
                        int i = -1;
                        int i2 = 2;
                        if (intExtra != 1) {
                            if (intExtra == 2) {
                                i = 1;
                            } else if (intExtra == 4) {
                                i = 0;
                            } else if (intExtra == 5) {
                                i = 2;
                            }
                        }
                        try {
                            jSONObject.put("st", i);
                        } catch (Exception unused4) {
                        }
                        int intExtra2 = intent.getIntExtra("plugged", 0);
                        if (intExtra2 == 1) {
                            i2 = 1;
                        } else if (intExtra2 != 2) {
                            i2 = 0;
                        }
                        try {
                            jSONObject.put("ct", i2);
                            jSONObject.put("ts", System.currentTimeMillis());
                        } catch (Exception unused5) {
                        }
                        ULog.m10325i(BatteryUtils.f4113a, jSONObject.toString());
                        UMWorkDispatch.sendEvent(context, UMInternalConfig.f4068g, UMInternalData.m10932a(BatteryUtils.f4115c).m10933a(), jSONObject.toString());
                        BatteryUtils.this.m10856c();
                    }
                } catch (Throwable th) {
                    UMCrashManager.reportCrash(BatteryUtils.f4115c, th);
                }
            }
        };
    }

    /* renamed from: a */
    public synchronized boolean m10859a() {
        return f4114b;
    }
}
