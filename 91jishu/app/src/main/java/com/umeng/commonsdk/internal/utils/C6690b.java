package com.umeng.commonsdk.internal.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C6678a;
import com.umeng.commonsdk.internal.C6679b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.utils.b */
/* loaded from: classes.dex */
public class C6690b {

    /* renamed from: a */
    private static final String f27887a = "BatteryUtils";

    /* renamed from: b */
    private static boolean f27888b = false;

    /* renamed from: c */
    private static Context f27889c;

    /* renamed from: d */
    private BroadcastReceiver f27890d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.internal.utils.b$a */
    /* loaded from: classes.dex */
    public static class C6692a {

        /* renamed from: a */
        private static final C6690b f27892a = new C6690b();

        private C6692a() {
        }
    }

    private C6690b() {
        this.f27890d = new BroadcastReceiver() { // from class: com.umeng.commonsdk.internal.utils.b.1
            {
                C6690b.this = this;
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
                    ULog.m3125i(C6690b.f27887a, jSONObject.toString());
                    UMWorkDispatch.sendEvent(context, C6678a.f27844h, C6679b.m3320a(C6690b.f27889c).m3321a(), jSONObject.toString());
                    C6690b.this.m3263c();
                } catch (Throwable th) {
                    UMCrashManager.reportCrash(C6690b.f27889c, th);
                }
            }
        };
    }

    /* renamed from: a */
    public static C6690b m3265a(Context context) {
        if (f27889c == null && context != null) {
            f27889c = context.getApplicationContext();
        }
        return C6692a.f27892a;
    }

    /* renamed from: a */
    public synchronized boolean m3266a() {
        return f27888b;
    }

    /* renamed from: b */
    public synchronized void m3264b() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            f27889c.registerReceiver(this.f27890d, intentFilter);
            f27888b = true;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f27889c, th);
        }
    }

    /* renamed from: c */
    public synchronized void m3263c() {
        try {
            f27889c.unregisterReceiver(this.f27890d);
            f27888b = false;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f27889c, th);
        }
    }
}
