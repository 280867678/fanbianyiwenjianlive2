package com.xiaomi.push.service;

import android.content.Context;
import android.os.Messenger;
import android.text.TextUtils;
import com.wasai.apk.socket.ConnectManager;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6485fl;
import com.xiaomi.push.AbstractC6506gc;
import com.xiaomi.push.AbstractC6582iq;
import com.xiaomi.push.C6395cy;
import com.xiaomi.push.C6469fa;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.C6559hu;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.C6588iv;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.service.C6671av;
import java.nio.ByteBuffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.y */
/* loaded from: classes2.dex */
public final class C6747y {
    /* renamed from: a */
    static C6469fa m432a(XMPushService xMPushService, byte[] bArr) {
        C6567ib ibVar = new C6567ib();
        try {
            C6581ip.m1016a(ibVar, bArr);
            return m431a(C6733m.m487a((Context) xMPushService), xMPushService, ibVar);
        } catch (C6588iv e) {
            AbstractC6188c.m3170a(e);
            return null;
        }
    }

    /* renamed from: a */
    static C6469fa m431a(C6732l lVar, Context context, C6567ib ibVar) {
        try {
            C6469fa faVar = new C6469fa();
            faVar.m1934a(5);
            faVar.m1921c(lVar.f26062a);
            faVar.m1923b(m438a(ibVar));
            faVar.m1929a("SECMSG", ConnectManager.MESSAGE);
            String str = lVar.f26062a;
            ibVar.f25374a.f25231a = str.substring(0, str.indexOf("@"));
            ibVar.f25374a.f25235c = str.substring(str.indexOf("/") + 1);
            faVar.m1926a(C6581ip.m1017a(ibVar), lVar.f26064c);
            faVar.m1927a((short) 1);
            AbstractC6188c.m3173a("try send mi push message. packagename:" + ibVar.f25379b + " action:" + ibVar.f25372a);
            return faVar;
        } catch (NullPointerException e) {
            AbstractC6188c.m3170a(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C6567ib m429a(String str, String str2) {
        C6570ie ieVar = new C6570ie();
        ieVar.m1258b(str2);
        ieVar.m1254c("package uninstalled");
        ieVar.m1267a(AbstractC6506gc.m1769i());
        ieVar.m1263a(false);
        return m428a(str, str2, ieVar, EnumC6544hf.Notification);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T extends AbstractC6582iq<T, ?>> C6567ib m428a(String str, String str2, T t, EnumC6544hf hfVar) {
        return m427a(str, str2, t, hfVar, true);
    }

    /* renamed from: a */
    private static <T extends AbstractC6582iq<T, ?>> C6567ib m427a(String str, String str2, T t, EnumC6544hf hfVar, boolean z) {
        byte[] a = C6581ip.m1017a(t);
        C6567ib ibVar = new C6567ib();
        C6559hu huVar = new C6559hu();
        huVar.f25230a = 5L;
        huVar.f25231a = "fakeid";
        ibVar.m1304a(huVar);
        ibVar.m1300a(ByteBuffer.wrap(a));
        ibVar.m1306a(hfVar);
        ibVar.m1294b(z);
        ibVar.m1295b(str);
        ibVar.m1299a(false);
        ibVar.m1301a(str2);
        return ibVar;
    }

    /* renamed from: a */
    private static String m438a(C6567ib ibVar) {
        if (!(ibVar.f25373a == null || ibVar.f25373a.f25212b == null)) {
            String str = ibVar.f25373a.f25212b.get("ext_traffic_source_pkg");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return ibVar.f25379b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m430a(String str) {
        return str + ".permission.MIPUSH_RECEIVE";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m437a(XMPushService xMPushService) {
        C6732l a = C6733m.m487a(xMPushService.getApplicationContext());
        if (a != null) {
            C6671av.C6673b a2 = C6733m.m487a(xMPushService.getApplicationContext()).m491a(xMPushService);
            m435a(xMPushService, a2);
            C6671av.m655a().m649a(a2);
            C6696bk.m576a(xMPushService).m575a(new C6748z("GAID", 172800L, xMPushService, a));
            m434a(xMPushService, a, 172800);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m436a(XMPushService xMPushService, C6567ib ibVar) {
        C6395cy.m2312a(ibVar.m1297b(), xMPushService.getApplicationContext(), ibVar, -1);
        AbstractC6485fl a = xMPushService.m896a();
        if (a == null) {
            throw new C6497fw("try send msg while connection is null.");
        } else if (a.m1878a()) {
            C6469fa a2 = m431a(C6733m.m487a((Context) xMPushService), xMPushService, ibVar);
            if (a2 != null) {
                a.mo1864b(a2);
            }
        } else {
            throw new C6497fw("Don't support XMPP connection.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m435a(XMPushService xMPushService, C6671av.C6673b bVar) {
        bVar.m636a((Messenger) null);
        bVar.m635a(new C6643ab(xMPushService));
    }

    /* renamed from: a */
    private static void m434a(XMPushService xMPushService, C6732l lVar, int i) {
        C6696bk.m576a(xMPushService).m575a(new C6642aa("MSAID", i, xMPushService, lVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m433a(XMPushService xMPushService, String str, byte[] bArr) {
        C6395cy.m2310a(str, xMPushService.getApplicationContext(), bArr);
        AbstractC6485fl a = xMPushService.m896a();
        if (a == null) {
            throw new C6497fw("try send msg while connection is null.");
        } else if (a.m1878a()) {
            C6469fa a2 = m432a(xMPushService, bArr);
            if (a2 != null) {
                a.mo1864b(a2);
            } else {
                C6737p.m468a(xMPushService, str, bArr, 70000003, "not a valid message");
            }
        } else {
            throw new C6497fw("Don't support XMPP connection.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static <T extends AbstractC6582iq<T, ?>> C6567ib m426b(String str, String str2, T t, EnumC6544hf hfVar) {
        return m427a(str, str2, t, hfVar, false);
    }
}
