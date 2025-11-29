package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6506gc;
import com.xiaomi.push.C6452el;
import com.xiaomi.push.C6469fa;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.C6500fz;
import com.xiaomi.push.C6501g;
import com.xiaomi.push.C6505gb;
import com.xiaomi.push.C6523gq;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6560hv;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.C6749t;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6554hp;
import com.xiaomi.push.service.C6671av;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* renamed from: com.xiaomi.push.service.q */
/* loaded from: classes2.dex */
public class C6738q {
    /* renamed from: a */
    public static Intent m448a(byte[] bArr, long j) {
        C6567ib a = m449a(bArr);
        if (a == null) {
            return null;
        }
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mrt", Long.toString(j));
        intent.setPackage(a.f25379b);
        return intent;
    }

    /* renamed from: a */
    public static C6567ib m462a(Context context, C6567ib ibVar) {
        C6560hv hvVar = new C6560hv();
        hvVar.m1456b(ibVar.m1310a());
        C6557hs a = ibVar.m1311a();
        if (a != null) {
            hvVar.m1460a(a.m1518a());
            hvVar.m1463a(a.m1520a());
            if (!TextUtils.isEmpty(a.m1506b())) {
                hvVar.m1453c(a.m1506b());
            }
        }
        hvVar.m1459a(C6581ip.m1018a(context, ibVar));
        C6567ib a2 = C6747y.m428a(ibVar.m1297b(), ibVar.m1310a(), hvVar, EnumC6544hf.AckMessage);
        C6557hs a3 = ibVar.m1311a().m1519a();
        a3.m1510a("mat", Long.toString(System.currentTimeMillis()));
        a2.m1305a(a3);
        return a2;
    }

    /* renamed from: a */
    public static C6567ib m449a(byte[] bArr) {
        C6567ib ibVar = new C6567ib();
        try {
            C6581ip.m1016a(ibVar, bArr);
            return ibVar;
        } catch (Throwable th) {
            AbstractC6188c.m3170a(th);
            return null;
        }
    }

    /* renamed from: a */
    private static void m456a(XMPushService xMPushService, C6567ib ibVar) {
        xMPushService.m878a(new C6739r(4, xMPushService, ibVar));
    }

    /* renamed from: a */
    private static void m455a(XMPushService xMPushService, C6567ib ibVar, C6570ie ieVar) {
        xMPushService.m878a(new C6746x(4, ieVar, ibVar, xMPushService));
    }

    /* renamed from: a */
    private static void m454a(XMPushService xMPushService, C6567ib ibVar, String str) {
        xMPushService.m878a(new C6744v(4, xMPushService, ibVar, str));
    }

