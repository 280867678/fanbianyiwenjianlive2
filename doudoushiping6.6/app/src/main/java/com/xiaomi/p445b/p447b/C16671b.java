package com.xiaomi.p445b.p447b;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.p445b.p446a.C16664a;
import com.xiaomi.p445b.p446a.C16666b;
import com.xiaomi.p445b.p446a.C16667c;
import com.xiaomi.p445b.p446a.C16668d;
import com.xiaomi.p445b.p448c.AbstractC16680a;
import com.xiaomi.p445b.p448c.AbstractC16681b;
import com.xiaomi.push.C16800as;
import com.xiaomi.push.C16801at;
import com.xiaomi.push.C16802au;
import com.xiaomi.push.C16804aw;
import com.xiaomi.push.C16807az;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.RunnableC16803av;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.xiaomi.b.b.b */
/* loaded from: classes3.dex */
public class C16671b {

    /* renamed from: a */
    private static final int f52418a;

    /* renamed from: b */
    private static volatile C16671b f52419b;

    /* renamed from: c */
    private ExecutorService f52420c = Executors.newSingleThreadExecutor();

    /* renamed from: d */
    private HashMap<String, HashMap<String, C16668d>> f52421d = new HashMap<>();

    /* renamed from: e */
    private HashMap<String, ArrayList<C16668d>> f52422e = new HashMap<>();

    /* renamed from: f */
    private Context f52423f;

    /* renamed from: g */
    private C16664a f52424g;

    /* renamed from: h */
    private String f52425h;

    /* renamed from: i */
    private AbstractC16680a f52426i;

    /* renamed from: j */
    private AbstractC16681b f52427j;

    static {
        f52418a = C17063it.m19711a() ? 30 : 10;
    }

    private C16671b(Context context) {
        this.f52423f = context;
    }

    /* renamed from: a */
    public static C16671b m21971a(Context context) {
        if (f52419b == null) {
            synchronized (C16671b.class) {
                if (f52419b == null) {
                    f52419b = new C16671b(context);
                }
            }
        }
        return f52419b;
    }

