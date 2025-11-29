package cn.jiguang.p101bg;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p100bf.C1055a;
import cn.jiguang.p103bi.C1103f;
import cn.jiguang.p113d.C1171b;
import cn.jiguang.p116f.C1190h;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.Set;
import java.util.concurrent.Callable;

/* renamed from: cn.jiguang.bg.o */
/* loaded from: classes.dex */
public class CallableC1074o implements Callable<C1071l> {

    /* renamed from: a */
    private final C1069k f5723a;

    /* renamed from: b */
    private final C1075p f5724b;

    /* renamed from: c */
    private final C1064f f5725c;

    /* renamed from: d */
    private Set<String> f5726d;

    /* renamed from: e */
    private C1065g f5727e;

    public CallableC1074o(C1069k kVar, C1065g gVar, Set<String> set) {
        this.f5723a = kVar;
        this.f5724b = null;
        this.f5725c = null;
        this.f5727e = gVar;
        this.f5726d = set;
    }

    public CallableC1074o(C1069k kVar, C1075p pVar, C1064f fVar) {
        this.f5723a = kVar;
        this.f5724b = pVar;
        this.f5725c = fVar;
    }

    /* renamed from: a */
    private static void m20145a(Context context, C1071l lVar) {
        if (lVar != null && !lVar.m20154a()) {
            String a = C1065g.m20191a(lVar.f5694a);
            String a2 = C1065g.m20191a(lVar.f5695b);
            String c = C1190h.m19400c(context);
            C1037c.m20344c("SisTask", "updateSisInfo ips=" + a + " sslIps=" + a2 + " net=" + c);
            C1192a[] aVarArr = new C1192a[8];
            aVarArr[0] = C1192a.m19378M().m19365a((C1192a<String>) a);
            aVarArr[1] = C1192a.m19377N().m19365a((C1192a<String>) a2);
            aVarArr[2] = C1192a.m19354d(false).m19365a((C1192a<String>) C1065g.m20191a(lVar.f5696c));
            aVarArr[3] = C1192a.m19354d(true).m19365a((C1192a<String>) C1065g.m20191a(lVar.f5697d));
            aVarArr[4] = C1192a.m19373R().m19365a((C1192a<String>) C1065g.m20191a(lVar.f5698e));
            aVarArr[5] = C1192a.m19370U().m19365a((C1192a<String>) (lVar.f5699f != null ? lVar.f5699f.toString() : null));
            aVarArr[6] = C1192a.m19376O().m19365a((C1192a<Boolean>) Boolean.valueOf(lVar.f5701h));
            aVarArr[7] = C1192a.m19375P().m19365a((C1192a<Long>) Long.valueOf(SystemClock.elapsedRealtime()));
            C1193b.m19321a(context, aVarArr);
            C1193b.m19321a(context, C1192a.m19382I().m19365a((C1192a<String>) c));
        }
    }

    /* renamed from: a */
    private Object[] m20143a(DatagramSocket datagramSocket, InetAddress inetAddress, int i) {
        Object[] objArr = new Object[2];
        objArr[1] = 0;
        try {
            byte[] a = this.f5723a.m20157a(this.f5726d);
            DatagramPacket datagramPacket = new DatagramPacket(a, a.length, inetAddress, i);
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                byte[] a2 = C1058c.m20217a(datagramSocket, datagramPacket);
                objArr[1] = Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis);
                try {
                    C1071l lVar = new C1071l(new String(C1058c.m20216a(a2)));
                    if (lVar.m20154a()) {
                        objArr[0] = 6;
                        return objArr;
                    }
                    m20145a(this.f5723a.f5687a, lVar);
                    lVar.f5700g = new C1065g(inetAddress, i);
                    objArr[0] = lVar;
                    return objArr;
                } catch (C1103f e) {
                    objArr[0] = Integer.valueOf(e.m19971a());
                    return objArr;
                }
            } catch (Exception unused) {
                objArr[0] = 3;
                objArr[1] = Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis);
                return objArr;
            }
        } catch (C1103f e2) {
            objArr[0] = Integer.valueOf(e2.m19971a());
            return objArr;
        }
    }

    /* renamed from: a */
    public C1071l call() {
        try {
            if (this.f5725c == null) {
                return m20144a(this.f5727e);
            }
            return m20144a(this.f5725c.m20200a(this.f5723a.m20155b()));
        } catch (Throwable th) {
            C1037c.m20337g("SisTask", "run e:" + th);
            return null;
        }
    }

    /* renamed from: a */
    public C1071l m20144a(C1065g gVar) {
        DatagramSocket datagramSocket;
        Throwable th;
        Object[] a;
        if (gVar == null || gVar.f5674c == null) {
            return null;
        }
        try {
            datagramSocket = new DatagramSocket();
        } catch (Throwable th2) {
            th = th2;
            datagramSocket = null;
        }
        try {
            if (!TextUtils.isEmpty(C1055a.f5643a)) {
                gVar.f5674c = InetAddress.getByName(C1055a.f5643a);
            }
            if (C1055a.f5644b > 0) {
                gVar.f5673b = C1055a.f5644b;
            }
            C1037c.m20344c("SisTask", "send sis:" + gVar.f5674c + " port:" + gVar.f5673b);
            a = m20143a(datagramSocket, gVar.f5674c, gVar.f5673b);
        } catch (Throwable th3) {
            th = th3;
            try {
                C1037c.m20337g("SisTask", "sis e:" + th);
            } finally {
                if (datagramSocket != null) {
                    try {
                        datagramSocket.close();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (a[0] instanceof C1071l) {
            boolean z = gVar.f5674c instanceof Inet4Address;
            this.f5723a.m20156a(z);
            C1193b.m19321a(this.f5723a.f5687a, C1192a.m19360b(z).m19365a((C1192a<String>) gVar.toString()));
            if (this.f5724b != null) {
                this.f5724b.m20139a(a[0]);
            }
            C1071l lVar = (C1071l) a[0];
            try {
                datagramSocket.close();
            } catch (Throwable unused2) {
            }
            return lVar;
        }
        int intValue = ((Integer) a[0]).intValue();
        long longValue = ((Long) a[1]).longValue();
        C1037c.m20337g("SisTask", "sis failed(" + intValue + "):" + gVar.f5674c + " port:" + gVar.f5673b);
        this.f5723a.m20164a(1, gVar.f5674c.getHostAddress(), gVar.f5673b, C1171b.m19577b(this.f5723a.f5687a), longValue, intValue);
        try {
        } catch (Throwable unused3) {
            return null;
        }
    }
}