    /* renamed from: a */
    private static void m453a(XMPushService xMPushService, C6567ib ibVar, String str, String str2) {
        xMPushService.m878a(new C6745w(4, xMPushService, ibVar, str, str2));
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m451a(com.xiaomi.push.service.XMPushService r22, java.lang.String r23, byte[] r24, android.content.Intent r25) {
        /*
            Method dump skipped, instructions count: 1264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6738q.m451a(com.xiaomi.push.service.XMPushService, java.lang.String, byte[], android.content.Intent):void");
    }

    /* renamed from: a */
    private static void m450a(XMPushService xMPushService, byte[] bArr, long j) {
        Map<String, String> a;
        C6567ib a2 = m449a(bArr);
        if (a2 != null) {
            if (TextUtils.isEmpty(a2.f25379b)) {
                AbstractC6188c.m3173a("receive a mipush message without package name");
                return;
            }
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            Intent a3 = m448a(bArr, valueOf.longValue());
            String a4 = C6644ac.m784a(a2);
            C6523gq.m1712a(xMPushService, a4, j, true, true, System.currentTimeMillis());
            C6557hs a5 = a2.m1311a();
            if (!(a5 == null || a5.m1518a() == null)) {
                AbstractC6188c.m3161f(String.format("receive a message. appid=%1$s, msgid= %2$s, action=%3$s", a2.m1310a(), a5.m1518a(), a2.m1312a()));
            }
            if (a5 != null) {
                a5.m1510a("mrt", Long.toString(valueOf.longValue()));
            }
            if (EnumC6544hf.SendMessage == a2.m1312a() && C6735n.m479a(xMPushService).m477a(a2.f25379b) && !C6644ac.m783a(a2)) {
                String str = "";
                if (a5 != null) {
                    str = a5.m1518a();
                    if (C6644ac.m763e(a2)) {
                        C6452el.m2038a(xMPushService.getApplicationContext()).m2031a(a2.m1297b(), C6644ac.m771b(a2), str, "1");
                    }
                }
                AbstractC6188c.m3173a("Drop a message for unregistered, msgid=" + str);
                m454a(xMPushService, a2, a2.f25379b);
            } else if (EnumC6544hf.SendMessage == a2.m1312a() && C6735n.m479a(xMPushService).m473c(a2.f25379b) && !C6644ac.m783a(a2)) {
                String str2 = "";
                if (a5 != null) {
                    str2 = a5.m1518a();
                    if (C6644ac.m763e(a2)) {
                        C6452el.m2038a(xMPushService.getApplicationContext()).m2031a(a2.m1297b(), C6644ac.m771b(a2), str2, "2");
                    }
                }
                AbstractC6188c.m3173a("Drop a message for push closed, msgid=" + str2);
                m454a(xMPushService, a2, a2.f25379b);
            } else if (EnumC6544hf.SendMessage == a2.m1312a() && !TextUtils.equals(xMPushService.getPackageName(), "com.xiaomi.xmsf") && !TextUtils.equals(xMPushService.getPackageName(), a2.f25379b)) {
                AbstractC6188c.m3173a("Receive a message with wrong package name, expect " + xMPushService.getPackageName() + ", received " + a2.f25379b);
                m453a(xMPushService, a2, "unmatched_package", "package should be " + xMPushService.getPackageName() + ", but got " + a2.f25379b);
                if (a5 != null && C6644ac.m763e(a2)) {
                    C6452el.m2038a(xMPushService.getApplicationContext()).m2031a(a2.m1297b(), C6644ac.m771b(a2), a5.m1518a(), "3");
                }
            } else if (a5 == null || (a = a5.m1517a()) == null || !a.containsKey("hide") || !"true".equalsIgnoreCase(a.get("hide"))) {
                if (!(a5 == null || a5.m1517a() == null || !a5.m1517a().containsKey("__miid"))) {
                    String str3 = a5.m1517a().get("__miid");
                    String a6 = C6749t.m420a(xMPushService.getApplicationContext());
                    if (TextUtils.isEmpty(a6) || !TextUtils.equals(str3, a6)) {
                        if (C6644ac.m763e(a2)) {
                            C6452el.m2038a(xMPushService.getApplicationContext()).m2031a(a2.m1297b(), C6644ac.m771b(a2), a5.m1518a(), "4");
                        }
                        AbstractC6188c.m3173a(str3 + " should be login, but got " + a6);
                        m453a(xMPushService, a2, "miid already logout or anther already login", str3 + " should be login, but got " + a6);
                        return;
                    }
                }
                m451a(xMPushService, a4, bArr, a3);
            } else {
                m446b(xMPushService, a2);
            }
        }
    }

    /* renamed from: a */
    private static boolean m463a(Context context, Intent intent) {
        try {
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (queryBroadcastReceivers != null) {
                if (!queryBroadcastReceivers.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: a */
    private static boolean m460a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.mipush.miui.CLICK_MESSAGE");
        intent.setPackage(str);
        Intent intent2 = new Intent("com.xiaomi.mipush.miui.RECEIVE_MESSAGE");
        intent2.setPackage(str);
        PackageManager packageManager = context.getPackageManager();
        try {
            List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 32);
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 32);
            if (queryBroadcastReceivers.isEmpty()) {
                if (queryIntentServices.isEmpty()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
            return false;
        }
    }

    /* renamed from: a */
    private static boolean m459a(C6567ib ibVar) {
        return "com.xiaomi.xmsf".equals(ibVar.f25379b) && ibVar.m1311a() != null && ibVar.m1311a().m1517a() != null && ibVar.m1311a().m1517a().containsKey("miui_package_name");
    }

    /* renamed from: a */
    private static boolean m452a(XMPushService xMPushService, String str, C6567ib ibVar, C6557hs hsVar) {
        boolean z = true;
        if (hsVar != null && hsVar.m1517a() != null && hsVar.m1517a().containsKey("__check_alive") && hsVar.m1517a().containsKey("__awake")) {
            C6570ie ieVar = new C6570ie();
            ieVar.m1258b(ibVar.m1310a());
            ieVar.m1251d(str);
            ieVar.m1254c(EnumC6554hp.AwakeSystemApp.f25135a);
            ieVar.m1267a(hsVar.m1518a());
            ieVar.f25408a = new HashMap();
            boolean a = C6501g.m1804a(xMPushService.getApplicationContext(), str);
            ieVar.f25408a.put("app_running", Boolean.toString(a));
            if (!a) {
                boolean parseBoolean = Boolean.parseBoolean(hsVar.m1517a().get("__awake"));
                ieVar.f25408a.put("awaked", Boolean.toString(parseBoolean));
                if (!parseBoolean) {
                    z = false;
                }
            }
            try {
                C6747y.m436a(xMPushService, C6747y.m428a(ibVar.m1297b(), ibVar.m1310a(), ieVar, EnumC6544hf.Notification));
            } catch (C6497fw e) {
                AbstractC6188c.m3170a(e);
            }
        }
        return z;
    }

    /* renamed from: b */
    private static void m446b(XMPushService xMPushService, C6567ib ibVar) {
        xMPushService.m878a(new C6741s(4, xMPushService, ibVar));
    }

    /* renamed from: b */
    private static boolean m447b(C6567ib ibVar) {
        Map<String, String> a = ibVar.m1311a().m1517a();
        return a != null && a.containsKey("notify_effect");
    }

    /* renamed from: c */
    private static void m444c(XMPushService xMPushService, C6567ib ibVar) {
        xMPushService.m878a(new C6742t(4, xMPushService, ibVar));
    }

    /* renamed from: c */
    private static boolean m445c(C6567ib ibVar) {
        if (ibVar.m1311a() == null || ibVar.m1311a().m1517a() == null) {
            return false;
        }
        return "1".equals(ibVar.m1311a().m1517a().get("obslete_ads_message"));
    }

    /* renamed from: d */
    private static void m443d(XMPushService xMPushService, C6567ib ibVar) {
        xMPushService.m878a(new C6743u(4, xMPushService, ibVar));
    }

    /* renamed from: a */
    public void m461a(Context context, C6671av.C6673b bVar, boolean z, int i, String str) {
        C6732l a;
        if (!z && (a = C6733m.m487a(context)) != null && "token-expired".equals(str)) {
            try {
                C6733m.m482a(context, a.f26067f, a.f26065d, a.f26066e);
            } catch (IOException | JSONException e) {
                AbstractC6188c.m3170a(e);
            }
        }
    }

    /* renamed from: a */
    public void m458a(XMPushService xMPushService, C6469fa faVar, C6671av.C6673b bVar) {
        try {
            m450a(xMPushService, faVar.m1930a(bVar.f25909h), faVar.mo1892c());
        } catch (IllegalArgumentException e) {
            AbstractC6188c.m3170a(e);
        }
    }

    /* renamed from: a */
    public void m457a(XMPushService xMPushService, AbstractC6506gc gcVar, C6671av.C6673b bVar) {
        if (gcVar instanceof C6505gb) {
            C6505gb gbVar = (C6505gb) gcVar;
            C6500fz a = gbVar.mo1750a("s");
            if (a != null) {
                try {
                    m450a(xMPushService, C6689be.m604a(C6689be.m607a(bVar.f25909h, gbVar.m1768j()), a.m1813c()), C6523gq.m1709a(gcVar.m1775a()));
                } catch (IllegalArgumentException e) {
                    AbstractC6188c.m3170a(e);
                }
            }
        } else {
            AbstractC6188c.m3173a("not a mipush message");
        }
    }
}
