package com.squareup.okhttp;

import com.squareup.okhttp.internal.C11892i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import okio.AbstractC20177d;
import org.jsoup.helper.C21214b;

/* renamed from: com.squareup.okhttp.p */
/* loaded from: classes5.dex */
public final class C11946p {

    /* renamed from: a */
    public static final C11945o f40646a = C11945o.m32061a("multipart/mixed");

    /* renamed from: b */
    public static final C11945o f40647b = C11945o.m32061a("multipart/alternative");

    /* renamed from: c */
    public static final C11945o f40648c = C11945o.m32061a("multipart/digest");

    /* renamed from: d */
    public static final C11945o f40649d = C11945o.m32061a("multipart/parallel");

    /* renamed from: e */
    public static final C11945o f40650e = C11945o.m32061a(C21214b.f65834d);

    /* renamed from: f */
    private final String f40651f;

    /* renamed from: g */
    private C11945o f40652g;

    /* renamed from: h */
    private final List<C11942n> f40653h;

    /* renamed from: i */
    private final List<AbstractC11955t> f40654i;

    public C11946p() {
        this(UUID.randomUUID().toString());
    }

    public C11946p(String str) {
        this.f40652g = f40646a;
        this.f40653h = new ArrayList();
        this.f40654i = new ArrayList();
        this.f40651f = str;
    }

    /* renamed from: a */
    public C11946p m32055a(C11945o oVar) {
        if (oVar == null) {
            throw new NullPointerException("type == null");
        } else if (oVar.m32062a().equals("multipart")) {
            this.f40652g = oVar;
            return this;
        } else {
            throw new IllegalArgumentException("multipart != " + oVar);
        }
    }

    /* renamed from: a */
    public C11946p m32054a(AbstractC11955t tVar) {
        return m32056a(null, tVar);
    }

    /* renamed from: a */
    public C11946p m32056a(C11942n nVar, AbstractC11955t tVar) {
        if (tVar == null) {
            throw new NullPointerException("body == null");
        } else if (nVar != null && nVar.m32078a("Content-Type") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        } else if (nVar == null || nVar.m32078a("Content-Length") == null) {
            this.f40653h.add(nVar);
            this.f40654i.add(tVar);
            return this;
        } else {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
    }

    /* renamed from: a */
    public AbstractC11955t m32057a() {
        if (!this.f40653h.isEmpty()) {
            return new C11947a(this.f40652g, this.f40651f, this.f40653h, this.f40654i);
        }
        throw new IllegalStateException("Multipart body must have at least one part.");
    }

    /* renamed from: com.squareup.okhttp.p$a */
    /* loaded from: classes5.dex */
    private static final class C11947a extends AbstractC11955t {

        /* renamed from: a */
        private final String f40655a;

        /* renamed from: b */
        private final C11945o f40656b;

        /* renamed from: c */
        private final List<C11942n> f40657c;

        /* renamed from: d */
        private final List<AbstractC11955t> f40658d;

        public C11947a(C11945o oVar, String str, List<C11942n> list, List<AbstractC11955t> list2) {
            if (oVar != null) {
                this.f40655a = str;
                this.f40656b = C11945o.m32061a(oVar + "; boundary=" + str);
                this.f40657c = C11892i.m32355a(list);
                this.f40658d = C11892i.m32355a(list2);
                return;
            }
            throw new NullPointerException("type == null");
        }

        @Override // com.squareup.okhttp.AbstractC11955t
        /* renamed from: a */
        public C11945o mo31946a() {
            return this.f40656b;
        }

        @Override // com.squareup.okhttp.AbstractC11955t
        /* renamed from: a */
        public void mo31945a(AbstractC20177d dVar) throws IOException {
            byte[] bytes = this.f40655a.getBytes("UTF-8");
            int i = 0;
            boolean z = true;
            while (i < this.f40657c.size()) {
                m32052a(dVar, bytes, z, false);
                m32053a(dVar, this.f40657c.get(i), this.f40658d.get(i));
                i++;
                z = false;
            }
            m32052a(dVar, bytes, false, true);
        }

        /* renamed from: a */
        private static void m32052a(AbstractC20177d dVar, byte[] bArr, boolean z, boolean z2) throws IOException {
            if (!z) {
                dVar.mo7384b("\r\n");
            }
            dVar.mo7384b("--");
            dVar.mo7378d(bArr);
            if (z2) {
                dVar.mo7384b("--");
            } else {
                dVar.mo7384b("\r\n");
            }
        }

        /* renamed from: a */
        private void m32053a(AbstractC20177d dVar, C11942n nVar, AbstractC11955t tVar) throws IOException {
            if (nVar != null) {
                for (int i = 0; i < nVar.m32080a(); i++) {
                    dVar.mo7384b(nVar.m32079a(i)).mo7384b(": ").mo7384b(nVar.m32074b(i)).mo7384b("\r\n");
                }
            }
            C11945o a = tVar.mo31946a();
            if (a != null) {
                dVar.mo7384b("Content-Type: ").mo7384b(a.toString()).mo7384b("\r\n");
            }
            long b = tVar.mo31944b();
            if (b != -1) {
                dVar.mo7384b("Content-Length: ").mo7384b(Long.toString(b)).mo7384b("\r\n");
            }
            dVar.mo7384b("\r\n");
            tVar.mo31945a(dVar);
        }
    }
}
