package okhttp3.internal.p529d;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20132j;
import okhttp3.AbstractC20147r;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.internal.C20026c;
import okhttp3.internal.connection.C20034c;
import okhttp3.internal.connection.C20039f;

/* renamed from: okhttp3.internal.d.g */
/* loaded from: classes.dex */
public final class C20050g implements AbstractC20158w.AbstractC20159a {

    /* renamed from: a */
    private final List<AbstractC20158w> f61775a;

    /* renamed from: b */
    private final C20039f f61776b;

    /* renamed from: c */
    private final AbstractC20045c f61777c;

    /* renamed from: d */
    private final C20034c f61778d;

    /* renamed from: e */
    private final int f61779e;

    /* renamed from: f */
    private final C19971ab f61780f;

    /* renamed from: g */
    private final AbstractC19999e f61781g;

    /* renamed from: h */
    private final AbstractC20147r f61782h;

    /* renamed from: i */
    private final int f61783i;

    /* renamed from: j */
    private final int f61784j;

    /* renamed from: k */
    private final int f61785k;

    /* renamed from: l */
    private int f61786l;

    public C20050g(List<AbstractC20158w> list, C20039f fVar, AbstractC20045c cVar, C20034c cVar2, int i, C19971ab abVar, AbstractC19999e eVar, AbstractC20147r rVar, int i2, int i3, int i4) {
        this.f61775a = list;
        this.f61778d = cVar2;
        this.f61776b = fVar;
        this.f61777c = cVar;
        this.f61779e = i;
        this.f61780f = abVar;
        this.f61781g = eVar;
        this.f61782h = rVar;
        this.f61783i = i2;
        this.f61784j = i3;
        this.f61785k = i4;
    }

    @Override // okhttp3.AbstractC20158w.AbstractC20159a
    /* renamed from: b */
    public AbstractC20132j mo7633b() {
        return this.f61778d;
    }

    @Override // okhttp3.AbstractC20158w.AbstractC20159a
    /* renamed from: d */
    public int mo7629d() {
        return this.f61783i;
    }

    @Override // okhttp3.AbstractC20158w.AbstractC20159a
    /* renamed from: a */
    public AbstractC20158w.AbstractC20159a mo7635a(int i, TimeUnit timeUnit) {
        return new C20050g(this.f61775a, this.f61776b, this.f61777c, this.f61778d, this.f61779e, this.f61780f, this.f61781g, this.f61782h, C20026c.m8328a("timeout", i, timeUnit), this.f61784j, this.f61785k);
    }

    @Override // okhttp3.AbstractC20158w.AbstractC20159a
    /* renamed from: e */
    public int mo7628e() {
        return this.f61784j;
    }

    @Override // okhttp3.AbstractC20158w.AbstractC20159a
    /* renamed from: b */
    public AbstractC20158w.AbstractC20159a mo7632b(int i, TimeUnit timeUnit) {
        return new C20050g(this.f61775a, this.f61776b, this.f61777c, this.f61778d, this.f61779e, this.f61780f, this.f61781g, this.f61782h, this.f61783i, C20026c.m8328a("timeout", i, timeUnit), this.f61785k);
    }

    @Override // okhttp3.AbstractC20158w.AbstractC20159a
    /* renamed from: f */
    public int mo7627f() {
        return this.f61785k;
    }

    @Override // okhttp3.AbstractC20158w.AbstractC20159a
    /* renamed from: c */
    public AbstractC20158w.AbstractC20159a mo7630c(int i, TimeUnit timeUnit) {
        return new C20050g(this.f61775a, this.f61776b, this.f61777c, this.f61778d, this.f61779e, this.f61780f, this.f61781g, this.f61782h, this.f61783i, this.f61784j, C20026c.m8328a("timeout", i, timeUnit));
    }

    /* renamed from: g */
    public C20039f m8207g() {
        return this.f61776b;
    }

    /* renamed from: h */
    public AbstractC20045c m8206h() {
        return this.f61777c;
    }

    @Override // okhttp3.AbstractC20158w.AbstractC20159a
    /* renamed from: c */
    public AbstractC19999e mo7631c() {
        return this.f61781g;
    }

    /* renamed from: i */
    public AbstractC20147r m8205i() {
        return this.f61782h;
    }

    @Override // okhttp3.AbstractC20158w.AbstractC20159a
    /* renamed from: a */
    public C19971ab mo7636a() {
        return this.f61780f;
    }

    @Override // okhttp3.AbstractC20158w.AbstractC20159a
    /* renamed from: a */
    public C19977ad mo7634a(C19971ab abVar) throws IOException {
        return m8208a(abVar, this.f61776b, this.f61777c, this.f61778d);
    }

    /* renamed from: a */
    public C19977ad m8208a(C19971ab abVar, C20039f fVar, AbstractC20045c cVar, C20034c cVar2) throws IOException {
        if (this.f61779e < this.f61775a.size()) {
            this.f61786l++;
            if (this.f61777c != null && !this.f61778d.m8278a(abVar.m8572a())) {
                throw new IllegalStateException("network interceptor " + this.f61775a.get(this.f61779e - 1) + " must retain the same host and port");
            } else if (this.f61777c == null || this.f61786l <= 1) {
                C20050g gVar = new C20050g(this.f61775a, fVar, cVar, cVar2, this.f61779e + 1, abVar, this.f61781g, this.f61782h, this.f61783i, this.f61784j, this.f61785k);
                AbstractC20158w wVar = this.f61775a.get(this.f61779e);
                C19977ad intercept = wVar.intercept(gVar);
                if (cVar != null && this.f61779e + 1 < this.f61775a.size() && gVar.f61786l != 1) {
                    throw new IllegalStateException("network interceptor " + wVar + " must call proceed() exactly once");
                } else if (intercept == null) {
                    throw new NullPointerException("interceptor " + wVar + " returned null");
                } else if (intercept.m8531h() != null) {
                    return intercept;
                } else {
                    throw new IllegalStateException("interceptor " + wVar + " returned a response with no body");
                }
            } else {
                throw new IllegalStateException("network interceptor " + this.f61775a.get(this.f61779e - 1) + " must call proceed() exactly once");
            }
        } else {
            throw new AssertionError();
        }
    }
}
