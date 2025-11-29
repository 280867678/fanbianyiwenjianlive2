package com.umeng.commonsdk.internal.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C6651a;
import com.umeng.commonsdk.internal.C6652b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.utils.b */
/* loaded from: classes.dex */
public class C6663b {

    /* renamed from: a */
    private static final String f25038a = "BatteryUtils";

    /* renamed from: b */
    private static boolean f25039b = false;

    /* renamed from: c */
    private static Context f25040c;

    /* renamed from: d */
    private BroadcastReceiver f25041d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.internal.utils.b$a */
    /* loaded from: classes.dex */
    public static class C6665a {

        /* renamed from: a */
        private static final C6663b f25043a = new C6663b();

        private C6665a() {
        }
    }

    private C6663b() {
        this.f25041d = new BroadcastReceiver() { // from class: com.umeng.commonsdk.internal.utils.b.1
            {
                C6663b.this = this;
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
                    ULog.m29141i(C6663b.f25038a, jSONObject.toString());
                    UMWorkDispatch.sendEvent(context, C6651a.f24995h, C6652b.m28945a(C6663b.f25040c).mo23951a(), jSONObject.toString());
                    C6663b.this.mo23959c();
                } catch (Throwable th) {
                    UMCrashManager.reportCrash(C6663b.f25040c, th);
                }
            }
        };
    }

    /* renamed from: a */
    public static C6663b m29000a(Context context) {
        if (f25040c == null && context != null) {
            f25040c = context.getApplicationContext();
        }
        return C6665a.f25043a;
    }

    /* renamed from: a */
    public synchronized boolean mo23957a() {
        return f25039b;
    }

    /* renamed from: b */
    public synchronized void mo23958b() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            f25040c.registerReceiver(this.f25041d, intentFilter);
            f25039b = true;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f25040c, th);
        }
    }

    /* renamed from: c */
    public synchronized void mo23959c() {
        try {
            f25040c.unregisterReceiver(this.f25041d);
            f25039b = false;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f25040c, th);
        }
    }
}
