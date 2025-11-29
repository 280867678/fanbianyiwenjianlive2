package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.p416ut.device.AidConstants;
import com.tencent.connect.common.Constants;
import com.tencent.imsdk.BaseConstants;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6582iq;
import com.xiaomi.push.C6347bm;
import com.xiaomi.push.C6355bu;
import com.xiaomi.push.C6395cy;
import com.xiaomi.push.C6450ek;
import com.xiaomi.push.C6452el;
import com.xiaomi.push.C6556hr;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6560hv;
import com.xiaomi.push.C6561hw;
import com.xiaomi.push.C6565i;
import com.xiaomi.push.C6566ia;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.C6568ic;
import com.xiaomi.push.C6569id;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6572ig;
import com.xiaomi.push.C6574ii;
import com.xiaomi.push.C6576ik;
import com.xiaomi.push.C6578im;
import com.xiaomi.push.C6580io;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.C6588iv;
import com.xiaomi.push.C6620r;
import com.xiaomi.push.EnumC6463ev;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6549hk;
import com.xiaomi.push.EnumC6554hp;
import com.xiaomi.push.EnumC6558ht;
import com.xiaomi.push.service.AbstractC6681az;
import com.xiaomi.push.service.C6644ac;
import com.xiaomi.push.service.C6665aq;
import com.xiaomi.push.service.C6667ar;
import com.xiaomi.push.service.C6717d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimeZone;

/* renamed from: com.xiaomi.mipush.sdk.ad */
/* loaded from: classes2.dex */
public class C6220ad {

    /* renamed from: a */
    private static C6220ad f23812a;

    /* renamed from: c */
    private static Queue<String> f23813c;

    /* renamed from: d */
    private static Object f23814d = new Object();

    /* renamed from: b */
    private Context f23815b;

