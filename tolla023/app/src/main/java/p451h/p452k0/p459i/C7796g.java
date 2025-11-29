package p451h.p452k0.p459i;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.C7635a0;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.C7914v;
import p451h.EnumC7641b0;
import p451h.p452k0.C7687b;
import p451h.p452k0.p456f.C7728f;
import p451h.p452k0.p457g.AbstractC7747d;
import p451h.p452k0.p457g.C7749e;
import p451h.p452k0.p457g.C7751g;
import p451h.p452k0.p457g.C7753i;
import p451h.p452k0.p457g.C7756k;
import p466i.AbstractC7932a0;
import p466i.AbstractC7936c0;

/* renamed from: h.k0.i.g */
/* loaded from: classes2.dex */
public final class C7796g implements AbstractC7747d {

    /* renamed from: e */
    private volatile C7802i f30743e;

    /* renamed from: f */
    private final EnumC7641b0 f30744f;

    /* renamed from: g */
    private volatile boolean f30745g;

    /* renamed from: h */
    private final C7728f f30746h;

    /* renamed from: i */
    private final C7751g f30747i;

    /* renamed from: j */
    private final C7777f f30748j;

    /* renamed from: d */
    public static final C7797a f30742d = new C7797a(null);

    /* renamed from: b */
    private static final List<String> f30740b = C7687b.m1598t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: c */
    private static final List<String> f30741c = C7687b.m1598t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: h.k0.i.g$a */
    /* loaded from: classes2.dex */
    public static final class C7797a {
        private C7797a() {
        }

        public /* synthetic */ C7797a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final List<C7771c> m1170a(C7651c0 c7651c0) {
            C7603l.m1980e(c7651c0, "request");
            C7914v m1782f = c7651c0.m1782f();
            ArrayList arrayList = new ArrayList(m1782f.size() + 4);
            arrayList.add(new C7771c(C7771c.f30598c, c7651c0.m1780h()));
            arrayList.add(new C7771c(C7771c.f30599d, C7753i.f30561a.m1319c(c7651c0.m1777k())));
            String m1784d = c7651c0.m1784d("Host");
            if (m1784d != null) {
                arrayList.add(new C7771c(C7771c.f30601f, m1784d));
            }
            arrayList.add(new C7771c(C7771c.f30600e, c7651c0.m1777k().m809r()));
            int size = m1782f.size();
            for (int i = 0; i < size; i++) {
                String m848c = m1782f.m848c(i);
                Locale locale = Locale.US;
                C7603l.m1981d(locale, "Locale.US");
                Objects.requireNonNull(m848c, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = m848c.toLowerCase(locale);
                C7603l.m1981d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (!C7796g.f30740b.contains(lowerCase) || (C7603l.m1984a(lowerCase, "te") && C7603l.m1984a(m1782f.m845f(i), "trailers"))) {
                    arrayList.add(new C7771c(lowerCase, m1782f.m845f(i)));
                }
            }
            return arrayList;
        }

        /* renamed from: b */
        public final C7663e0.C7664a m1169b(C7914v c7914v, EnumC7641b0 enumC7641b0) {
            C7603l.m1980e(c7914v, "headerBlock");
            C7603l.m1980e(enumC7641b0, "protocol");
            C7914v.C7915a c7915a = new C7914v.C7915a();
            int size = c7914v.size();
            C7756k c7756k = null;
            for (int i = 0; i < size; i++) {
                String m848c = c7914v.m848c(i);
                String m845f = c7914v.m845f(i);
                if (C7603l.m1984a(m848c, ":status")) {
                    C7756k.C7757a c7757a = C7756k.f30564a;
                    c7756k = c7757a.m1312a("HTTP/1.1 " + m845f);
                } else if (!C7796g.f30741c.contains(m848c)) {
                    c7915a.m840d(m848c, m845f);
                }
            }
            if (c7756k != null) {
                return new C7663e0.C7664a().m1697p(enumC7641b0).m1706g(c7756k.f30566c).m1700m(c7756k.f30567d).m1702k(c7915a.m838f());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }
    }

    public C7796g(C7635a0 c7635a0, C7728f c7728f, C7751g c7751g, C7777f c7777f) {
        C7603l.m1980e(c7635a0, "client");
        C7603l.m1980e(c7728f, "connection");
        C7603l.m1980e(c7751g, "chain");
        C7603l.m1980e(c7777f, "http2Connection");
        this.f30746h = c7728f;
        this.f30747i = c7751g;
        this.f30748j = c7777f;
        List<EnumC7641b0> m1896B = c7635a0.m1896B();
        EnumC7641b0 enumC7641b0 = EnumC7641b0.H2_PRIOR_KNOWLEDGE;
        this.f30744f = !m1896B.contains(enumC7641b0) ? EnumC7641b0.HTTP_2 : enumC7641b0;
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: a */
    public void mo1180a() {
        C7802i c7802i = this.f30743e;
        C7603l.m1982c(c7802i);
        c7802i.m1117n().close();
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: b */
    public void mo1179b(C7651c0 c7651c0) {
        C7603l.m1980e(c7651c0, "request");
        if (this.f30743e != null) {
            return;
        }
        this.f30743e = this.f30748j.m1218h0(f30742d.m1170a(c7651c0), c7651c0.m1787a() != null);
        if (this.f30745g) {
            C7802i c7802i = this.f30743e;
            C7603l.m1982c(c7802i);
            c7802i.m1125f(EnumC7769b.CANCEL);
            throw new IOException("Canceled");
        }
        C7802i c7802i2 = this.f30743e;
        C7603l.m1982c(c7802i2);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c7802i2.m1109v().mo617g(this.f30747i.m1325h(), timeUnit);
        C7802i c7802i3 = this.f30743e;
        C7603l.m1982c(c7802i3);
        c7802i3.m1131E().mo617g(this.f30747i.m1323j(), timeUnit);
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: c */
    public AbstractC7936c0 mo1178c(C7663e0 c7663e0) {
        C7603l.m1980e(c7663e0, "response");
        C7802i c7802i = this.f30743e;
        C7603l.m1982c(c7802i);
        return c7802i.m1115p();
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    public void cancel() {
        this.f30745g = true;
        C7802i c7802i = this.f30743e;
        if (c7802i != null) {
            c7802i.m1125f(EnumC7769b.CANCEL);
        }
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: d */
    public C7663e0.C7664a mo1177d(boolean z) {
        C7802i c7802i = this.f30743e;
        C7603l.m1982c(c7802i);
        C7663e0.C7664a m1169b = f30742d.m1169b(c7802i.m1133C(), this.f30744f);
        if (!z || m1169b.m1705h() != 100) {
            return m1169b;
        }
        return null;
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: e */
    public C7728f mo1176e() {
        return this.f30746h;
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: f */
    public void mo1175f() {
        this.f30748j.flush();
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: g */
    public long mo1174g(C7663e0 c7663e0) {
        C7603l.m1980e(c7663e0, "response");
        if (!C7749e.m1342b(c7663e0)) {
            return 0L;
        }
        return C7687b.m1599s(c7663e0);
    }

    @Override // p451h.p452k0.p457g.AbstractC7747d
    /* renamed from: h */
    public AbstractC7932a0 mo1173h(C7651c0 c7651c0, long j) {
        C7603l.m1980e(c7651c0, "request");
        C7802i c7802i = this.f30743e;
        C7603l.m1982c(c7802i);
        return c7802i.m1117n();
    }
}
