package f.c.f;

import android.content.Context;
import f.b.a.a;
import f.b.c.c;
import f.b.c.d;
import f.b.c.e;
import f.b.c.h;
import f.c.j.a;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: SwitchConfig.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public volatile Set<String> f11572a = null;

    /* renamed from: b  reason: collision with root package name */
    public volatile Set<String> f11573b = null;

    /* renamed from: c  reason: collision with root package name */
    private static final e f11567c = new e();

    /* renamed from: d  reason: collision with root package name */
    private static final c f11568d = c.c();

    /* renamed from: e  reason: collision with root package name */
    private static final h f11569e = h.a();

    /* renamed from: f  reason: collision with root package name */
    private static a f11570f = null;

    /* renamed from: g  reason: collision with root package name */
    private static volatile Map<String, String> f11571g = new ConcurrentHashMap(8);
    public static final Map<String, String> errorMappingMsgMap = new ConcurrentHashMap(8);
    public static final HashSet<String> authErrorCodeSet = new HashSet<>(8);

    static {
        errorMappingMsgMap.put(a.AbstractC0326a.NETWORK_ERROR_MAPPING, a.b.NETWORK_MAPPING_MSG);
        errorMappingMsgMap.put(a.AbstractC0326a.FLOW_LIMIT_ERROR_MAPPING, a.b.FLOW_LIMIT_MAPPING_MSG);
        errorMappingMsgMap.put(a.AbstractC0326a.SERVICE_ERROR_MAPPING, a.b.SERVICE_MAPPING_MSG);
        authErrorCodeSet.add(f.c.j.a.ERRCODE_FAIL_SYS_ACCESS_TOKEN_EXPIRED);
        authErrorCodeSet.add(f.c.j.a.ERRCODE_FAIL_SYS_ILLEGAL_ACCESS_TOKEN);
    }

    private e() {
    }

    public static e m() {
        return f11567c;
    }

    public static f.b.a.a n() {
        return f11570f;
    }

    public void a(Context context) {
        f.b.a.a aVar = f11570f;
        if (aVar != null) {
            aVar.a(context);
        }
    }

    public e b(boolean z) {
        f11569e.f11471c = z;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.SwitchConfig", "[setGlobalSpdySwitchOpen]set local spdySwitchOpen=" + z);
        }
        return this;
    }

    public long c() {
        return f11568d.f11451d;
    }

    public e d(boolean z) {
        f11569e.f11474f = z;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.SwitchConfig", "[setMtopsdkPropertySwitchOpen]set local mtopsdkPropertySwitchOpen=" + z);
        }
        return this;
    }

    public int e() {
        return f11568d.s;
    }

    public boolean f() {
        return f11569e.f11470b && f11568d.f11450c;
    }

    public boolean g() {
        return f11568d.f11455h;
    }

    public boolean h() {
        return f11569e.f11469a && f11568d.f11449b;
    }

    public boolean i() {
        return f11569e.f11473e && f11568d.f11454g;
    }

    public boolean j() {
        return f11569e.f11471c && f11568d.f11452e;
    }

    @Deprecated
    public boolean k() {
        return f11569e.f11472d && f11568d.f11453f;
    }

    public boolean l() {
        return f11569e.f11474f && f11568d.f11456i;
    }

    @Deprecated
    public e c(boolean z) {
        f11569e.f11472d = z;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.SwitchConfig", "[setGlobalUnitSwitchOpen]set local unitSwitchOpen=" + z);
        }
        return this;
    }

    public void a(f.b.a.a aVar) {
        f11570f = aVar;
    }

    public e a(boolean z) {
        f11569e.f11473e = z;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.SwitchConfig", "[setGlobalSpdySslSwitchOpen]set local spdySslSwitchOpen=" + z);
        }
        return this;
    }

    public long b() {
        return f11568d.r;
    }

    public Map<String, String> d() {
        return f11571g;
    }

    public long a() {
        return f11568d.l;
    }

    public long a(String str) {
        if (d.a(str)) {
            return 0L;
        }
        String str2 = f11571g.get(str);
        if (d.a(str2)) {
            return 0L;
        }
        try {
            return Long.parseLong(str2);
        } catch (Exception e2) {
            f.b.c.e.b("mtopsdk.SwitchConfig", "[getIndividualApiLockInterval]parse individual apiLock interval error.apiKey=" + str + " ---" + e2.toString());
            return 0L;
        }
    }
}
