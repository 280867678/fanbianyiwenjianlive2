package p446h.p447i0.p454i;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.C7292a0;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.C7550v;
import p446h.EnumC7298b0;
import p446h.p447i0.C7340b;
import p446h.p447i0.p451f.C7381f;
import p446h.p447i0.p452g.AbstractC7399d;
import p446h.p447i0.p452g.C7401e;
import p446h.p447i0.p452g.C7403g;
import p446h.p447i0.p452g.C7405i;
import p446h.p447i0.p452g.C7408k;
import p460i.AbstractC7570b0;
import p460i.AbstractC7610z;

/* renamed from: h.i0.i.g */
/* loaded from: classes2.dex */
public final class C7448g implements AbstractC7399d {

    /* renamed from: e */
    private volatile C7454i f29980e;

    /* renamed from: f */
    private final EnumC7298b0 f29981f;

    /* renamed from: g */
    private volatile boolean f29982g;

    /* renamed from: h */
    private final C7381f f29983h;

    /* renamed from: i */
    private final C7403g f29984i;

    /* renamed from: j */
    private final C7429f f29985j;

    /* renamed from: d */
    public static final C7449a f29979d = new C7449a(null);

    /* renamed from: b */
    private static final List<String> f29977b = C7340b.m1496t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: c */
    private static final List<String> f29978c = C7340b.m1496t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: h.i0.i.g$a */
    /* loaded from: classes2.dex */
    public static final class C7449a {
        private C7449a() {
        }

        public /* synthetic */ C7449a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final List<C7423c> m1070a(C7308c0 c7308c0) {
            C7261l.m1863e(c7308c0, "request");
            C7550v m1668f = c7308c0.m1668f();
            ArrayList arrayList = new ArrayList(m1668f.size() + 4);
            arrayList.add(new C7423c(C7423c.f29835c, c7308c0.m1666h()));
            arrayList.add(new C7423c(C7423c.f29836d, C7405i.f29798a.m1220c(c7308c0.m1663k())));
            String m1670d = c7308c0.m1670d("Host");
            if (m1670d != null) {
                arrayList.add(new C7423c(C7423c.f29838f, m1670d));
            }
            arrayList.add(new C7423c(C7423c.f29837e, c7308c0.m1663k().m761r()));
            int size = m1668f.size();
            for (int i = 0; i < size; i++) {
                String m800c = m1668f.m800c(i);
                Locale locale = Locale.US;
                C7261l.m1864d(locale, "Locale.US");
                Objects.requireNonNull(m800c, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = m800c.toLowerCase(locale);
                C7261l.m1864d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (!C7448g.f29977b.contains(lowerCase) || (C7261l.m1867a(lowerCase, "te") && C7261l.m1867a(m1668f.m797f(i), "trailers"))) {
                    arrayList.add(new C7423c(lowerCase, m1668f.m797f(i)));
                }
            }
            return arrayList;
        }

        /* renamed from: b */
        public final C7320e0.C7321a m1069b(C7550v c7550v, EnumC7298b0 enumC7298b0) {
            C7261l.m1863e(c7550v, "headerBlock");
            C7261l.m1863e(enumC7298b0, "protocol");
            C7550v.C7551a c7551a = new C7550v.C7551a();
            int size = c7550v.size();
            C7408k c7408k = null;
            for (int i = 0; i < size; i++) {
                String m800c = c7550v.m800c(i);
                String m797f = c7550v.m797f(i);
                if (C7261l.m1867a(m800c, ":status")) {
                    C7408k.C7409a c7409a = C7408k.f29801a;
                    c7408k = c7409a.m1213a("HTTP/1.1 " + m797f);
                } else if (!C7448g.f29978c.contains(m800c)) {
                    c7551a.m792d(m800c, m797f);
                }
            }
            if (c7408k != null) {
                return new C7320e0.C7321a().m1586p(enumC7298b0).m1595g(c7408k.f29803c).m1589m(c7408k.f29804d).m1591k(c7551a.m790f());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }
    }

    public C7448g(C7292a0 c7292a0, C7381f c7381f, C7403g c7403g, C7429f c7429f) {
        C7261l.m1863e(c7292a0, "client");
        C7261l.m1863e(c7381f, "connection");
        C7261l.m1863e(c7403g, "chain");
        C7261l.m1863e(c7429f, "http2Connection");
        this.f29983h = c7381f;
        this.f29984i = c7403g;
        this.f29985j = c7429f;
        List<EnumC7298b0> m1780A = c7292a0.m1780A();
        EnumC7298b0 enumC7298b0 = EnumC7298b0.H2_PRIOR_KNOWLEDGE;
        this.f29981f = !m1780A.contains(enumC7298b0) ? EnumC7298b0.HTTP_2 : enumC7298b0;
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: a */
    public void mo1080a() {
        C7454i c7454i = this.f29980e;
        C7261l.m1865c(c7454i);
        c7454i.m1017n().close();
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: b */
    public void mo1079b(C7308c0 c7308c0) {
        C7261l.m1863e(c7308c0, "request");
        if (this.f29980e != null) {
            return;
        }
        this.f29980e = this.f29985j.m1120f0(f29979d.m1070a(c7308c0), c7308c0.m1673a() != null);
        if (this.f29982g) {
            C7454i c7454i = this.f29980e;
            C7261l.m1865c(c7454i);
            c7454i.m1025f(EnumC7421b.CANCEL);
            throw new IOException("Canceled");
        }
        C7454i c7454i2 = this.f29980e;
        C7261l.m1865c(c7454i2);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c7454i2.m1009v().mo581g(this.f29984i.m1226h(), timeUnit);
        C7454i c7454i3 = this.f29980e;
        C7261l.m1865c(c7454i3);
        c7454i3.m1031E().mo581g(this.f29984i.m1224j(), timeUnit);
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: c */
    public AbstractC7570b0 mo1078c(C7320e0 c7320e0) {
        C7261l.m1863e(c7320e0, "response");
        C7454i c7454i = this.f29980e;
        C7261l.m1865c(c7454i);
        return c7454i.m1015p();
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    public void cancel() {
        this.f29982g = true;
        C7454i c7454i = this.f29980e;
        if (c7454i != null) {
            c7454i.m1025f(EnumC7421b.CANCEL);
        }
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: d */
    public C7320e0.C7321a mo1077d(boolean z) {
        C7454i c7454i = this.f29980e;
        C7261l.m1865c(c7454i);
        C7320e0.C7321a m1069b = f29979d.m1069b(c7454i.m1033C(), this.f29981f);
        if (!z || m1069b.m1594h() != 100) {
            return m1069b;
        }
        return null;
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: e */
    public C7381f mo1076e() {
        return this.f29983h;
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: f */
    public void mo1075f() {
        this.f29985j.flush();
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: g */
    public long mo1074g(C7320e0 c7320e0) {
        C7261l.m1863e(c7320e0, "response");
        if (!C7401e.m1243b(c7320e0)) {
            return 0L;
        }
        return C7340b.m1497s(c7320e0);
    }

    @Override // p446h.p447i0.p452g.AbstractC7399d
    /* renamed from: h */
    public AbstractC7610z mo1073h(C7308c0 c7308c0, long j) {
        C7261l.m1863e(c7308c0, "request");
        C7454i c7454i = this.f29980e;
        C7261l.m1865c(c7454i);
        return c7454i.m1017n();
    }
}
