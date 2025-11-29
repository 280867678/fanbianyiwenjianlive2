package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.one.cucumber.constants.AbstractC8888a;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC16959fj;
import com.xiaomi.push.C16920ee;
import com.xiaomi.push.C16956fh;
import com.xiaomi.push.C16958fi;
import com.xiaomi.push.C16985ge;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.service.C17145av;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.xiaomi.push.service.bi */
/* loaded from: classes5.dex */
public class C17167bi {

    /* renamed from: a */
    private C17185bu f54678a = new C17185bu();

    /* renamed from: a */
    public static String m19356a(C17145av.C17147b bVar) {
        StringBuilder sb;
        String str;
        if (!AbstractC8888a.f28879i.equals(bVar.f54623h)) {
            sb = new StringBuilder();
            sb.append(bVar.f54616a);
            str = ".permission.MIPUSH_RECEIVE";
        } else {
            sb = new StringBuilder();
            sb.append(bVar.f54616a);
            str = ".permission.MIMC_RECEIVE";
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: a */
    private static void m19364a(Context context, Intent intent, C17145av.C17147b bVar) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, m19356a(bVar));
        }
    }

    /* renamed from: a */
    C17145av.C17147b m19360a(C16920ee eeVar) {
        Collection<C17145av.C17147b> c = C17145av.m19409a().m19398c(Integer.toString(eeVar.m20716c()));
        if (c.isEmpty()) {
            return null;
        }
        Iterator<C17145av.C17147b> it2 = c.iterator();
        if (c.size() == 1) {
            return it2.next();
        }
        String j = eeVar.m20707j();
        while (it2.hasNext()) {
            C17145av.C17147b next = it2.next();
            if (TextUtils.equals(j, next.f54617b)) {
                return next;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    com.xiaomi.push.service.C17145av.C17147b m19359a(com.xiaomi.push.AbstractC16959fj r6) {
        /*
            r5 = this;
            com.xiaomi.push.service.av r0 = com.xiaomi.push.service.C17145av.m19409a()
            java.lang.String r1 = r6.m20526l()
            java.util.Collection r0 = r0.m19398c(r1)
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto L14
            return r2
        L14:
            java.util.Iterator r1 = r0.iterator()
            int r0 = r0.size()
            r3 = 1
            if (r0 != r3) goto L26
            java.lang.Object r6 = r1.next()
            com.xiaomi.push.service.av$b r6 = (com.xiaomi.push.service.C17145av.C17147b) r6
            return r6
        L26:
            java.lang.String r0 = r6.m20522n()
            java.lang.String r6 = r6.m20524m()
        L2e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L4b
            java.lang.Object r3 = r1.next()
            com.xiaomi.push.service.av$b r3 = (com.xiaomi.push.service.C17145av.C17147b) r3
            java.lang.String r4 = r3.f54617b
            boolean r4 = android.text.TextUtils.equals(r0, r4)
            if (r4 != 0) goto L4a
            java.lang.String r4 = r3.f54617b
            boolean r4 = android.text.TextUtils.equals(r6, r4)
            if (r4 == 0) goto L2e
        L4a:
            return r3
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17167bi.m19359a(com.xiaomi.push.fj):com.xiaomi.push.service.av$b");
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: a */
    public void m19365a(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.service_started");
        if (C17063it.m19701e()) {
            intent.addFlags(16777216);
        }
        context.sendBroadcast(intent);
    }

    /* renamed from: a */
    public void m19363a(Context context, C17145av.C17147b bVar, int i) {
        if (!"5".equalsIgnoreCase(bVar.f54623h)) {
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.push.channel_closed");
            intent.setPackage(bVar.f54616a);
            intent.putExtra(AbstractC17120aa.f54554s, bVar.f54623h);
            intent.putExtra("ext_reason", i);
            intent.putExtra(AbstractC17120aa.f54551p, bVar.f54617b);
            intent.putExtra(AbstractC17120aa.f54528D, bVar.f54625j);
            if (bVar.f54630o == null || !AbstractC8888a.f28879i.equals(bVar.f54623h)) {
                m19364a(context, intent, bVar);
                return;
            }
            try {
                bVar.f54630o.send(Message.obtain(null, 17, intent));
            } catch (RemoteException unused) {
                bVar.f54630o = null;
                AbstractC16662c.m22023a("peer may died: " + bVar.f54617b.substring(bVar.f54617b.lastIndexOf(64)));
            }
        }
    }

    /* renamed from: a */
    public void m19362a(Context context, C17145av.C17147b bVar, String str, String str2) {
        if ("5".equalsIgnoreCase(bVar.f54623h)) {
            AbstractC16662c.m22013d("mipush kicked by server");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.kicked");
        intent.setPackage(bVar.f54616a);
        intent.putExtra("ext_kick_type", str);
        intent.putExtra("ext_kick_reason", str2);
        intent.putExtra("ext_chid", bVar.f54623h);
        intent.putExtra(AbstractC17120aa.f54551p, bVar.f54617b);
        intent.putExtra(AbstractC17120aa.f54528D, bVar.f54625j);
        m19364a(context, intent, bVar);
    }

    /* renamed from: a */
    public void m19361a(Context context, C17145av.C17147b bVar, boolean z, int i, String str) {
        if ("5".equalsIgnoreCase(bVar.f54623h)) {
            this.f54678a.m19277a(context, bVar, z, i, str);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_opened");
        intent.setPackage(bVar.f54616a);
        intent.putExtra("ext_succeeded", z);
        if (!z) {
            intent.putExtra("ext_reason", i);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ext_reason_msg", str);
        }
        intent.putExtra("ext_chid", bVar.f54623h);
        intent.putExtra(AbstractC17120aa.f54551p, bVar.f54617b);
        intent.putExtra(AbstractC17120aa.f54528D, bVar.f54625j);
        m19364a(context, intent, bVar);
    }

    /* renamed from: a */
    public void m19358a(XMPushService xMPushService, String str, C16920ee eeVar) {
        C17145av.C17147b a = m19360a(eeVar);
        if (a == null) {
            AbstractC16662c.m22013d("error while notify channel closed! channel " + str + " not registered");
        } else if ("5".equalsIgnoreCase(str)) {
            this.f54678a.m19274a(xMPushService, eeVar, a);
        } else {
            String str2 = a.f54616a;
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.push.new_msg");
            intent.setPackage(str2);
            intent.putExtra("ext_chid", str);
            intent.putExtra("ext_raw_packet", eeVar.m20713d(a.f54624i));
            intent.putExtra(AbstractC17120aa.f54528D, a.f54625j);
            intent.putExtra(AbstractC17120aa.f54558w, a.f54624i);
            if (a.f54630o != null) {
                try {
                    a.f54630o.send(Message.obtain(null, 17, intent));
                    AbstractC16662c.m22023a("message was sent by messenger for chid=" + str);
                    return;
                } catch (RemoteException unused) {
                    a.f54630o = null;
                    AbstractC16662c.m22023a("peer may died: " + a.f54617b.substring(a.f54617b.lastIndexOf(64)));
                }
            }
            if (!"com.xiaomi.xmsf".equals(str2)) {
                AbstractC16662c.m22023a("broadcast message to " + str2 + ", chid=" + str);
                m19364a(xMPushService, intent, a);
            }
        }
    }

    /* renamed from: a */
    public void m19357a(XMPushService xMPushService, String str, AbstractC16959fj fjVar) {
        String str2;
        String str3;
        C17145av.C17147b a = m19359a(fjVar);
        if (a == null) {
            str3 = "error while notify channel closed! channel " + str + " not registered";
        } else if ("5".equalsIgnoreCase(str)) {
            this.f54678a.m19273a(xMPushService, fjVar, a);
            return;
        } else {
            String str4 = a.f54616a;
            if (fjVar instanceof C16958fi) {
                str2 = "com.xiaomi.push.new_msg";
            } else if (fjVar instanceof C16956fh) {
                str2 = "com.xiaomi.push.new_iq";
            } else if (fjVar instanceof C16985ge) {
                str2 = "com.xiaomi.push.new_pres";
            } else {
                str3 = "unknown packet type, drop it";
            }
            Intent intent = new Intent();
            intent.setAction(str2);
            intent.setPackage(str4);
            intent.putExtra("ext_chid", str);
            intent.putExtra("ext_packet", fjVar.mo20430b());
            intent.putExtra(AbstractC17120aa.f54528D, a.f54625j);
            intent.putExtra(AbstractC17120aa.f54558w, a.f54624i);
            m19364a(xMPushService, intent, a);
            return;
        }
        AbstractC16662c.m22013d(str3);
    }
}
