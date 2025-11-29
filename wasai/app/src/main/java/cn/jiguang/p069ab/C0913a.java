package cn.jiguang.p069ab;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import cn.jiguang.p070ac.C0914a;
import cn.jiguang.p070ac.ServiceConnectionC0915b;
import cn.jiguang.p071ad.C0916a;
import cn.jiguang.p071ad.ServiceConnectionC0917b;
import cn.jiguang.p072ae.C0918a;
import cn.jiguang.p072ae.ServiceConnectionC0919b;
import cn.jiguang.p073af.C0923c;
import cn.jiguang.p074ag.CallableC0924a;
import cn.jiguang.p075ah.CallableC0925a;
import cn.jiguang.p076ai.C0927b;
import cn.jiguang.p077aj.C0928a;
import cn.jiguang.p077aj.ServiceConnectionC0929b;
import cn.jiguang.p078ak.C0930a;
import cn.jiguang.p078ak.ServiceConnectionC0931b;
import cn.jiguang.p079al.C0935c;
import cn.jiguang.p080am.C0936a;
import cn.jiguang.p081an.C0937a;
import cn.jiguang.p081an.ServiceConnectionC0938b;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.AbstractC1230c;
import cn.jiguang.p125o.C1232d;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.ab.a */
/* loaded from: classes.dex */
public class C0913a {
    /* renamed from: a */
    private static String m20871a(Context context, String str) {
        try {
            if (m20870b()) {
                C0972a.m20675e("IdHelper", "not get id in main thread");
                return "";
            }
            JSONObject jSONObject = new JSONObject();
            String h = C1232d.m19086h("KACzk43fXSu6fNDY3NHiRg==");
            if (TextUtils.isEmpty(h) || !str.toLowerCase().equals(h)) {
                String h2 = C1232d.m19086h("abElWL6JFOA3DmtpsVXe5g==");
                if (!TextUtils.isEmpty(h2) && str.toLowerCase().equals(h2)) {
                    return m20857n(context);
                }
                String h3 = C1232d.m19086h("ZCUqO8ru60AnJTvdxNftwg==");
                if (!TextUtils.isEmpty(h3) && str.toLowerCase().equals(h3)) {
                    return m20859l(context);
                }
                String h4 = C1232d.m19086h("Sqo/G40afBQEk/ThxiHCDA==");
                if (TextUtils.isEmpty(h4) || !str.toLowerCase().equals(h4)) {
                    String h5 = C1232d.m19086h("Fl44OKc45ZSCqG4pxdgAdA==");
                    if (TextUtils.isEmpty(h5) || !str.toLowerCase().equals(h5)) {
                        String h6 = C1232d.m19086h("v4ibuvMAw0xxYGyCW947bw==");
                        String h7 = C1232d.m19086h("lJTl9z+ZycJlu+D6qavE9g==");
                        if ((!TextUtils.isEmpty(h6) && str.toLowerCase().equals(h6)) || (!TextUtils.isEmpty(h7) && str.toLowerCase().equals(h7))) {
                            return m20861j(context);
                        }
                        String h8 = C1232d.m19086h("7UUoz3VX0wN8BuYNQ77o2g==");
                        if (!TextUtils.isEmpty(h8) && str.toLowerCase().equals(h8)) {
                            return m20863h(context);
                        }
                        String h9 = C1232d.m19086h("NftKgs8fjwuVYJ3VslncvA==");
                        String h10 = C1232d.m19086h("Wq1559o9+HHChTmry59Bkg==");
                        if ((TextUtils.isEmpty(h9) || !str.toLowerCase().equals(h9)) && (TextUtils.isEmpty(h10) || !str.toLowerCase().equals(h10))) {
                            String h11 = C1232d.m19086h("fmTCWm9ViPlyzM8H0bOrgw==");
                            if (TextUtils.isEmpty(h11) || !str.toLowerCase().equals(h11)) {
                                C0972a.m20675e("IdHelper", "not supported this device: " + str);
                                return "";
                            }
                            String m = m20858m(context);
                            if (TextUtils.isEmpty(m)) {
                                return "";
                            }
                            jSONObject.put("joad", m);
                            return jSONObject.toString();
                        }
                        String g = m20864g(context);
                        if (TextUtils.isEmpty(g)) {
                            return "";
                        }
                        jSONObject.put("joad", g);
                        return jSONObject.toString();
                    }
                    String i = m20862i(context);
                    if (TextUtils.isEmpty(i)) {
                        return "";
                    }
                    jSONObject.put("joad", i);
                    return jSONObject.toString();
                }
                String k = m20860k(context);
                if (TextUtils.isEmpty(k)) {
                    return "";
                }
                jSONObject.put("joad", k);
                return jSONObject.toString();
            }
            String f = m20865f(context);
            if (TextUtils.isEmpty(f)) {
                return "";
            }
            jSONObject.put("joad", f);
            return jSONObject.toString();
        } catch (Throwable th) {
            C0972a.m20675e("IdHelper", "getIdsByLocal failed:" + th.getMessage());
            return "";
        }
    }

