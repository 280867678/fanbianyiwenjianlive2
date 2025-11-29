package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.one.cucumber.constants.AbstractC8888a;
import com.one.cucumber.constants.C8915i;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC17060iq;
import com.xiaomi.push.C16800as;
import com.xiaomi.push.C16809ba;
import com.xiaomi.push.C16849ce;
import com.xiaomi.push.C16903dq;
import com.xiaomi.push.C16905dr;
import com.xiaomi.push.C17000go;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17034hr;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17038hv;
import com.xiaomi.push.C17039hw;
import com.xiaomi.push.C17044ia;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.C17046ic;
import com.xiaomi.push.C17047id;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17050ig;
import com.xiaomi.push.C17052ii;
import com.xiaomi.push.C17054ik;
import com.xiaomi.push.C17056im;
import com.xiaomi.push.C17058io;
import com.xiaomi.push.C17065iv;
import com.xiaomi.push.C17072ja;
import com.xiaomi.push.EnumC16943ev;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17027hk;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.EnumC17036ht;
import com.xiaomi.push.service.AbstractC17120aa;
import com.xiaomi.push.service.C17164bh;
import com.xiaomi.push.service.C17197e;
import com.xiaomi.push.service.C17219s;
import com.xiaomi.push.service.C17221t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimeZone;

/* renamed from: com.xiaomi.mipush.sdk.aj */
/* loaded from: classes3.dex */
public class C16700aj {

    /* renamed from: a */
    private static C16700aj f52489a;

    /* renamed from: c */
    private static Queue<String> f52490c;

    /* renamed from: d */
    private static Object f52491d = new Object();

    /* renamed from: b */
    private Context f52492b;

