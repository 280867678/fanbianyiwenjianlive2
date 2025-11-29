package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6506gc;
import com.xiaomi.push.C6469fa;
import com.xiaomi.push.C6503ga;
import com.xiaomi.push.C6505gb;
import com.xiaomi.push.C6508ge;
import com.xiaomi.push.C6613l;
import com.xiaomi.push.service.C6671av;
import java.util.Collection;
import java.util.Iterator;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: com.xiaomi.push.service.e */
/* loaded from: classes2.dex */
public class C6720e {

    /* renamed from: a */
    private C6738q f26032a = new C6738q();

    /* renamed from: a */
    public static String m540a(C6671av.C6673b bVar) {
        StringBuilder sb;
        String str;
        if (!"9".equals(bVar.f25908g)) {
            sb = new StringBuilder();
            sb.append(bVar.f25898a);
            str = ".permission.MIPUSH_RECEIVE";
        } else {
            sb = new StringBuilder();
            sb.append(bVar.f25898a);
            str = ".permission.MIMC_RECEIVE";
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: a */
    private static void m548a(Context context, Intent intent, C6671av.C6673b bVar) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, m540a(bVar));
        }
    }

    /* renamed from: a */
    C6671av.C6673b m544a(C6469fa faVar) {
        Collection<C6671av.C6673b> a = C6671av.m655a().m647a(Integer.toString(faVar.m1939a()));
        if (a.isEmpty()) {
            return null;
        }
        Iterator<C6671av.C6673b> it2 = a.iterator();
        if (a.size() == 1) {
            return it2.next();
        }
        String g = faVar.m1917g();
        while (it2.hasNext()) {
            C6671av.C6673b next = it2.next();
            if (TextUtils.equals(g, next.f25902b)) {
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
    com.xiaomi.push.service.C6671av.C6673b m543a(com.xiaomi.push.AbstractC6506gc r6) {
        /*
            r5 = this;
            com.xiaomi.push.service.av r0 = com.xiaomi.push.service.C6671av.m655a()
            java.lang.String r1 = r6.m1767k()
            java.util.Collection r0 = r0.m647a(r1)
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto L_0x0014
            return r2
        L_0x0014:
            java.util.Iterator r1 = r0.iterator()
            int r0 = r0.size()
            r3 = 1
            if (r0 != r3) goto L_0x0026
            java.lang.Object r6 = r1.next()
            com.xiaomi.push.service.av$b r6 = (com.xiaomi.push.service.C6671av.C6673b) r6
            return r6
        L_0x0026:
            java.lang.String r0 = r6.m1763m()
            java.lang.String r6 = r6.m1765l()
        L_0x002e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x004b
            java.lang.Object r3 = r1.next()
            com.xiaomi.push.service.av$b r3 = (com.xiaomi.push.service.C6671av.C6673b) r3
            java.lang.String r4 = r3.f25902b
            boolean r4 = android.text.TextUtils.equals(r0, r4)
            if (r4 != 0) goto L_0x004a
            java.lang.String r4 = r3.f25902b
            boolean r4 = android.text.TextUtils.equals(r6, r4)
            if (r4 == 0) goto L_0x002e
        L_0x004a:
            return r3
        L_0x004b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6720e.m543a(com.xiaomi.push.gc):com.xiaomi.push.service.av$b");
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: a */
    public void m549a(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.service_started");
        if (C6613l.m926c()) {
            intent.addFlags(NTLMConstants.FLAG_UNIDENTIFIED_7);
        }
        context.sendBroadcast(intent);
    }

    /* renamed from: a */
    public void m547a(Context context, C6671av.C6673b bVar, int i) {
        if (!"5".equalsIgnoreCase(bVar.f25908g)) {
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.push.channel_closed");
            intent.setPackage(bVar.f25898a);
            intent.putExtra(AbstractC6681az.f25955s, bVar.f25908g);
            intent.putExtra("ext_reason", i);
            intent.putExtra(AbstractC6681az.f25952p, bVar.f25902b);
            intent.putExtra(AbstractC6681az.f25929D, bVar.f25910i);
            if (bVar.f25892a == null || !"9".equals(bVar.f25908g)) {
                m548a(context, intent, bVar);
                return;
            }
            try {
                bVar.f25892a.send(Message.obtain(null, 17, intent));
            } catch (RemoteException unused) {
                bVar.f25892a = null;
                AbstractC6188c.m3173a("peer may died: " + bVar.f25902b.substring(bVar.f25902b.lastIndexOf(64)));
            }
        }
    }

    /* renamed from: a */
    public void m546a(Context context, C6671av.C6673b bVar, String str, String str2) {
        if ("5".equalsIgnoreCase(bVar.f25908g)) {
            AbstractC6188c.m3163d("mipush kicked by server");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.kicked");
        intent.setPackage(bVar.f25898a);
        intent.putExtra("ext_kick_type", str);
        intent.putExtra("ext_kick_reason", str2);
        intent.putExtra("ext_chid", bVar.f25908g);
        intent.putExtra(AbstractC6681az.f25952p, bVar.f25902b);
        intent.putExtra(AbstractC6681az.f25929D, bVar.f25910i);
        m548a(context, intent, bVar);
    }

    /* renamed from: a */
    public void m545a(Context context, C6671av.C6673b bVar, boolean z, int i, String str) {
        if ("5".equalsIgnoreCase(bVar.f25908g)) {
            this.f26032a.m461a(context, bVar, z, i, str);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_opened");
        intent.setPackage(bVar.f25898a);
        intent.putExtra("ext_succeeded", z);
        if (!z) {
            intent.putExtra("ext_reason", i);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ext_reason_msg", str);
        }
        intent.putExtra("ext_chid", bVar.f25908g);
        intent.putExtra(AbstractC6681az.f25952p, bVar.f25902b);
        intent.putExtra(AbstractC6681az.f25929D, bVar.f25910i);
        m548a(context, intent, bVar);
    }

    /* renamed from: a */
    public void m542a(XMPushService xMPushService, String str, C6469fa faVar) {
        C6671av.C6673b a = m544a(faVar);
        if (a == null) {
            AbstractC6188c.m3163d("error while notify channel closed! channel " + str + " not registered");
        } else if ("5".equalsIgnoreCase(str)) {
            this.f26032a.m458a(xMPushService, faVar, a);
        } else {
            String str2 = a.f25898a;
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.push.new_msg");
            intent.setPackage(str2);
            intent.putExtra("ext_chid", str);
            intent.putExtra("ext_raw_packet", faVar.m1930a(a.f25909h));
            intent.putExtra(AbstractC6681az.f25929D, a.f25910i);
            intent.putExtra(AbstractC6681az.f25959w, a.f25909h);
            if (a.f25892a != null) {
                try {
                    a.f25892a.send(Message.obtain(null, 17, intent));
                    AbstractC6188c.m3173a("message was sent by messenger for chid=" + str);
                    return;
                } catch (RemoteException unused) {
                    a.f25892a = null;
                    AbstractC6188c.m3173a("peer may died: " + a.f25902b.substring(a.f25902b.lastIndexOf(64)));
                }
            }
            if (!"com.xiaomi.xmsf".equals(str2)) {
                AbstractC6188c.m3173a("broadcast message to " + str2 + ", chid=" + str);
                m548a(xMPushService, intent, a);
            }
        }
    }

    /* renamed from: a */
    public void m541a(XMPushService xMPushService, String str, AbstractC6506gc gcVar) {
        String str2;
        String str3;
        C6671av.C6673b a = m543a(gcVar);
        if (a == null) {
            str3 = "error while notify channel closed! channel " + str + " not registered";
        } else if ("5".equalsIgnoreCase(str)) {
            this.f26032a.m457a(xMPushService, gcVar, a);
            return;
        } else {
            String str4 = a.f25898a;
            if (gcVar instanceof C6505gb) {
                str2 = "com.xiaomi.push.new_msg";
            } else if (gcVar instanceof C6503ga) {
                str2 = "com.xiaomi.push.new_iq";
            } else if (gcVar instanceof C6508ge) {
                str2 = "com.xiaomi.push.new_pres";
            } else {
                str3 = "unknown packet type, drop it";
            }
            Intent intent = new Intent();
            intent.setAction(str2);
            intent.setPackage(str4);
            intent.putExtra("ext_chid", str);
            intent.putExtra("ext_packet", gcVar.mo26343a());
            intent.putExtra(AbstractC6681az.f25929D, a.f25910i);
            intent.putExtra(AbstractC6681az.f25959w, a.f25909h);
            m548a(xMPushService, intent, a);
            return;
        }
        AbstractC6188c.m3163d(str3);
    }
}