    /* renamed from: a */
    private void m21964a(C17088m.AbstractRunnableC17089a aVar, int i) {
        C17088m.m19613a(this.f52423f).m19603b(aVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m21960b(C16666b bVar) {
        AbstractC16680a aVar = this.f52426i;
        if (aVar != null) {
            aVar.mo21928b(bVar);
            if (m21950g() >= 10) {
                m21953e();
                C17088m.m19613a(this.f52423f).m19605a("100888");
                return;
            }
            m21964a(new C16674e(this), f52418a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m21959b(C16667c cVar) {
        AbstractC16681b bVar = this.f52427j;
        if (bVar != null) {
            bVar.mo21928b(cVar);
            if (m21949h() >= 10) {
                m21951f();
                C17088m.m19613a(this.f52423f).m19605a("100889");
                return;
            }
            m21964a(new C16676g(this), f52418a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m21953e() {
        try {
            this.f52426i.mo21929b();
        } catch (Exception e) {
            AbstractC16662c.m22013d("we: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m21951f() {
        try {
            this.f52427j.mo21929b();
        } catch (Exception e) {
            AbstractC16662c.m22013d("wp: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public int m21950g() {
        HashMap<String, ArrayList<C16668d>> hashMap = this.f52422e;
        if (hashMap == null) {
            return 0;
        }
        int i = 0;
        for (String str : hashMap.keySet()) {
            ArrayList<C16668d> arrayList = this.f52422e.get(str);
            i += arrayList != null ? arrayList.size() : 0;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public int m21949h() {
        HashMap<String, HashMap<String, C16668d>> hashMap = this.f52421d;
        int i = 0;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                HashMap<String, C16668d> hashMap2 = this.f52421d.get(str);
                if (hashMap2 != null) {
                    for (String str2 : hashMap2.keySet()) {
                        C16668d dVar = hashMap2.get(str2);
                        if (dVar instanceof C16667c) {
                            i = (int) (i + ((C16667c) dVar).f52409b);
                        }
                    }
                }
            }
        }
        return i;
    }

    /* renamed from: i */
    private void m21948i() {
        if (m21971a(this.f52423f).m21973a().m22006c()) {
            C16801at atVar = new C16801at(this.f52423f);
            int f = (int) m21971a(this.f52423f).m21973a().m22003f();
            int i = 1800;
            if (f >= 1800) {
                i = f;
            }
            if (System.currentTimeMillis() - C16807az.m21329a(this.f52423f).m21326b("sp_client_report_status", "event_last_upload_time", 0L) > i * 1000) {
                C17088m.m19613a(this.f52423f).m19606a(new RunnableC16678i(this, atVar), 10);
            }
            synchronized (C16671b.class) {
                if (!C17088m.m19613a(this.f52423f).m19611a((C17088m.AbstractRunnableC17089a) atVar, i)) {
                    C17088m.m19613a(this.f52423f).m19605a("100886");
                    C17088m.m19613a(this.f52423f).m19611a((C17088m.AbstractRunnableC17089a) atVar, i);
                }
            }
        }
    }

    /* renamed from: j */
    private void m21947j() {
        if (m21971a(this.f52423f).m21973a().m22005d()) {
            C16802au auVar = new C16802au(this.f52423f);
            int g = (int) m21971a(this.f52423f).m21973a().m22002g();
            int i = 1800;
            if (g >= 1800) {
                i = g;
            }
            if (System.currentTimeMillis() - C16807az.m21329a(this.f52423f).m21326b("sp_client_report_status", "perf_last_upload_time", 0L) > i * 1000) {
                C17088m.m19613a(this.f52423f).m19606a(new RunnableC16679j(this, auVar), 15);
            }
            synchronized (C16671b.class) {
                if (!C17088m.m19613a(this.f52423f).m19611a((C17088m.AbstractRunnableC17089a) auVar, i)) {
                    C17088m.m19613a(this.f52423f).m19605a("100887");
                    C17088m.m19613a(this.f52423f).m19611a((C17088m.AbstractRunnableC17089a) auVar, i);
                }
            }
        }
    }

    /* renamed from: a */
    public synchronized C16664a m21973a() {
        if (this.f52424g == null) {
            this.f52424g = C16664a.m22008a(this.f52423f);
        }
        return this.f52424g;
    }

    /* renamed from: a */
    public C16666b m21972a(int i, String str) {
        C16666b bVar = new C16666b();
        bVar.f52406d = str;
        bVar.f52405c = System.currentTimeMillis();
        bVar.f52404b = i;
        bVar.f52403a = C16800as.m21355a(6);
        bVar.f52415e = 1000;
        bVar.f52417g = 1001;
        bVar.f52416f = "E100004";
        bVar.m21984a(this.f52423f.getPackageName());
        bVar.m21982b(this.f52425h);
        return bVar;
    }

    /* renamed from: a */
    public void m21970a(C16664a aVar, AbstractC16680a aVar2, AbstractC16681b bVar) {
        this.f52424g = aVar;
        this.f52426i = aVar2;
        this.f52427j = bVar;
        this.f52426i.mo21941a(this.f52422e);
        this.f52427j.mo21934a(this.f52421d);
    }

    /* renamed from: a */
    public void m21969a(C16666b bVar) {
        if (m21973a().m22006c()) {
            this.f52420c.execute(new RunnableC16672c(this, bVar));
        }
    }

    /* renamed from: a */
    public void m21968a(C16667c cVar) {
        if (m21973a().m22005d()) {
            this.f52420c.execute(new RunnableC16673d(this, cVar));
        }
    }

    /* renamed from: a */
    public void m21963a(String str) {
        this.f52425h = str;
    }

    /* renamed from: a */
    public void m21962a(boolean z, boolean z2, long j, long j2) {
        C16664a aVar = this.f52424g;
        if (aVar == null) {
            return;
        }
        if (z != aVar.m22006c() || z2 != this.f52424g.m22005d() || j != this.f52424g.m22003f() || j2 != this.f52424g.m22002g()) {
            long f = this.f52424g.m22003f();
            long g = this.f52424g.m22002g();
            C16664a a = C16664a.m22009a().m21998a(C16804aw.m21337a(this.f52423f)).m21997a(this.f52424g.m22007b()).m21994b(z).m21996b(j).m21991c(z2).m21993c(j2).m22000a(this.f52423f);
            this.f52424g = a;
            if (!this.f52424g.m22006c()) {
                C17088m.m19613a(this.f52423f).m19605a("100886");
            } else if (f != a.m22003f()) {
                AbstractC16662c.m22015c(this.f52423f.getPackageName() + "reset event job " + a.m22003f());
                m21948i();
            }
            if (!this.f52424g.m22005d()) {
                C17088m.m19613a(this.f52423f).m19605a("100887");
            } else if (g != a.m22002g()) {
                AbstractC16662c.m22015c(this.f52423f.getPackageName() + "reset perf job " + a.m22002g());
                m21947j();
            }
        }
    }

    /* renamed from: b */
    public void m21961b() {
        m21971a(this.f52423f).m21948i();
        m21971a(this.f52423f).m21947j();
    }

    /* renamed from: c */
    public void m21957c() {
        if (m21973a().m22006c()) {
            RunnableC16803av avVar = new RunnableC16803av();
            avVar.m21340a(this.f52423f);
            avVar.m21339a(this.f52426i);
            this.f52420c.execute(avVar);
        }
    }

    /* renamed from: d */
    public void m21955d() {
        if (m21973a().m22005d()) {
            RunnableC16803av avVar = new RunnableC16803av();
            avVar.m21339a(this.f52427j);
            avVar.m21340a(this.f52423f);
            this.f52420c.execute(avVar);
        }
    }
}
