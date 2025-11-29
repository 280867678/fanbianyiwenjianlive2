package com.umeng.commonsdk.internal.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.UMInternalData;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.utils.c */
/* loaded from: classes2.dex */
public class BatteryUtils {

    /* renamed from: a */
    public static boolean f34472a;

    /* renamed from: b */
    public static Context f34473b;

    /* renamed from: c */
    public BroadcastReceiver f34474c;

    /* compiled from: BatteryUtils.java */
    /* renamed from: com.umeng.commonsdk.internal.utils.c$a */
    /* loaded from: classes2.dex */
    private static class C5017a {

        /* renamed from: a */
        public static final BatteryUtils f34476a = new BatteryUtils();
    }

    /* renamed from: a */
    public static BatteryUtils m6993a(Context context) {
        if (f34473b == null && context != null) {
            f34473b = context.getApplicationContext();
        }
        return C5017a.f34476a;
    }

    /* renamed from: b */
    public synchronized void m6992b() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            f34473b.registerReceiver(this.f34474c, intentFilter);
            f34472a = true;
        } catch (Throwable th) {
            UMCrashManager.m7016a(f34473b, th);
        }
    }

    /* renamed from: c */
    public synchronized void m6991c() {
        try {
            f34473b.unregisterReceiver(this.f34474c);
            f34472a = false;
        } catch (Throwable th) {
            UMCrashManager.m7016a(f34473b, th);
        }
    }

    public BatteryUtils() {
        this.f34474c = new BroadcastReceiver() { // from class: com.umeng.commonsdk.internal.utils.c.1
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
                            } else if (intExtra != 3) {
                                if (intExtra == 4) {
                                    i = 0;
                                } else if (intExtra == 5) {
                                    i = 2;
                                }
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
                        ULog.m6601b("BatteryUtils", jSONObject.toString());
                        UMWorkDispatch.m7065a(context, 32771, UMInternalData.m7021a(BatteryUtils.f34473b).m7022a(), jSONObject.toString());
                        BatteryUtils.this.m6991c();
                    }
                } catch (Throwable th) {
                    UMCrashManager.m7016a(BatteryUtils.f34473b, th);
                }
            }
        };
    }

    /* renamed from: a */
    public synchronized boolean m6994a() {
        return f34472a;
    }
}