    /* renamed from: a */
    public static JSONObject m20872a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            String d = m20867d(context);
            C0972a.m20678b("IdHelper", "[getAllIds] miit id is: " + d);
            if (!TextUtils.isEmpty(d)) {
                jSONObject = new JSONObject(d);
            } else {
                String str = AbstractC1230c.C1231a.f6271b;
                if (!TextUtils.isEmpty(str)) {
                    C0972a.m20678b("IdHelper", "start getAllIds by local");
                    String a = m20871a(context, str);
                    if (!TextUtils.isEmpty(a)) {
                        jSONObject = new JSONObject(a);
                    }
                }
            }
            String b = m20869b(context);
            if (!TextUtils.isEmpty(b)) {
                jSONObject.put("jgad", b);
            }
            C0972a.m20678b("IdHelper", "gaid: " + b);
            if (jSONObject.toString().equals("{}")) {
                return null;
            }
            return jSONObject;
        } catch (Throwable th) {
            C0972a.m20675e("IdHelper", "[getAllIds] failed：" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m20873a() {
        try {
            Class<?> cls = Class.forName(C1232d.m19086h("PcAdtsBZRJNo5a0tkYAln7JmiO95myc4NXXWf+j90/KXOpD1MlJOBugPF6SmMTLe"));
            C0972a.m20678b("IdHelper", "MdidSdkHelper name:" + cls.getName());
            return true;
        } catch (Throwable th) {
            C0972a.m20675e("IdHelper", "not found mitt class" + th);
            return false;
        }
    }

    /* renamed from: b */
    public static String m20869b(Context context) {
        try {
            return m20866e(context);
        } catch (Throwable th) {
            C0972a.m20675e("IdHelper", "getGoogleAdid failed:" + th.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    private static boolean m20870b() {
        try {
            return Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId();
        } catch (Throwable th) {
            C0972a.m20675e("IdHelper", "[isMainThread] failed:" + th.getMessage());
            return true;
        }
    }

    /* renamed from: c */
    private static String m20868c(Context context) {
        try {
            Class.forName(C1232d.m19086h("PcAdtsBZRJNo5a0tkYAln5KxAHXeXV/NVUuFAGa7lw0lgssd4d8qhC10P370VkfX"));
            FutureTask futureTask = new FutureTask(new CallableC0924a(context));
            C1232d.m19109b(futureTask);
            return (String) futureTask.get(2L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            C0972a.m20675e("IdHelper", "getMittIds by version 10 failed:" + th);
            try {
                Class.forName(C1232d.m19086h("KbEOJC6hqkBcbuUrDsdaXOUofElYAGZhekK9mozUIHGMGWMoSFaqAoiWtoXrQsHy"));
                FutureTask futureTask2 = new FutureTask(new CallableC0925a(context));
                C1232d.m19109b(futureTask2);
                return (String) futureTask2.get(2L, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                C0972a.m20675e("IdHelper", "getMittIds by version 13 failed:" + th2);
                return "";
            }
        }
    }

    /* renamed from: d */
    private static String m20867d(Context context) {
        if (m20870b()) {
            C0972a.m20675e("IdHelper", "not get id in main thread");
            return "";
        } else if (!m20873a()) {
            return "";
        } else {
            String c = m20868c(context);
            if (!TextUtils.isEmpty(c)) {
                return c;
            }
            C0972a.m20675e("IdHelper", "not get ids by mitts");
            return "";
        }
    }

    /* renamed from: e */
    private static String m20866e(Context context) {
        String str;
        String str2;
        if (m20870b()) {
            str = "IdHelper";
            str2 = "not get id in main thread";
        } else {
            try {
                String h = C1232d.m19086h("83JmFPusB5CQP/HtGWAx9pgfJZgEDCaE2wJbKIZa8GM=");
                if (TextUtils.isEmpty(h)) {
                    return "";
                }
                context.getPackageManager().getPackageInfo(h, 0);
                try {
                    String h2 = C1232d.m19086h("+Fc+/S0DV5xukan0E/9N4RvXQpEI8h8+6y3k9NAvwjLhqIYeN+juscczCl6Sq6PxwLAq9CdDlLtmxsbD83akRg==");
                    if (TextUtils.isEmpty(h2)) {
                        return "";
                    }
                    Intent intent = new Intent(h2);
                    String h3 = C1232d.m19086h("+Fc+/S0DV5xukan0E/9N4VArQdi8pEVBp8UquAC8VbE=");
                    if (TextUtils.isEmpty(h3)) {
                        return "";
                    }
                    intent.setPackage(h3);
                    ServiceConnectionC0917b bVar = new ServiceConnectionC0917b();
                    if (!context.bindService(intent, bVar, 1)) {
                        C0972a.m20675e("IdHelper", "google service bind failed");
                        return "";
                    } else if (bVar.f5211a) {
                        C0972a.m20675e("IdHelper", "google service repeat bind");
                        context.unbindService(bVar);
                        return "";
                    } else {
                        String a = new C0916a(bVar.f5212b.take()).m20855a();
                        C0972a.m20678b("IdHelper", "google ad id:" + a);
                        context.unbindService(bVar);
                        return a;
                    }
                } catch (Throwable th) {
                    C0972a.m20675e("IdHelper", "google getAdvertisingIdInfo Exception: " + th.toString());
                    return "";
                }
            } catch (Throwable unused) {
                str = "IdHelper";
                str2 = "not supported google";
            }
        }
        C0972a.m20675e(str, str2);
        return "";
    }

    /* renamed from: f */
    private static String m20865f(Context context) {
        if (context == null) {
            return "";
        }
        try {
            String h = C1232d.m19086h("CV+BUnOM9r9hBWkUu5oSnA==");
            if (TextUtils.isEmpty(h)) {
                return "";
            }
            context.getPackageManager().getPackageInfo(h, 0);
            try {
                String h2 = C1232d.m19086h("axDZqud6H+CDQBXA/yBXOiEPy9gW6px8eLENPXdBlBHSZeanEgWxhi72s58AM6wZ");
                if (TextUtils.isEmpty(h2)) {
                    return "";
                }
                Intent intent = new Intent(h2);
                intent.setPackage(h);
                ServiceConnectionC0919b bVar = new ServiceConnectionC0919b();
                boolean bindService = context.bindService(intent, bVar, 1);
                if (bindService) {
                    String a = new C0918a(bVar.f5215a.take()).m20854a();
                    C0972a.m20678b("IdHelper", "hw ids-o:" + a);
                    if (bindService) {
                        context.unbindService(bVar);
                    }
                    return a;
                }
                C0972a.m20675e("IdHelper", "hw service bind failed");
                return "";
            } catch (Throwable th) {
                C0972a.m20675e("IdHelper", "hw getAdvertisingIdInfo Exception: " + th.toString());
                return "";
            }
        } catch (Throwable unused) {
            C0972a.m20675e("IdHelper", "not supported hw");
            return "";
        }
    }

    /* renamed from: g */
    private static String m20864g(Context context) {
        try {
            String h = C1232d.m19086h("Mpy0fkBSw1N+kug2cBPj2YJ2JkldBoT0Hj8EbMwXMGU=");
            if (TextUtils.isEmpty(h)) {
                return "";
            }
            context.getPackageManager().getPackageInfo(h, 0);
            try {
                String h2 = C1232d.m19086h("Mpy0fkBSw1N+kug2cBPj2dTFEwqSue3aUHyxqBhF0BWQuC1TiTYwRmpXbBFYowSK");
                if (TextUtils.isEmpty(h2)) {
                    return "";
                }
                Intent intent = new Intent(h2);
                intent.setPackage(h);
                ServiceConnectionC0938b bVar = new ServiceConnectionC0938b();
                boolean bindService = context.bindService(intent, bVar, 1);
                if (bindService) {
                    String a = new C0937a(bVar.f5263a.take()).m20803a();
                    C0972a.m20678b("IdHelper", "zui ids-oa:" + a);
                    if (bindService) {
                        context.unbindService(bVar);
                    }
                    return a;
                }
                C0972a.m20675e("IdHelper", "zui service bind failed");
                return "";
            } catch (Exception e) {
                C0972a.m20675e("IdHelper", "zui getAdvertisingIdInfo Exception: " + e.toString());
                return "";
            }
        } catch (Throwable unused) {
            C0972a.m20675e("IdHelper", "package com.zui.deviceidservice not found ");
            return "";
        }
    }

    /* renamed from: h */
    private static String m20863h(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            C0927b bVar = new C0927b(context);
            String b = bVar.m20829b();
            String c = bVar.m20828c();
            String a = bVar.m20830a();
            if (!TextUtils.isEmpty(b)) {
                jSONObject.put("joad", b);
            }
            if (!TextUtils.isEmpty(c)) {
                jSONObject.put("jvad", c);
            }
            if (!TextUtils.isEmpty(a)) {
                jSONObject.put("jaad", a);
            }
        } catch (JSONException e) {
            C0972a.m20675e("IdHelper", "getNubiaIds err: " + e.getMessage());
        }
        return jSONObject.toString();
    }

    /* renamed from: i */
    private static String m20862i(Context context) {
        try {
            String h = C1232d.m19086h("NZZdxIY39aBpJdeuRJ0VLp5xPlLZJqfiSSPak26ACVtSyGK74B1pfv+DoniV/u8H");
            if (TextUtils.isEmpty(h)) {
                return "";
            }
            if (context.getPackageManager().getPackageInfo(h, 0) == null) {
                C0972a.m20675e("IdHelper", "sumsung not support");
                return "";
            }
            try {
                String h2 = C1232d.m19086h("NZZdxIY39aBpJdeuRJ0VLp5xPlLZJqfiSSPak26ACVsaSg3goTgfCOA0dOFWjVLPc7dVv4XHGL0Dk7MQTYMVQw==");
                if (TextUtils.isEmpty(h2)) {
                    return "";
                }
                Intent intent = new Intent();
                intent.setClassName(h, h2);
                ServiceConnectionC0931b bVar = new ServiceConnectionC0931b();
                boolean bindService = context.bindService(intent, bVar, 1);
                if (bindService) {
                    String a = new C0930a(bVar.f5246a.take()).m20824a(context);
                    C0972a.m20678b("IdHelper", "sumsuang ids-oa:" + a);
                    if (bindService) {
                        context.unbindService(bVar);
                    }
                    return a;
                }
                C0972a.m20675e("IdHelper", "sumsung service bind failed");
                return "";
            } catch (Exception e) {
                C0972a.m20675e("IdHelper", "sumsung getAdvertisingIdInfo Exception: " + e.toString());
                return "";
            }
        } catch (PackageManager.NameNotFoundException unused) {
            C0972a.m20675e("IdHelper", "package com.samsung.android.deviceidservice not found");
            return "";
        }
    }

    /* renamed from: j */
    private static String m20861j(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            C0923c cVar = new C0923c(context);
            String b = cVar.m20839b();
            String c = cVar.m20838c();
            String a = cVar.m20840a();
            if (!TextUtils.isEmpty(b)) {
                jSONObject.put("joad", b);
            }
            if (!TextUtils.isEmpty(c)) {
                jSONObject.put("jvad", c);
            }
            if (!TextUtils.isEmpty(a)) {
                jSONObject.put("jaad", a);
            }
        } catch (JSONException e) {
            C0972a.m20675e("IdHelper", "getVivoIds err: " + e.getMessage());
        }
        return jSONObject.toString();
    }

    /* renamed from: k */
    private static String m20860k(Context context) {
        try {
            String h = C1232d.m19086h("qFFOesfckPwVmbfqzGl5oG9IMWwJa4PjDfKEUokUsrU=");
            if (TextUtils.isEmpty(h)) {
                return "";
            }
            boolean z = false;
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(h, 0);
            if (packageInfo == null) {
                C0972a.m20675e("IdHelper", "oppo get package info is null");
                return "";
            }
            if (Build.VERSION.SDK_INT < 28 ? packageInfo.versionCode >= 1 : packageInfo.getLongVersionCode() >= 1) {
                z = true;
            }
            if (!z) {
                C0972a.m20678b("IdHelper", "oppo not support above version 28");
                return "";
            }
            try {
                String h2 = C1232d.m19086h("qFFOesfckPwVmbfqzGl5oOMkBF5tSSPHMYAiT/owwSwoCrUg5HXoJRYDJrCupV3K");
                if (TextUtils.isEmpty(h2)) {
                    return "";
                }
                Intent intent = new Intent(h2);
                intent.setPackage(h);
                String h3 = C1232d.m19086h("/3gurUKcGzqF8/YMsL45D9RvCsSd5y5lQDTuvU2S5vtG2aMIkkluUNr+NKF2loi0");
                if (TextUtils.isEmpty(h3)) {
                    return "";
                }
                intent.setAction(h3);
                ServiceConnectionC0929b bVar = new ServiceConnectionC0929b();
                boolean bindService = context.bindService(intent, bVar, 1);
                if (bindService) {
                    String a = new C0928a(bVar.f5243a.take()).m20827a(context);
                    C0972a.m20678b("IdHelper", "oppo ids-oa: " + a);
                    if (bindService) {
                        context.unbindService(bVar);
                    }
                    return a;
                }
                C0972a.m20675e("IdHelper", "oppo service bind failed");
                return "";
            } catch (Exception e) {
                C0972a.m20675e("IdHelper", "oppo getAdvertisingIdInfo Exception: " + e.toString());
                return "";
            }
        } catch (PackageManager.NameNotFoundException unused) {
            C0972a.m20675e("IdHelper", "package com.heytap.openid not found");
            return "";
        }
    }

    /* renamed from: l */
    private static String m20859l(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            C0935c cVar = new C0935c(context);
            cVar.m20808a("");
            String b = cVar.m20807b();
            String c = cVar.m20806c();
            String a = cVar.m20809a();
            if (!TextUtils.isEmpty(b)) {
                jSONObject.put("joad", b);
            }
            if (!TextUtils.isEmpty(c)) {
                jSONObject.put("jvad", c);
            }
            if (!TextUtils.isEmpty(a)) {
                jSONObject.put("jaad", a);
            }
        } catch (JSONException e) {
            C0972a.m20675e("IdHelper", "getVivoIds err: " + e.getMessage());
        }
        return jSONObject.toString();
    }

    /* renamed from: m */
    private static String m20858m(Context context) {
        if (context == null) {
            return "";
        }
        try {
            String h = C1232d.m19086h("AVy8x+cBVze9OKJHZKioHyNDBGqtEllVM4dvG69zMJc=");
            if (TextUtils.isEmpty(h)) {
                return "";
            }
            Intent intent = new Intent(h);
            String h2 = C1232d.m19086h("8lAhWp7NB89J3VIJU4lIGQtLf0YkfPcfFvWDnnGUuiQ=");
            if (TextUtils.isEmpty(h2)) {
                return "";
            }
            String h3 = C1232d.m19086h("8lAhWp7NB89J3VIJU4lIGQnPwmB8zgbENyN+gUA8dpRI7pO4GGAXufB+HCPmLRg7bL9N6o9V3Rxxk98J3lyy6g==");
            if (TextUtils.isEmpty(h3)) {
                return "";
            }
            ComponentName componentName = new ComponentName(h2, h3);
            Intent intent2 = new Intent(intent);
            intent2.setComponent(componentName);
            C0972a.m20676d("IdHelper", "start to bind did service.");
            ServiceConnectionC0915b bVar = new ServiceConnectionC0915b();
            boolean bindService = context.bindService(intent2, bVar, 1);
            if (!bindService) {
                return "";
            }
            String a = new C0914a(bVar.f5208a.take()).m20856a();
            C0972a.m20678b("IdHelper", "asus ids-oa; " + a);
            if (bindService) {
                C0972a.m20676d("IdHelper", "start to unbind did service");
                context.unbindService(bVar);
            }
            return a;
        } catch (Exception e) {
            C0972a.m20675e("IdHelper", "asus getAdvertisingIdInfo Exception: " + e.toString());
            return "";
        }
    }

    /* renamed from: n */
    private static String m20857n(Context context) {
        return C0936a.m20805a(context);
    }
}
