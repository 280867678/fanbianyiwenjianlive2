package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6506gc;
import com.xiaomi.push.C6382co;
import com.xiaomi.push.C6386cs;
import com.xiaomi.push.C6399db;
import com.xiaomi.push.C6422du;
import com.xiaomi.push.C6469fa;
import com.xiaomi.push.C6487fm;
import com.xiaomi.push.C6500fz;
import com.xiaomi.push.C6503ga;
import com.xiaomi.push.C6505gb;
import com.xiaomi.push.C6523gq;
import com.xiaomi.push.C6535gz;
import com.xiaomi.push.EnumC6464ew;
import com.xiaomi.push.service.C6671av;
import java.util.Date;

/* renamed from: com.xiaomi.push.service.au */
/* loaded from: classes2.dex */
public class C6670au {

    /* renamed from: a */
    private XMPushService f25885a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6670au(XMPushService xMPushService) {
        this.f25885a = xMPushService;
    }

    /* renamed from: a */
    private void m661a(C6500fz fzVar) {
        String c = fzVar.m1813c();
        if (!TextUtils.isEmpty(c)) {
            String[] split = c.split(";");
            C6382co a = C6386cs.m2360a().m2348a(C6487fm.m1857a(), false);
            if (a != null && split.length > 0) {
                a.m2377a(split);
                this.f25885a.m888a(20, (Exception) null);
                this.f25885a.m859a(true);
            }
        }
    }

    /* renamed from: b */
    private void m658b(AbstractC6506gc gcVar) {
        C6671av.C6673b a;
        String l = gcVar.m1765l();
        String k = gcVar.m1767k();
        if (!TextUtils.isEmpty(l) && !TextUtils.isEmpty(k) && (a = C6671av.m655a().m644a(k, l)) != null) {
            C6523gq.m1712a(this.f25885a, a.f25898a, C6523gq.m1709a(gcVar.m1775a()), true, true, System.currentTimeMillis());
        }
    }

    /* renamed from: c */
    private void m657c(C6469fa faVar) {
        C6671av.C6673b a;
        String g = faVar.m1917g();
        String num = Integer.toString(faVar.m1939a());
        if (!TextUtils.isEmpty(g) && !TextUtils.isEmpty(num) && (a = C6671av.m655a().m644a(num, g)) != null) {
            C6523gq.m1712a(this.f25885a, a.f25898a, faVar.mo1892c(), true, true, System.currentTimeMillis());
        }
    }

    /* renamed from: a */
    public void m662a(C6469fa faVar) {
        if (5 != faVar.m1939a()) {
            m657c(faVar);
        }
        try {
            m659b(faVar);
        } catch (Exception e) {
            AbstractC6188c.m3171a("handle Blob chid = " + faVar.m1939a() + " cmd = " + faVar.m1938a() + " packetid = " + faVar.m1919e() + " failure ", e);
        }
    }

    /* renamed from: a */
    public void m660a(AbstractC6506gc gcVar) {
        if (!"5".equals(gcVar.m1767k())) {
            m658b(gcVar);
        }
        String k = gcVar.m1767k();
        if (TextUtils.isEmpty(k)) {
            k = "1";
            gcVar.m1764l(k);
        }
        if (k.equals("0")) {
            AbstractC6188c.m3173a("Received wrong packet with chid = 0 : " + gcVar.m1775a());
        }
        if (gcVar instanceof C6503ga) {
            C6500fz a = gcVar.mo1750a("kick");
            if (a != null) {
                String l = gcVar.m1765l();
                String a2 = a.m1818a("type");
                String a3 = a.m1818a("reason");
                AbstractC6188c.m3173a("kicked by server, chid=" + k + " res=" + C6671av.C6673b.m629a(l) + " type=" + a2 + " reason=" + a3);
                if ("wait".equals(a2)) {
                    C6671av.C6673b a4 = C6671av.m655a().m644a(k, l);
                    if (a4 != null) {
                        this.f25885a.m865a(a4);
                        a4.m630a(C6671av.EnumC6677c.unbind, 3, 0, a3, a2);
                        return;
                    }
                    return;
                }
                this.f25885a.m861a(k, l, 3, a3, a2);
                C6671av.m655a().m643a(k, l);
                return;
            }
        } else if (gcVar instanceof C6505gb) {
            C6505gb gbVar = (C6505gb) gcVar;
            if ("redir".equals(gbVar.mo1729b())) {
                C6500fz a5 = gbVar.mo1750a("hosts");
                if (a5 != null) {
                    m661a(a5);
                    return;
                }
                return;
            }
        }
        this.f25885a.m856b().m541a(this.f25885a, k, gcVar);
    }

