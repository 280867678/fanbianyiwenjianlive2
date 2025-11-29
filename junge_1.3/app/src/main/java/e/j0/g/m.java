package e.j0.g;

import d.g.h;
import d.j.b.d;
import e.f;
import e.h0;
import e.j0.c;
import e.t;
import e.x;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public List<? extends Proxy> f3126a;

    /* renamed from: b  reason: collision with root package name */
    public int f3127b;

    /* renamed from: c  reason: collision with root package name */
    public List<? extends InetSocketAddress> f3128c;

    /* renamed from: d  reason: collision with root package name */
    public final List<h0> f3129d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final e.a f3130e;

    /* renamed from: f  reason: collision with root package name */
    public final k f3131f;

    /* renamed from: g  reason: collision with root package name */
    public final f f3132g;
    public final t h;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f3133a;

        /* renamed from: b  reason: collision with root package name */
        public final List<h0> f3134b;

        public a(List<h0> list) {
            d.d(list, "routes");
            this.f3134b = list;
        }

        public final boolean a() {
            return this.f3133a < this.f3134b.size();
        }

        public final h0 b() {
            if (a()) {
                List<h0> list = this.f3134b;
                int i = this.f3133a;
                this.f3133a = i + 1;
                return list.get(i);
            }
            throw new NoSuchElementException();
        }
    }

    public m(e.a aVar, k kVar, f fVar, t tVar) {
        List<? extends Proxy> list;
        d.d(aVar, "address");
        d.d(kVar, "routeDatabase");
        d.d(fVar, "call");
        d.d(tVar, "eventListener");
        this.f3130e = aVar;
        this.f3131f = kVar;
        this.f3132g = fVar;
        this.h = tVar;
        h hVar = h.f2897b;
        this.f3126a = hVar;
        this.f3128c = hVar;
        x xVar = aVar.f2948a;
        Proxy proxy = aVar.j;
        d.d(fVar, "call");
        d.d(xVar, "url");
        if (proxy != null) {
            list = b.b.a.a.a.G(proxy);
        } else {
            URI g2 = xVar.g();
            if (g2.getHost() == null) {
                list = c.k(Proxy.NO_PROXY);
            } else {
                List<Proxy> select = aVar.k.select(g2);
                list = select == null || select.isEmpty() ? c.k(Proxy.NO_PROXY) : c.w(select);
            }
        }
        this.f3126a = list;
        this.f3127b = 0;
        d.d(fVar, "call");
        d.d(xVar, "url");
        d.d(list, "proxies");
    }

    public final boolean a() {
        return b() || (this.f3129d.isEmpty() ^ true);
    }

    public final boolean b() {
        return this.f3127b < this.f3126a.size();
    }
}
