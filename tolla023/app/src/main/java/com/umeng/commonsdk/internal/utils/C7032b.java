package com.umeng.commonsdk.internal.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C7020a;
import com.umeng.commonsdk.internal.C7021b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.utils.b */
/* loaded from: classes2.dex */
public class C7032b {

    /* renamed from: a */
    private static final String f28645a = "BatteryUtils";

    /* renamed from: b */
    private static boolean f28646b = false;

    /* renamed from: c */
    private static Context f28647c;

    /* renamed from: d */
    private BroadcastReceiver f28648d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.internal.utils.b$a */
    /* loaded from: classes2.dex */
    public static class C7034a {

        /* renamed from: a */
        private static final C7032b f28650a = new C7032b();

        private C7034a() {
        }
    }

    private C7032b() {
        this.f28648d = new BroadcastReceiver() { // from class: com.umeng.commonsdk.internal.utils.b.1
            {
                C7032b.this = this;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    if (!intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
                        return;
                    }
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
                    ULog.m3254i(C7032b.f28645a, jSONObject.toString());
                    UMWorkDispatch.sendEvent(context, C7020a.f28602h, C7021b.m3449a(C7032b.f28647c).m3450a(), jSONObject.toString());
                    C7032b.this.m3392c();
                } catch (Throwable th) {
                    UMCrashManager.reportCrash(C7032b.f28647c, th);
                }
            }
        };
    }

    /* renamed from: a */
    public static C7032b m3394a(Context context) {
        if (f28647c == null && context != null) {
            f28647c = context.getApplicationContext();
        }
        return C7034a.f28650a;
    }

    /* renamed from: a */
    public synchronized boolean m3395a() {
        return f28646b;
    }

    /* renamed from: b */
    public synchronized void m3393b() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            f28647c.registerReceiver(this.f28648d, intentFilter);
            f28646b = true;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f28647c, th);
        }
    }

    /* renamed from: c */
    public synchronized void m3392c() {
        try {
            f28647c.unregisterReceiver(this.f28648d);
            f28646b = false;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f28647c, th);
        }
    }
}