    /* renamed from: b */
    public void m659b(C6469fa faVar) {
        StringBuilder sb;
        String a;
        String str;
        int i;
        int i2;
        C6671av.EnumC6677c cVar;
        String a2 = faVar.m1938a();
        if (faVar.m1939a() != 0) {
            String num = Integer.toString(faVar.m1939a());
            if ("SECMSG".equals(faVar.m1938a())) {
                if (!faVar.m1936a()) {
                    this.f25885a.m856b().m542a(this.f25885a, num, faVar);
                    return;
                }
                sb = new StringBuilder();
                sb.append("Recv SECMSG errCode = ");
                sb.append(faVar.m1925b());
                sb.append(" errStr = ");
                a = faVar.m1922c();
            } else if ("BIND".equals(a2)) {
                C6422du.C6426d a3 = C6422du.C6426d.m2176a(faVar.m1935a());
                String g = faVar.m1917g();
                C6671av.C6673b a4 = C6671av.m655a().m644a(num, g);
                if (a4 != null) {
                    if (a3.mo26326a()) {
                        AbstractC6188c.m3173a("SMACK: channel bind succeeded, chid=" + faVar.m1939a());
                        a4.m630a(C6671av.EnumC6677c.binded, 1, 0, (String) null, (String) null);
                        return;
                    }
                    String a5 = a3.mo26326a();
                    if ("auth".equals(a5)) {
                        if ("invalid-sig".equals(a3.mo26328b())) {
                            AbstractC6188c.m3173a("SMACK: bind error invalid-sig token = " + a4.f25904c + " sec = " + a4.f25909h);
                            C6535gz.m1675a(0, EnumC6464ew.BIND_INVALID_SIG.m1981a(), 1, null, 0);
                        }
                        cVar = C6671av.EnumC6677c.unbind;
                        i2 = 1;
                        i = 5;
                    } else if ("cancel".equals(a5)) {
                        cVar = C6671av.EnumC6677c.unbind;
                        i2 = 1;
                        i = 7;
                    } else {
                        if ("wait".equals(a5)) {
                            this.f25885a.m865a(a4);
                            a4.m630a(C6671av.EnumC6677c.unbind, 1, 7, a3.mo26328b(), a5);
                        }
                        str = "SMACK: channel bind failed, chid=" + num + " reason=" + a3.mo26328b();
                        AbstractC6188c.m3173a(str);
                    }
                    a4.m630a(cVar, i2, i, a3.mo26328b(), a5);
                    C6671av.m655a().m643a(num, g);
                    str = "SMACK: channel bind failed, chid=" + num + " reason=" + a3.mo26328b();
                    AbstractC6188c.m3173a(str);
                }
                return;
            } else if ("KICK".equals(a2)) {
                C6422du.C6429g a6 = C6422du.C6429g.m2138a(faVar.m1935a());
                String g2 = faVar.m1917g();
                String a7 = a6.mo26326a();
                String b = a6.mo26328b();
                AbstractC6188c.m3173a("kicked by server, chid=" + num + " res= " + C6671av.C6673b.m629a(g2) + " type=" + a7 + " reason=" + b);
                if ("wait".equals(a7)) {
                    C6671av.C6673b a8 = C6671av.m655a().m644a(num, g2);
                    if (a8 != null) {
                        this.f25885a.m865a(a8);
                        a8.m630a(C6671av.EnumC6677c.unbind, 3, 0, b, a7);
                        return;
                    }
                    return;
                }
                this.f25885a.m861a(num, g2, 3, b, a7);
                C6671av.m655a().m643a(num, g2);
                return;
            } else {
                return;
            }
        } else if ("PING".equals(a2)) {
            byte[] a9 = faVar.m1935a();
            if (a9 != null && a9.length > 0) {
                C6422du.C6432j a10 = C6422du.C6432j.m2125a(a9);
                if (a10.mo26328b()) {
                    C6693bi.m596a().m593a(a10.mo26326a());
                }
            }
            if (!"com.xiaomi.xmsf".equals(this.f25885a.getPackageName())) {
                this.f25885a.m893a();
            }
            if ("1".equals(faVar.m1919e())) {
                AbstractC6188c.m3173a("received a server ping");
            } else {
                C6535gz.m1670b();
            }
            this.f25885a.m855b();
            return;
        } else if ("SYNC".equals(a2)) {
            if ("CONF".equals(faVar.m1924b())) {
                C6693bi.m596a().m593a(C6422du.C6424b.m2201a(faVar.m1935a()));
                return;
            } else if (TextUtils.equals("U", faVar.m1924b())) {
                C6422du.C6433k a11 = C6422du.C6433k.m2120a(faVar.m1935a());
                C6399db.m2293a(this.f25885a).m2288a(a11.mo26326a(), a11.mo26328b(), new Date(a11.mo26326a()), new Date(a11.mo26328b()), a11.m2117c() * 1024, a11.m2114e());
                C6469fa faVar2 = new C6469fa();
                faVar2.m1934a(0);
                faVar2.m1929a(faVar.m1938a(), "UCA");
                faVar2.m1931a(faVar.m1919e());
                XMPushService xMPushService = this.f25885a;
                xMPushService.m878a(new C6691bg(xMPushService, faVar2));
                return;
            } else if (TextUtils.equals("P", faVar.m1924b())) {
                C6422du.C6431i a12 = C6422du.C6431i.m2128a(faVar.m1935a());
                C6469fa faVar3 = new C6469fa();
                faVar3.m1934a(0);
                faVar3.m1929a(faVar.m1938a(), "PCA");
                faVar3.m1931a(faVar.m1919e());
                C6422du.C6431i iVar = new C6422du.C6431i();
                if (a12.mo26326a()) {
                    iVar.m2129a(a12.mo26326a());
                }
                faVar3.m1926a(iVar.mo26326a(), (String) null);
                XMPushService xMPushService2 = this.f25885a;
                xMPushService2.m878a(new C6691bg(xMPushService2, faVar3));
                sb = new StringBuilder();
                sb.append("ACK msgP: id = ");
                a = faVar.m1919e();
            } else {
                return;
            }
        } else if ("NOTIFY".equals(faVar.m1938a())) {
            C6422du.C6430h a13 = C6422du.C6430h.m2131a(faVar.m1935a());
            sb = new StringBuilder();
            sb.append("notify by server err = ");
            sb.append(a13.m2130c());
            sb.append(" desc = ");
            a = a13.mo26326a();
        } else {
            return;
        }
        sb.append(a);
        str = sb.toString();
        AbstractC6188c.m3173a(str);
    }
}
