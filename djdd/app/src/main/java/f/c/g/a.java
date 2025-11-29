package f.c.g;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.util.t;
import com.stub.StubApp;
import com.taobao.tao.remotebusiness.b;
import f.b.c.d;
import f.b.c.e;
import f.c.d.h;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.mtop.global.init.IMtopInitTask;

/* compiled from: Mtop.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: i  reason: collision with root package name */
    protected static final Map<String, a> f11575i = new ConcurrentHashMap();
    public static boolean mIsFullTrackValid;

    /* renamed from: c  reason: collision with root package name */
    volatile String f11578c;

    /* renamed from: d  reason: collision with root package name */
    final f.c.f.a f11579d;

    /* renamed from: e  reason: collision with root package name */
    final IMtopInitTask f11580e;

    /* renamed from: a  reason: collision with root package name */
    private Map<String, b> f11576a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    public volatile long f11577b = System.currentTimeMillis();

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f11581f = false;

    /* renamed from: g  reason: collision with root package name */
    volatile boolean f11582g = false;

    /* renamed from: h  reason: collision with root package name */
    final byte[] f11583h = new byte[0];

    /* compiled from: Mtop.java */
    /* renamed from: f.c.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0325a {
        public static final String INNER = "INNER";
        public static final String OPEN = "OPEN";
        public static final String PRODUCT = "PRODUCT";
    }

    private a(String str, @g0 f.c.f.a aVar) {
        this.f11578c = str;
        this.f11579d = aVar;
        this.f11580e = b.a(str);
        if (this.f11580e != null) {
            try {
                Class.forName("com.taobao.analysis.fulltrace.FullTraceAnalysis");
                mIsFullTrackValid = true;
            } catch (Throwable unused) {
                mIsFullTrackValid = false;
            }
        } else {
            throw new RuntimeException("IMtopInitTask is null,instanceId=" + str);
        }
    }

    @Deprecated
    public static a a(Context context) {
        return a((String) null, context, (String) null);
    }

    @Deprecated
    public static a b(Context context, String str) {
        return a((String) null, context, str);
    }

    @Deprecated
    public static void c(String str, String str2, String str3) {
        e.b(str, str2, str3);
    }

    public static a i(String str) {
        if (!d.c(str)) {
            str = AbstractC0325a.INNER;
        }
        return f11575i.get(str);
    }

    @Deprecated
    public static void j(String str) {
        e.b(str);
    }

    public String d() {
        return this.f11578c;
    }

    public f.c.f.a e() {
        return this.f11579d;
    }

    public a f(String str) {
        if (str != null) {
            this.f11579d.n = str;
            mtopsdk.xstate.b.c(LoginConstants.UTDID, str);
        }
        return this;
    }

    @Deprecated
    public String g() {
        return a((String) null);
    }

    public String h() {
        return mtopsdk.xstate.b.a(this.f11578c, "ttid");
    }

    public boolean k() {
        return this.f11582g;
    }

    public a l() {
        return c(null);
    }

    public void m() {
        this.f11582g = false;
        this.f11581f = false;
        if (e.a(e.a.InfoEnable)) {
            e.c("mtopsdk.Mtop", this.f11578c + "[unInit] MTOPSDK unInit called");
        }
    }

    public static a a(String str, @g0 Context context) {
        return a(str, context, (String) null);
    }

    @Deprecated
    public static void k(String str) {
        e.d(str);
    }

    public boolean b() {
        if (this.f11582g) {
            return this.f11582g;
        }
        synchronized (this.f11583h) {
            try {
                if (!this.f11582g) {
                    this.f11583h.wait(t.T_MS_MINUTE);
                    if (!this.f11582g) {
                        e.b("mtopsdk.Mtop", this.f11578c + " [checkMtopSDKInit]Didn't call Mtop.instance(...),please execute global init.");
                    }
                }
            } catch (Exception e2) {
                e.b("mtopsdk.Mtop", this.f11578c + " [checkMtopSDKInit] wait Mtop initLock failed---" + e2.toString());
            }
        }
        return this.f11582g;
    }

    public a c(@h0 String str) {
        String str2 = this.f11578c;
        if (d.a(str)) {
            str = "DEFAULT";
        }
        String a2 = d.a(str2, str);
        mtopsdk.xstate.b.b(a2, LoginConstants.SID);
        mtopsdk.xstate.b.b(a2, "uid");
        if (e.a(e.a.InfoEnable)) {
            StringBuilder sb = new StringBuilder(32);
            sb.append(a2);
            sb.append(" [logout] remove sessionInfo succeed.");
            e.c("mtopsdk.Mtop", sb.toString());
        }
        f.c.h.b bVar = this.f11579d.z;
        if (bVar != null) {
            bVar.a(null);
        }
        return this;
    }

    public a d(String str) {
        if (str != null) {
            this.f11579d.p = str;
            mtopsdk.xstate.b.a(this.f11578c, "deviceId", str);
        }
        return this;
    }

    public a e(String str) {
        if (str != null) {
            this.f11579d.m = str;
            mtopsdk.xstate.b.a(this.f11578c, "ttid", str);
            f.c.h.b bVar = this.f11579d.z;
            if (bVar != null) {
                bVar.b(str);
            }
        }
        return this;
    }

    public boolean g(String str) {
        c.a.a.a aVar = this.f11579d.w;
        return aVar != null && aVar.remove(str);
    }

    public boolean h(String str) {
        c.a.a.a aVar = this.f11579d.w;
        return aVar != null && aVar.a(str);
    }

    public String j() {
        return mtopsdk.xstate.b.a(LoginConstants.UTDID);
    }

    public static a a(String str, @g0 Context context, String str2) {
        if (!d.c(str)) {
            str = AbstractC0325a.INNER;
        }
        a aVar = f11575i.get(str);
        if (aVar == null) {
            synchronized (a.class) {
                aVar = f11575i.get(str);
                if (aVar == null) {
                    f.c.f.a aVar2 = e.f11588a.get(str);
                    if (aVar2 == null) {
                        aVar2 = new f.c.f.a(str);
                    }
                    a aVar3 = new a(str, aVar2);
                    aVar2.f11555b = aVar3;
                    f11575i.put(str, aVar3);
                    aVar = aVar3;
                }
            }
        }
        if (!aVar.f11581f) {
            aVar.a(context, str2);
        }
        return aVar;
    }

    public Map<String, b> f() {
        return this.f11576a;
    }

    @Deprecated
    public String i() {
        return b(null);
    }

    public String c() {
        return mtopsdk.xstate.b.a(this.f11578c, "deviceId");
    }

    public a c(String str, String str2) {
        mtopsdk.xstate.b.c("lng", str);
        mtopsdk.xstate.b.c("lat", str2);
        return this;
    }

    @Deprecated
    public a b(String str, @Deprecated String str2, String str3) {
        return a((String) null, str, str3);
    }

    public String b(String str) {
        String str2 = this.f11578c;
        if (d.a(str)) {
            str = "DEFAULT";
        }
        return mtopsdk.xstate.b.a(d.a(str2, str), "uid");
    }

    private synchronized void a(Context context, String str) {
        if (!this.f11581f) {
            if (context == null) {
                e.b("mtopsdk.Mtop", this.f11578c + " [init] The Parameter context can not be null.");
                return;
            }
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.Mtop", this.f11578c + " [init] context=" + context + ", ttid=" + str);
            }
            this.f11579d.f11558e = StubApp.getOrigApplicationContext(context.getApplicationContext());
            if (d.c(str)) {
                this.f11579d.m = str;
            }
            f.c.j.d.a(new g(this));
            this.f11581f = true;
        }
    }

    public boolean b(String str, String str2) {
        if (d.a(str2)) {
            e.b("mtopsdk.Mtop", "[removeCacheItem] remove CacheItem failed,invalid cacheKey=" + str2);
            return false;
        }
        c.a.a.a aVar = this.f11579d.w;
        return aVar != null && aVar.b(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        f.c.d.d dVar = this.f11579d.f11556c;
        if (dVar != null) {
            int i2 = j.f11593a[dVar.ordinal()];
            if (i2 == 1 || i2 == 2) {
                f.c.f.a aVar = this.f11579d;
                aVar.f11564k = aVar.f11559f;
            } else if (i2 == 3 || i2 == 4) {
                f.c.f.a aVar2 = this.f11579d;
                aVar2.f11564k = aVar2.f11560g;
            }
        }
    }

    public a a(f.c.d.d dVar) {
        if (dVar != null) {
            f.c.f.a aVar = this.f11579d;
            if (aVar.f11556c != dVar) {
                if (f.b.c.b.b(aVar.f11558e) || this.f11579d.A.compareAndSet(true, false)) {
                    if (e.a(e.a.InfoEnable)) {
                        e.c("mtopsdk.Mtop", this.f11578c + " [switchEnvMode]MtopSDK switchEnvMode called.envMode=" + dVar);
                    }
                    f.c.j.d.a(new i(this, dVar));
                } else {
                    e.b("mtopsdk.Mtop", this.f11578c + " [switchEnvMode]release package can switch environment only once!");
                    return this;
                }
            }
        }
        return this;
    }

    @Deprecated
    public static void a(int i2, int i3) {
        e.a(i2, i3);
    }

    public a a(String str, String str2) {
        return a((String) null, str, str2);
    }

    public a a(@h0 String str, String str2, String str3) {
        String str4 = this.f11578c;
        if (d.a(str)) {
            str = "DEFAULT";
        }
        String a2 = d.a(str4, str);
        mtopsdk.xstate.b.a(a2, LoginConstants.SID, str2);
        mtopsdk.xstate.b.a(a2, "uid", str3);
        if (e.a(e.a.InfoEnable)) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(a2);
            sb.append(" [registerSessionInfo]register sessionInfo succeed: sid=");
            sb.append(str2);
            sb.append(",uid=");
            sb.append(str3);
            e.c("mtopsdk.Mtop", sb.toString());
        }
        f.c.h.b bVar = this.f11579d.z;
        if (bVar != null) {
            bVar.a(str3);
        }
        return this;
    }

    public String a(String str) {
        String str2 = this.f11578c;
        if (d.a(str)) {
            str = "DEFAULT";
        }
        return mtopsdk.xstate.b.a(d.a(str2, str), LoginConstants.SID);
    }

    public a a(boolean z) {
        e.a(z);
        return this;
    }

    public b a(f.c.d.e eVar, String str) {
        return new b(this, eVar, str);
    }

    public b a(h hVar, String str) {
        return new b(this, hVar, str);
    }

    @Deprecated
    public b a(Object obj, String str) {
        return new b(this, obj, str);
    }

    public void a(@g0 b bVar, String str) {
        if (this.f11576a.size() >= 50) {
            l.a(bVar.f11585b);
        }
        if (this.f11576a.size() >= 50) {
            l.a("TYPE_FULL", bVar.getMtopPrefetch(), bVar.getMtopContext$6e9e401a(), null);
        }
        this.f11576a.put(str, bVar);
    }
}
