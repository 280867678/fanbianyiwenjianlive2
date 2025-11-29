package tencent.p425mt;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.Address;
import tencent.p332jt.EventListener;
import tencent.p332jt.HttpUrl;
import tencent.p332jt.Route;
import tencent.p363kt.C3002e;

/* renamed from: tencent.mt.j */
/* loaded from: classes.dex */
public final class RouteSelector {

    /* renamed from: a */
    public final Address f14049a;

    /* renamed from: b */
    public final RouteDatabase f14050b;

    /* renamed from: c */
    public final AbstractC2791i f14051c;

    /* renamed from: d */
    public final EventListener f14052d;

    /* renamed from: e */
    public List<Proxy> f14053e;

    /* renamed from: f */
    public int f14054f;

    /* renamed from: g */
    public List<InetSocketAddress> f14055g = Collections.emptyList();

    /* renamed from: h */
    public final List<Route> f14056h = new ArrayList();

    /* compiled from: RouteSelector.java */
    /* renamed from: tencent.mt.j$a */
    /* loaded from: classes.dex */
    public static final class C3321a {

        /* renamed from: a */
        public final List<Route> f14057a;

        /* renamed from: b */
        public int f14058b = 0;

        public C3321a(List<Route> list) {
            this.f14057a = list;
        }

        /* renamed from: a */
        public boolean m6949a() {
            return this.f14058b < this.f14057a.size();
        }
    }

    public RouteSelector(Address eVar, RouteDatabase hVar, AbstractC2791i iVar, EventListener sVar) {
        this.f14053e = Collections.emptyList();
        this.f14049a = eVar;
        this.f14050b = hVar;
        this.f14051c = iVar;
        this.f14052d = sVar;
        HttpUrl wVar = eVar.f12109a;
        Proxy proxy = eVar.f12116h;
        if (proxy != null) {
            this.f14053e = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = eVar.f12115g.select(wVar.m7574t());
            this.f14053e = (select == null || select.isEmpty()) ? C3002e.m7293o(Proxy.NO_PROXY) : C3002e.m7294n(select);
        }
        this.f14054f = 0;
    }

    /* renamed from: a */
    public boolean m6951a() {
        return m6950b() || !this.f14056h.isEmpty();
    }

    /* renamed from: b */
    public final boolean m6950b() {
        return this.f14054f < this.f14053e.size();
    }
}
