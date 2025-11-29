package com.squareup.okhttp;

import com.squareup.okhttp.C11942n;
import com.squareup.okhttp.internal.p331a.C11853i;
import java.util.Collections;
import java.util.List;
import org.eclipse.jetty.http.C20552k;

/* renamed from: com.squareup.okhttp.u */
/* loaded from: classes5.dex */
public final class C11958u {

    /* renamed from: a */
    private final C11952s f40698a;

    /* renamed from: b */
    private final Protocol f40699b;

    /* renamed from: c */
    private final int f40700c;

    /* renamed from: d */
    private final String f40701d;

    /* renamed from: e */
    private final C11941m f40702e;

    /* renamed from: f */
    private final C11942n f40703f;

    /* renamed from: g */
    private final AbstractC11961v f40704g;

    /* renamed from: h */
    private C11958u f40705h;

    /* renamed from: i */
    private C11958u f40706i;

    /* renamed from: j */
    private final C11958u f40707j;

    /* renamed from: k */
    private volatile C11819d f40708k;

    private C11958u(C11960a aVar) {
        this.f40698a = aVar.f40709a;
        this.f40699b = aVar.f40710b;
        this.f40700c = aVar.f40711c;
        this.f40701d = aVar.f40712d;
        this.f40702e = aVar.f40713e;
        this.f40703f = aVar.f40714f.m32070a();
        this.f40704g = aVar.f40715g;
        this.f40705h = aVar.f40716h;
        this.f40706i = aVar.f40717i;
        this.f40707j = aVar.f40718j;
    }

    /* renamed from: a */
    public C11952s m31943a() {
        return this.f40698a;
    }

    /* renamed from: b */
    public Protocol m31939b() {
        return this.f40699b;
    }

    /* renamed from: c */
    public int m31936c() {
        return this.f40700c;
    }

    /* renamed from: d */
    public boolean m31934d() {
        int i = this.f40700c;
        return i >= 200 && i < 300;
    }

    /* renamed from: e */
    public String m31932e() {
        return this.f40701d;
    }

    /* renamed from: f */
    public C11941m m31930f() {
        return this.f40702e;
    }

    /* renamed from: a */
    public List<String> m31941a(String str) {
        return this.f40703f.m32071c(str);
    }

    /* renamed from: b */
    public String m31937b(String str) {
        return m31940a(str, null);
    }

    /* renamed from: a */
    public String m31940a(String str, String str2) {
        String a = this.f40703f.m32078a(str);
        return a != null ? a : str2;
    }

    /* renamed from: g */
    public C11942n m31928g() {
        return this.f40703f;
    }

    /* renamed from: h */
    public AbstractC11961v m31926h() {
        return this.f40704g;
    }

    /* renamed from: i */
    public C11960a m31924i() {
        return new C11960a();
    }