    private C6220ad(Context context) {
        this.f23815b = context.getApplicationContext();
        if (this.f23815b == null) {
            this.f23815b = context;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x014e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.content.Intent m3039a(android.content.Context r5, java.lang.String r6, java.util.Map<java.lang.String, java.lang.String> r7, int r8) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.C6220ad.m3039a(android.content.Context, java.lang.String, java.util.Map, int):android.content.Intent");
    }

    /* renamed from: a */
    private PushMessageHandler.AbstractC6215a m3035a(C6567ib ibVar, boolean z, byte[] bArr, String str, int i, Intent intent) {
        String str2;
        int i2;
        String str3;
        String str4;
        C6452el elVar;
        C6279o oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        oVar = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        oVar = null;
        ArrayList arrayList3 = null;
        oVar = null;
        try {
            AbstractC6582iq a = C6292z.m2715a(this.f23815b, ibVar);
            if (a == null) {
                AbstractC6188c.m3163d("receiving an un-recognized message. " + ibVar.f25372a);
                C6452el.m2038a(this.f23815b).m2030b(this.f23815b.getPackageName(), C6450ek.m2052a(i), str, "18");
                return null;
            }
            EnumC6544hf a2 = ibVar.m1312a();
            AbstractC6188c.m3173a("processing a message, action=" + a2);
            switch (C6221ae.f23816a[a2.ordinal()]) {
                case 1:
                    if (!ibVar.m1296b()) {
                        AbstractC6188c.m3163d("receiving an un-encrypt message(SendMessage).");
                        return null;
                    } else if (!C6232ao.m2965a(this.f23815b).m2947l() || z) {
                        C6574ii iiVar = (C6574ii) a;
                        C6556hr a3 = iiVar.m1143a();
                        if (a3 != null) {
                            if (z) {
                                if (C6644ac.m783a(ibVar)) {
                                    AbstractC6266g.m2854a(this.f23815b, a3.m1549a(), ibVar.m1311a(), ibVar.f25379b, a3.m1543b());
                                } else {
                                    AbstractC6266g.m2855a(this.f23815b, a3.m1549a(), ibVar.m1311a(), a3.m1543b());
                                }
                            }
                            if (!z) {
                                if (!TextUtils.isEmpty(iiVar.m1132d()) && AbstractC6266g.m2822i(this.f23815b, iiVar.m1132d()) < 0) {
                                    AbstractC6266g.m2856a(this.f23815b, iiVar.m1132d());
                                } else if (!TextUtils.isEmpty(iiVar.m1134c()) && AbstractC6266g.m2826g(this.f23815b, iiVar.m1134c()) < 0) {
                                    AbstractC6266g.m2832e(this.f23815b, iiVar.m1134c());
                                }
                            }
                            String str5 = (ibVar.f25373a == null || ibVar.f25373a.m1517a() == null) ? null : ibVar.f25373a.f25208a.get("jobkey");
                            if (TextUtils.isEmpty(str5)) {
                                str5 = a3.m1549a();
                            }
                            if (z || !m3040a(this.f23815b, str5)) {
                                C6279o a4 = C6284r.m2728a(iiVar, ibVar.m1311a(), z);
                                if (a4.m2757i() != 0 || z || !C6644ac.m779a(a4.m2756j())) {
                                    AbstractC6188c.m3173a("receive a message, msgid=" + a3.m1549a() + ", jobkey=" + str5);
                                    if (!z || a4.m2756j() == null || !a4.m2756j().containsKey("notify_effect")) {
                                        oVar = a4;
                                    } else {
                                        Map<String, String> j = a4.m2756j();
                                        String str6 = j.get("notify_effect");
                                        int intExtra = intent.getIntExtra("notification_click_button", 0);
                                        AbstractC6188c.m3173a("click style button is " + intExtra);
                                        if (!(intExtra == 0 || ibVar.m1311a() == null)) {
                                            AbstractC6266g.m2858a(this.f23815b, ibVar.m1311a().m1499c());
                                        }
                                        if (C6644ac.m783a(ibVar)) {
                                            Intent a5 = m3039a(this.f23815b, ibVar.f25379b, j, intExtra);
                                            a5.putExtra("eventMessageType", i);
                                            a5.putExtra("messageId", str);
                                            a5.putExtra("jobkey", str5);
                                            if (a5 == null) {
                                                AbstractC6188c.m3173a("Getting Intent fail from ignore reg message. ");
                                                C6452el.m2038a(this.f23815b).m2030b(this.f23815b.getPackageName(), C6450ek.m2052a(i), str, Constants.VIA_REPORT_TYPE_SHARE_TO_TROOPBAR);
                                                return null;
                                            }
                                            String c = a3.m1540c();
                                            if (!TextUtils.isEmpty(c)) {
                                                a5.putExtra("payload", c);
                                            }
                                            this.f23815b.startActivity(a5);
                                            C6452el.m2038a(this.f23815b).m2032a(this.f23815b.getPackageName(), C6450ek.m2052a(i), str, 3006, str6);
                                        } else {
                                            Context context = this.f23815b;
                                            Intent a6 = m3039a(context, context.getPackageName(), j, intExtra);
                                            if (a6 != null) {
                                                if (!str6.equals(AbstractC6681az.f25939c)) {
                                                    a6.putExtra("key_message", a4);
                                                    a6.putExtra("eventMessageType", i);
                                                    a6.putExtra("messageId", str);
                                                    a6.putExtra("jobkey", str5);
                                                }
                                                this.f23815b.startActivity(a6);
                                                AbstractC6188c.m3173a("start activity succ");
                                                C6452el.m2038a(this.f23815b).m2032a(this.f23815b.getPackageName(), C6450ek.m2052a(i), str, 1006, str6);
                                                if (str6.equals(AbstractC6681az.f25939c)) {
                                                    C6452el.m2038a(this.f23815b).m2031a(this.f23815b.getPackageName(), C6450ek.m2052a(i), str, Constants.VIA_REPORT_TYPE_JOININ_GROUP);
                                                }
                                            }
                                        }
                                        return null;
                                    }
                                } else {
                                    C6644ac.m806a(this.f23815b, ibVar, bArr);
                                    return null;
                                }
                            } else {
                                AbstractC6188c.m3173a("drop a duplicate message, key=" + str5);
                                C6452el a7 = C6452el.m2038a(this.f23815b);
                                String packageName = this.f23815b.getPackageName();
                                String a8 = C6450ek.m2052a(i);
                                a7.m2029c(packageName, a8, str, "2:" + str5);
                            }
                            if (ibVar.m1311a() == null && !z) {
                                m3032a(iiVar, ibVar);
                                break;
                            }
                        } else {
                            AbstractC6188c.m3163d("receive an empty message without push content, drop it");
                            C6452el.m2038a(this.f23815b).m2030b(this.f23815b.getPackageName(), C6450ek.m2052a(i), str, Constants.VIA_REPORT_TYPE_DATALINE);
                            return null;
                        }
                    } else {
                        AbstractC6188c.m3173a("receive a message in pause state. drop it");
                        C6452el.m2038a(this.f23815b).m2031a(this.f23815b.getPackageName(), C6450ek.m2052a(i), str, Constants.VIA_REPORT_TYPE_SET_AVATAR);
                        return null;
                    }
                    break;
                case 2:
                    C6572ig igVar = (C6572ig) a;
                    String str7 = C6232ao.m2965a(this.f23815b).f23847a;
                    if (TextUtils.isEmpty(str7) || !TextUtils.equals(str7, igVar.m1182a())) {
                        AbstractC6188c.m3173a("bad Registration result:");
                        C6452el.m2038a(this.f23815b).m2030b(this.f23815b.getPackageName(), C6450ek.m2052a(i), str, Constants.VIA_REPORT_TYPE_QQFAVORITES);
                        return null;
                    }
                    C6232ao.m2965a(this.f23815b).f23847a = null;
                    if (igVar.f25499a == 0) {
                        C6232ao.m2965a(this.f23815b).m2957b(igVar.f25509e, igVar.f25510f, igVar.f25516l);
                        elVar = C6452el.m2038a(this.f23815b);
                        str4 = this.f23815b.getPackageName();
                        str3 = C6450ek.m2052a(i);
                        i2 = BaseConstants.ERR_FILE_TRANS_AUTH_FAILED;
                        str2 = "1";
                    } else {
                        elVar = C6452el.m2038a(this.f23815b);
                        str4 = this.f23815b.getPackageName();
                        str3 = C6450ek.m2052a(i);
                        i2 = BaseConstants.ERR_FILE_TRANS_AUTH_FAILED;
                        str2 = "2";
                    }
                    elVar.m2032a(str4, str3, str, i2, str2);
                    if (!TextUtils.isEmpty(igVar.f25509e)) {
                        arrayList3 = new ArrayList();
                        arrayList3.add(igVar.f25509e);
                    }
                    C6278n a9 = C6284r.m2727a(EnumC6463ev.COMMAND_REGISTER.f24478a, arrayList3, igVar.f25499a, igVar.f25508d, null);
                    C6222af.m3023a(this.f23815b).m2990e();
                    return a9;
                case 3:
                    if (((C6578im) a).f25632a == 0) {
                        C6232ao.m2965a(this.f23815b).m2951h();
                        AbstractC6266g.m2833e(this.f23815b);
                    }
                    PushMessageHandler.m3051b();
                    break;
                case 4:
                    C6576ik ikVar = (C6576ik) a;
                    if (ikVar.f25586a == 0) {
                        AbstractC6266g.m2832e(this.f23815b, ikVar.m1098b());
                    }
                    if (!TextUtils.isEmpty(ikVar.m1098b())) {
                        arrayList2 = new ArrayList();
                        arrayList2.add(ikVar.m1098b());
                    }
                    AbstractC6188c.m3161f("resp-cmd:" + EnumC6463ev.COMMAND_SUBSCRIBE_TOPIC + ", " + ikVar.m1104a());
                    return C6284r.m2727a(EnumC6463ev.COMMAND_SUBSCRIBE_TOPIC.f24478a, arrayList2, ikVar.f25586a, ikVar.f25592d, ikVar.m1096c());
                case 5:
                    C6580io ioVar = (C6580io) a;
                    if (ioVar.f25669a == 0) {
                        AbstractC6266g.m2829f(this.f23815b, ioVar.m1028b());
                    }
                    if (!TextUtils.isEmpty(ioVar.m1028b())) {
                        arrayList = new ArrayList();
                        arrayList.add(ioVar.m1028b());
                    }
                    AbstractC6188c.m3161f("resp-cmd:" + EnumC6463ev.COMMAND_UNSUBSCRIBE_TOPIC + ", " + ioVar.m1034a());
                    return C6284r.m2727a(EnumC6463ev.COMMAND_UNSUBSCRIBE_TOPIC.f24478a, arrayList, ioVar.f25669a, ioVar.f25675d, ioVar.m1026c());
                case 6:
                    C6395cy.m2311a(this.f23815b.getPackageName(), this.f23815b, a, EnumC6544hf.Command, bArr.length);
                    C6566ia iaVar = (C6566ia) a;
                    String b = iaVar.m1324b();
                    List<String> a10 = iaVar.m1330a();
                    if (iaVar.f25352a == 0) {
                        if (TextUtils.equals(b, EnumC6463ev.COMMAND_SET_ACCEPT_TIME.f24478a) && a10 != null && a10.size() > 1) {
                            AbstractC6266g.m2828f(this.f23815b, a10.get(0), a10.get(1));
                            if (!"00:00".equals(a10.get(0)) || !"00:00".equals(a10.get(1))) {
                                C6232ao.m2965a(this.f23815b).m2960a(false);
                            } else {
                                C6232ao.m2965a(this.f23815b).m2960a(true);
                            }
                            a10 = m3030a(TimeZone.getTimeZone("GMT+08"), TimeZone.getDefault(), a10);
                        } else if (TextUtils.equals(b, EnumC6463ev.COMMAND_SET_ALIAS.f24478a) && a10 != null && a10.size() > 0) {
                            AbstractC6266g.m2856a(this.f23815b, a10.get(0));
                        } else if (TextUtils.equals(b, EnumC6463ev.COMMAND_UNSET_ALIAS.f24478a) && a10 != null && a10.size() > 0) {
                            AbstractC6266g.m2844b(this.f23815b, a10.get(0));
                        } else if (TextUtils.equals(b, EnumC6463ev.COMMAND_SET_ACCOUNT.f24478a) && a10 != null && a10.size() > 0) {
                            AbstractC6266g.m2839c(this.f23815b, a10.get(0));
                        } else if (TextUtils.equals(b, EnumC6463ev.COMMAND_UNSET_ACCOUNT.f24478a) && a10 != null && a10.size() > 0) {
                            AbstractC6266g.m2835d(this.f23815b, a10.get(0));
                        } else if (TextUtils.equals(b, EnumC6463ev.COMMAND_CHK_VDEVID.f24478a)) {
                            if (a10 != null && a10.size() > 0) {
                                C6565i.m1362a(this.f23815b, a10.get(0));
                            }
                            return null;
                        }
                    }
                    AbstractC6188c.m3161f("resp-cmd:" + b + ", " + iaVar.m1331a());
                    return C6284r.m2727a(b, a10, iaVar.f25352a, iaVar.f25360d, iaVar.m1321c());
                case 7:
                    C6395cy.m2311a(this.f23815b.getPackageName(), this.f23815b, a, EnumC6544hf.Notification, bArr.length);
                    if (!(a instanceof C6561hw)) {
                        if (a instanceof C6570ie) {
                            C6570ie ieVar = (C6570ie) a;
                            if (!"registration id expired".equalsIgnoreCase(ieVar.f25413d)) {
                                if (EnumC6554hp.ClientInfoUpdateOk.f25135a.equalsIgnoreCase(ieVar.f25413d)) {
                                    if (ieVar.m1273a() != null && ieVar.m1273a().containsKey("app_version")) {
                                        C6232ao.m2965a(this.f23815b).m2964a(ieVar.m1273a().get("app_version"));
                                        break;
                                    }
                                } else if (EnumC6554hp.AwakeApp.f25135a.equalsIgnoreCase(ieVar.f25413d)) {
                                    if (ibVar.m1296b() && ieVar.m1273a() != null && ieVar.m1273a().containsKey("awake_info")) {
                                        Context context2 = this.f23815b;
                                        C6248bb.m2892a(context2, C6232ao.m2965a(context2).m2956c(), C6665aq.m676a(this.f23815b).m679a(EnumC6549hk.AwakeInfoUploadWaySwitch.m1596a(), 0), ieVar.m1273a().get("awake_info"));
                                        break;
                                    }
                                } else {
                                    try {
                                        if (EnumC6554hp.NormalClientConfigUpdate.f25135a.equalsIgnoreCase(ieVar.f25413d)) {
                                            C6569id idVar = new C6569id();
                                            C6581ip.m1016a(idVar, ieVar.m1270a());
                                            C6667ar.m665a(C6665aq.m676a(this.f23815b), idVar);
                                        } else if (!EnumC6554hp.CustomClientConfigUpdate.f25135a.equalsIgnoreCase(ieVar.f25413d)) {
                                            if (!EnumC6554hp.SyncInfoResult.f25135a.equalsIgnoreCase(ieVar.f25413d)) {
                                                if (!EnumC6554hp.ForceSync.f25135a.equalsIgnoreCase(ieVar.f25413d)) {
                                                    if (EnumC6554hp.CancelPushMessage.f25135a.equals(ieVar.f25413d)) {
                                                        AbstractC6188c.m3161f("resp-type:" + ieVar.f25413d + ", " + ieVar.m1274a());
                                                        if (ieVar.m1273a() != null) {
                                                            int i3 = -2;
                                                            if (ieVar.m1273a().containsKey(AbstractC6681az.f25936K)) {
                                                                String str8 = ieVar.m1273a().get(AbstractC6681az.f25936K);
                                                                if (!TextUtils.isEmpty(str8)) {
                                                                    try {
                                                                        i3 = Integer.parseInt(str8);
                                                                    } catch (NumberFormatException e) {
                                                                        e.printStackTrace();
                                                                    }
                                                                }
                                                            }
                                                            if (i3 >= -1) {
                                                                AbstractC6266g.m2858a(this.f23815b, i3);
                                                            } else {
                                                                String str9 = "";
                                                                String str10 = "";
                                                                if (ieVar.m1273a().containsKey(AbstractC6681az.f25934I)) {
                                                                    str9 = ieVar.m1273a().get(AbstractC6681az.f25934I);
                                                                }
                                                                if (ieVar.m1273a().containsKey(AbstractC6681az.f25935J)) {
                                                                    str10 = ieVar.m1273a().get(AbstractC6681az.f25935J);
                                                                }
                                                                AbstractC6266g.m2831e(this.f23815b, str9, str10);
                                                            }
                                                        }
                                                        m3033a(ieVar);
                                                        break;
                                                    } else {
                                                        try {
                                                            if (EnumC6554hp.HybridRegisterResult.f25135a.equals(ieVar.f25413d)) {
                                                                C6572ig igVar2 = new C6572ig();
                                                                C6581ip.m1016a(igVar2, ieVar.m1270a());
                                                                C6276m.m2794a(this.f23815b, igVar2);
                                                            } else if (!EnumC6554hp.HybridUnregisterResult.f25135a.equals(ieVar.f25413d)) {
                                                                if (!EnumC6554hp.PushLogUpload.f25135a.equals(ieVar.f25413d) && C6717d.m552a(ieVar)) {
                                                                    AbstractC6188c.m3168b("receive notification handle by cpra");
                                                                    break;
                                                                }
                                                            } else {
                                                                C6578im imVar = new C6578im();
                                                                C6581ip.m1016a(imVar, ieVar.m1270a());
                                                                C6276m.m2793a(this.f23815b, imVar);
                                                            }
                                                            break;
                                                        } catch (C6588iv e2) {
                                                            AbstractC6188c.m3170a(e2);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    AbstractC6188c.m3173a("receive force sync notification");
                                                    C6230am.m2972a(this.f23815b, false);
                                                    break;
                                                }
                                            } else {
                                                C6230am.m2973a(this.f23815b, ieVar);
                                                break;
                                            }
                                        } else {
                                            C6568ic icVar = new C6568ic();
                                            C6581ip.m1016a(icVar, ieVar.m1270a());
                                            C6667ar.m666a(C6665aq.m676a(this.f23815b), icVar);
                                        }
                                        break;
                                    } catch (C6588iv unused) {
                                        break;
                                    }
                                }
                            } else {
                                List<String> b2 = AbstractC6266g.m2845b(this.f23815b);
                                List<String> c2 = AbstractC6266g.m2840c(this.f23815b);
                                List<String> d = AbstractC6266g.m2836d(this.f23815b);
                                String x = AbstractC6266g.m2807x(this.f23815b);
                                AbstractC6188c.m3161f("resp-type:" + ieVar.f25413d + ", " + ieVar.m1274a());
                                AbstractC6266g.m2857a(this.f23815b, EnumC6558ht.RegIdExpired);
                                for (String str11 : b2) {
                                    AbstractC6266g.m2844b(this.f23815b, str11);
                                    AbstractC6266g.m2843b(this.f23815b, str11, null);
                                }
                                for (String str12 : c2) {
                                    AbstractC6266g.m2829f(this.f23815b, str12);
                                    AbstractC6266g.m2834d(this.f23815b, str12, null);
                                }
                                for (String str13 : d) {
                                    AbstractC6266g.m2835d(this.f23815b, str13);
                                    AbstractC6266g.m2838c(this.f23815b, str13, null);
                                }
                                String[] split = x.split(",");
                                if (split.length == 2) {
                                    AbstractC6266g.m2808w(this.f23815b);
                                    AbstractC6266g.m2828f(this.f23815b, split[0], split[1]);
                                    break;
                                }
                            }
                        }
                    } else {
                        C6561hw hwVar = (C6561hw) a;
                        String a11 = hwVar.m1431a();
                        AbstractC6188c.m3161f("resp-type:" + hwVar.m1421b() + ", code:" + hwVar.f25290a + ", " + a11);
                        if (EnumC6554hp.DisablePushMessage.f25135a.equalsIgnoreCase(hwVar.f25297d)) {
                            if (hwVar.f25290a != 0) {
                                if ("syncing".equals(C6290x.m2723a(this.f23815b).m2722a(EnumC6229al.DISABLE_PUSH))) {
                                    synchronized (C6290x.class) {
                                        if (C6290x.m2723a(this.f23815b).m2716e(a11)) {
                                            if (C6290x.m2723a(this.f23815b).m2718c(a11) < 10) {
                                                C6290x.m2723a(this.f23815b).m2719b(a11);
                                                C6222af.m3023a(this.f23815b).m3002a(true, a11);
                                            } else {
                                                C6290x.m2723a(this.f23815b).m2717d(a11);
                                            }
                                        }
                                    }
                                    break;
                                }
                            } else {
                                synchronized (C6290x.class) {
                                    if (C6290x.m2723a(this.f23815b).m2716e(a11)) {
                                        C6290x.m2723a(this.f23815b).m2717d(a11);
                                        if ("syncing".equals(C6290x.m2723a(this.f23815b).m2722a(EnumC6229al.DISABLE_PUSH))) {
                                            C6290x.m2723a(this.f23815b).m2721a(EnumC6229al.DISABLE_PUSH, "synced");
                                            AbstractC6266g.m2817n(this.f23815b);
                                            AbstractC6266g.m2830f(this.f23815b);
                                            PushMessageHandler.m3051b();
                                            C6222af.m3023a(this.f23815b).m3001b();
                                        }
                                    }
                                }
                                break;
                            }
                        } else if (EnumC6554hp.EnablePushMessage.f25135a.equalsIgnoreCase(hwVar.f25297d)) {
                            if (hwVar.f25290a != 0) {
                                if ("syncing".equals(C6290x.m2723a(this.f23815b).m2722a(EnumC6229al.ENABLE_PUSH))) {
                                    synchronized (C6290x.class) {
                                        if (C6290x.m2723a(this.f23815b).m2716e(a11)) {
                                            if (C6290x.m2723a(this.f23815b).m2718c(a11) < 10) {
                                                C6290x.m2723a(this.f23815b).m2719b(a11);
                                                C6222af.m3023a(this.f23815b).m3002a(false, a11);
                                            } else {
                                                C6290x.m2723a(this.f23815b).m2717d(a11);
                                            }
                                        }
                                    }
                                    break;
                                }
                            } else {
                                synchronized (C6290x.class) {
                                    if (C6290x.m2723a(this.f23815b).m2716e(a11)) {
                                        C6290x.m2723a(this.f23815b).m2717d(a11);
                                        if ("syncing".equals(C6290x.m2723a(this.f23815b).m2722a(EnumC6229al.ENABLE_PUSH))) {
                                            C6290x.m2723a(this.f23815b).m2721a(EnumC6229al.ENABLE_PUSH, "synced");
                                        }
                                    }
                                }
                                break;
                            }
                        } else if (!EnumC6554hp.ThirdPartyRegUpdate.f25135a.equalsIgnoreCase(hwVar.f25297d)) {
                            if (EnumC6554hp.UploadTinyData.f25135a.equalsIgnoreCase(hwVar.f25297d)) {
                                m3037a(hwVar);
                                break;
                            }
                        } else {
                            m3029b(hwVar);
                            break;
                        }
                        C6290x.m2723a(this.f23815b).m2717d(a11);
                        break;
                    }
                    break;
            }
            return oVar;
        } catch (C6253bg e3) {
            AbstractC6188c.m3170a(e3);
            m3036a(ibVar);
            C6452el.m2038a(this.f23815b).m2030b(this.f23815b.getPackageName(), C6450ek.m2052a(i), str, Constants.VIA_ACT_TYPE_NINETEEN);
            return null;
        } catch (C6588iv e4) {
            AbstractC6188c.m3170a(e4);
            AbstractC6188c.m3163d("receive a message which action string is not valid. is the reg expired?");
            C6452el.m2038a(this.f23815b).m2030b(this.f23815b.getPackageName(), C6450ek.m2052a(i), str, "20");
            return null;
        }
    }

    /* renamed from: a */
    private PushMessageHandler.AbstractC6215a m3034a(C6567ib ibVar, byte[] bArr) {
        String str;
        AbstractC6582iq a;
        String str2 = null;
        try {
            a = C6292z.m2715a(this.f23815b, ibVar);
        } catch (C6253bg e) {
            AbstractC6188c.m3170a(e);
            str = "message arrived: receive a message but decrypt failed. report when click.";
        } catch (C6588iv e2) {
            AbstractC6188c.m3170a(e2);
            str = "message arrived: receive a message which action string is not valid. is the reg expired?";
        }
        if (a == null) {
            AbstractC6188c.m3163d("message arrived: receiving an un-recognized message. " + ibVar.f25372a);
            return null;
        }
        EnumC6544hf a2 = ibVar.m1312a();
        AbstractC6188c.m3173a("message arrived: processing an arrived message, action=" + a2);
        if (C6221ae.f23816a[a2.ordinal()] != 1) {
            return null;
        }
        if (!ibVar.m1296b()) {
            str = "message arrived: receiving an un-encrypt message(SendMessage).";
        } else {
            C6574ii iiVar = (C6574ii) a;
            C6556hr a3 = iiVar.m1143a();
            if (a3 == null) {
                str = "message arrived: receive an empty message without push content, drop it";
            } else {
                if (!(ibVar.f25373a == null || ibVar.f25373a.m1517a() == null)) {
                    str2 = ibVar.f25373a.f25208a.get("jobkey");
                }
                C6279o a4 = C6284r.m2728a(iiVar, ibVar.m1311a(), false);
                a4.m2776a(true);
                AbstractC6188c.m3173a("message arrived: receive a message, msgid=" + a3.m1549a() + ", jobkey=" + str2);
                return a4;
            }
        }
        AbstractC6188c.m3163d(str);
        return null;
    }

    /* renamed from: a */
    public static C6220ad m3041a(Context context) {
        if (f23812a == null) {
            f23812a = new C6220ad(context);
        }
        return f23812a;
    }

    /* renamed from: a */
    private void m3042a() {
        SharedPreferences sharedPreferences = this.f23815b.getSharedPreferences("mipush_extra", 0);
        long currentTimeMillis = System.currentTimeMillis();
        if (Math.abs(currentTimeMillis - sharedPreferences.getLong("last_reinitialize", 0L)) > 1800000) {
            AbstractC6266g.m2857a(this.f23815b, EnumC6558ht.PackageUnregistered);
            sharedPreferences.edit().putLong("last_reinitialize", currentTimeMillis).commit();
        }
    }

    /* renamed from: a */
    private void m3037a(C6561hw hwVar) {
        String a = hwVar.m1431a();
        AbstractC6188c.m3168b("receive ack " + a);
        Map<String, String> a2 = hwVar.m1430a();
        if (a2 != null) {
            String str = a2.get("real_source");
            if (!TextUtils.isEmpty(str)) {
                AbstractC6188c.m3168b("receive ack : messageId = " + a + "  realSource = " + str);
                C6355bu.m2489a(this.f23815b).m2481a(a, str, Boolean.valueOf(hwVar.f25290a == 0));
            }
        }
    }

    /* renamed from: a */
    private void m3036a(C6567ib ibVar) {
        AbstractC6188c.m3173a("receive a message but decrypt failed. report now.");
        C6570ie ieVar = new C6570ie(ibVar.m1311a().f25206a, false);
        ieVar.m1254c(EnumC6554hp.DecryptMessageFail.f25135a);
        ieVar.m1258b(ibVar.m1310a());
        ieVar.m1251d(ibVar.f25379b);
        ieVar.f25408a = new HashMap();
        ieVar.f25408a.put("regid", AbstractC6266g.m2816o(this.f23815b));
        C6222af.m3023a(this.f23815b).m3011a((C6222af) ieVar, EnumC6544hf.Notification, false, (C6557hs) null);
    }

    /* renamed from: a */
    private void m3033a(C6570ie ieVar) {
        C6561hw hwVar = new C6561hw();
        hwVar.m1417c(EnumC6554hp.CancelPushMessageACK.f25135a);
        hwVar.m1423a(ieVar.m1274a());
        hwVar.m1426a(ieVar.m1275a());
        hwVar.m1419b(ieVar.m1260b());
        hwVar.m1413e(ieVar.m1256c());
        hwVar.m1427a(0L);
        hwVar.m1415d("success clear push message.");
        C6222af.m3023a(this.f23815b).m3007a(hwVar, EnumC6544hf.Notification, false, true, null, false, this.f23815b.getPackageName(), C6232ao.m2965a(this.f23815b).m2956c(), false);
    }

    /* renamed from: a */
    private void m3032a(C6574ii iiVar, C6567ib ibVar) {
        C6557hs a = ibVar.m1311a();
        C6560hv hvVar = new C6560hv();
        hvVar.m1456b(iiVar.m1136b());
        hvVar.m1460a(iiVar.m1142a());
        hvVar.m1463a(iiVar.m1143a().m1550a());
        if (!TextUtils.isEmpty(iiVar.m1134c())) {
            hvVar.m1453c(iiVar.m1134c());
        }
        if (!TextUtils.isEmpty(iiVar.m1132d())) {
            hvVar.m1450d(iiVar.m1132d());
        }
        hvVar.m1459a(C6581ip.m1018a(this.f23815b, ibVar));
        C6222af.m3023a(this.f23815b).m3013a((C6222af) hvVar, EnumC6544hf.AckMessage, a);
    }

    /* renamed from: a */
    private void m3031a(String str, long j, EnumC6236ar arVar) {
        EnumC6229al c = C6243ay.m2905c(arVar);
        if (c != null) {
            if (j == 0) {
                synchronized (C6290x.class) {
                    if (C6290x.m2723a(this.f23815b).m2716e(str)) {
                        C6290x.m2723a(this.f23815b).m2717d(str);
                        if ("syncing".equals(C6290x.m2723a(this.f23815b).m2722a(c))) {
                            C6290x.m2723a(this.f23815b).m2721a(c, "synced");
                        }
                    }
                }
            } else if ("syncing".equals(C6290x.m2723a(this.f23815b).m2722a(c))) {
                synchronized (C6290x.class) {
                    if (C6290x.m2723a(this.f23815b).m2716e(str)) {
                        if (C6290x.m2723a(this.f23815b).m2718c(str) < 10) {
                            C6290x.m2723a(this.f23815b).m2719b(str);
                            C6222af.m3023a(this.f23815b).m3006a(str, c, arVar);
                        } else {
                            C6290x.m2723a(this.f23815b).m2717d(str);
                        }
                    }
                }
            } else {
                C6290x.m2723a(this.f23815b).m2717d(str);
            }
        }
    }

    /* renamed from: a */
    private static boolean m3040a(Context context, String str) {
        synchronized (f23814d) {
            C6232ao.m2965a(context);
            SharedPreferences b = C6232ao.m2958b(context);
            if (f23813c == null) {
                String[] split = b.getString("pref_msg_ids", "").split(",");
                f23813c = new LinkedList();
                for (String str2 : split) {
                    f23813c.add(str2);
                }
            }
            if (f23813c.contains(str)) {
                return true;
            }
            f23813c.add(str);
            if (f23813c.size() > 25) {
                f23813c.poll();
            }
            String a = C6347bm.m2517a(f23813c, ",");
            SharedPreferences.Editor edit = b.edit();
            edit.putString("pref_msg_ids", a);
            C6620r.m912a(edit);
            return false;
        }
    }

    /* renamed from: b */
    private void m3029b(C6561hw hwVar) {
        long j;
        EnumC6236ar arVar;
        AbstractC6188c.m3165c("ASSEMBLE_PUSH : " + hwVar.toString());
        String a = hwVar.m1431a();
        Map<String, String> a2 = hwVar.m1430a();
        if (a2 != null) {
            String str = a2.get("RegInfo");
            if (!TextUtils.isEmpty(str)) {
                if (str.contains("brand:" + EnumC6291y.FCM.name())) {
                    AbstractC6188c.m3173a("ASSEMBLE_PUSH : receive fcm token sync ack");
                    C6240av.m2916a(this.f23815b, EnumC6236ar.ASSEMBLE_PUSH_FCM, str);
                    j = hwVar.f25290a;
                    arVar = EnumC6236ar.ASSEMBLE_PUSH_FCM;
                } else {
                    if (str.contains("brand:" + EnumC6291y.HUAWEI.name())) {
                        AbstractC6188c.m3173a("ASSEMBLE_PUSH : receive hw token sync ack");
                        C6240av.m2916a(this.f23815b, EnumC6236ar.ASSEMBLE_PUSH_HUAWEI, str);
                        j = hwVar.f25290a;
                        arVar = EnumC6236ar.ASSEMBLE_PUSH_HUAWEI;
                    } else {
                        if (str.contains("brand:" + EnumC6291y.OPPO.name())) {
                            AbstractC6188c.m3173a("ASSEMBLE_PUSH : receive COS token sync ack");
                            C6240av.m2916a(this.f23815b, EnumC6236ar.ASSEMBLE_PUSH_COS, str);
                            j = hwVar.f25290a;
                            arVar = EnumC6236ar.ASSEMBLE_PUSH_COS;
                        } else {
                            if (str.contains("brand:" + EnumC6291y.VIVO.name())) {
                                AbstractC6188c.m3173a("ASSEMBLE_PUSH : receive FTOS token sync ack");
                                C6240av.m2916a(this.f23815b, EnumC6236ar.ASSEMBLE_PUSH_FTOS, str);
                                j = hwVar.f25290a;
                                arVar = EnumC6236ar.ASSEMBLE_PUSH_FTOS;
                            } else {
                                return;
                            }
                        }
                    }
                }
                m3031a(a, j, arVar);
            }
        }
    }

    /* renamed from: b */
    private void m3028b(C6567ib ibVar) {
        C6557hs a = ibVar.m1311a();
        C6560hv hvVar = new C6560hv();
        hvVar.m1456b(ibVar.m1310a());
        hvVar.m1460a(a.m1518a());
        hvVar.m1463a(a.m1520a());
        if (!TextUtils.isEmpty(a.m1506b())) {
            hvVar.m1453c(a.m1506b());
        }
        hvVar.m1459a(C6581ip.m1018a(this.f23815b, ibVar));
        C6222af.m3023a(this.f23815b).m3011a((C6222af) hvVar, EnumC6544hf.AckMessage, false, ibVar.m1311a());
    }

    /* renamed from: c */
    private boolean m3027c(C6567ib ibVar) {
        Map<String, String> a = ibVar.m1311a() == null ? null : ibVar.m1311a().m1517a();
        if (a == null) {
            return false;
        }
        String str = a.get("push_server_action");
        return TextUtils.equals(str, "hybrid_message") || TextUtils.equals(str, "platform_message");
    }

    /* renamed from: a */
    public PushMessageHandler.AbstractC6215a m3038a(Intent intent) {
        String str;
        String str2;
        String str3;
        C6452el elVar;
        Throwable e;
        C6452el a;
        String packageName;
        String format;
        String action = intent.getAction();
        AbstractC6188c.m3173a("receive an intent from server, action=" + action);
        String stringExtra = intent.getStringExtra("mrt");
        if (stringExtra == null) {
            stringExtra = Long.toString(System.currentTimeMillis());
        }
        String stringExtra2 = intent.getStringExtra("messageId");
        int intExtra = intent.getIntExtra("eventMessageType", -1);
        if ("com.xiaomi.mipush.RECEIVE_MESSAGE".equals(action)) {
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            boolean booleanExtra = intent.getBooleanExtra("mipush_notified", false);
            if (byteArrayExtra == null) {
                AbstractC6188c.m3163d("receiving an empty message, drop");
                C6452el.m2038a(this.f23815b).m2034a(this.f23815b.getPackageName(), intent, Constants.VIA_REPORT_TYPE_SET_AVATAR);
                return null;
            }
            C6567ib ibVar = new C6567ib();
            try {
                C6581ip.m1016a(ibVar, byteArrayExtra);
                C6232ao a2 = C6232ao.m2965a(this.f23815b);
                C6557hs a3 = ibVar.m1311a();
                if (ibVar.m1312a() == EnumC6544hf.SendMessage && a3 != null && !a2.m2947l() && !booleanExtra) {
                    a3.m1510a("mrt", stringExtra);
                    a3.m1510a("mat", Long.toString(System.currentTimeMillis()));
                    if (!m3027c(ibVar)) {
                        m3028b(ibVar);
                    } else {
                        AbstractC6188c.m3168b("this is a mina's message, ack later");
                        a3.m1510a("__hybrid_message_ts", String.valueOf(a3.m1520a()));
                        a3.m1510a("__hybrid_device_status", String.valueOf((int) C6581ip.m1018a(this.f23815b, ibVar)));
                    }
                }
                if (ibVar.m1312a() != EnumC6544hf.SendMessage || ibVar.m1296b()) {
                    if (ibVar.m1312a() == EnumC6544hf.SendMessage && ibVar.m1296b() && C6644ac.m783a(ibVar) && (!booleanExtra || a3 == null || a3.m1517a() == null || !a3.m1517a().containsKey("notify_effect"))) {
                        Object[] objArr = new Object[2];
                        objArr[0] = ibVar.m1297b();
                        objArr[1] = a3 != null ? a3.m1518a() : "";
                        AbstractC6188c.m3173a(String.format("drop a wake-up messages which not has 'notify_effect' attr. %1$s, %2$s", objArr));
                        C6452el.m2038a(this.f23815b).m2034a(this.f23815b.getPackageName(), intent, String.format("25: %1$s", ibVar.m1297b()));
                        return null;
                    }
                    if (a2.m2950i() || ibVar.f25372a == EnumC6544hf.Registration) {
                        if (!a2.m2950i() || !a2.m2945n()) {
                            return m3035a(ibVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                        }
                        if (ibVar.f25372a == EnumC6544hf.UnRegistration) {
                            a2.m2951h();
                            AbstractC6266g.m2833e(this.f23815b);
                            PushMessageHandler.m3051b();
                        } else {
                            AbstractC6266g.m2827g(this.f23815b);
                        }
                    } else if (C6644ac.m783a(ibVar)) {
                        return m3035a(ibVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                    } else {
                        boolean j = a2.m2949j();
                        AbstractC6188c.m3163d("receive message without registration. need re-register!registered?" + j);
                        C6452el.m2038a(this.f23815b).m2034a(this.f23815b.getPackageName(), intent, Constants.VIA_REPORT_TYPE_WPA_STATE);
                        if (j) {
                            m3042a();
                        }
                    }
                } else {
                    if (C6644ac.m783a(ibVar)) {
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = ibVar.m1297b();
                        objArr2[1] = a3 != null ? a3.m1518a() : "";
                        AbstractC6188c.m3173a(String.format("drop an un-encrypted wake-up messages. %1$s, %2$s", objArr2));
                        a = C6452el.m2038a(this.f23815b);
                        packageName = this.f23815b.getPackageName();
                        format = String.format("13: %1$s", ibVar.m1297b());
                    } else {
                        Object[] objArr3 = new Object[2];
                        objArr3[0] = ibVar.m1297b();
                        objArr3[1] = a3 != null ? a3.m1518a() : "";
                        AbstractC6188c.m3173a(String.format("drop an un-encrypted messages. %1$s, %2$s", objArr3));
                        a = C6452el.m2038a(this.f23815b);
                        packageName = this.f23815b.getPackageName();
                        format = String.format("14: %1$s", ibVar.m1297b());
                    }
                    a.m2034a(packageName, intent, format);
                    return null;
                }
            } catch (C6588iv e2) {
                e = e2;
                elVar = C6452el.m2038a(this.f23815b);
                str3 = this.f23815b.getPackageName();
                str2 = Constants.VIA_REPORT_TYPE_START_WAP;
                elVar.m2034a(str3, intent, str2);
                AbstractC6188c.m3170a(e);
                return null;
            } catch (Exception e3) {
                e = e3;
                elVar = C6452el.m2038a(this.f23815b);
                str3 = this.f23815b.getPackageName();
                str2 = Constants.VIA_REPORT_TYPE_START_GROUP;
                elVar.m2034a(str3, intent, str2);
                AbstractC6188c.m3170a(e);
                return null;
            }
        } else if ("com.xiaomi.mipush.ERROR".equals(action)) {
            C6278n nVar = new C6278n();
            C6567ib ibVar2 = new C6567ib();
            try {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                if (byteArrayExtra2 != null) {
                    C6581ip.m1016a(ibVar2, byteArrayExtra2);
                }
            } catch (C6588iv unused) {
            }
            nVar.m2788a(String.valueOf(ibVar2.m1312a()));
            nVar.m2789a(intent.getIntExtra("mipush_error_code", 0));
            nVar.m2785b(intent.getStringExtra("mipush_error_msg"));
            AbstractC6188c.m3163d("receive a error message. code = " + intent.getIntExtra("mipush_error_code", 0) + ", msg= " + intent.getStringExtra("mipush_error_msg"));
            return nVar;
        } else if ("com.xiaomi.mipush.MESSAGE_ARRIVED".equals(action)) {
            byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
            if (byteArrayExtra3 == null) {
                AbstractC6188c.m3163d("message arrived: receiving an empty message, drop");
                return null;
            }
            C6567ib ibVar3 = new C6567ib();
            try {
                C6581ip.m1016a(ibVar3, byteArrayExtra3);
                C6232ao a4 = C6232ao.m2965a(this.f23815b);
                if (C6644ac.m783a(ibVar3)) {
                    str = "message arrived: receive ignore reg message, ignore!";
                } else if (!a4.m2950i()) {
                    str = "message arrived: receive message without registration. need unregister or re-register!";
                } else if (!a4.m2950i() || !a4.m2945n()) {
                    return m3034a(ibVar3, byteArrayExtra3);
                } else {
                    str = "message arrived: app info is invalidated";
                }
                AbstractC6188c.m3163d(str);
            } catch (Exception e4) {
                AbstractC6188c.m3163d("fail to deal with arrived message. " + e4);
            }
        }
        return null;
    }

    /* renamed from: a */
    public List<String> m3030a(TimeZone timeZone, TimeZone timeZone2, List<String> list) {
        if (timeZone.equals(timeZone2)) {
            return list;
        }
        long rawOffset = ((timeZone.getRawOffset() - timeZone2.getRawOffset()) / AidConstants.EVENT_REQUEST_STARTED) / 60;
        long parseLong = ((((Long.parseLong(list.get(0).split(":")[0]) * 60) + Long.parseLong(list.get(0).split(":")[1])) - rawOffset) + 1440) % 1440;
        long parseLong2 = ((((Long.parseLong(list.get(1).split(":")[0]) * 60) + Long.parseLong(list.get(1).split(":")[1])) - rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(parseLong / 60), Long.valueOf(parseLong % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(parseLong2 / 60), Long.valueOf(parseLong2 % 60)));
        return arrayList;
    }
}
