package okhttp3.internal.http2;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19979ae;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20154u;
import okhttp3.C20164z;
import okhttp3.Protocol;
import okhttp3.internal.AbstractC20008a;
import okhttp3.internal.C20026c;
import okhttp3.internal.connection.C20039f;
import okhttp3.internal.p529d.AbstractC20045c;
import okhttp3.internal.p529d.C20048e;
import okhttp3.internal.p529d.C20051h;
import okhttp3.internal.p529d.C20052i;
import okhttp3.internal.p529d.C20054k;
import okio.AbstractC20181h;
import okio.AbstractC20203v;
import okio.AbstractC20204w;
import okio.ByteString;
import okio.C20173c;
import okio.C20188o;

/* renamed from: okhttp3.internal.http2.d */
/* loaded from: classes3.dex */
public final class C20083d implements AbstractC20045c {

    /* renamed from: d */
    private static final String f61933d = "host";

    /* renamed from: e */
    private static final String f61934e = "keep-alive";

    /* renamed from: i */
    private static final String f61938i = "encoding";

    /* renamed from: b */
    final C20039f f61942b;

    /* renamed from: m */
    private final AbstractC20158w.AbstractC20159a f61943m;

    /* renamed from: n */
    private final C20085e f61944n;

    /* renamed from: o */
    private C20103g f61945o;

    /* renamed from: p */
    private final Protocol f61946p;

    /* renamed from: c */
    private static final String f61932c = "connection";

    /* renamed from: f */
    private static final String f61935f = "proxy-connection";

    /* renamed from: h */
    private static final String f61937h = "te";

    /* renamed from: g */
    private static final String f61936g = "transfer-encoding";

    /* renamed from: j */
    private static final String f61939j = "upgrade";

    /* renamed from: k */
    private static final List<String> f61940k = C20026c.m8313a(f61932c, "host", "keep-alive", f61935f, f61937h, f61936g, "encoding", f61939j, C20077a.f61871c, C20077a.f61872d, C20077a.f61873e, C20077a.f61874f);

    /* renamed from: l */
    private static final List<String> f61941l = C20026c.m8313a(f61932c, "host", "keep-alive", f61935f, f61937h, f61936g, "encoding", f61939j);

    public C20083d(C20164z zVar, AbstractC20158w.AbstractC20159a aVar, C20039f fVar, C20085e eVar) {
        Protocol protocol;
        this.f61943m = aVar;
        this.f61942b = fVar;
        this.f61944n = eVar;
        if (zVar.m7573w().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        } else {
            protocol = Protocol.HTTP_2;
        }
        this.f61946p = protocol;
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: a */
    public AbstractC20203v mo8095a(C19971ab abVar, long j) {
        return this.f61945o.m7995j();
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: a */
    public void mo8096a(C19971ab abVar) throws IOException {
        if (this.f61945o == null) {
            this.f61945o = this.f61944n.m8077a(m8090b(abVar), abVar.m8566d() != null);
            this.f61945o.m7998g().mo7306a(this.f61943m.mo7628e(), TimeUnit.MILLISECONDS);
            this.f61945o.m7997h().mo7306a(this.f61943m.mo7627f(), TimeUnit.MILLISECONDS);
        }
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: a */
    public void mo8097a() throws IOException {
        this.f61944n.m8057f();
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: b */
    public void mo8091b() throws IOException {
        this.f61945o.m7995j().close();
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: a */
    public C19977ad.C19978a mo8092a(boolean z) throws IOException {
        C19977ad.C19978a a = m8093a(this.f61945o.m8000e(), this.f61946p);
        if (!z || AbstractC20008a.f61594a.mo7567a(a) != 100) {
            return a;
        }
        return null;
    }

    /* renamed from: b */
    public static List<C20077a> m8090b(C19971ab abVar) {
        C20154u c = abVar.m8567c();
        ArrayList arrayList = new ArrayList(c.m7750a() + 4);
        arrayList.add(new C20077a(C20077a.f61876h, abVar.m8569b()));
        arrayList.add(new C20077a(C20077a.f61877i, C20052i.m8203a(abVar.m8572a())));
        String a = abVar.m8570a("Host");
        if (a != null) {
            arrayList.add(new C20077a(C20077a.f61879k, a));
        }
        arrayList.add(new C20077a(C20077a.f61878j, abVar.m8572a().m7704c()));
        int a2 = c.m7750a();
        for (int i = 0; i < a2; i++) {
            ByteString encodeUtf8 = ByteString.encodeUtf8(c.m7749a(i).toLowerCase(Locale.US));
            if (!f61940k.contains(encodeUtf8.utf8())) {
                arrayList.add(new C20077a(encodeUtf8, c.m7742b(i)));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static C19977ad.C19978a m8093a(C20154u uVar, Protocol protocol) throws IOException {
        C20154u.C20155a aVar = new C20154u.C20155a();
        int a = uVar.m7750a();
        C20054k kVar = null;
        for (int i = 0; i < a; i++) {
            String a2 = uVar.m7749a(i);
            String b = uVar.m7742b(i);
            if (a2.equals(C20077a.f61870b)) {
                kVar = C20054k.m8191a("HTTP/1.1 " + b);
            } else if (!f61941l.contains(a2)) {
                AbstractC20008a.f61594a.mo7558a(aVar, a2, b);
            }
        }
        if (kVar != null) {
            return new C19977ad.C19978a().m8515a(protocol).m8520a(kVar.f61800e).m8518a(kVar.f61801f).m8510a(aVar.m7735a());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: a */
    public AbstractC19979ae mo8094a(C19977ad adVar) throws IOException {
        this.f61942b.f61752c.m7770f(this.f61942b.f61751b);
        return new C20051h(adVar.m8537b("Content-Type"), C20048e.m8230a(adVar), C20188o.m7401a(new C20084a(this.f61945o.m7996i())));
    }

    @Override // okhttp3.internal.p529d.AbstractC20045c
    /* renamed from: c */
    public void mo8089c() {
        C20103g gVar = this.f61945o;
        if (gVar != null) {
            gVar.m8006b(ErrorCode.CANCEL);
        }
    }

    /* renamed from: okhttp3.internal.http2.d$a */
    /* loaded from: classes.dex */
    class C20084a extends AbstractC20181h {

        /* renamed from: a */
        boolean f61947a = false;

        /* renamed from: b */
        long f61948b = 0;

        C20084a(AbstractC20204w wVar) {
            super(wVar);
        }

        @Override // okio.AbstractC20181h, okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            try {
                long b = m7438a().mo345b(cVar, j);
                if (b > 0) {
                    this.f61948b += b;
                }
                return b;
            } catch (IOException e) {
                m8088a(e);
                throw e;
            }
        }

        @Override // okio.AbstractC20181h, okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            m8088a(null);
        }

        /* renamed from: a */
        private void m8088a(IOException iOException) {
            if (!this.f61947a) {
                this.f61947a = true;
                C20083d.this.f61942b.m8251a(false, C20083d.this, this.f61948b, iOException);
            }
        }
    }
}
