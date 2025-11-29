package p448h.p449i0.p456i;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.C7265a0;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.C7523v;
import p448h.EnumC7271b0;
import p448h.p449i0.C7313b;
import p448h.p449i0.p453f.C7354f;
import p448h.p449i0.p454g.AbstractC7372d;
import p448h.p449i0.p454g.C7374e;
import p448h.p449i0.p454g.C7376g;
import p448h.p449i0.p454g.C7378i;
import p448h.p449i0.p454g.C7381k;
import p462i.AbstractC7543b0;
import p462i.AbstractC7583z;

/* renamed from: h.i0.i.g */
/* loaded from: classes2.dex */
public final class C7421g implements AbstractC7372d {

    /* renamed from: e */
    private volatile C7427i f27131e;

    /* renamed from: f */
    private final EnumC7271b0 f27132f;

    /* renamed from: g */
    private volatile boolean f27133g;

    /* renamed from: h */
    private final C7354f f27134h;

    /* renamed from: i */
    private final C7376g f27135i;

    /* renamed from: j */
    private final C7402f f27136j;

    /* renamed from: d */
    public static final C7422a f27130d = new C7422a(null);

    /* renamed from: b */
    private static final List<String> f27128b = C7313b.m31018t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: c */
    private static final List<String> f27129c = C7313b.m31018t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: h.i0.i.g$a */
    /* loaded from: classes2.dex */
    public static final class C7422a {
        private C7422a() {
        }

        public /* synthetic */ C7422a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final List<C7396c> mo25633a(C7281c0 c7281c0) {
            C7234l.m30617e(c7281c0, "request");
            C7523v mo25188f = c7281c0.mo25188f();
            ArrayList arrayList = new ArrayList(mo25188f.size() + 4);
            arrayList.add(new C7396c(C7396c.f26986c, c7281c0.mo25190h()));
            arrayList.add(new C7396c(C7396c.f26987d, C7378i.f26949a.mo25541c(c7281c0.mo25193k())));
            String mo25186d = c7281c0.mo25186d("Host");
            if (mo25186d != null) {
                arrayList.add(new C7396c(C7396c.f26989f, mo25186d));
            }
            arrayList.add(new C7396c(C7396c.f26988e, c7281c0.mo25193k().mo25902r()));
            int size = mo25188f.size();
            for (int i = 0; i < size; i++) {
                String mo25865c = mo25188f.mo25865c(i);
                Locale locale = Locale.US;
                C7234l.m30616d(locale, "Locale.US");
                Objects.requireNonNull(mo25865c, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = mo25865c.toLowerCase(locale);
                C7234l.m30616d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (!C7421g.f27128b.contains(lowerCase) || (C7234l.m30613a(lowerCase, "te") && C7234l.m30613a(mo25188f.mo25868f(i), "trailers"))) {
                    arrayList.add(new C7396c(lowerCase, mo25188f.mo25868f(i)));
                }
            }
            return arrayList;
        }

        /* renamed from: b */
        public final C7293e0.C7294a mo25634b(C7523v c7523v, EnumC7271b0 enumC7271b0) {
            C7234l.m30617e(c7523v, "headerBlock");
            C7234l.m30617e(enumC7271b0, "protocol");
            C7523v.C7524a c7524a = new C7523v.C7524a();
            int size = c7523v.size();
            C7381k c7381k = null;
            for (int i = 0; i < size; i++) {
                String mo25865c = c7523v.mo25865c(i);
                String mo25868f = c7523v.mo25868f(i);
                if (C7234l.m30613a(mo25865c, ":status")) {
                    C7381k.C7382a c7382a = C7381k.f26952a;
                    c7381k = c7382a.mo25543a("HTTP/1.1 " + mo25868f);
                } else if (!C7421g.f27129c.contains(mo25865c)) {
                    c7524a.mo25877d(mo25865c, mo25868f);
                }
            }
            if (c7381k != null) {
                return new C7293e0.C7294a().mo25271p(enumC7271b0).mo25262g(c7381k.f26954c).mo25268m(c7381k.f26955d).mo25266k(c7524a.mo25879f());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }
    }

    public C7421g(C7265a0 c7265a0, C7354f c7354f, C7376g c7376g, C7402f c7402f) {
        C7234l.m30617e(c7265a0, "client");
        C7234l.m30617e(c7354f, "connection");
        C7234l.m30617e(c7376g, "chain");
        C7234l.m30617e(c7402f, "http2Connection");
        this.f27134h = c7354f;
        this.f27135i = c7376g;
        this.f27136j = c7402f;
        List<EnumC7271b0> mo25077A = c7265a0.mo25077A();
        EnumC7271b0 enumC7271b0 = EnumC7271b0.H2_PRIOR_KNOWLEDGE;
        this.f27132f = !mo25077A.contains(enumC7271b0) ? EnumC7271b0.HTTP_2 : enumC7271b0;
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: a */
    public void mo25516a() {
        C7427i c7427i = this.f27131e;
        C7234l.m30615c(c7427i);
        c7427i.mo25663n().close();
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: b */
    public void mo25517b(C7281c0 c7281c0) {
        C7234l.m30617e(c7281c0, "request");
        if (this.f27131e != null) {
            return;
        }
        this.f27131e = this.f27136j.mo25587f0(f27130d.mo25633a(c7281c0), c7281c0.mo25183a() != null);
        if (this.f27133g) {
            C7427i c7427i = this.f27131e;
            C7234l.m30615c(c7427i);
            c7427i.mo25655f(EnumC7394b.CANCEL);
            throw new IOException("Canceled");
        }
        C7427i c7427i2 = this.f27131e;
        C7234l.m30615c(c7427i2);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c7427i2.mo25671v().mo25956g(this.f27135i.mo25536h(), timeUnit);
        C7427i c7427i3 = this.f27131e;
        C7234l.m30615c(c7427i3);
        c7427i3.mo25650E().mo25956g(this.f27135i.mo25538j(), timeUnit);
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: c */
    public AbstractC7543b0 mo25518c(C7293e0 c7293e0) {
        C7234l.m30617e(c7293e0, "response");
        C7427i c7427i = this.f27131e;
        C7234l.m30615c(c7427i);
        return c7427i.mo25665p();
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    public void cancel() {
        this.f27133g = true;
        C7427i c7427i = this.f27131e;
        if (c7427i != null) {
            c7427i.mo25655f(EnumC7394b.CANCEL);
        }
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: d */
    public C7293e0.C7294a mo25520d(boolean z) {
        C7427i c7427i = this.f27131e;
        C7234l.m30615c(c7427i);
        C7293e0.C7294a mo25634b = f27130d.mo25634b(c7427i.mo25648C(), this.f27132f);
        if (!z || mo25634b.mo25263h() != 100) {
            return mo25634b;
        }
        return null;
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: e */
    public C7354f mo25521e() {
        return this.f27134h;
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: f */
    public void mo25522f() {
        this.f27136j.flush();
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: g */
    public long mo25523g(C7293e0 c7293e0) {
        C7234l.m30617e(c7293e0, "response");
        if (!C7374e.m31299b(c7293e0)) {
            return 0L;
        }
        return C7313b.m31017s(c7293e0);
    }

    @Override // p448h.p449i0.p454g.AbstractC7372d
    /* renamed from: h */
    public AbstractC7583z mo25524h(C7281c0 c7281c0, long j) {
        C7234l.m30617e(c7281c0, "request");
        C7427i c7427i = this.f27131e;
        C7234l.m30615c(c7427i);
        return c7427i.mo25663n();
    }
}
