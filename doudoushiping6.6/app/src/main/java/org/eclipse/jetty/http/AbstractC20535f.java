package org.eclipse.jetty.http;

import java.io.IOException;
import java.io.InputStream;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;

/* renamed from: org.eclipse.jetty.http.f */
/* loaded from: classes.dex */
public interface AbstractC20535f {
    /* renamed from: a */
    AbstractC20592e mo4070a();

    /* renamed from: b */
    AbstractC20592e mo4069b();

    /* renamed from: c */
    AbstractC20592e mo4068c();

    /* renamed from: d */
    AbstractC20592e mo4067d();

    /* renamed from: e */
    AbstractC20592e mo4066e();

    /* renamed from: f */
    AbstractC20925e mo4065f();

    /* renamed from: g */
    long mo4064g();

    /* renamed from: h */
    InputStream mo4063h() throws IOException;

    /* renamed from: i */
    void mo4062i();

    /* renamed from: org.eclipse.jetty.http.f$a */
    /* loaded from: classes.dex */
    public static class C20536a implements AbstractC20535f {

        /* renamed from: e */
        private static final AbstractC20904e f63348e = C20902d.m3444a(C20536a.class);

        /* renamed from: a */
        final AbstractC20925e f63349a;

        /* renamed from: b */
        final AbstractC20592e f63350b;

        /* renamed from: c */
        final int f63351c;

        /* renamed from: d */
        final AbstractC20592e f63352d;

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: b */
        public AbstractC20592e mo4069b() {
            return null;
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: d */
        public AbstractC20592e mo4067d() {
            return null;
        }

        public C20536a(AbstractC20925e eVar, AbstractC20592e eVar2) {
            this(eVar, eVar2, -1, false);
        }

        public C20536a(AbstractC20925e eVar, AbstractC20592e eVar2, int i) {
            this(eVar, eVar2, i, false);
        }

        public C20536a(AbstractC20925e eVar, AbstractC20592e eVar2, boolean z) {
            this(eVar, eVar2, -1, z);
        }

        public C20536a(AbstractC20925e eVar, AbstractC20592e eVar2, int i, boolean z) {
            this.f63349a = eVar;
            this.f63350b = eVar2;
            this.f63351c = i;
            this.f63352d = z ? new C20599j(eVar.m3336s()) : null;
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: a */
        public AbstractC20592e mo4070a() {
            return this.f63350b;
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: e */
        public AbstractC20592e mo4066e() {
            return this.f63352d;
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: c */
        public AbstractC20592e mo4068c() {
            InputStream inputStream = null;
            try {
                try {
                    if (this.f63349a.mo3324d() > 0 && this.f63351c >= this.f63349a.mo3324d()) {
                        C20599j jVar = new C20599j((int) this.f63349a.mo3324d());
                        inputStream = this.f63349a.mo3322f();
                        jVar.mo5407a(inputStream, (int) this.f63349a.mo3324d());
                        return jVar;
                    }
                    return null;
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } finally {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        f63348e.mo3415a("Couldn't close inputStream. Possible file handle leak", e2);
                    }
                }
            }
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: g */
        public long mo4064g() {
            return this.f63349a.mo3324d();
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: h */
        public InputStream mo4063h() throws IOException {
            return this.f63349a.mo3322f();
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: f */
        public AbstractC20925e mo4065f() {
            return this.f63349a;
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: i */
        public void mo4062i() {
            this.f63349a.aq_();
        }
    }
}