    /* renamed from: j */
    public boolean m31922j() {
        int i = this.f40700c;
        if (i == 307) {
            return true;
        }
        switch (i) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    /* renamed from: k */
    public C11958u m31920k() {
        return this.f40705h;
    }

    /* renamed from: l */
    public C11958u m31919l() {
        return this.f40706i;
    }

    /* renamed from: m */
    public C11958u m31918m() {
        return this.f40707j;
    }

    /* renamed from: n */
    public List<C11825g> m31917n() {
        String str;
        int i = this.f40700c;
        if (i == 401) {
            str = C20552k.f63509ae;
        } else if (i != 407) {
            return Collections.emptyList();
        } else {
            str = C20552k.f63477Z;
        }
        return C11853i.m32546b(m31928g(), str);
    }

    /* renamed from: o */
    public C11819d m31916o() {
        C11819d dVar = this.f40708k;
        if (dVar != null) {
            return dVar;
        }
        C11819d a = C11819d.m32712a(this.f40703f);
        this.f40708k = a;
        return a;
    }

    public String toString() {
        return "Response{protocol=" + this.f40699b + ", code=" + this.f40700c + ", message=" + this.f40701d + ", url=" + this.f40698a.m31982c() + '}';
    }

    /* renamed from: com.squareup.okhttp.u$a */
    /* loaded from: classes5.dex */
    public static class C11960a {

        /* renamed from: a */
        private C11952s f40709a;

        /* renamed from: b */
        private Protocol f40710b;

        /* renamed from: c */
        private int f40711c;

        /* renamed from: d */
        private String f40712d;

        /* renamed from: e */
        private C11941m f40713e;

        /* renamed from: f */
        private C11942n.C11944a f40714f;

        /* renamed from: g */
        private AbstractC11961v f40715g;

        /* renamed from: h */
        private C11958u f40716h;

        /* renamed from: i */
        private C11958u f40717i;

        /* renamed from: j */
        private C11958u f40718j;

        public C11960a() {
            this.f40711c = -1;
            this.f40714f = new C11942n.C11944a();
        }

        private C11960a(C11958u uVar) {
            this.f40711c = -1;
            this.f40709a = uVar.f40698a;
            this.f40710b = uVar.f40699b;
            this.f40711c = uVar.f40700c;
            this.f40712d = uVar.f40701d;
            this.f40713e = uVar.f40702e;
            this.f40714f = uVar.f40703f.m32072c();
            this.f40715g = uVar.f40704g;
            this.f40716h = uVar.f40705h;
            this.f40717i = uVar.f40706i;
            this.f40718j = uVar.f40707j;
        }

        /* renamed from: a */
        public C11960a m31910a(C11952s sVar) {
            this.f40709a = sVar;
            return this;
        }

        /* renamed from: a */
        public C11960a m31913a(Protocol protocol) {
            this.f40710b = protocol;
            return this;
        }

        /* renamed from: a */
        public C11960a m31914a(int i) {
            this.f40711c = i;
            return this;
        }

        /* renamed from: a */
        public C11960a m31906a(String str) {
            this.f40712d = str;
            return this;
        }

        /* renamed from: a */
        public C11960a m31912a(C11941m mVar) {
            this.f40713e = mVar;
            return this;
        }

        /* renamed from: a */
        public C11960a m31904a(String str, String str2) {
            this.f40714f.m32065b(str, str2);
            return this;
        }

        /* renamed from: b */
        public C11960a m31900b(String str, String str2) {
            this.f40714f.m32067a(str, str2);
            return this;
        }

        /* renamed from: b */
        public C11960a m31901b(String str) {
            this.f40714f.m32066b(str);
            return this;
        }

        /* renamed from: a */
        public C11960a m31911a(C11942n nVar) {
            this.f40714f = nVar.m32072c();
            return this;
        }

        /* renamed from: a */
        public C11960a m31907a(AbstractC11961v vVar) {
            this.f40715g = vVar;
            return this;
        }

        /* renamed from: a */
        public C11960a m31908a(C11958u uVar) {
            if (uVar != null) {
                m31905a("networkResponse", uVar);
            }
            this.f40716h = uVar;
            return this;
        }

        /* renamed from: b */
        public C11960a m31902b(C11958u uVar) {
            if (uVar != null) {
                m31905a("cacheResponse", uVar);
            }
            this.f40717i = uVar;
            return this;
        }

        /* renamed from: a */
        private void m31905a(String str, C11958u uVar) {
            if (uVar.f40704g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            } else if (uVar.f40705h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            } else if (uVar.f40706i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            } else if (uVar.f40707j != null) {
                throw new IllegalArgumentException(str + ".priorResponse != null");
            }
        }

        /* renamed from: c */
        public C11960a m31898c(C11958u uVar) {
            if (uVar != null) {
                m31896d(uVar);
            }
            this.f40718j = uVar;
            return this;
        }

        /* renamed from: d */
        private void m31896d(C11958u uVar) {
            if (uVar.f40704g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        /* renamed from: a */
        public C11958u m31915a() {
            if (this.f40709a == null) {
                throw new IllegalStateException("request == null");
            } else if (this.f40710b == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.f40711c >= 0) {
                return new C11958u(this);
            } else {
                throw new IllegalStateException("code < 0: " + this.f40711c);
            }
        }
    }
}
