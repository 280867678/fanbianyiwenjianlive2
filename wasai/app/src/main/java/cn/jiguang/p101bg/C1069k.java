package cn.jiguang.p101bg;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p099be.C1054b;
import cn.jiguang.p103bi.C1102e;
import cn.jiguang.p103bi.C1103f;
import cn.jiguang.p104bj.C1118c;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1190h;
import cn.jiguang.p116f.C1191i;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

/* renamed from: cn.jiguang.bg.k */
/* loaded from: classes.dex */
public class C1069k {

    /* renamed from: c */
    private static C1069k f5686c;

    /* renamed from: a */
    Context f5687a;

    /* renamed from: b */
    public final LinkedList<C1072m> f5688b;

    /* renamed from: d */
    private int f5689d = 0;

    /* renamed from: e */
    private byte[] f5690e;

    /* renamed from: f */
    private int f5691f;

    public C1069k(Context context) {
        this.f5687a = context;
        this.f5688b = C1072m.m20150a((String) C1193b.m19325a(context, C1192a.m19381J()));
    }

    /* renamed from: a */
    public static C1069k m20162a(Context context) {
        if (f5686c == null) {
            synchronized (C1069k.class) {
                if (f5686c == null) {
                    f5686c = new C1069k(context);
                }
            }
        }
        return f5686c;
    }

