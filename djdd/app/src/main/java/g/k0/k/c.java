package g.k0.k;

import g.u;
import h.f;

/* compiled from: Header.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final f f12070a;

    /* renamed from: b  reason: collision with root package name */
    public final f f12071b;

    /* renamed from: c  reason: collision with root package name */
    final int f12072c;
    public static final f PSEUDO_PREFIX = f.d(":");
    public static final String RESPONSE_STATUS_UTF8 = ":status";
    public static final f RESPONSE_STATUS = f.d(RESPONSE_STATUS_UTF8);
    public static final String TARGET_METHOD_UTF8 = ":method";
    public static final f TARGET_METHOD = f.d(TARGET_METHOD_UTF8);
    public static final String TARGET_PATH_UTF8 = ":path";
    public static final f TARGET_PATH = f.d(TARGET_PATH_UTF8);
    public static final String TARGET_SCHEME_UTF8 = ":scheme";
    public static final f TARGET_SCHEME = f.d(TARGET_SCHEME_UTF8);
    public static final String TARGET_AUTHORITY_UTF8 = ":authority";
    public static final f TARGET_AUTHORITY = f.d(TARGET_AUTHORITY_UTF8);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Header.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(u uVar);
    }

    public c(String str, String str2) {
        this(f.d(str), f.d(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f12070a.equals(cVar.f12070a) && this.f12071b.equals(cVar.f12071b);
    }

    public int hashCode() {
        return ((527 + this.f12070a.hashCode()) * 31) + this.f12071b.hashCode();
    }

    public String toString() {
        return g.k0.c.a("%s: %s", this.f12070a.n(), this.f12071b.n());
    }

    public c(f fVar, String str) {
        this(fVar, f.d(str));
    }

    public c(f fVar, f fVar2) {
        this.f12070a = fVar;
        this.f12071b = fVar2;
        this.f12072c = fVar.j() + 32 + fVar2.j();
    }
}