    private C16700aj(Context context) {
        this.f52492b = context.getApplicationContext();
        if (this.f52492b == null) {
            this.f52492b = context;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0142  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.content.Intent m21860a(android.content.Context r5, java.lang.String r6, java.util.Map<java.lang.String, java.lang.String> r7, int r8) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.C16700aj.m21860a(android.content.Context, java.lang.String, java.util.Map, int):android.content.Intent");
    }

    /* renamed from: a */
    private PushMessageHandler.AbstractC16689a m21856a(C17045ib ibVar, boolean z, byte[] bArr, String str, int i, Intent intent) {
        String str2;
        int i2;
        String str3;
        String str4;
        C16905dr drVar;
        MiPushMessage miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        miPushMessage = null;
        ArrayList arrayList3 = null;
        miPushMessage = null;
        try {
            AbstractC17060iq a = C16695ae.m21871a(this.f52492b, ibVar);
            if (a == null) {
                AbstractC16662c.m22013d("receiving an un-recognized message. " + ibVar.f54072a);
                C16905dr.m20798a(this.f52492b).m20790b(this.f52492b.getPackageName(), C16903dq.m20814a(i), str, "18");
                return null;
            }
            EnumC17022hf a2 = ibVar.m20016a();
            AbstractC16662c.m22023a("processing a message, action=" + a2);
            switch (C16701ak.f52493a[a2.ordinal()]) {
                case 1:
                    if (!ibVar.m20000b()) {
                        AbstractC16662c.m22013d("receiving an un-encrypt message(SendMessage).");
                        return null;
                    } else if (!C16712au.m21784a(this.f52492b).m21762m() || z) {
                        C17052ii iiVar = (C17052ii) a;
                        C17034hr a3 = iiVar.m19847a();
                        if (a3 != null) {
                            if (z) {
                                if (C17197e.m19205b(ibVar)) {
                                    AbstractC16744j.m21632a(this.f52492b, a3.m20215a(), ibVar.m20015a(), ibVar.f54079b, a3.m20209b());
                                } else {
                                    AbstractC16744j.m21633a(this.f52492b, a3.m20215a(), ibVar.m20015a(), a3.m20209b());
                                }
                            }
                            if (!z) {
                                if (!TextUtils.isEmpty(iiVar.m19836d()) && AbstractC16744j.m21581l(this.f52492b, iiVar.m19836d()) < 0) {
                                    AbstractC16744j.m21604d(this.f52492b, iiVar.m19836d());
                                } else if (!TextUtils.isEmpty(iiVar.m19838c()) && AbstractC16744j.m21586j(this.f52492b, iiVar.m19838c()) < 0) {
                                    AbstractC16744j.m21592h(this.f52492b, iiVar.m19838c());
                                }
                            }
                            String str5 = (ibVar.f54073a == null || ibVar.f54073a.m20183a() == null) ? null : ibVar.f54073a.f53915a.get("jobkey");
                            String str6 = str5;
                            if (TextUtils.isEmpty(str5)) {
                                str5 = a3.m20215a();
                            }
                            if (z || !m21850b(this.f52492b, str5)) {
                                MiPushMessage a4 = C16770w.m21474a(iiVar, ibVar.m20015a(), z);
                                if (a4.getPassThrough() != 0 || z || !C17197e.m19213a(a4.getExtra())) {
                                    AbstractC16662c.m22023a("receive a message, msgid=" + a3.m20215a() + ", jobkey=" + str5);
                                    if (!z || a4.getExtra() == null || !a4.getExtra().containsKey("notify_effect")) {
                                        miPushMessage = a4;
                                    } else {
                                        Map<String, String> extra = a4.getExtra();
                                        String str7 = extra.get("notify_effect");
                                        int intExtra = intent.getIntExtra("notification_click_button", 0);
                                        AbstractC16662c.m22023a("click style button is " + intExtra);
                                        if (!(intExtra == 0 || ibVar.m20015a() == null)) {
                                            AbstractC16744j.m21617b(this.f52492b, ibVar.m20015a().m20165c());
                                        }
                                        if (C17197e.m19205b(ibVar)) {
                                            Intent a5 = m21860a(this.f52492b, ibVar.f54079b, extra, intExtra);
                                            a5.putExtra("eventMessageType", i);
                                            a5.putExtra("messageId", str);
                                            a5.putExtra("jobkey", str6);
                                            if (a5 == null) {
                                                AbstractC16662c.m22023a("Getting Intent fail from ignore reg message. ");
                                                C16905dr.m20798a(this.f52492b).m20790b(this.f52492b.getPackageName(), C16903dq.m20814a(i), str, "23");
                                                return null;
                                            }
                                            String c = a3.m20206c();
                                            if (!TextUtils.isEmpty(c)) {
                                                a5.putExtra("payload", c);
                                            }
                                            this.f52492b.startActivity(a5);
                                            C16905dr.m20798a(this.f52492b).m20792a(this.f52492b.getPackageName(), C16903dq.m20814a(i), str, 3006, str7);
                                        } else {
                                            Context context = this.f52492b;
                                            Intent a6 = m21860a(context, context.getPackageName(), extra, intExtra);
                                            if (a6 != null) {
                                                if (!str7.equals(AbstractC17120aa.f54538c)) {
                                                    a6.putExtra(C16770w.f52692j, a4);
                                                    a6.putExtra("eventMessageType", i);
                                                    a6.putExtra("messageId", str);
                                                    a6.putExtra("jobkey", str6);
                                                }
                                                this.f52492b.startActivity(a6);
                                                AbstractC16662c.m22023a("start activity succ");
                                                C16905dr.m20798a(this.f52492b).m20792a(this.f52492b.getPackageName(), C16903dq.m20814a(i), str, 1006, str7);
                                                if (str7.equals(AbstractC17120aa.f54538c)) {
                                                    C16905dr.m20798a(this.f52492b).m20791a(this.f52492b.getPackageName(), C16903dq.m20814a(i), str, "13");
                                                }
                                            }
                                        }
                                        return null;
                                    }
                                } else {
                                    C17197e.m19234a(this.f52492b, ibVar, bArr);
                                    return null;
                                }
                            } else {
                                AbstractC16662c.m22023a("drop a duplicate message, key=" + str5);
                                C16905dr a7 = C16905dr.m20798a(this.f52492b);
                                String packageName = this.f52492b.getPackageName();
                                String a8 = C16903dq.m20814a(i);
                                a7.m20789c(packageName, a8, str, "2:" + str5);
                            }
                            if (ibVar.m20015a() == null && !z) {
                                m21853a(iiVar, ibVar);
                                break;
                            }
                        } else {
                            AbstractC16662c.m22013d("receive an empty message without push content, drop it");
                            C16905dr.m20798a(this.f52492b).m20790b(this.f52492b.getPackageName(), C16903dq.m20814a(i), str, "22");
                            return null;
                        }
                    } else {
                        AbstractC16662c.m22023a("receive a message in pause state. drop it");
                        C16905dr.m20798a(this.f52492b).m20791a(this.f52492b.getPackageName(), C16903dq.m20814a(i), str, AbstractC8888a.f28882l);
                        return null;
                    }
                    break;
                case 2:
                    C17050ig igVar = (C17050ig) a;
                    String str8 = C16712au.m21784a(this.f52492b).f52524a;
                    if (TextUtils.isEmpty(str8) || !TextUtils.equals(str8, igVar.m19886a())) {
                        AbstractC16662c.m22023a("bad Registration result:");
                        C16905dr.m20798a(this.f52492b).m20790b(this.f52492b.getPackageName(), C16903dq.m20814a(i), str, "21");
                        return null;
                    }
                    C16712au.m21784a(this.f52492b).f52524a = null;
                    if (igVar.f54199a == 0) {
                        C16712au.m21784a(this.f52492b).m21775b(igVar.f54209e, igVar.f54210f, igVar.f54216l);
                        drVar = C16905dr.m20798a(this.f52492b);
                        str4 = this.f52492b.getPackageName();
                        str3 = C16903dq.m20814a(i);
                        i2 = 6006;
                        str2 = "1";
                    } else {
                        drVar = C16905dr.m20798a(this.f52492b);
                        str4 = this.f52492b.getPackageName();
                        str3 = C16903dq.m20814a(i);
                        i2 = 6006;
                        str2 = "2";
                    }
                    drVar.m20792a(str4, str3, str, i2, str2);
                    if (!TextUtils.isEmpty(igVar.f54209e)) {
                        arrayList3 = new ArrayList();
                        arrayList3.add(igVar.f54209e);
                    }
                    MiPushCommandMessage a9 = C16770w.m21473a(EnumC16943ev.COMMAND_REGISTER.f53232a, arrayList3, igVar.f54199a, igVar.f54208d, null);
                    C16702al.m21843a(this.f52492b).m21809e();
                    return a9;
                case 3:
                    if (((C17056im) a).f54332a == 0) {
                        C16712au.m21784a(this.f52492b).m21766i();
                        AbstractC16744j.m21602e(this.f52492b);
                    }
                    PushMessageHandler.m21893b();
                    break;
                case 4:
                    C17054ik ikVar = (C17054ik) a;
                    if (ikVar.f54286a == 0) {
                        AbstractC16744j.m21592h(this.f52492b, ikVar.m19802b());
                    }
                    if (!TextUtils.isEmpty(ikVar.m19802b())) {
                        arrayList2 = new ArrayList();
                        arrayList2.add(ikVar.m19802b());
                    }
                    AbstractC16662c.m22011f("resp-cmd:" + EnumC16943ev.COMMAND_SUBSCRIBE_TOPIC + ", " + ikVar.m19808a());
                    return C16770w.m21473a(EnumC16943ev.COMMAND_SUBSCRIBE_TOPIC.f53232a, arrayList2, ikVar.f54286a, ikVar.f54292d, ikVar.m19800c());
                case 5:
                    C17058io ioVar = (C17058io) a;
                    if (ioVar.f54369a == 0) {
                        AbstractC16744j.m21589i(this.f52492b, ioVar.m19732b());
                    }
                    if (!TextUtils.isEmpty(ioVar.m19732b())) {
                        arrayList = new ArrayList();
                        arrayList.add(ioVar.m19732b());
                    }
                    AbstractC16662c.m22011f("resp-cmd:" + EnumC16943ev.COMMAND_UNSUBSCRIBE_TOPIC + ", " + ioVar.m19738a());
                    return C16770w.m21473a(EnumC16943ev.COMMAND_UNSUBSCRIBE_TOPIC.f53232a, arrayList, ioVar.f54369a, ioVar.f54375d, ioVar.m19730c());
                case 6:
                    C16849ce.m21138a(this.f52492b.getPackageName(), this.f52492b, a, EnumC17022hf.Command, bArr.length);
                    C17044ia iaVar = (C17044ia) a;
                    String b = iaVar.m20028b();
                    List<String> a10 = iaVar.m20034a();
                    if (iaVar.f54052a == 0) {
                        if (TextUtils.equals(b, EnumC16943ev.COMMAND_SET_ACCEPT_TIME.f53232a) && a10 != null && a10.size() > 1) {
                            AbstractC16744j.m21588i(this.f52492b, a10.get(0), a10.get(1));
                            if (!"00:00".equals(a10.get(0)) || !"00:00".equals(a10.get(1))) {
                                C16712au.m21784a(this.f52492b).m21779a(false);
                            } else {
                                C16712au.m21784a(this.f52492b).m21779a(true);
                            }
                            a10 = m21851a(TimeZone.getTimeZone("GMT+08"), TimeZone.getDefault(), a10);
                        } else if (TextUtils.equals(b, EnumC16943ev.COMMAND_SET_ALIAS.f53232a) && a10 != null && a10.size() > 0) {
                            AbstractC16744j.m21604d(this.f52492b, a10.get(0));
                        } else if (TextUtils.equals(b, EnumC16943ev.COMMAND_UNSET_ALIAS.f53232a) && a10 != null && a10.size() > 0) {
                            AbstractC16744j.m21601e(this.f52492b, a10.get(0));
                        } else if (TextUtils.equals(b, EnumC16943ev.COMMAND_SET_ACCOUNT.f53232a) && a10 != null && a10.size() > 0) {
                            AbstractC16744j.m21598f(this.f52492b, a10.get(0));
                        } else if (TextUtils.equals(b, EnumC16943ev.COMMAND_UNSET_ACCOUNT.f53232a) && a10 != null && a10.size() > 0) {
                            AbstractC16744j.m21595g(this.f52492b, a10.get(0));
                        } else if (TextUtils.equals(b, EnumC16943ev.COMMAND_CHK_VDEVID.f53232a)) {
                            if (a10 != null && a10.size() > 0) {
                                C17000go.m20376a(this.f52492b, a10.get(0));
                            }
                            return null;
                        }
                    }
                    AbstractC16662c.m22011f("resp-cmd:" + b + ", " + iaVar.m20035a());
                    return C16770w.m21473a(b, a10, iaVar.f54052a, iaVar.f54060d, iaVar.m20025c());
                case 7:
                    C16849ce.m21138a(this.f52492b.getPackageName(), this.f52492b, a, EnumC17022hf.Notification, bArr.length);
                    if (!(a instanceof C17039hw)) {
                        if (a instanceof C17048ie) {
                            C17048ie ieVar = (C17048ie) a;
                            if (!"registration id expired".equalsIgnoreCase(ieVar.f54113d)) {
                                if (EnumC17032hp.ClientInfoUpdateOk.f53842a.equalsIgnoreCase(ieVar.f54113d)) {
                                    if (ieVar.m19977a() != null && ieVar.m19977a().containsKey("app_version")) {
                                        C16712au.m21784a(this.f52492b).m21783a(ieVar.m19977a().get("app_version"));
                                        break;
                                    }
                                } else if (EnumC17032hp.AwakeApp.f53842a.equalsIgnoreCase(ieVar.f54113d)) {
                                    if (ibVar.m20000b() && ieVar.m19977a() != null && ieVar.m19977a().containsKey("awake_info")) {
                                        Context context2 = this.f52492b;
                                        C16727bg.m21690a(context2, C16712au.m21784a(context2).m21774c(), C17219s.m19098a(this.f52492b).m19101a(EnumC17027hk.AwakeInfoUploadWaySwitch.m20262a(), 0), ieVar.m19977a().get("awake_info"));
                                        break;
                                    }
                                } else {
                                    try {
                                        if (EnumC17032hp.NormalClientConfigUpdate.f53842a.equalsIgnoreCase(ieVar.f54113d)) {
                                            C17047id idVar = new C17047id();
                                            C17001gp.m20340a(idVar, ieVar.m19974a());
                                            C17221t.m19086a(C17219s.m19098a(this.f52492b), idVar);
                                        } else if (!EnumC17032hp.CustomClientConfigUpdate.f53842a.equalsIgnoreCase(ieVar.f54113d)) {
                                            if (!EnumC17032hp.SyncInfoResult.f53842a.equalsIgnoreCase(ieVar.f54113d)) {
                                                if (!EnumC17032hp.ForceSync.f53842a.equalsIgnoreCase(ieVar.f54113d)) {
                                                    if (EnumC17032hp.CancelPushMessage.f53842a.equals(ieVar.f54113d)) {
                                                        AbstractC16662c.m22011f("resp-type:" + ieVar.f54113d + ", " + ieVar.m19978a());
                                                        if (ieVar.m19977a() != null) {
                                                            int i3 = -2;
                                                            if (ieVar.m19977a().containsKey(AbstractC17120aa.f54535K)) {
                                                                String str9 = ieVar.m19977a().get(AbstractC17120aa.f54535K);
                                                                if (!TextUtils.isEmpty(str9)) {
                                                                    try {
                                                                        i3 = Integer.parseInt(str9);
                                                                    } catch (NumberFormatException e) {
                                                                        e.printStackTrace();
                                                                    }
                                                                }
                                                            }
                                                            if (i3 >= -1) {
                                                                AbstractC16744j.m21617b(this.f52492b, i3);
                                                            } else {
                                                                AbstractC16744j.m21591h(this.f52492b, ieVar.m19977a().containsKey(AbstractC17120aa.f54533I) ? ieVar.m19977a().get(AbstractC17120aa.f54533I) : "", ieVar.m19977a().containsKey(AbstractC17120aa.f54534J) ? ieVar.m19977a().get(AbstractC17120aa.f54534J) : "");
                                                            }
                                                        }
                                                        m21854a(ieVar);
                                                        break;
                                                    } else {
                                                        try {
                                                            if (EnumC17032hp.HybridRegisterResult.f53842a.equals(ieVar.f54113d)) {
                                                                C17050ig igVar2 = new C17050ig();
                                                                C17001gp.m20340a(igVar2, ieVar.m19974a());
                                                                C16758q.m21549a(this.f52492b, igVar2);
                                                            } else if (!EnumC17032hp.HybridUnregisterResult.f53842a.equals(ieVar.f54113d)) {
                                                                if (!EnumC17032hp.PushLogUpload.f53842a.equals(ieVar.f54113d) && C17164bh.m19368a(ieVar)) {
                                                                    AbstractC16662c.m22018b("receive notification handle by cpra");
                                                                    break;
                                                                }
                                                            } else {
                                                                C17056im imVar = new C17056im();
                                                                C17001gp.m20340a(imVar, ieVar.m19974a());
                                                                C16758q.m21548a(this.f52492b, imVar);
                                                            }
                                                            break;
                                                        } catch (C17065iv e2) {
                                                            AbstractC16662c.m22020a(e2);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    AbstractC16662c.m22023a("receive force sync notification");
                                                    C16709ar.m21791a(this.f52492b, false);
                                                    break;
                                                }
                                            } else {
                                                C16709ar.m21792a(this.f52492b, ieVar);
                                                break;
                                            }
                                        } else {
                                            C17046ic icVar = new C17046ic();
                                            C17001gp.m20340a(icVar, ieVar.m19974a());
                                            C17221t.m19087a(C17219s.m19098a(this.f52492b), icVar);
                                        }
                                        break;
                                    } catch (C17065iv unused) {
                                        break;
                                    }
                                }
                            } else {
                                List<String> b2 = AbstractC16744j.m21618b(this.f52492b);
                                List<String> c2 = AbstractC16744j.m21609c(this.f52492b);
                                List<String> d = AbstractC16744j.m21605d(this.f52492b);
                                String y = AbstractC16744j.m21568y(this.f52492b);
                                AbstractC16662c.m22011f("resp-type:" + ieVar.f54113d + ", " + ieVar.m19978a());
                                AbstractC16744j.m21635a(this.f52492b, EnumC17036ht.RegIdExpired);
                                for (String str10 : b2) {
                                    AbstractC16744j.m21601e(this.f52492b, str10);
                                    AbstractC16744j.m21613b(this.f52492b, str10, null);
                                }
                                for (String str11 : c2) {
                                    AbstractC16744j.m21589i(this.f52492b, str11);
                                    AbstractC16744j.m21597f(this.f52492b, str11, null);
                                }
                                for (String str12 : d) {
                                    AbstractC16744j.m21595g(this.f52492b, str12);
                                    AbstractC16744j.m21603d(this.f52492b, str12, null);
                                }
                                String[] split = y.split(C16737c.f52602r);
                                if (split.length == 2) {
                                    AbstractC16744j.m21569x(this.f52492b);
                                    AbstractC16744j.m21588i(this.f52492b, split[0], split[1]);
                                    break;
                                }
                            }
                        }
                    } else {
                        C17039hw hwVar = (C17039hw) a;
                        String a11 = hwVar.m20097a();
                        AbstractC16662c.m22011f("resp-type:" + hwVar.m20087b() + ", code:" + hwVar.f53997a + ", " + a11);
                        if (EnumC17032hp.DisablePushMessage.f53842a.equalsIgnoreCase(hwVar.f54004d)) {
                            if (hwVar.f53997a != 0) {
                                if ("syncing".equals(C16693ac.m21879a(this.f52492b).m21878a(EnumC16711at.DISABLE_PUSH))) {
                                    synchronized (C16693ac.class) {
                                        if (C16693ac.m21879a(this.f52492b).m21872e(a11)) {
                                            if (C16693ac.m21879a(this.f52492b).m21874c(a11) < 10) {
                                                C16693ac.m21879a(this.f52492b).m21875b(a11);
                                                C16702al.m21843a(this.f52492b).m21822a(true, a11);
                                            } else {
                                                C16693ac.m21879a(this.f52492b).m21873d(a11);
                                            }
                                        }
                                    }
                                    break;
                                }
                            } else {
                                synchronized (C16693ac.class) {
                                    if (C16693ac.m21879a(this.f52492b).m21872e(a11)) {
                                        C16693ac.m21879a(this.f52492b).m21873d(a11);
                                        if ("syncing".equals(C16693ac.m21879a(this.f52492b).m21878a(EnumC16711at.DISABLE_PUSH))) {
                                            C16693ac.m21879a(this.f52492b).m21877a(EnumC16711at.DISABLE_PUSH, "synced");
                                            AbstractC16744j.m21579n(this.f52492b);
                                            AbstractC16744j.m21599f(this.f52492b);
                                            PushMessageHandler.m21893b();
                                            C16702al.m21843a(this.f52492b).m21821b();
                                        }
                                    }
                                }
                                break;
                            }
                        } else if (EnumC17032hp.EnablePushMessage.f53842a.equalsIgnoreCase(hwVar.f54004d)) {
                            if (hwVar.f53997a != 0) {
                                if ("syncing".equals(C16693ac.m21879a(this.f52492b).m21878a(EnumC16711at.ENABLE_PUSH))) {
                                    synchronized (C16693ac.class) {
                                        if (C16693ac.m21879a(this.f52492b).m21872e(a11)) {
                                            if (C16693ac.m21879a(this.f52492b).m21874c(a11) < 10) {
                                                C16693ac.m21879a(this.f52492b).m21875b(a11);
                                                C16702al.m21843a(this.f52492b).m21822a(false, a11);
                                            } else {
                                                C16693ac.m21879a(this.f52492b).m21873d(a11);
                                            }
                                        }
                                    }
                                    break;
                                }
                            } else {
                                synchronized (C16693ac.class) {
                                    if (C16693ac.m21879a(this.f52492b).m21872e(a11)) {
                                        C16693ac.m21879a(this.f52492b).m21873d(a11);
                                        if ("syncing".equals(C16693ac.m21879a(this.f52492b).m21878a(EnumC16711at.ENABLE_PUSH))) {
                                            C16693ac.m21879a(this.f52492b).m21877a(EnumC16711at.ENABLE_PUSH, "synced");
                                        }
                                    }
                                }
                                break;
                            }
                        } else if (!EnumC17032hp.ThirdPartyRegUpdate.f53842a.equalsIgnoreCase(hwVar.f54004d)) {
                            if (EnumC17032hp.UploadTinyData.f53842a.equalsIgnoreCase(hwVar.f54004d)) {
                                m21858a(hwVar);
                                break;
                            }
                        } else {
                            m21849b(hwVar);
                            break;
                        }
                        C16693ac.m21879a(this.f52492b).m21873d(a11);
                        break;
                    }
                    break;
            }
            return miPushMessage;
        } catch (C16764t e3) {
            AbstractC16662c.m22020a(e3);
            m21857a(ibVar);
            C16905dr.m20798a(this.f52492b).m20790b(this.f52492b.getPackageName(), C16903dq.m20814a(i), str, "19");
            return null;
        } catch (C17065iv e4) {
            AbstractC16662c.m22020a(e4);
            AbstractC16662c.m22013d("receive a message which action string is not valid. is the reg expired?");
            C16905dr.m20798a(this.f52492b).m20790b(this.f52492b.getPackageName(), C16903dq.m20814a(i), str, AbstractC8888a.f28883m);
            return null;
        }
    }

    /* renamed from: a */
    private PushMessageHandler.AbstractC16689a m21855a(C17045ib ibVar, byte[] bArr) {
        String str;
        AbstractC17060iq a;
        String str2 = null;
        try {
            a = C16695ae.m21871a(this.f52492b, ibVar);
        } catch (C16764t e) {
            AbstractC16662c.m22020a(e);
            str = "message arrived: receive a message but decrypt failed. report when click.";
        } catch (C17065iv e2) {
            AbstractC16662c.m22020a(e2);
            str = "message arrived: receive a message which action string is not valid. is the reg expired?";
        }
        if (a == null) {
            AbstractC16662c.m22013d("message arrived: receiving an un-recognized message. " + ibVar.f54072a);
            return null;
        }
        EnumC17022hf a2 = ibVar.m20016a();
        AbstractC16662c.m22023a("message arrived: processing an arrived message, action=" + a2);
        if (C16701ak.f52493a[a2.ordinal()] != 1) {
            return null;
        }
        if (!ibVar.m20000b()) {
            str = "message arrived: receiving an un-encrypt message(SendMessage).";
        } else {
            C17052ii iiVar = (C17052ii) a;
            C17034hr a3 = iiVar.m19847a();
            if (a3 == null) {
                str = "message arrived: receive an empty message without push content, drop it";
            } else {
                if (!(ibVar.f54073a == null || ibVar.f54073a.m20183a() == null)) {
                    str2 = ibVar.f54073a.f53915a.get("jobkey");
                }
                MiPushMessage a4 = C16770w.m21474a(iiVar, ibVar.m20015a(), false);
                a4.setArrivedMessage(true);
                AbstractC16662c.m22023a("message arrived: receive a message, msgid=" + a3.m20215a() + ", jobkey=" + str2);
                return a4;
            }
        }
        AbstractC16662c.m22013d(str);
        return null;
    }

    /* renamed from: a */
    public static C16700aj m21862a(Context context) {
        if (f52489a == null) {
            f52489a = new C16700aj(context);
        }
        return f52489a;
    }

    /* renamed from: a */
    private void m21863a() {
        SharedPreferences sharedPreferences = this.f52492b.getSharedPreferences("mipush_extra", 0);
        long currentTimeMillis = System.currentTimeMillis();
        if (Math.abs(currentTimeMillis - sharedPreferences.getLong(C16737c.f52585a, 0L)) > 1800000) {
            AbstractC16744j.m21635a(this.f52492b, EnumC17036ht.PackageUnregistered);
            sharedPreferences.edit().putLong(C16737c.f52585a, currentTimeMillis).commit();
        }
    }

    /* renamed from: a */
    public static void m21861a(Context context, String str) {
        synchronized (f52491d) {
            f52490c.remove(str);
            C16712au.m21784a(context);
            SharedPreferences b = C16712au.m21777b(context);
            String a = C16800as.m21352a(f52490c, C16737c.f52602r);
            SharedPreferences.Editor edit = b.edit();
            edit.putString("pref_msg_ids", a);
            C17072ja.m19651a(edit);
        }
    }

    /* renamed from: a */
    private void m21858a(C17039hw hwVar) {
        String a = hwVar.m20097a();
        AbstractC16662c.m22018b("receive ack " + a);
        Map<String, String> a2 = hwVar.m20096a();
        if (a2 != null) {
            String str = a2.get("real_source");
            if (!TextUtils.isEmpty(str)) {
                AbstractC16662c.m22018b("receive ack : messageId = " + a + "  realSource = " + str);
                C16809ba.m21318a(this.f52492b).m21312a(a, str, Boolean.valueOf(hwVar.f53997a == 0));
            }
        }
    }

    /* renamed from: a */
    private void m21857a(C17045ib ibVar) {
        AbstractC16662c.m22023a("receive a message but decrypt failed. report now.");
        C17048ie ieVar = new C17048ie(ibVar.m20015a().f53913a, false);
        ieVar.m19958c(EnumC17032hp.DecryptMessageFail.f53842a);
        ieVar.m19962b(ibVar.m20014a());
        ieVar.m19955d(ibVar.f54079b);
        ieVar.f54108a = new HashMap();
        ieVar.f54108a.put("regid", AbstractC16744j.m21578o(this.f52492b));
        C16702al.m21843a(this.f52492b).m21831a((C16702al) ieVar, EnumC17022hf.Notification, false, (C17035hs) null);
    }

    /* renamed from: a */
    private void m21854a(C17048ie ieVar) {
        C17039hw hwVar = new C17039hw();
        hwVar.m20083c(EnumC17032hp.CancelPushMessageACK.f53842a);
        hwVar.m20089a(ieVar.m19978a());
        hwVar.m20092a(ieVar.m19979a());
        hwVar.m20085b(ieVar.m19964b());
        hwVar.m20079e(ieVar.m19960c());
        hwVar.m20093a(0L);
        hwVar.m20081d("success clear push message.");
        C16702al.m21843a(this.f52492b).m21827a(hwVar, EnumC17022hf.Notification, false, true, null, false, this.f52492b.getPackageName(), C16712au.m21784a(this.f52492b).m21774c(), false);
    }

    /* renamed from: a */
    private void m21853a(C17052ii iiVar, C17045ib ibVar) {
        C17035hs a = ibVar.m20015a();
        C17038hv hvVar = new C17038hv();
        hvVar.m20122b(iiVar.m19840b());
        hvVar.m20126a(iiVar.m19846a());
        hvVar.m20129a(iiVar.m19847a().m20216a());
        if (!TextUtils.isEmpty(iiVar.m19838c())) {
            hvVar.m20119c(iiVar.m19838c());
        }
        if (!TextUtils.isEmpty(iiVar.m19836d())) {
            hvVar.m20116d(iiVar.m19836d());
        }
        hvVar.m20125a(C17001gp.m20342a(this.f52492b, ibVar));
        C16702al.m21843a(this.f52492b).m21833a((C16702al) hvVar, EnumC17022hf.AckMessage, a);
    }

    /* renamed from: a */
    private void m21852a(String str, long j, EnumC16739e eVar) {
        EnumC16711at c = C16723bd.m21700c(eVar);
        if (c != null) {
            if (j == 0) {
                synchronized (C16693ac.class) {
                    if (C16693ac.m21879a(this.f52492b).m21872e(str)) {
                        C16693ac.m21879a(this.f52492b).m21873d(str);
                        if ("syncing".equals(C16693ac.m21879a(this.f52492b).m21878a(c))) {
                            C16693ac.m21879a(this.f52492b).m21877a(c, "synced");
                        }
                    }
                }
            } else if ("syncing".equals(C16693ac.m21879a(this.f52492b).m21878a(c))) {
                synchronized (C16693ac.class) {
                    if (C16693ac.m21879a(this.f52492b).m21872e(str)) {
                        if (C16693ac.m21879a(this.f52492b).m21874c(str) < 10) {
                            C16693ac.m21879a(this.f52492b).m21875b(str);
                            C16702al.m21843a(this.f52492b).m21826a(str, c, eVar);
                        } else {
                            C16693ac.m21879a(this.f52492b).m21873d(str);
                        }
                    }
                }
            } else {
                C16693ac.m21879a(this.f52492b).m21873d(str);
            }
        }
    }

    /* renamed from: b */
    private void m21849b(C17039hw hwVar) {
        long j;
        EnumC16739e eVar;
        AbstractC16662c.m22015c("ASSEMBLE_PUSH : " + hwVar.toString());
        String a = hwVar.m20097a();
        Map<String, String> a2 = hwVar.m20096a();
        if (a2 != null) {
            String str = a2.get(C16737c.f52574D);
            if (!TextUtils.isEmpty(str)) {
                if (str.contains("brand:" + EnumC16696af.FCM.name())) {
                    AbstractC16662c.m22023a("ASSEMBLE_PUSH : receive fcm token sync ack");
                    C16720ba.m21711b(this.f52492b, EnumC16739e.ASSEMBLE_PUSH_FCM, str);
                    j = hwVar.f53997a;
                    eVar = EnumC16739e.ASSEMBLE_PUSH_FCM;
                } else {
                    if (str.contains("brand:" + EnumC16696af.HUAWEI.name())) {
                        AbstractC16662c.m22023a("ASSEMBLE_PUSH : receive hw token sync ack");
                        C16720ba.m21711b(this.f52492b, EnumC16739e.ASSEMBLE_PUSH_HUAWEI, str);
                        j = hwVar.f53997a;
                        eVar = EnumC16739e.ASSEMBLE_PUSH_HUAWEI;
                    } else {
                        if (str.contains("brand:" + EnumC16696af.OPPO.name())) {
                            AbstractC16662c.m22023a("ASSEMBLE_PUSH : receive COS token sync ack");
                            C16720ba.m21711b(this.f52492b, EnumC16739e.ASSEMBLE_PUSH_COS, str);
                            j = hwVar.f53997a;
                            eVar = EnumC16739e.ASSEMBLE_PUSH_COS;
                        } else {
                            if (str.contains("brand:" + EnumC16696af.VIVO.name())) {
                                AbstractC16662c.m22023a("ASSEMBLE_PUSH : receive FTOS token sync ack");
                                C16720ba.m21711b(this.f52492b, EnumC16739e.ASSEMBLE_PUSH_FTOS, str);
                                j = hwVar.f53997a;
                                eVar = EnumC16739e.ASSEMBLE_PUSH_FTOS;
                            } else {
                                return;
                            }
                        }
                    }
                }
                m21852a(a, j, eVar);
            }
        }
    }

    /* renamed from: b */
    private void m21848b(C17045ib ibVar) {
        C17035hs a = ibVar.m20015a();
        C17038hv hvVar = new C17038hv();
        hvVar.m20122b(ibVar.m20014a());
        hvVar.m20126a(a.m20184a());
        hvVar.m20129a(a.m20186a());
        if (!TextUtils.isEmpty(a.m20172b())) {
            hvVar.m20119c(a.m20172b());
        }
        hvVar.m20125a(C17001gp.m20342a(this.f52492b, ibVar));
        C16702al.m21843a(this.f52492b).m21831a((C16702al) hvVar, EnumC17022hf.AckMessage, false, ibVar.m20015a());
    }

    /* renamed from: b */
    private static boolean m21850b(Context context, String str) {
        synchronized (f52491d) {
            C16712au.m21784a(context);
            SharedPreferences b = C16712au.m21777b(context);
            if (f52490c == null) {
                String[] split = b.getString("pref_msg_ids", "").split(C16737c.f52602r);
                f52490c = new LinkedList();
                for (String str2 : split) {
                    f52490c.add(str2);
                }
            }
            if (f52490c.contains(str)) {
                return true;
            }
            f52490c.add(str);
            if (f52490c.size() > 25) {
                f52490c.poll();
            }
            String a = C16800as.m21352a(f52490c, C16737c.f52602r);
            SharedPreferences.Editor edit = b.edit();
            edit.putString("pref_msg_ids", a);
            C17072ja.m19651a(edit);
            return false;
        }
    }

    /* renamed from: c */
    private boolean m21847c(C17045ib ibVar) {
        Map<String, String> a = ibVar.m20015a() == null ? null : ibVar.m20015a().m20183a();
        if (a == null) {
            return false;
        }
        String str = a.get(C16737c.f52607w);
        return TextUtils.equals(str, C16737c.f52608x) || TextUtils.equals(str, C16737c.f52609y);
    }

    /* renamed from: a */
    public PushMessageHandler.AbstractC16689a m21859a(Intent intent) {
        String str;
        String str2;
        String str3;
        C16905dr drVar;
        Throwable e;
        C16905dr a;
        String packageName;
        String format;
        String action = intent.getAction();
        AbstractC16662c.m22023a("receive an intent from server, action=" + action);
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
                AbstractC16662c.m22013d("receiving an empty message, drop");
                C16905dr.m20798a(this.f52492b).m20794a(this.f52492b.getPackageName(), intent, AbstractC8888a.f28882l);
                return null;
            }
            C17045ib ibVar = new C17045ib();
            try {
                C17001gp.m20340a(ibVar, byteArrayExtra);
                C16712au a2 = C16712au.m21784a(this.f52492b);
                C17035hs a3 = ibVar.m20015a();
                if (ibVar.m20016a() == EnumC17022hf.SendMessage && a3 != null && !a2.m21762m() && !booleanExtra) {
                    a3.m20176a("mrt", stringExtra);
                    a3.m20176a("mat", Long.toString(System.currentTimeMillis()));
                    if (!m21847c(ibVar)) {
                        m21848b(ibVar);
                    } else {
                        AbstractC16662c.m22018b("this is a mina's message, ack later");
                        a3.m20176a(C16737c.f52571A, String.valueOf(a3.m20186a()));
                        a3.m20176a(C16737c.f52572B, String.valueOf((int) C17001gp.m20342a(this.f52492b, ibVar)));
                    }
                }
                String str4 = "";
                if (ibVar.m20016a() != EnumC17022hf.SendMessage || ibVar.m20000b()) {
                    if (ibVar.m20016a() == EnumC17022hf.SendMessage && ibVar.m20000b() && C17197e.m19205b(ibVar) && (!booleanExtra || a3 == null || a3.m20183a() == null || !a3.m20183a().containsKey("notify_effect"))) {
                        Object[] objArr = new Object[2];
                        objArr[0] = ibVar.m20001b();
                        if (a3 != null) {
                            str4 = a3.m20184a();
                        }
                        objArr[1] = str4;
                        AbstractC16662c.m22023a(String.format("drop a wake-up messages which not has 'notify_effect' attr. %1$s, %2$s", objArr));
                        C16905dr.m20798a(this.f52492b).m20794a(this.f52492b.getPackageName(), intent, String.format("25: %1$s", ibVar.m20001b()));
                        return null;
                    }
                    if (a2.m21765j() || ibVar.f54072a == EnumC17022hf.Registration) {
                        if (!a2.m21765j() || !a2.m21760o()) {
                            return m21856a(ibVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                        }
                        if (ibVar.f54072a == EnumC17022hf.UnRegistration) {
                            a2.m21766i();
                            AbstractC16744j.m21602e(this.f52492b);
                            PushMessageHandler.m21893b();
                        } else {
                            AbstractC16744j.m21596g(this.f52492b);
                        }
                    } else if (C17197e.m19205b(ibVar)) {
                        return m21856a(ibVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                    } else {
                        boolean k = a2.m21764k();
                        AbstractC16662c.m22013d("receive message without registration. need re-register!registered?" + k);
                        C16905dr.m20798a(this.f52492b).m20794a(this.f52492b.getPackageName(), intent, ConstantUtils.DEFAULT_CHARACTER_LIMIT);
                        if (k) {
                            m21863a();
                        }
                    }
                } else {
                    if (C17197e.m19205b(ibVar)) {
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = ibVar.m20001b();
                        if (a3 != null) {
                            str4 = a3.m20184a();
                        }
                        objArr2[1] = str4;
                        AbstractC16662c.m22023a(String.format("drop an un-encrypted wake-up messages. %1$s, %2$s", objArr2));
                        a = C16905dr.m20798a(this.f52492b);
                        packageName = this.f52492b.getPackageName();
                        format = String.format("13: %1$s", ibVar.m20001b());
                    } else {
                        Object[] objArr3 = new Object[2];
                        objArr3[0] = ibVar.m20001b();
                        if (a3 != null) {
                            str4 = a3.m20184a();
                        }
                        objArr3[1] = str4;
                        AbstractC16662c.m22023a(String.format("drop an un-encrypted messages. %1$s, %2$s", objArr3));
                        a = C16905dr.m20798a(this.f52492b);
                        packageName = this.f52492b.getPackageName();
                        format = String.format("14: %1$s", ibVar.m20001b());
                    }
                    a.m20794a(packageName, intent, format);
                    return null;
                }
            } catch (C17065iv e2) {
                e = e2;
                drVar = C16905dr.m20798a(this.f52492b);
                str3 = this.f52492b.getPackageName();
                str2 = "16";
                drVar.m20794a(str3, intent, str2);
                AbstractC16662c.m22020a(e);
                return null;
            } catch (Exception e3) {
                e = e3;
                drVar = C16905dr.m20798a(this.f52492b);
                str3 = this.f52492b.getPackageName();
                str2 = C8915i.f29290d;
                drVar.m20794a(str3, intent, str2);
                AbstractC16662c.m22020a(e);
                return null;
            }
        } else if ("com.xiaomi.mipush.ERROR".equals(action)) {
            MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
            C17045ib ibVar2 = new C17045ib();
            try {
                byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                if (byteArrayExtra2 != null) {
                    C17001gp.m20340a(ibVar2, byteArrayExtra2);
                }
            } catch (C17065iv unused) {
            }
            miPushCommandMessage.setCommand(String.valueOf(ibVar2.m20016a()));
            miPushCommandMessage.setResultCode(intent.getIntExtra("mipush_error_code", 0));
            miPushCommandMessage.setReason(intent.getStringExtra("mipush_error_msg"));
            AbstractC16662c.m22013d("receive a error message. code = " + intent.getIntExtra("mipush_error_code", 0) + ", msg= " + intent.getStringExtra("mipush_error_msg"));
            return miPushCommandMessage;
        } else if ("com.xiaomi.mipush.MESSAGE_ARRIVED".equals(action)) {
            byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
            if (byteArrayExtra3 == null) {
                AbstractC16662c.m22013d("message arrived: receiving an empty message, drop");
                return null;
            }
            C17045ib ibVar3 = new C17045ib();
            try {
                C17001gp.m20340a(ibVar3, byteArrayExtra3);
                C16712au a4 = C16712au.m21784a(this.f52492b);
                if (C17197e.m19205b(ibVar3)) {
                    str = "message arrived: receive ignore reg message, ignore!";
                } else if (!a4.m21765j()) {
                    str = "message arrived: receive message without registration. need unregister or re-register!";
                } else if (!a4.m21765j() || !a4.m21760o()) {
                    return m21855a(ibVar3, byteArrayExtra3);
                } else {
                    str = "message arrived: app info is invalidated";
                }
                AbstractC16662c.m22013d(str);
            } catch (Exception e4) {
                AbstractC16662c.m22013d("fail to deal with arrived message. " + e4);
            }
        }
        return null;
    }

    /* renamed from: a */
    public List<String> m21851a(TimeZone timeZone, TimeZone timeZone2, List<String> list) {
        if (timeZone.equals(timeZone2)) {
            return list;
        }
        long rawOffset = ((timeZone.getRawOffset() - timeZone2.getRawOffset()) / 1000) / 60;
        long parseLong = ((((Long.parseLong(list.get(0).split(C16737c.f52579I)[0]) * 60) + Long.parseLong(list.get(0).split(C16737c.f52579I)[1])) - rawOffset) + 1440) % 1440;
        long parseLong2 = ((((Long.parseLong(list.get(1).split(C16737c.f52579I)[0]) * 60) + Long.parseLong(list.get(1).split(C16737c.f52579I)[1])) - rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(parseLong / 60), Long.valueOf(parseLong % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(parseLong2 / 60), Long.valueOf(parseLong2 % 60)));
        return arrayList;
    }
}
