package cn.jiguang.p101bg;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p100bf.C1055a;
import cn.jiguang.p102bh.C1093l;
import cn.jiguang.p103bi.C1103f;
import cn.jiguang.p104bj.C1116b;
import cn.jiguang.p106bl.AbstractC1124a;
import cn.jiguang.p116f.C1190h;
import cn.jiguang.p116f.C1191i;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import com.tencent.imsdk.BaseConstants;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.concurrent.Callable;

/* renamed from: cn.jiguang.bg.j */
/* loaded from: classes.dex */
public class C1068j {

    /* renamed from: b */
    private C1069k f5681b;

    /* renamed from: c */
    private C1066h f5682c;

    /* renamed from: f */
    private CallableC1074o f5685f;

    /* renamed from: a */
    private LinkedHashSet<C1065g> f5680a = new LinkedHashSet<>();

    /* renamed from: d */
    private C1075p f5683d = new C1075p(5, 2000, null, "ssn");

    /* renamed from: e */
    private C1064f f5684e = new C1064f();

    public C1068j(C1069k kVar) {
        this.f5681b = kVar;
    }

    /* renamed from: a */
    private void m20170a(LinkedHashSet<C1065g> linkedHashSet) {
        linkedHashSet.removeAll(this.f5680a);
        if (!linkedHashSet.isEmpty()) {
            LinkedHashSet<C1065g> a = C1062e.m20204a(this.f5681b.f5687a, linkedHashSet, 0L);
            C1037c.m20344c("SisConn", "connect: last good sis info" + a);
            Iterator<C1065g> it2 = a.iterator();
            while (it2.hasNext() && !m20172a(it2.next())) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0042  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m20169a(java.util.LinkedHashSet<cn.jiguang.p101bg.C1065g> r12, long r13) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p101bg.C1068j.m20169a(java.util.LinkedHashSet, long):void");
    }

    /* renamed from: a */
    private boolean m20174a() {
        return !m20173a(this.f5681b.f5687a, C1190h.m19400c(this.f5681b.f5687a)) && !C1191i.m19398a(((Long) C1193b.m19325a(this.f5681b.f5687a, C1192a.m19375P())).longValue(), 180000L);
    }

    /* renamed from: a */
    private static boolean m20173a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String str2 = (String) C1193b.m19325a(context, C1192a.m19382I());
        C1037c.m20344c("SisConn", "newType=" + str + " last=" + str2);
        return !str.equalsIgnoreCase(str2);
    }

