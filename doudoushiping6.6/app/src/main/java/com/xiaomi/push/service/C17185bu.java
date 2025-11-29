package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.umeng.commonsdk.proguard.C16041ao;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC16959fj;
import com.xiaomi.push.C16905dr;
import com.xiaomi.push.C16920ee;
import com.xiaomi.push.C16955fg;
import com.xiaomi.push.C16958fi;
import com.xiaomi.push.C16973fw;
import com.xiaomi.push.C16974fx;
import com.xiaomi.push.C16978g;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17038hv;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17076je;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.service.C17145av;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* renamed from: com.xiaomi.push.service.bu */
/* loaded from: classes5.dex */
public class C17185bu {
    /* renamed from: a */
    public static Intent m19264a(byte[] bArr, long j) {
        C17045ib a = m19265a(bArr);
        if (a == null) {
            return null;
        }
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mrt", Long.toString(j));
        intent.setPackage(a.f54079b);
        return intent;
    }

    /* renamed from: a */
    public static C17045ib m19278a(Context context, C17045ib ibVar) {
        C17038hv hvVar = new C17038hv();
        hvVar.m20122b(ibVar.m20014a());
        C17035hs a = ibVar.m20015a();
        if (a != null) {
            hvVar.m20126a(a.m20184a());
            hvVar.m20129a(a.m20186a());
            if (!TextUtils.isEmpty(a.m20172b())) {
                hvVar.m20119c(a.m20172b());
            }
        }
        hvVar.m20125a(C17001gp.m20342a(context, ibVar));
        C17045ib a2 = C17194cc.m19248a(ibVar.m20001b(), ibVar.m20014a(), hvVar, EnumC17022hf.AckMessage);
        C17035hs a3 = ibVar.m20015a().m20185a();
        a3.m20176a("mat", Long.toString(System.currentTimeMillis()));
        a2.m20009a(a3);
        return a2;
    }

    /* renamed from: a */
    public static C17045ib m19265a(byte[] bArr) {
        C17045ib ibVar = new C17045ib();
        try {
            C17001gp.m20340a(ibVar, bArr);
            return ibVar;
        } catch (Throwable th) {
            AbstractC16662c.m22020a(th);
            return null;
        }
    }

    /* renamed from: a */
    private static void m19272a(XMPushService xMPushService, C17045ib ibVar) {
        xMPushService.m19573a(new C17186bv(4, xMPushService, ibVar));
    }

    /* renamed from: a */
    private static void m19271a(XMPushService xMPushService, C17045ib ibVar, C17048ie ieVar) {
        xMPushService.m19573a(new C17193cb(4, ieVar, ibVar, xMPushService));
    }

    /* renamed from: a */
    private static void m19270a(XMPushService xMPushService, C17045ib ibVar, String str) {
        xMPushService.m19573a(new C17190bz(4, xMPushService, ibVar, str));
    }

