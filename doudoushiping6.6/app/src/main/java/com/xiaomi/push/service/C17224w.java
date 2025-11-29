package com.xiaomi.push.service;

import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC16959fj;
import com.xiaomi.push.C16834bu;
import com.xiaomi.push.C16838by;
import com.xiaomi.push.C16852ch;
import com.xiaomi.push.C16876da;
import com.xiaomi.push.C16920ee;
import com.xiaomi.push.C16938eq;
import com.xiaomi.push.C16955fg;
import com.xiaomi.push.C16956fh;
import com.xiaomi.push.C16958fi;
import com.xiaomi.push.C16974fx;
import com.xiaomi.push.C16991gh;
import com.xiaomi.push.EnumC16944ew;
import com.xiaomi.push.service.C17145av;
import java.util.Date;

/* renamed from: com.xiaomi.push.service.w */
/* loaded from: classes5.dex */
public class C17224w {

    /* renamed from: a */
    private XMPushService f54817a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17224w(XMPushService xMPushService) {
        this.f54817a = xMPushService;
    }

    /* renamed from: a */
    private void m19082a(C16955fg fgVar) {
        String c = fgVar.m20559c();
        if (!TextUtils.isEmpty(c)) {
            String[] split = c.split(C2794j.f5764b);
            C16834bu a = C16838by.m21236a().m21230a(C16938eq.m20642a(), false);
            if (a != null && split.length > 0) {
                a.m21257a(split);
                this.f54817a.m19583a(20, (Exception) null);
                this.f54817a.m19561a(true);
            }
        }
    }

    /* renamed from: b */
    private void m19079b(AbstractC16959fj fjVar) {
        C17145av.C17147b b;
        String m = fjVar.m20524m();
        String l = fjVar.m20526l();
        if (!TextUtils.isEmpty(m) && !TextUtils.isEmpty(l) && (b = C17145av.m19409a().m19400b(l, m)) != null) {
            C16974fx.m20475a(this.f54817a, b.f54616a, C16974fx.m20468b(fjVar.mo20429c()), true, true, System.currentTimeMillis());
        }
    }

    /* renamed from: c */
    private void m19078c(C16920ee eeVar) {
        C17145av.C17147b b;
        String j = eeVar.m20707j();
        String num = Integer.toString(eeVar.m20716c());
        if (!TextUtils.isEmpty(j) && !TextUtils.isEmpty(num) && (b = C17145av.m19409a().m19400b(num, j)) != null) {
            C16974fx.m20475a(this.f54817a, b.f54616a, eeVar.mo20680l(), true, true, System.currentTimeMillis());
        }
    }

    /* renamed from: a */
    public void m19083a(C16920ee eeVar) {
        if (5 != eeVar.m20716c()) {
            m19078c(eeVar);
        }
        try {
            m19080b(eeVar);
        } catch (Exception e) {
            AbstractC16662c.m22021a("handle Blob chid = " + eeVar.m20716c() + " cmd = " + eeVar.m20727a() + " packetid = " + eeVar.m20709h() + " failure ", e);
        }
    }

    /* renamed from: a */
    public void m19081a(AbstractC16959fj fjVar) {
        if (!"5".equals(fjVar.m20526l())) {
            m19079b(fjVar);
        }
        String l = fjVar.m20526l();
        if (TextUtils.isEmpty(l)) {
            l = "1";
            fjVar.m20525l(l);
        }
        if (l.equals("0")) {
            AbstractC16662c.m22023a("Received wrong packet with chid = 0 : " + fjVar.mo20429c());
        }
        if (fjVar instanceof C16956fh) {
            C16955fg p = fjVar.m20517p("kick");
            if (p != null) {
                String m = fjVar.m20524m();
                String a = p.m20564a("type");
                String a2 = p.m20564a("reason");
                AbstractC16662c.m22023a("kicked by server, chid=" + l + " res=" + C17145av.C17147b.m19384a(m) + " type=" + a + " reason=" + a2);
                if ("wait".equals(a)) {
                    C17145av.C17147b b = C17145av.m19409a().m19400b(l, m);
                    if (b != null) {
                        this.f54817a.m19566a(b);
                        b.m19385a(C17145av.EnumC17151c.unbind, 3, 0, a2, a);
                        return;
                    }
                    return;
                }
                this.f54817a.m19563a(l, m, 3, a2, a);
                C17145av.m19409a().m19403a(l, m);
                return;
            }
        } else if (fjVar instanceof C16958fi) {
            C16958fi fiVar = (C16958fi) fjVar;
            if ("redir".equals(fiVar.m20552a())) {
                C16955fg p2 = fiVar.m20517p("hosts");
                if (p2 != null) {
                    m19082a(p2);
                    return;
                }
                return;
            }
        }
        this.f54817a.m19542e().m19357a(this.f54817a, l, fjVar);
    }

