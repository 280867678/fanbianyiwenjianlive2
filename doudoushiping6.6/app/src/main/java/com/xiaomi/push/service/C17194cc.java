package com.xiaomi.push.service;

import android.content.Context;
import android.os.Messenger;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C16738d;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC16936ep;
import com.xiaomi.push.AbstractC16959fj;
import com.xiaomi.push.AbstractC17060iq;
import com.xiaomi.push.C16849ce;
import com.xiaomi.push.C16920ee;
import com.xiaomi.push.C16973fw;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17037hu;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17065iv;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.service.C17145av;
import io.fabric.sdk.android.services.settings.C17720u;
import java.nio.ByteBuffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.cc */
/* loaded from: classes5.dex */
public final class C17194cc {
    /* renamed from: a */
    static C16920ee m19252a(XMPushService xMPushService, byte[] bArr) {
        C17045ib ibVar = new C17045ib();
        try {
            C17001gp.m20340a(ibVar, bArr);
            return m19251a(C17180bq.m19303a(xMPushService), xMPushService, ibVar);
        } catch (C17065iv e) {
            AbstractC16662c.m22020a(e);
            return null;
        }
    }

    /* renamed from: a */
    static C16920ee m19251a(C17179bp bpVar, Context context, C17045ib ibVar) {
        try {
            C16920ee eeVar = new C16920ee();
            eeVar.m20726a(5);
            eeVar.m20715c(bpVar.f54707a);
            eeVar.m20718b(m19258a(ibVar));
            eeVar.m20722a("SECMSG", C17720u.f56325aw);
            String str = bpVar.f54707a;
            ibVar.f54074a.f53938a = str.substring(0, str.indexOf("@"));
            ibVar.f54074a.f53942c = str.substring(str.indexOf("/") + 1);
            eeVar.m20720a(C17001gp.m20341a(ibVar), bpVar.f54709c);
            eeVar.m20721a((short) 1);
            AbstractC16662c.m22023a("try send mi push message. packagename:" + ibVar.f54079b + " action:" + ibVar.f54072a);
            return eeVar;
        } catch (NullPointerException e) {
            AbstractC16662c.m22020a(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C17045ib m19249a(String str, String str2) {
        C17048ie ieVar = new C17048ie();
        ieVar.m19962b(str2);
        ieVar.m19958c("package uninstalled");
        ieVar.m19971a(AbstractC16959fj.m20529j());
        ieVar.m19967a(false);
        return m19248a(str, str2, ieVar, EnumC17022hf.Notification);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T extends AbstractC17060iq<T, ?>> C17045ib m19248a(String str, String str2, T t, EnumC17022hf hfVar) {
        return m19247a(str, str2, t, hfVar, true);
    }

    /* renamed from: a */
    private static <T extends AbstractC17060iq<T, ?>> C17045ib m19247a(String str, String str2, T t, EnumC17022hf hfVar, boolean z) {
        byte[] a = C17001gp.m20341a(t);
        C17045ib ibVar = new C17045ib();
        C17037hu huVar = new C17037hu();
        huVar.f53937a = 5L;
        huVar.f53938a = "fakeid";
        ibVar.m20008a(huVar);
        ibVar.m20004a(ByteBuffer.wrap(a));
        ibVar.m20010a(hfVar);
        ibVar.m19998b(z);
        ibVar.m19999b(str);
        ibVar.m20003a(false);
        ibVar.m20005a(str2);
        return ibVar;
    }

    /* renamed from: a */
    private static String m19258a(C17045ib ibVar) {
        if (!(ibVar.f54073a == null || ibVar.f54073a.f53919b == null)) {
            String str = ibVar.f54073a.f53919b.get("ext_traffic_source_pkg");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return ibVar.f54079b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m19250a(String str) {
        return str + ".permission.MIPUSH_RECEIVE";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m19257a(XMPushService xMPushService) {
        C17179bp a = C17180bq.m19303a(xMPushService.getApplicationContext());
        if (a != null) {
            C17145av.C17147b a2 = C17180bq.m19303a(xMPushService.getApplicationContext()).m19307a(xMPushService);
            m19255a(xMPushService, a2);
            C17145av.m19409a().m19405a(a2);
            C17135am.m19432a(xMPushService).m19431a(new C17195cd("GAID", 172800L, xMPushService, a));
            m19254a(xMPushService, a, 172800);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m19256a(XMPushService xMPushService, C17045ib ibVar) {
        C16849ce.m21139a(ibVar.m20001b(), xMPushService.getApplicationContext(), ibVar, -1);
        AbstractC16936ep h = xMPushService.m19536h();
        if (h == null) {
            throw new C16973fw("try send msg while connection is null.");
        } else if (h.mo20660b()) {
            C16920ee a = m19251a(C17180bq.m19303a(xMPushService), xMPushService, ibVar);
            if (a != null) {
                h.mo20658b(a);
            }
        } else {
            throw new C16973fw("Don't support XMPP connection.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m19255a(XMPushService xMPushService, C17145av.C17147b bVar) {
        bVar.m19390a((Messenger) null);
        bVar.m19389a(new C17196d(xMPushService));
    }

    /* renamed from: a */
    private static void m19254a(XMPushService xMPushService, C17179bp bpVar, int i) {
        C17135am.m19432a(xMPushService).m19431a(new C17191c("MSAID", i, xMPushService, bpVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m19253a(XMPushService xMPushService, String str, byte[] bArr) {
        C16849ce.m21137a(str, xMPushService.getApplicationContext(), bArr);
        AbstractC16936ep h = xMPushService.m19536h();
        if (h == null) {
            throw new C16973fw("try send msg while connection is null.");
        } else if (h.mo20660b()) {
            C16920ee a = m19252a(xMPushService, bArr);
            if (a != null) {
                h.mo20658b(a);
            } else {
                C17184bt.m19284a(xMPushService, str, bArr, C16738d.f52615e, "not a valid message");
            }
        } else {
            throw new C16973fw("Don't support XMPP connection.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static <T extends AbstractC17060iq<T, ?>> C17045ib m19246b(String str, String str2, T t, EnumC17022hf hfVar) {
        return m19247a(str, str2, t, hfVar, false);
    }
}