    /* renamed from: a */
    private static void m19269a(XMPushService xMPushService, C17045ib ibVar, String str, String str2) {
        xMPushService.m19573a(new C17192ca(4, xMPushService, ibVar, str, str2));
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m19267a(com.xiaomi.push.service.XMPushService r22, java.lang.String r23, byte[] r24, android.content.Intent r25) {
        /*
            Method dump skipped, instructions count: 1252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17185bu.m19267a(com.xiaomi.push.service.XMPushService, java.lang.String, byte[], android.content.Intent):void");
    }

    /* renamed from: a */
    private static void m19266a(XMPushService xMPushService, byte[] bArr, long j) {
        Map<String, String> a;
        C17045ib a2 = m19265a(bArr);
        if (a2 != null) {
            if (TextUtils.isEmpty(a2.f54079b)) {
                AbstractC16662c.m22023a("receive a mipush message without package name");
                return;
            }
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            Intent a3 = m19264a(bArr, valueOf.longValue());
            String a4 = C17197e.m19216a(a2);
            C16974fx.m20475a(xMPushService, a4, j, true, true, System.currentTimeMillis());
            C17035hs a5 = a2.m20015a();
            if (!(a5 == null || a5.m20184a() == null)) {
                AbstractC16662c.m22011f(String.format("receive a message. appid=%1$s, msgid= %2$s, action=%3$s", a2.m20014a(), a5.m20184a(), a2.m20016a()));
            }
            if (a5 != null) {
                a5.m20176a("mrt", Long.toString(valueOf.longValue()));
            }
            String str = "";
            if (EnumC17022hf.SendMessage == a2.m20016a() && C17182br.m19295a(xMPushService).m19294a(a2.f54079b) && !C17197e.m19205b(a2)) {
                if (a5 != null) {
                    str = a5.m20184a();
                    if (C17197e.m19192f(a2)) {
                        C16905dr.m20798a(xMPushService.getApplicationContext()).m20791a(a2.m20001b(), C17197e.m19190g(a2), str, "1");
                    }
                }
                AbstractC16662c.m22023a("Drop a message for unregistered, msgid=" + str);
                m19270a(xMPushService, a2, a2.f54079b);
            } else if (EnumC17022hf.SendMessage == a2.m20016a() && C17182br.m19295a(xMPushService).m19292c(a2.f54079b) && !C17197e.m19205b(a2)) {
                if (a5 != null) {
                    str = a5.m20184a();
                    if (C17197e.m19192f(a2)) {
                        C16905dr.m20798a(xMPushService.getApplicationContext()).m20791a(a2.m20001b(), C17197e.m19190g(a2), str, "2");
                    }
                }
                AbstractC16662c.m22023a("Drop a message for push closed, msgid=" + str);
                m19270a(xMPushService, a2, a2.f54079b);
            } else if (EnumC17022hf.SendMessage == a2.m20016a() && !TextUtils.equals(xMPushService.getPackageName(), "com.xiaomi.xmsf") && !TextUtils.equals(xMPushService.getPackageName(), a2.f54079b)) {
                AbstractC16662c.m22023a("Receive a message with wrong package name, expect " + xMPushService.getPackageName() + ", received " + a2.f54079b);
                m19269a(xMPushService, a2, "unmatched_package", "package should be " + xMPushService.getPackageName() + ", but got " + a2.f54079b);
                if (a5 != null && C17197e.m19192f(a2)) {
                    C16905dr.m20798a(xMPushService.getApplicationContext()).m20791a(a2.m20001b(), C17197e.m19190g(a2), a5.m20184a(), "3");
                }
            } else if (a5 == null || (a = a5.m20183a()) == null || !a.containsKey("hide") || !"true".equalsIgnoreCase(a.get("hide"))) {
                if (!(a5 == null || a5.m20183a() == null || !a5.m20183a().containsKey("__miid"))) {
                    String str2 = a5.m20183a().get("__miid");
                    String c = C17076je.m19643c(xMPushService.getApplicationContext());
                    if (TextUtils.isEmpty(c) || !TextUtils.equals(str2, c)) {
                        if (C17197e.m19192f(a2)) {
                            C16905dr.m20798a(xMPushService.getApplicationContext()).m20791a(a2.m20001b(), C17197e.m19190g(a2), a5.m20184a(), "4");
                        }
                        AbstractC16662c.m22023a(str2 + " should be login, but got " + c);
                        m19269a(xMPushService, a2, "miid already logout or anther already login", str2 + " should be login, but got " + c);
                        return;
                    }
                }
                m19267a(xMPushService, a4, bArr, a3);
            } else {
                m19262b(xMPushService, a2);
            }
        }
    }

    /* renamed from: a */
    private static boolean m19279a(Context context, Intent intent) {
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
    private static boolean m19276a(Context context, String str) {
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
            AbstractC16662c.m22020a(e);
            return false;
        }
    }

    /* renamed from: a */
    private static boolean m19275a(C17045ib ibVar) {
        return "com.xiaomi.xmsf".equals(ibVar.f54079b) && ibVar.m20015a() != null && ibVar.m20015a().m20183a() != null && ibVar.m20015a().m20183a().containsKey("miui_package_name");
    }

    /* renamed from: a */
    private static boolean m19268a(XMPushService xMPushService, String str, C17045ib ibVar, C17035hs hsVar) {
        boolean z = true;
        if (hsVar != null && hsVar.m20183a() != null && hsVar.m20183a().containsKey("__check_alive") && hsVar.m20183a().containsKey("__awake")) {
            C17048ie ieVar = new C17048ie();
            ieVar.m19962b(ibVar.m20014a());
            ieVar.m19955d(str);
            ieVar.m19958c(EnumC17032hp.AwakeSystemApp.f53842a);
            ieVar.m19971a(hsVar.m20184a());
            ieVar.f54108a = new HashMap();
            boolean c = C16978g.m20451c(xMPushService.getApplicationContext(), str);
            ieVar.f54108a.put("app_running", Boolean.toString(c));
            if (!c) {
                boolean parseBoolean = Boolean.parseBoolean(hsVar.m20183a().get("__awake"));
                ieVar.f54108a.put("awaked", Boolean.toString(parseBoolean));
                if (!parseBoolean) {
                    z = false;
                }
            }
            try {
                C17194cc.m19256a(xMPushService, C17194cc.m19248a(ibVar.m20001b(), ibVar.m20014a(), ieVar, EnumC17022hf.Notification));
            } catch (C16973fw e) {
                AbstractC16662c.m22020a(e);
            }
        }
        return z;
    }

    /* renamed from: b */
    private static void m19262b(XMPushService xMPushService, C17045ib ibVar) {
        xMPushService.m19573a(new C17187bw(4, xMPushService, ibVar));
    }

    /* renamed from: b */
    private static boolean m19263b(C17045ib ibVar) {
        Map<String, String> a = ibVar.m20015a().m20183a();
        return a != null && a.containsKey("notify_effect");
    }

    /* renamed from: c */
    private static void m19260c(XMPushService xMPushService, C17045ib ibVar) {
        xMPushService.m19573a(new C17188bx(4, xMPushService, ibVar));
    }

    /* renamed from: c */
    private static boolean m19261c(C17045ib ibVar) {
        if (ibVar.m20015a() == null || ibVar.m20015a().m20183a() == null) {
            return false;
        }
        return "1".equals(ibVar.m20015a().m20183a().get("obslete_ads_message"));
    }

    /* renamed from: d */
    private static void m19259d(XMPushService xMPushService, C17045ib ibVar) {
        xMPushService.m19573a(new C17189by(4, xMPushService, ibVar));
    }

    /* renamed from: a */
    public void m19277a(Context context, C17145av.C17147b bVar, boolean z, int i, String str) {
        C17179bp a;
        if (!z && (a = C17180bq.m19303a(context)) != null && "token-expired".equals(str)) {
            try {
                C17180bq.m19301a(context, a.f54712f, a.f54710d, a.f54711e);
            } catch (IOException | JSONException e) {
                AbstractC16662c.m22020a(e);
            }
        }
    }

    /* renamed from: a */
    public void m19274a(XMPushService xMPushService, C16920ee eeVar, C17145av.C17147b bVar) {
        try {
            m19266a(xMPushService, eeVar.m20713d(bVar.f54624i), eeVar.mo20680l());
        } catch (IllegalArgumentException e) {
            AbstractC16662c.m22020a(e);
        }
    }

    /* renamed from: a */
    public void m19273a(XMPushService xMPushService, AbstractC16959fj fjVar, C17145av.C17147b bVar) {
        if (fjVar instanceof C16958fi) {
            C16958fi fiVar = (C16958fi) fjVar;
            C16955fg p = fiVar.m20517p(C16041ao.f49863ap);
            if (p != null) {
                try {
                    m19266a(xMPushService, C17128ag.m19459a(C17128ag.m19462a(bVar.f54624i, fiVar.m20528k()), p.m20559c()), C16974fx.m20468b(fjVar.mo20429c()));
                } catch (IllegalArgumentException e) {
                    AbstractC16662c.m22020a(e);
                }
            }
        } else {
            AbstractC16662c.m22023a("not a mipush message");
        }
    }
}
