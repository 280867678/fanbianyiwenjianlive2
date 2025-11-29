package com.xiaomi.p449b.p451b;

import android.content.Context;
import com.p416ut.device.AidConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.p449b.p450a.C6190a;
import com.xiaomi.p449b.p450a.C6192b;
import com.xiaomi.p449b.p450a.C6193c;
import com.xiaomi.p449b.p450a.C6194d;
import com.xiaomi.p449b.p452c.AbstractC6206a;
import com.xiaomi.p449b.p452c.AbstractC6207b;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6347bm;
import com.xiaomi.push.C6348bn;
import com.xiaomi.push.C6349bo;
import com.xiaomi.push.C6351bq;
import com.xiaomi.push.C6354bt;
import com.xiaomi.push.C6613l;
import com.xiaomi.push.RunnableC6350bp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.xiaomi.b.b.b */
/* loaded from: classes2.dex */
public class C6197b {

    /* renamed from: a */
    private static final int f23772a;

    /* renamed from: b */
    private static volatile C6197b f23773b;

    /* renamed from: c */
    private ExecutorService f23774c = Executors.newSingleThreadExecutor();

    /* renamed from: d */
    private HashMap<String, HashMap<String, C6194d>> f23775d = new HashMap<>();

    /* renamed from: e */
    private HashMap<String, ArrayList<C6194d>> f23776e = new HashMap<>();

    /* renamed from: f */
    private Context f23777f;

    /* renamed from: g */
    private C6190a f23778g;

    /* renamed from: h */
    private String f23779h;

    /* renamed from: i */
    private AbstractC6206a f23780i;

    /* renamed from: j */
    private AbstractC6207b f23781j;

    static {
        f23772a = C6613l.m935a() ? 30 : 10;
    }

    private C6197b(Context context) {
        this.f23777f = context;
    }

    /* renamed from: a */
    public static C6197b m3125a(Context context) {
        if (f23773b == null) {
            synchronized (C6197b.class) {
                if (f23773b == null) {
                    f23773b = new C6197b(context);
                }
            }
        }
        return f23773b;
    }

