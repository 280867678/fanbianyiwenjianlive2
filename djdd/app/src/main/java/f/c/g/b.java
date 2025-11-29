package f.c.g;

import a.b.a.h0;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.ali.auth.third.core.model.Constants;
import com.duoduo.util.t;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.tao.remotebusiness.b.e;
import f.b.c.e;
import f.c.c.a;
import f.c.c.e;
import f.c.c.i;
import f.c.c.j;
import f.c.c.m;
import f.c.d.f;
import f.c.d.h;
import f.c.g.l;
import f.c.i.c;
import f.c.j.a;
import f.c.j.d;
import f.c.j.g;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: MtopBuilder.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    protected g f11584a;

    /* renamed from: b  reason: collision with root package name */
    protected a f11585b;

    /* renamed from: c  reason: collision with root package name */
    protected e f11586c;

    /* renamed from: d  reason: collision with root package name */
    private l f11587d;
    public i listener;
    public final j mtopProp;
    public h request;
    @Deprecated
    public Object requestContext;

    public b(a aVar, f.c.d.e eVar, String str) {
        this(aVar, f.c.j.b.a(eVar), str);
    }

    private a a(i iVar) {
        g gVar = this.f11584a;
        gVar.y = gVar.b();
        e createMtopContext$643c68d3 = createMtopContext$643c68d3(iVar);
        createMtopContext$643c68d3.g.H = System.currentTimeMillis();
        this.f11586c = createMtopContext$643c68d3;
        createMtopContext$643c68d3.f = new a(null, createMtopContext$643c68d3);
        try {
            if (a.mIsFullTrackValid) {
                String createRequest = FullTraceAnalysis.getInstance().createRequest("mtop");
                if (!TextUtils.isEmpty(createRequest)) {
                    createMtopContext$643c68d3.g.d0 = createRequest;
                    if (!TextUtils.isEmpty(this.mtopProp.F)) {
                        createMtopContext$643c68d3.g.g0 = this.mtopProp.F;
                    } else {
                        createMtopContext$643c68d3.g.f0 = this.mtopProp.E;
                    }
                    createMtopContext$643c68d3.g.i0 = f.b.c.b.c();
                    createMtopContext$643c68d3.g.d();
                }
            }
            if (!f.b.c.b.c() && this.f11585b.k()) {
                createMtopContext$643c68d3.g.z = this.f11584a.b();
                createMtopContext$643c68d3.g.I = System.currentTimeMillis();
                f.a.b.b bVar = this.f11585b.e().L;
                if (bVar != null) {
                    bVar.a(null, createMtopContext$643c68d3);
                }
                f.a.c.a.a(bVar, createMtopContext$643c68d3);
                return createMtopContext$643c68d3.f;
            }
            d.c().submit(new k(this, createMtopContext$643c68d3));
            return createMtopContext$643c68d3.f;
        } catch (Throwable unused) {
            return createMtopContext$643c68d3.f;
        }
    }

    public b addCacheKeyParamBlackList(List<String> list) {
        if (list != null) {
            this.mtopProp.u = list;
        }
        return this;
    }

    public b addHttpQueryParameter(String str, String str2) {
        if (f.b.c.d.a(str) || f.b.c.d.a(str2)) {
            if (f.b.c.e.a(e.a.DebugEnable)) {
                f.b.c.e.a("mtopsdk.MtopBuilder", "[addHttpQueryParameter]add HttpQueryParameter error,key=" + str + ",value=" + str2);
            }
            return this;
        }
        j jVar = this.mtopProp;
        if (jVar.B == null) {
            jVar.B = new HashMap();
        }
        this.mtopProp.B.put(str, str2);
        return this;
    }

    public b addListener(i iVar) {
        this.listener = iVar;
        return this;
    }

    public b addMteeUa(String str) {
        addHttpQueryParameter(Constants.UA, str);
        return this;
    }

    public b addOpenApiParams(String str, String str2) {
        j jVar = this.mtopProp;
        jVar.x = f.c.d.a.ISV_OPEN_API;
        jVar.y = str;
        jVar.z = str2;
        return this;
    }

    public a asyncRequest() {
        this.f11584a.h0 = false;
        return a(this.listener);
    }

    protected final f.c.d.i b() {
        f.c.d.i iVar = new f.c.d.i(this.request.a(), this.request.e(), f.c.j.a.ERRCODE_MTOP_APICALL_ASYNC_TIMEOUT, a.b.SERVICE_MAPPING_MSG);
        iVar.o = f.c.j.a.b(iVar.l());
        iVar.n = f.c.j.a.a(iVar.i(), iVar.o);
        this.f11584a.u = iVar.l();
        this.f11584a.w = iVar.g();
        g gVar = this.f11584a;
        gVar.v = 2;
        iVar.a(gVar);
        this.f11584a.k();
        this.f11584a.a();
        return iVar;
    }

    public com.taobao.tao.remotebusiness.b.e createMtopContext$643c68d3(i iVar) {
        com.taobao.tao.remotebusiness.b.e eVar = new com.taobao.tao.remotebusiness.b.e();
        eVar.a = this.f11585b;
        g gVar = this.f11584a;
        eVar.g = gVar;
        eVar.h = gVar.R;
        h hVar = this.request;
        eVar.b = hVar;
        eVar.d = this.mtopProp;
        eVar.e = iVar;
        eVar.k = this;
        if (hVar != null) {
            gVar.Q = hVar.c();
            this.f11584a.T = this.mtopProp.O;
        }
        if (f.b.c.d.a(eVar.d.f11503k)) {
            eVar.d.f11503k = this.f11585b.h();
        }
        Object obj = this.requestContext;
        if (obj != null) {
            reqContext(obj);
        }
        return eVar;
    }

    public b enableProgressListener() {
        this.mtopProp.P = true;
        return this;
    }

    public b forceRefreshCache() {
        this.mtopProp.s = true;
        return this;
    }

    public com.taobao.tao.remotebusiness.b.e getMtopContext$6e9e401a() {
        return this.f11586c;
    }

    public a getMtopInstance() {
        return this.f11585b;
    }

    public l getMtopPrefetch() {
        return this.f11587d;
    }

    public Object getReqContext() {
        return this.mtopProp.R;
    }

    public b handler(Handler handler) {
        this.mtopProp.Q = handler;
        return this;
    }

    public b headers(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            j jVar = this.mtopProp;
            Map<String, String> map2 = jVar.f11501i;
            if (map2 != null) {
                map2.putAll(map);
            } else {
                jVar.f11501i = map;
            }
        }
        return this;
    }

    public b prefetch() {
        return prefetch$45a45afc(0L, null);
    }

    public b prefetch$45a45afc(long j2, m mVar) {
        if (this.f11587d == null) {
            this.f11587d = new l(new c(this.f11585b.e().x));
        }
        if (j2 > 0) {
            l lVar = this.f11587d;
            if (j2 > 15000) {
                j2 = 15000;
            }
            lVar.a(j2);
        }
        this.f11587d.a(mVar);
        if (this.f11587d.a() == null) {
            this.f11587d.a(new l.a());
        }
        return this;
    }

    public b prefetch$551ae013(long j2, List<String> list, m mVar) {
        prefetch$45a45afc(j2, mVar);
        return this;
    }

    public b prefetchComparator(l.a aVar) {
        if (this.f11587d == null) {
            this.f11587d = new l(new c(this.f11585b.e().x));
        }
        this.f11587d.a(aVar);
        return this;
    }

    public b protocol(f.c.d.j jVar) {
        if (jVar != null) {
            this.mtopProp.f11493a = jVar;
        }
        return this;
    }

    public b reqContext(Object obj) {
        this.mtopProp.R = obj;
        return this;
    }

    public b reqMethod(f.c.d.g gVar) {
        if (gVar != null) {
            this.mtopProp.f11494b = gVar;
        }
        return this;
    }

    public b retryTime(int i2) {
        this.mtopProp.f11500h = i2;
        return this;
    }

    @Deprecated
    public b setBizId(int i2) {
        this.mtopProp.E = i2;
        return this;
    }

    public b setCacheControlNoCache() {
        Map<String, String> map = this.mtopProp.f11501i;
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("cache-control", "no-cache");
        this.mtopProp.f11501i = map;
        return this;
    }

    public b setConnectionTimeoutMilliSecond(int i2) {
        if (i2 > 0) {
            this.mtopProp.C = i2;
        }
        return this;
    }

    public b setCustomDomain(String str) {
        if (str != null) {
            this.mtopProp.f11495c = str;
        }
        return this;
    }

    public b setJsonType(f fVar) {
        if (fVar != null) {
            addHttpQueryParameter(com.heytap.mcssdk.n.d.TYPE, fVar.a());
        }
        return this;
    }

    public b setMiniAppKey(String str) {
        if (str != null) {
            this.mtopProp.o = str;
        }
        return this;
    }

    public b setNetInfo(int i2) {
        this.mtopProp.N = i2;
        return this;
    }

    public b setOpenBiz(String str) {
        if (str != null) {
            this.mtopProp.n = str;
        }
        return this;
    }

    public b setOpenBizData(String str) {
        if (str != null) {
            this.mtopProp.q = str;
        }
        return this;
    }

    public b setPageName(String str) {
        if (str != null) {
            j jVar = this.mtopProp;
            jVar.S = str;
            this.f11584a.Y = jVar.S;
        }
        return this;
    }

    public b setPageUrl(String str) {
        if (str != null) {
            j jVar = this.mtopProp;
            jVar.T = str;
            this.f11584a.X = jVar.T;
        }
        return this;
    }

    public b setPlaceId(String str) {
        this.mtopProp.m = str;
        return this;
    }

    public b setReqAppKey(String str, String str2) {
        j jVar = this.mtopProp;
        jVar.K = str;
        jVar.L = str2;
        return this;
    }

    public b setReqBizExt(String str) {
        this.mtopProp.H = str;
        return this;
    }

    public b setReqSource(int i2) {
        this.mtopProp.O = i2;
        return this;
    }

    public b setReqUserId(String str) {
        this.mtopProp.I = str;
        return this;
    }

    public b setRequestSourceAppKey(String str) {
        if (str != null) {
            this.mtopProp.p = str;
        }
        return this;
    }

    public b setRouterId(String str) {
        this.mtopProp.l = str;
        return this;
    }

    public b setSocketTimeoutMilliSecond(int i2) {
        if (i2 > 0) {
            this.mtopProp.D = i2;
        }
        return this;
    }

    public b setUnitStrategy(String str) {
        if (str != null) {
            char c2 = 65535;
            int hashCode = str.hashCode();
            if (hashCode != -366328735) {
                if (hashCode == -354420023 && str.equals(f.UNIT_TRADE)) {
                    c2 = 0;
                }
            } else if (str.equals(f.UNIT_GUIDE)) {
                c2 = 1;
            }
            if (c2 == 0) {
                setCustomDomain(f.TRADE_ONLINE_DOMAIN, f.TRADE_PRE_DOMAIN, f.TRADE_DAILY_DOMAIN);
            } else if (c2 == 1) {
                setCustomDomain(f.GUIDE_ONLINE_DOMAIN, f.GUIDE_PRE_DOMAIN, f.GUIDE_DAILY_DOMAIN);
            }
        }
        return this;
    }

    public b setUserInfo(@h0 String str) {
        j jVar = this.mtopProp;
        if (f.b.c.d.a(str)) {
            str = "DEFAULT";
        }
        jVar.J = str;
        return this;
    }

    public f.c.d.i syncRequest() {
        f.c.c.l.a aVar;
        this.f11584a.h0 = true;
        i iVar = this.listener;
        if (iVar == null) {
            aVar = new f.c.c.l.a(new f.c.c.b());
        } else if (iVar instanceof e.a) {
            aVar = new f.c.c.l.b(iVar);
        } else {
            aVar = new f.c.c.l.a(iVar);
        }
        a(aVar);
        synchronized (aVar) {
            try {
                if (aVar.f11509c == null) {
                    aVar.wait(t.T_MS_MINUTE);
                }
            } catch (Exception e2) {
                f.b.c.e.a("mtopsdk.MtopBuilder", "[syncRequest] callback wait error", e2);
            }
        }
        f.c.d.i iVar2 = aVar.f11509c;
        Object obj = aVar.f11510d;
        if (obj != null) {
            this.mtopProp.R = obj;
        }
        return iVar2 != null ? iVar2 : b();
    }

    public b ttid(String str) {
        this.mtopProp.f11503k = str;
        return this;
    }

    public b useCache() {
        this.mtopProp.r = true;
        return this;
    }

    public b useWua() {
        return useWua(4);
    }

    public b(a aVar, h hVar, String str) {
        this.mtopProp = new j();
        this.listener = null;
        this.requestContext = null;
        this.f11584a = null;
        this.f11585b = aVar;
        this.request = hVar;
        j jVar = this.mtopProp;
        jVar.f11503k = str;
        jVar.S = mtopsdk.xstate.b.a("PageName");
        this.mtopProp.T = mtopsdk.xstate.b.a("PageUrl");
        this.mtopProp.U = mtopsdk.xstate.b.h();
        this.f11584a = new g(aVar.e().x, aVar.e().N, this.mtopProp);
    }

    public b setBizId(String str) {
        this.mtopProp.F = str;
        return this;
    }

    public b setCustomDomain(String str, String str2, String str3) {
        if (f.b.c.d.c(str)) {
            this.mtopProp.f11496d = str;
        }
        if (f.b.c.d.c(str2)) {
            this.mtopProp.f11497e = str2;
        }
        if (f.b.c.d.c(str3)) {
            this.mtopProp.f11498f = str3;
        }
        return this;
    }

    @Deprecated
    public b useWua(int i2) {
        this.mtopProp.v = i2;
        return this;
    }

    @Deprecated
    public b(a aVar, Object obj, String str) {
        this(aVar, f.c.j.b.a(obj), str);
    }

    @Deprecated
    public b(f.c.d.e eVar, String str) {
        this(a.a((Context) null), eVar, str);
    }

    @Deprecated
    public b(h hVar, String str) {
        this(a.a((Context) null), hVar, str);
    }

    @Deprecated
    public b(Object obj, String str) {
        this(a.a((Context) null), obj, str);
    }

    protected final void a(boolean z) {
        this.f11584a.f11632a = false;
    }
}
