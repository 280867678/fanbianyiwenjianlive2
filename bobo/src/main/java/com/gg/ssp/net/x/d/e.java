package com.gg.ssp.net.x.d;

import com.gg.ssp.net.x.a;
import com.gg.ssp.net.x.a.c;
import com.gg.ssp.net.x.a.i;
import com.gg.ssp.net.x.b;
import com.gg.ssp.net.x.f.f;

/* compiled from: HttpManagerImpl */
public final class e implements f {
    private static final Object a = new Object();
    private static volatile e b;

    private e() {
    }

    public static void a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new e();
                }
            }
        }
        b.a(b);
    }

    @Override // com.gg.ssp.net.x.f.f
    public <T> c a(m mVar, com.gg.ssp.net.x.a.e<T> eVar) {
        return a(g.GET, mVar, eVar);
    }

    public <T> c a(g gVar, m mVar, com.gg.ssp.net.x.a.e<T> eVar) {
        mVar.a(gVar);
        return a.c().a(new h(mVar, eVar instanceof c ? (c) eVar : null, eVar));
    }

    @Override // com.gg.ssp.net.x.f.f
    public <T> T a(m mVar, Class<T> cls) {
        return (T) a(g.GET, mVar, cls);
    }

    @Override // com.gg.ssp.net.x.f.f
    public <T> T b(m mVar, Class<T> cls) {
        return (T) a(g.POST, mVar, cls);
    }

    public <T> T a(g gVar, m mVar, Class<T> cls) {
        return (T) a(gVar, mVar, (i) new f(this, cls));
    }

    public <T> T a(g gVar, m mVar, i<T> iVar) {
        mVar.a(gVar);
        return (T) a.c().b(new h(mVar, null, iVar));
    }
}
