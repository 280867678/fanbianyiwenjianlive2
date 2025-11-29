package com.umeng.commonsdk.internal.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.umeng.commonsdk.framework.C15971b;
import com.umeng.commonsdk.internal.C15987c;
import com.umeng.commonsdk.internal.C15988d;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.utils.h */
/* loaded from: classes5.dex */
public class C16004h {

    /* renamed from: a */
    private static final String f49666a = "BatteryUtils";

    /* renamed from: b */
    private static boolean f49667b;

    /* renamed from: c */
    private static Context f49668c;

    /* renamed from: d */
    private BroadcastReceiver f49669d;

    private C16004h() {
        this.f49669d = new BroadcastReceiver() { // from class: com.umeng.commonsdk.internal.utils.h.1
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
                        C16138j.m23900a(C16004h.f49666a, jSONObject.toString());
                        C15971b.m24681a(context, C15987c.f49623g, C15988d.m24619a(C16004h.f49668c).m24620a(), jSONObject.toString());
                        C16004h.this.m24528c();
                    }
                } catch (Throwable th) {
                    C16030ag.m24421a(C16004h.f49668c, th);
                }
            }
        };
    }

    /* renamed from: com.umeng.commonsdk.internal.utils.h$a */
    /* loaded from: classes5.dex */
    private static class C16006a {

        /* renamed from: a */
        private static final C16004h f49671a = new C16004h();

        private C16006a() {
        }
    }

    /* renamed from: a */
    public static C16004h m24530a(Context context) {
        if (f49668c == null && context != null) {
            f49668c = context.getApplicationContext();
        }
        return C16006a.f49671a;
    }

    /* renamed from: a */
    public synchronized boolean m24531a() {
        return f49667b;
    }

    /* renamed from: b */
    public synchronized void m24529b() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            f49668c.registerReceiver(this.f49669d, intentFilter);
            f49667b = true;
        } catch (Throwable th) {
            C16030ag.m24421a(f49668c, th);
        }
    }

    /* renamed from: c */
    public synchronized void m24528c() {
        try {
            f49668c.unregisterReceiver(this.f49669d);
            f49667b = false;
        } catch (Throwable th) {
            C16030ag.m24421a(f49668c, th);
        }
    }
}