    /* renamed from: a */
    private C1073n m20165a(int i) {
        String e = C1170a.m19588e(this.f5687a);
        long f = C1170a.m19587f(this.f5687a);
        String b = C1190h.m19401b(this.f5687a);
        long currentTimeMillis = System.currentTimeMillis();
        Object a = C1102e.m19972a(this.f5687a, "get_loc_info", null);
        double d = 200.0d;
        if (a instanceof Bundle) {
            try {
                Bundle bundle = (Bundle) a;
                d = bundle.getDouble("lat");
                try {
                    d = bundle.getDouble("lot");
                    currentTimeMillis = bundle.getLong("time");
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                d = 200.0d;
            }
        } else {
            currentTimeMillis = currentTimeMillis;
            d = 200.0d;
        }
        return new C1073n(i, e, C0909a.f5192b, f, b, d, d, currentTimeMillis);
    }

    /* renamed from: a */
    private synchronized void m20159a(C1072m mVar) {
        this.f5688b.add(mVar);
        C1037c.m20344c("SisConnContext", "addSisReportInfo:" + mVar.m20152a().toString());
        while (this.f5688b.size() > 30) {
            this.f5688b.removeFirst();
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C1072m> it2 = this.f5688b.iterator();
        while (it2.hasNext()) {
            jSONArray.put(it2.next().m20152a());
        }
        C1193b.m19321a(this.f5687a, C1192a.m19381J().m19365a((C1192a<String>) jSONArray.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m20158a(InetAddress inetAddress, int i, DatagramSocket datagramSocket, byte[] bArr) {
        try {
            return C1191i.m19391c(C1058c.m20216a(C1058c.m20217a(datagramSocket, new DatagramPacket(bArr, bArr.length, inetAddress, i)))) == 0;
        } catch (Throwable th) {
            C1037c.m20335i("SisConnContext", "report failed : " + th);
            return false;
        }
    }

    /* renamed from: a */
    public C1071l m20163a(long j) {
        FutureTask futureTask = new FutureTask(new CallableC1067i(this));
        this.f5689d = 0;
        C1054b.m20235d(futureTask, new int[0]);
        if (j < 10) {
            j = 10;
        }
        try {
            return (C1071l) futureTask.get(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m20164a(int i, String str, int i2, long j, long j2, int i3) {
        if (C1065g.m20193a(str, i2)) {
            C1072m mVar = new C1072m();
            mVar.f5702a = C1170a.m19588e(this.f5687a);
            mVar.f5703b = i;
            mVar.f5704c = new C1065g(str, i2);
            mVar.f5706e = j;
            mVar.f5707f = j2;
            mVar.f5712k = i3;
            mVar.f5708g = C1190h.m19405a(this.f5687a);
            mVar.f5705d = C1170a.m19587f(this.f5687a);
            mVar.f5709h = 200.0d;
            mVar.f5710i = 200.0d;
            mVar.f5711j = System.currentTimeMillis();
            Object a = C1102e.m19972a(this.f5687a, "get_loc_info", null);
            if (a instanceof Bundle) {
                try {
                    Bundle bundle = (Bundle) a;
                    mVar.f5709h = bundle.getDouble("lat");
                    mVar.f5710i = bundle.getDouble("lot");
                    mVar.f5711j = bundle.getLong("time");
                } catch (Throwable unused) {
                }
            }
            m20159a(mVar);
        }
    }

    /* renamed from: a */
    public void m20161a(final C1065g gVar) {
        if (((Boolean) C1193b.m19325a(this.f5687a, C1192a.m19376O())).booleanValue()) {
            if (C1191i.m19398a(((Long) C1193b.m19325a(this.f5687a, C1192a.m19374Q())).longValue(), JConstants.HOUR)) {
                C1054b.m20239b(new AbstractRunnableC1142b("SisConnContext#asyncSisReportIfNeed") { // from class: cn.jiguang.bg.k.1
                    @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                    /* renamed from: a */
                    public void mo19294a() {
                        DatagramSocket datagramSocket;
                        Throwable th;
                        String str;
                        StringBuilder sb;
                        try {
                            datagramSocket = new DatagramSocket();
                            try {
                                String str2 = (String) C1193b.m19325a(C1069k.this.f5687a, C1192a.m19381J());
                                if (TextUtils.isEmpty(str2)) {
                                    C1037c.m20344c("SisConnContext", "reportInfo is Empty, quit report");
                                    try {
                                        datagramSocket.close();
                                    } catch (Throwable th2) {
                                        C1037c.m20337g("SisConnContext", "sisReport ,close udpsocket error:" + th2.getMessage());
                                    }
                                } else {
                                    byte[] a = C1058c.m20218a("DG", str2);
                                    C1037c.m20344c("SisConnContext", "sis report data(" + a.length + ") at " + gVar.f5674c + ":" + gVar.f5673b);
                                    if (C1069k.this.m20158a(gVar.f5674c, gVar.f5673b, datagramSocket, a)) {
                                        C1037c.m20344c("SisConnContext", "report succeed : " + str2);
                                        C1193b.m19321a(C1069k.this.f5687a, C1192a.m19374Q().m19365a((C1192a<Long>) Long.valueOf(SystemClock.elapsedRealtime())));
                                        C1193b.m19321a(C1069k.this.f5687a, C1192a.m19381J().m19365a((C1192a<String>) null));
                                    } else {
                                        C1037c.m20337g("SisConnContext", "report failed" + str2);
                                    }
                                    try {
                                        datagramSocket.close();
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str = "SisConnContext";
                                        sb = new StringBuilder();
                                        sb.append("sisReport ,close udpsocket error:");
                                        sb.append(th.getMessage());
                                        C1037c.m20337g(str, sb.toString());
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    C1037c.m20337g("SisConnContext", "sisReport failed, error:" + th);
                                    if (datagramSocket != null) {
                                        try {
                                            datagramSocket.close();
                                        } catch (Throwable th5) {
                                            th = th5;
                                            str = "SisConnContext";
                                            sb = new StringBuilder();
                                            sb.append("sisReport ,close udpsocket error:");
                                            sb.append(th.getMessage());
                                            C1037c.m20337g(str, sb.toString());
                                        }
                                    }
                                } catch (Throwable th6) {
                                    if (datagramSocket != null) {
                                        try {
                                            datagramSocket.close();
                                        } catch (Throwable th7) {
                                            C1037c.m20337g("SisConnContext", "sisReport ,close udpsocket error:" + th7.getMessage());
                                        }
                                    }
                                    throw th6;
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            datagramSocket = null;
                        }
                    }
                }, new int[0]);
            } else {
                C1037c.m20344c("SisConnContext", "sis report: not yet");
            }
        }
    }

    /* renamed from: a */
    public void m20156a(boolean z) {
        this.f5689d = (z ? 1 : 2) | this.f5689d;
        C1118c.m19865a().m19862a(this.f5687a, this.f5689d);
    }

    /* renamed from: a */
    public boolean m20166a() {
        return false;
    }

    /* renamed from: a */
    public byte[] m20157a(Set<String> set) {
        int a = C1190h.m19405a(this.f5687a);
        if (this.f5690e == null || a != this.f5691f) {
            this.f5691f = a;
            try {
                this.f5690e = C1058c.m20218a("UG", m20165a(a).m20147a(set).toString());
            } catch (Exception e) {
                throw new C1103f(2, "Failed to package data - " + e);
            }
        }
        return this.f5690e;
    }

    /* renamed from: b */
    public int m20155b() {
        if (this.f5689d == 0) {
            this.f5689d = C1118c.m19865a().m19863a(this.f5687a);
        }
        int b = C1118c.m19865a().m19859b(this.f5689d);
        C1037c.m20344c("SisConnContext", "ipvsupport=" + this.f5689d + ", prefer=" + b);
        return b;
    }
}