    /* renamed from: b */
    public void m19080b(C16920ee eeVar) {
        StringBuilder sb;
        String c;
        String str;
        int i;
        int i2;
        C17145av.EnumC17151c cVar;
        String a = eeVar.m20727a();
        if (eeVar.m20716c() != 0) {
            String num = Integer.toString(eeVar.m20716c());
            if ("SECMSG".equals(eeVar.m20727a())) {
                if (!eeVar.m20714d()) {
                    this.f54817a.m19542e().m19358a(this.f54817a, num, eeVar);
                    return;
                }
                sb = new StringBuilder();
                sb.append("Recv SECMSG errCode = ");
                sb.append(eeVar.m20712e());
                sb.append(" errStr = ");
                c = eeVar.m20711f();
            } else if ("BIND".equals(a)) {
                C16876da.C16880d a2 = C16876da.C16880d.m20976a(eeVar.m20706k());
                String j = eeVar.m20707j();
                C17145av.C17147b b = C17145av.m19409a().m19400b(num, j);
                if (b != null) {
                    if (a2.m20980a()) {
                        AbstractC16662c.m22023a("SMACK: channel bind succeeded, chid=" + eeVar.m20716c());
                        b.m19385a(C17145av.EnumC17151c.binded, 1, 0, (String) null, (String) null);
                        return;
                    }
                    String c2 = a2.m20973c();
                    if ("auth".equals(c2)) {
                        if ("invalid-sig".equals(a2.m20970e())) {
                            AbstractC16662c.m22023a("SMACK: bind error invalid-sig token = " + b.f54618c + " sec = " + b.f54624i);
                            C16991gh.m20413a(0, EnumC16944ew.BIND_INVALID_SIG.m20630a(), 1, null, 0);
                        }
                        cVar = C17145av.EnumC17151c.unbind;
                        i2 = 1;
                        i = 5;
                    } else if (C16398a.f51289W.equals(c2)) {
                        cVar = C17145av.EnumC17151c.unbind;
                        i2 = 1;
                        i = 7;
                    } else {
                        if ("wait".equals(c2)) {
                            this.f54817a.m19566a(b);
                            b.m19385a(C17145av.EnumC17151c.unbind, 1, 7, a2.m20970e(), c2);
                        }
                        str = "SMACK: channel bind failed, chid=" + num + " reason=" + a2.m20970e();
                        AbstractC16662c.m22023a(str);
                    }
                    b.m19385a(cVar, i2, i, a2.m20970e(), c2);
                    C17145av.m19409a().m19403a(num, j);
                    str = "SMACK: channel bind failed, chid=" + num + " reason=" + a2.m20970e();
                    AbstractC16662c.m22023a(str);
                }
                return;
            } else if ("KICK".equals(a)) {
                C16876da.C16883g a3 = C16876da.C16883g.m20921a(eeVar.m20706k());
                String j2 = eeVar.m20707j();
                String a4 = a3.m20924a();
                String c3 = a3.m20918c();
                AbstractC16662c.m22023a("kicked by server, chid=" + num + " res= " + C17145av.C17147b.m19384a(j2) + " type=" + a4 + " reason=" + c3);
                if ("wait".equals(a4)) {
                    C17145av.C17147b b2 = C17145av.m19409a().m19400b(num, j2);
                    if (b2 != null) {
                        this.f54817a.m19566a(b2);
                        b2.m19385a(C17145av.EnumC17151c.unbind, 3, 0, c3, a4);
                        return;
                    }
                    return;
                }
                this.f54817a.m19563a(num, j2, 3, c3, a4);
                C17145av.m19409a().m19403a(num, j2);
                return;
            } else {
                return;
            }
        } else if ("PING".equals(a)) {
            byte[] k = eeVar.m20706k();
            if (k != null && k.length > 0) {
                C16876da.C16886j a5 = C16876da.C16886j.m20896a(k);
                if (a5.m20894c()) {
                    C17132ak.m19452a().m19451a(a5.m20893d());
                }
            }
            if (!"com.xiaomi.xmsf".equals(this.f54817a.getPackageName())) {
                this.f54817a.m19585a();
            }
            if ("1".equals(eeVar.m20709h())) {
                AbstractC16662c.m22023a("received a server ping");
            } else {
                C16991gh.m20408b();
            }
            this.f54817a.m19534i();
            return;
        } else if ("SYNC".equals(a)) {
            if ("CONF".equals(eeVar.m20719b())) {
                C17132ak.m19452a().m19451a(C16876da.C16878b.m21009a(eeVar.m20706k()));
                return;
            } else if (TextUtils.equals("U", eeVar.m20719b())) {
                C16876da.C16887k a6 = C16876da.C16887k.m20886a(eeVar.m20706k());
                C16852ch.m21128a(this.f54817a).m21125a(a6.m20892a(), a6.m20882c(), new Date(a6.m20880e()), new Date(a6.m20878g()), a6.m20874m() * 1024, a6.m20876i());
                C16920ee eeVar2 = new C16920ee();
                eeVar2.m20726a(0);
                eeVar2.m20722a(eeVar.m20727a(), "UCA");
                eeVar2.m20723a(eeVar.m20709h());
                XMPushService xMPushService = this.f54817a;
                xMPushService.m19573a(new C17130ai(xMPushService, eeVar2));
                return;
            } else if (TextUtils.equals("P", eeVar.m20719b())) {
                C16876da.C16885i a7 = C16876da.C16885i.m20902a(eeVar.m20706k());
                C16920ee eeVar3 = new C16920ee();
                eeVar3.m20726a(0);
                eeVar3.m20722a(eeVar.m20727a(), "PCA");
                eeVar3.m20723a(eeVar.m20709h());
                C16876da.C16885i iVar = new C16876da.C16885i();
                if (a7.m20901b()) {
                    iVar.m20904a(a7.m20905a());
                }
                eeVar3.m20720a(iVar.m20841z(), (String) null);
                XMPushService xMPushService2 = this.f54817a;
                xMPushService2.m19573a(new C17130ai(xMPushService2, eeVar3));
                sb = new StringBuilder();
                sb.append("ACK msgP: id = ");
                c = eeVar.m20709h();
            } else {
                return;
            }
        } else if ("NOTIFY".equals(eeVar.m20727a())) {
            C16876da.C16884h a8 = C16876da.C16884h.m20909a(eeVar.m20706k());
            sb = new StringBuilder();
            sb.append("notify by server err = ");
            sb.append(a8.m20913a());
            sb.append(" desc = ");
            c = a8.m20907c();
        } else {
            return;
        }
        sb.append(c);
        str = sb.toString();
        AbstractC16662c.m22023a(str);
    }
}