    /* renamed from: a */
    private void m3118a(C6302ai.AbstractRunnableC6303a aVar, int i) {
        C6302ai.m2687a(this.f23777f).m2674b(aVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3114b(C6192b bVar) {
        AbstractC6206a aVar = this.f23780i;
        if (aVar != null) {
            aVar.mo3087a(bVar);
            if (m3104g() >= 10) {
                m3107e();
                C6302ai.m2687a(this.f23777f).m2675a("100888");
                return;
            }
            m3118a(new C6200e(this), f23772a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3113b(C6193c cVar) {
        AbstractC6207b bVar = this.f23781j;
        if (bVar != null) {
            bVar.mo3087a(cVar);
            if (m3103h() >= 10) {
                m3105f();
                C6302ai.m2687a(this.f23777f).m2675a("100889");
                return;
            }
            m3118a(new C6202g(this), f23772a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m3107e() {
        try {
            this.f23780i.mo3086b();
        } catch (Exception e) {
            AbstractC6188c.m3163d("we: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m3105f() {
        try {
            this.f23781j.mo3086b();
        } catch (Exception e) {
            AbstractC6188c.m3163d("wp: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public int m3104g() {
        HashMap<String, ArrayList<C6194d>> hashMap = this.f23776e;
        if (hashMap == null) {
            return 0;
        }
        int i = 0;
        for (String str : hashMap.keySet()) {
            ArrayList<C6194d> arrayList = this.f23776e.get(str);
            i += arrayList != null ? arrayList.size() : 0;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public int m3103h() {
        HashMap<String, HashMap<String, C6194d>> hashMap = this.f23775d;
        int i = 0;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                HashMap<String, C6194d> hashMap2 = this.f23775d.get(str);
                if (hashMap2 != null) {
                    for (String str2 : hashMap2.keySet()) {
                        C6194d dVar = hashMap2.get(str2);
                        if (dVar instanceof C6193c) {
                            i = (int) (i + ((C6193c) dVar).f23763b);
                        }
                    }
                }
            }
        }
        return i;
    }

    /* renamed from: i */
    private void m3102i() {
        if (m3125a(this.f23777f).m3127a().m3156c()) {
            C6348bn bnVar = new C6348bn(this.f23777f);
            int f = (int) m3125a(this.f23777f).m3127a().m3153f();
            int i = 1800;
            if (f >= 1800) {
                i = f;
            }
            if (System.currentTimeMillis() - C6354bt.m2496a(this.f23777f).m2495a("sp_client_report_status", "event_last_upload_time", 0L) > i * AidConstants.EVENT_REQUEST_STARTED) {
                C6302ai.m2687a(this.f23777f).m2677a(new RunnableC6204i(this, bnVar), 10);
            }
            synchronized (C6197b.class) {
                if (!C6302ai.m2687a(this.f23777f).m2684a((C6302ai.AbstractRunnableC6303a) bnVar, i)) {
                    C6302ai.m2687a(this.f23777f).m2675a("100886");
                    C6302ai.m2687a(this.f23777f).m2684a((C6302ai.AbstractRunnableC6303a) bnVar, i);
                }
            }
        }
    }

    /* renamed from: j */
    private void m3101j() {
        if (m3125a(this.f23777f).m3127a().m3155d()) {
            C6349bo boVar = new C6349bo(this.f23777f);
            int g = (int) m3125a(this.f23777f).m3127a().m3152g();
            int i = 1800;
            if (g >= 1800) {
                i = g;
            }
            if (System.currentTimeMillis() - C6354bt.m2496a(this.f23777f).m2495a("sp_client_report_status", "perf_last_upload_time", 0L) > i * AidConstants.EVENT_REQUEST_STARTED) {
                C6302ai.m2687a(this.f23777f).m2677a(new RunnableC6205j(this, boVar), 15);
            }
            synchronized (C6197b.class) {
                if (!C6302ai.m2687a(this.f23777f).m2684a((C6302ai.AbstractRunnableC6303a) boVar, i)) {
                    C6302ai.m2687a(this.f23777f).m2675a("100887");
                    C6302ai.m2687a(this.f23777f).m2684a((C6302ai.AbstractRunnableC6303a) boVar, i);
                }
            }
        }
    }

    /* renamed from: a */
    public synchronized C6190a m3127a() {
        if (this.f23778g == null) {
            this.f23778g = C6190a.m3158a(this.f23777f);
        }
        return this.f23778g;
    }

    /* renamed from: a */
    public C6192b m3126a(int i, String str) {
        C6192b bVar = new C6192b();
        bVar.f23761d = str;
        bVar.f23760c = System.currentTimeMillis();
        bVar.f23759b = i;
        bVar.f23758a = C6347bm.m2522a(6);
        bVar.f23769e = AidConstants.EVENT_REQUEST_STARTED;
        bVar.f23771g = 1001;
        bVar.f23770f = "E100004";
        bVar.m3134a(this.f23777f.getPackageName());
        bVar.m3132b(this.f23779h);
        return bVar;
    }

    /* renamed from: a */
    public void m3124a(C6190a aVar, AbstractC6206a aVar2, AbstractC6207b bVar) {
        this.f23778g = aVar;
        this.f23780i = aVar2;
        this.f23781j = bVar;
        this.f23780i.setEventMap(this.f23776e);
        this.f23781j.setPerfMap(this.f23775d);
    }

    /* renamed from: a */
    public void m3123a(C6192b bVar) {
        if (m3127a().m3156c()) {
            this.f23774c.execute(new RunnableC6198c(this, bVar));
        }
    }

    /* renamed from: a */
    public void m3122a(C6193c cVar) {
        if (m3127a().m3155d()) {
            this.f23774c.execute(new RunnableC6199d(this, cVar));
        }
    }

    /* renamed from: a */
    public void m3117a(String str) {
        this.f23779h = str;
    }

    /* renamed from: a */
    public void m3116a(boolean z, boolean z2, long j, long j2) {
        C6190a aVar = this.f23778g;
        if (aVar == null) {
            return;
        }
        if (z != aVar.m3156c() || z2 != this.f23778g.m3155d() || j != this.f23778g.m3153f() || j2 != this.f23778g.m3152g()) {
            long f = this.f23778g.m3153f();
            long g = this.f23778g.m3152g();
            C6190a a = C6190a.m3159a().m3148a(C6351bq.m2504a(this.f23777f)).m3147a(this.f23778g.m3157b()).m3144b(z).m3146b(j).m3141c(z2).m3143c(j2).m3150a(this.f23777f);
            this.f23778g = a;
            if (!this.f23778g.m3156c()) {
                C6302ai.m2687a(this.f23777f).m2675a("100886");
            } else if (f != a.m3153f()) {
                AbstractC6188c.m3165c(this.f23777f.getPackageName() + "reset event job " + a.m3153f());
                m3102i();
            }
            if (!this.f23778g.m3155d()) {
                C6302ai.m2687a(this.f23777f).m2675a("100887");
            } else if (g != a.m3152g()) {
                AbstractC6188c.m3165c(this.f23777f.getPackageName() + "reset perf job " + a.m3152g());
                m3101j();
            }
        }
    }

    /* renamed from: b */
    public void m3115b() {
        m3125a(this.f23777f).m3102i();
        m3125a(this.f23777f).m3101j();
    }

    /* renamed from: c */
    public void m3111c() {
        if (m3127a().m3156c()) {
            RunnableC6350bp bpVar = new RunnableC6350bp();
            bpVar.m2507a(this.f23777f);
            bpVar.m2506a(this.f23780i);
            this.f23774c.execute(bpVar);
        }
    }

    /* renamed from: d */
    public void m3109d() {
        if (m3127a().m3155d()) {
            RunnableC6350bp bpVar = new RunnableC6350bp();
            bpVar.m2506a(this.f23781j);
            bpVar.m2507a(this.f23777f);
            this.f23774c.execute(bpVar);
        }
    }
}