    /* renamed from: a */
    private boolean m20172a(C1065g gVar) {
        InetAddress[] b;
        C1103f fVar;
        if (this.f5682c.f5675a) {
            fVar = new C1103f(-991, null);
        } else if (this.f5683d.m20142a()) {
            return true;
        } else {
            if (!(gVar == null || !gVar.m20195a() || this.f5680a.contains(gVar) || (b = C1116b.m19873a().m19867b(this.f5681b.f5687a, gVar.f5672a, 3000L, this.f5681b.m20166a())) == null || b.length == 0)) {
                Iterator it2 = C1191i.m19395a(Arrays.asList(b)).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    InetAddress inetAddress = (InetAddress) it2.next();
                    if (!this.f5682c.f5675a) {
                        if (!this.f5683d.m20142a()) {
                            C1065g gVar2 = new C1065g(inetAddress, gVar.f5673b);
                            if (!this.f5680a.contains(gVar2) && this.f5684e.m20199a(gVar2)) {
                                this.f5680a.add(gVar2);
                                C1075p pVar = this.f5683d;
                                pVar.m20138a((Callable<?>) new CallableC1057b(this.f5681b, pVar, this.f5684e, this.f5682c));
                                break;
                            }
                        } else {
                            return true;
                        }
                    } else {
                        fVar = new C1103f(-991, null);
                        break;
                    }
                }
                this.f5680a.add(gVar);
            }
            return false;
        }
        this.f5683d.m20139a(fVar);
        return true;
    }

    /* renamed from: b */
    private void m20168b() {
        C1065g a = C1065g.m20194a((String) C1193b.m19325a(this.f5681b.f5687a, C1192a.m19357c(true)));
        C1037c.m20344c("SisConn", "connect: use last good v4 address=" + a);
        if (!m20172a(a)) {
            C1065g a2 = C1065g.m20194a((String) C1193b.m19325a(this.f5681b.f5687a, C1192a.m19357c(false)));
            C1037c.m20344c("SisConn", "connect: use last good v6 address=" + a2);
            if (!m20172a(a2)) {
                LinkedHashSet<C1065g> c = m20167c();
                if (c != null) {
                    c.removeAll(this.f5680a);
                }
                LinkedList a3 = C1191i.m19395a(c);
                C1037c.m20344c("SisConn", "connect: use defaultConn=" + a3);
                Iterator it2 = a3.iterator();
                while (it2.hasNext()) {
                    if (m20172a((C1065g) it2.next())) {
                        return;
                    }
                }
                LinkedHashSet<C1065g> a4 = C1093l.m20018a().m20015a(C1055a.m20230b(this.f5681b.f5687a), 10000L);
                a3.clear();
                if (a4 != null) {
                    a4.removeAll(this.f5680a);
                    a3 = C1191i.m19395a(a4);
                }
                C1037c.m20344c("SisConn", "connect: use srv address" + a3);
                Iterator it3 = a3.iterator();
                while (it3.hasNext() && !m20172a((C1065g) it3.next())) {
                }
            }
        }
    }

    /* renamed from: c */
    private LinkedHashSet<C1065g> m20167c() {
        InetAddress[] b;
        LinkedList a;
        try {
            String a2 = C1055a.m20233a(this.f5681b.f5687a);
            C1037c.m20344c("SisConn", "load Default Conn, from host=" + a2);
            if (!(TextUtils.isEmpty(a2) || (b = C1116b.m19873a().m19867b(this.f5681b.f5687a, a2, 3000L, this.f5681b.m20166a())) == null || b.length == 0 || (a = C1191i.m19395a(Arrays.asList(b))) == null || a.isEmpty())) {
                String hostAddress = ((InetAddress) a.get(0)).getHostAddress();
                LinkedHashSet<C1065g> linkedHashSet = new LinkedHashSet<>();
                linkedHashSet.add(new C1065g(hostAddress, 7000));
                linkedHashSet.add(new C1065g(hostAddress, (int) BaseConstants.ERR_SDK_COMM_TINYID_EMPTY));
                linkedHashSet.add(new C1065g(hostAddress, (int) BaseConstants.ERR_SDK_COMM_INVALID_IDENTIFIER));
                linkedHashSet.add(new C1065g(hostAddress, (int) BaseConstants.ERR_SDK_COMM_FILE_NOT_FOUND));
                linkedHashSet.add(new C1065g(hostAddress, (int) BaseConstants.ERR_SDK_COMM_FILE_TOO_LARGE));
                linkedHashSet.add(new C1065g(hostAddress, (int) BaseConstants.ERR_SDK_COMM_FILE_SIZE_EMPTY));
                linkedHashSet.add(new C1065g(hostAddress, (int) BaseConstants.ERR_SDK_COMM_FILE_OPEN_FAILED));
                linkedHashSet.add(new C1065g(hostAddress, 7008));
                linkedHashSet.add(new C1065g(hostAddress, 7009));
                return linkedHashSet;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: a */
    public AbstractC1124a m20171a(C1066h hVar) {
        this.f5682c = hVar;
        C1037c.m20344c("SisConn", "start sisAndConnect...");
        this.f5684e = new C1064f();
        long uptimeMillis = SystemClock.uptimeMillis() + 12000;
        LinkedHashSet<C1065g> b = C1065g.m20190b((String) C1193b.m19325a(this.f5681b.f5687a, C1192a.m19378M()));
        boolean z = b != null && !b.isEmpty();
        boolean a = m20174a();
        if (z && a) {
            m20170a(b);
        }
        C1071l a2 = this.f5681b.m20163a(12000L);
        LinkedHashSet<C1065g> linkedHashSet = a2 != null ? a2.f5694a : null;
        if (linkedHashSet != null && !linkedHashSet.isEmpty()) {
            this.f5681b.m20161a(a2.f5700g);
            m20169a(linkedHashSet, uptimeMillis);
        } else if (z && !a) {
            m20170a(b);
        }
        m20168b();
        C1037c.m20344c("SisConn", "wait final result...");
        Object a3 = this.f5683d.m20141a(JConstants.MIN);
        this.f5683d.m20137a(false);
        if (a3 instanceof AbstractC1124a) {
            C1037c.m20344c("SisConn", "connect succeed");
            return (AbstractC1124a) a3;
        } else if (a3 instanceof Exception) {
            C1037c.m20344c("SisConn", "all sis and connect failed, e:" + a3);
            throw ((Exception) a3);
        } else {
            C1037c.m20337g("SisConn", "all sis and connect failed:" + a3);
            throw new C1103f(1, null);
        }
    }
}
