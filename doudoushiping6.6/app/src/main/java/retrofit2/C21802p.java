package retrofit2;

import com.alipay.sdk.util.C2794j;
import java.io.IOException;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.AbstractC19973ac;
import okhttp3.C19971ab;
import okhttp3.C20151s;
import okhttp3.C20154u;
import okhttp3.C20156v;
import okhttp3.C20160x;
import okhttp3.C20161y;
import okio.AbstractC20177d;
import okio.C20173c;

/* renamed from: retrofit2.p */
/* loaded from: classes3.dex */
final class C21802p {

    /* renamed from: b */
    private static final String f67511b = " \"<>^`{}|\\?#";

    /* renamed from: d */
    private final String f67513d;

    /* renamed from: e */
    private final C20156v f67514e;
    @Nullable

    /* renamed from: f */
    private String f67515f;
    @Nullable

    /* renamed from: g */
    private C20156v.C20157a f67516g;

    /* renamed from: h */
    private final C19971ab.C19972a f67517h = new C19971ab.C19972a();
    @Nullable

    /* renamed from: i */
    private C20160x f67518i;

    /* renamed from: j */
    private final boolean f67519j;
    @Nullable

    /* renamed from: k */
    private C20161y.C20162a f67520k;
    @Nullable

    /* renamed from: l */
    private C20151s.C20152a f67521l;
    @Nullable

    /* renamed from: m */
    private AbstractC19973ac f67522m;

    /* renamed from: a */
    private static final char[] f67510a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: c */
    private static final Pattern f67512c = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21802p(String str, C20156v vVar, @Nullable String str2, @Nullable C20154u uVar, @Nullable C20160x xVar, boolean z, boolean z2, boolean z3) {
        this.f67513d = str;
        this.f67514e = vVar;
        this.f67515f = str2;
        this.f67518i = xVar;
        this.f67519j = z;
        if (uVar != null) {
            this.f67517h.m8552a(uVar);
        }
        if (z2) {
            this.f67521l = new C20151s.C20152a();
        } else if (z3) {
            this.f67520k = new C20161y.C20162a();
            this.f67520k.m7608a(C20161y.f62305e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m321a(Object obj) {
        this.f67515f = obj.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m320a(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.f67518i = C20160x.m7625a(str2);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Malformed content type: " + str2, e);
            }
        } else {
            this.f67517h.m8548b(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m319a(String str, String str2, boolean z) {
        if (this.f67515f != null) {
            String a = m318a(str2, z);
            String str3 = this.f67515f;
            String replace = str3.replace("{" + str + C2794j.f5766d, a);
            if (!f67512c.matcher(replace).matches()) {
                this.f67515f = replace;
                return;
            }
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    private static String m318a(String str, boolean z) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt < 32 || codePointAt >= 127 || f67511b.indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                C20173c cVar = new C20173c();
                cVar.mo7383b(str, 0, i);
                m314a(cVar, str, i, length, z);
                return cVar.mo7328s();
            }
            i += Character.charCount(codePointAt);
        }
        return str;
    }

    /* renamed from: a */
    private static void m314a(C20173c cVar, String str, int i, int i2, boolean z) {
        C20173c cVar2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt < 32 || codePointAt >= 127 || f67511b.indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                    if (cVar2 == null) {
                        cVar2 = new C20173c();
                    }
                    cVar2.mo7370n(codePointAt);
                    while (!cVar2.mo7343f()) {
                        int i3 = cVar2.mo7339i() & 255;
                        cVar.mo7371m(37);
                        cVar.mo7371m((int) f67510a[(i3 >> 4) & 15]);
                        cVar.mo7371m((int) f67510a[i3 & 15]);
                    }
                } else {
                    cVar.mo7370n(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m313b(String str, @Nullable String str2, boolean z) {
        String str3 = this.f67515f;
        if (str3 != null) {
            this.f67516g = this.f67514e.m7697f(str3);
            if (this.f67516g != null) {
                this.f67515f = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f67514e + ", Relative: " + this.f67515f);
            }
        }
        if (z) {
            this.f67516g.m7663b(str, str2);
        } else {
            this.f67516g.m7671a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m312c(String str, String str2, boolean z) {
        if (z) {
            this.f67521l.m7759b(str, str2);
        } else {
            this.f67521l.m7760a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m316a(C20154u uVar, AbstractC19973ac acVar) {
        this.f67520k.m7609a(uVar, acVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m315a(C20161y.C20163b bVar) {
        this.f67520k.m7607a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m317a(AbstractC19973ac acVar) {
        this.f67522m = acVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C19971ab.C19972a m322a() {
        C20156v vVar;
        C20156v.C20157a aVar = this.f67516g;
        if (aVar != null) {
            vVar = aVar.m7662c();
        } else {
            vVar = this.f67514e.m7699e(this.f67515f);
            if (vVar == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f67514e + ", Relative: " + this.f67515f);
            }
        }
        C21803a aVar2 = this.f67522m;
        if (aVar2 == null) {
            C20151s.C20152a aVar3 = this.f67521l;
            if (aVar3 != null) {
                aVar2 = aVar3.m7761a();
            } else {
                C20161y.C20162a aVar4 = this.f67520k;
                if (aVar4 != null) {
                    aVar2 = aVar4.m7613a();
                } else if (this.f67519j) {
                    aVar2 = AbstractC19973ac.create((C20160x) null, new byte[0]);
                }
            }
        }
        C20160x xVar = this.f67518i;
        if (xVar != null) {
            if (aVar2 != null) {
                aVar2 = new C21803a(aVar2, xVar);
            } else {
                this.f67517h.m8548b("Content-Type", xVar.toString());
            }
        }
        return this.f67517h.m8551a(vVar).m8556a(this.f67513d, aVar2);
    }

    /* renamed from: retrofit2.p$a */
    /* loaded from: classes.dex */
    private static class C21803a extends AbstractC19973ac {

        /* renamed from: a */
        private final AbstractC19973ac f67523a;

        /* renamed from: b */
        private final C20160x f67524b;

        C21803a(AbstractC19973ac acVar, C20160x xVar) {
            this.f67523a = acVar;
            this.f67524b = xVar;
        }

        @Override // okhttp3.AbstractC19973ac
        public C20160x contentType() {
            return this.f67524b;
        }

        @Override // okhttp3.AbstractC19973ac
        public long contentLength() throws IOException {
            return this.f67523a.contentLength();
        }

        @Override // okhttp3.AbstractC19973ac
        public void writeTo(AbstractC20177d dVar) throws IOException {
            this.f67523a.writeTo(dVar);
        }
    }
}
