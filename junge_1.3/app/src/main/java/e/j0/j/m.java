package e.j0.j;

import e.a0;
import e.b0;
import e.c0;
import e.e0;
import e.j0.c;
import e.j0.g.i;
import e.j0.h.d;
import e.j0.h.e;
import e.j0.h.g;
import e.j0.h.j;
import e.j0.j.o;
import e.w;
import e.x;
import f.h;
import f.y;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class m implements d {

    /* renamed from: a  reason: collision with root package name */
    public volatile o f3263a;

    /* renamed from: b  reason: collision with root package name */
    public final b0 f3264b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f3265c;

    /* renamed from: d  reason: collision with root package name */
    public final i f3266d;

    /* renamed from: e  reason: collision with root package name */
    public final g f3267e;

    /* renamed from: f  reason: collision with root package name */
    public final f f3268f;
    public static final a i = new a(null);

    /* renamed from: g  reason: collision with root package name */
    public static final List<String> f3262g = c.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List<String> h = c.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* loaded from: classes.dex */
    public static final class a {
        public a(d.j.b.c cVar) {
        }
    }

    public m(a0 a0Var, i iVar, g gVar, f fVar) {
        d.j.b.d.d(a0Var, "client");
        d.j.b.d.d(iVar, "connection");
        d.j.b.d.d(gVar, "chain");
        d.j.b.d.d(fVar, "http2Connection");
        this.f3266d = iVar;
        this.f3267e = gVar;
        this.f3268f = fVar;
        List<b0> list = a0Var.s;
        b0 b0Var = b0.H2_PRIOR_KNOWLEDGE;
        this.f3264b = !list.contains(b0Var) ? b0.HTTP_2 : b0Var;
    }

    @Override // e.j0.h.d
    public void a() {
        o oVar = this.f3263a;
        d.j.b.d.b(oVar);
        ((o.a) oVar.g()).close();
    }

    @Override // e.j0.h.d
    public void b(c0 c0Var) {
        int i2;
        o oVar;
        d.j.b.d.d(c0Var, "request");
        if (this.f3263a == null) {
            boolean z = false;
            boolean z2 = c0Var.f2979e != null;
            d.j.b.d.d(c0Var, "request");
            w wVar = c0Var.f2978d;
            ArrayList arrayList = new ArrayList(wVar.size() + 4);
            arrayList.add(new c(c.f3188f, c0Var.f2977c));
            h hVar = c.f3189g;
            x xVar = c0Var.f2976b;
            d.j.b.d.d(xVar, "url");
            String b2 = xVar.b();
            String d2 = xVar.d();
            if (d2 != null) {
                b2 = b2 + '?' + d2;
            }
            arrayList.add(new c(hVar, b2));
            String b3 = c0Var.b("Host");
            if (b3 != null) {
                arrayList.add(new c(c.i, b3));
            }
            arrayList.add(new c(c.h, c0Var.f2976b.f3407b));
            int size = wVar.size();
            for (int i3 = 0; i3 < size; i3++) {
                String b4 = wVar.b(i3);
                Locale locale = Locale.US;
                d.j.b.d.c(locale, "Locale.US");
                if (b4 != null) {
                    String lowerCase = b4.toLowerCase(locale);
                    d.j.b.d.c(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    if (!f3262g.contains(lowerCase) || (d.j.b.d.a(lowerCase, "te") && d.j.b.d.a(wVar.d(i3), "trailers"))) {
                        arrayList.add(new c(lowerCase, wVar.d(i3)));
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
            }
            f fVar = this.f3268f;
            fVar.getClass();
            d.j.b.d.d(arrayList, "requestHeaders");
            boolean z3 = !z2;
            synchronized (fVar.A) {
                synchronized (fVar) {
                    if (fVar.f3220g > 1073741823) {
                        fVar.C(b.REFUSED_STREAM);
                    }
                    if (!fVar.h) {
                        i2 = fVar.f3220g;
                        fVar.f3220g = i2 + 2;
                        oVar = new o(i2, fVar, z3, false, null);
                        if (!z2 || fVar.x >= fVar.y || oVar.f3283c >= oVar.f3284d) {
                            z = true;
                        }
                        if (oVar.i()) {
                            fVar.f3217d.put(Integer.valueOf(i2), oVar);
                        }
                    } else {
                        throw new e.j0.j.a();
                    }
                }
                fVar.A.C(z3, i2, arrayList);
            }
            if (z) {
                fVar.A.flush();
            }
            this.f3263a = oVar;
            if (!this.f3265c) {
                o oVar2 = this.f3263a;
                d.j.b.d.b(oVar2);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                oVar2.i.g(this.f3267e.h, timeUnit);
                o oVar3 = this.f3263a;
                d.j.b.d.b(oVar3);
                oVar3.j.g(this.f3267e.i, timeUnit);
                return;
            }
            o oVar4 = this.f3263a;
            d.j.b.d.b(oVar4);
            oVar4.e(b.CANCEL);
            throw new IOException("Canceled");
        }
    }

    @Override // e.j0.h.d
    public void c() {
        this.f3268f.A.flush();
    }

    @Override // e.j0.h.d
    public void cancel() {
        this.f3265c = true;
        o oVar = this.f3263a;
        if (oVar != null) {
            oVar.e(b.CANCEL);
        }
    }

    @Override // e.j0.h.d
    public f.w d(c0 c0Var, long j) {
        d.j.b.d.d(c0Var, "request");
        o oVar = this.f3263a;
        d.j.b.d.b(oVar);
        return oVar.g();
    }

    @Override // e.j0.h.d
    public long e(e0 e0Var) {
        d.j.b.d.d(e0Var, "response");
        if (!e.a(e0Var)) {
            return 0L;
        }
        return c.j(e0Var);
    }

    @Override // e.j0.h.d
    public y f(e0 e0Var) {
        d.j.b.d.d(e0Var, "response");
        o oVar = this.f3263a;
        d.j.b.d.b(oVar);
        return oVar.f3287g;
    }

    @Override // e.j0.h.d
    public e0.a g(boolean z) {
        w wVar;
        o oVar = this.f3263a;
        if (oVar != null) {
            synchronized (oVar) {
                oVar.i.h();
                while (oVar.f3285e.isEmpty() && oVar.k == null) {
                    oVar.l();
                }
                oVar.i.l();
                if (!oVar.f3285e.isEmpty()) {
                    w removeFirst = oVar.f3285e.removeFirst();
                    d.j.b.d.c(removeFirst, "headersQueue.removeFirst()");
                    wVar = removeFirst;
                } else {
                    IOException iOException = oVar.l;
                    if (iOException != null) {
                        throw iOException;
                    }
                    b bVar = oVar.k;
                    d.j.b.d.b(bVar);
                    throw new u(bVar);
                }
            }
            b0 b0Var = this.f3264b;
            d.j.b.d.d(wVar, "headerBlock");
            d.j.b.d.d(b0Var, "protocol");
            ArrayList arrayList = new ArrayList(20);
            int size = wVar.size();
            j jVar = null;
            for (int i2 = 0; i2 < size; i2++) {
                String b2 = wVar.b(i2);
                String d2 = wVar.d(i2);
                if (d.j.b.d.a(b2, ":status")) {
                    jVar = j.a("HTTP/1.1 " + d2);
                } else if (!h.contains(b2)) {
                    d.j.b.d.d(b2, "name");
                    d.j.b.d.d(d2, "value");
                    arrayList.add(b2);
                    arrayList.add(d.m.e.x(d2).toString());
                }
            }
            if (jVar != null) {
                e0.a aVar = new e0.a();
                aVar.f(b0Var);
                aVar.f3001c = jVar.f3154b;
                aVar.e(jVar.f3155c);
                Object[] array = arrayList.toArray(new String[0]);
                if (array != null) {
                    aVar.d(new w((String[]) array, null));
                    if (!z || aVar.f3001c != 100) {
                        return aVar;
                    }
                    return null;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            throw new ProtocolException("Expected ':status' header not present");
        }
        throw new IOException("stream wasn't created");
    }

    @Override // e.j0.h.d
    public i h() {
        return this.f3266d;
    }
}
