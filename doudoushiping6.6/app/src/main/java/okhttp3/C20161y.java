package okhttp3;

import com.amazonaws.services.p092s3.Headers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import kotlin.text.C19749ac;
import okhttp3.internal.C20026c;
import okio.AbstractC20177d;
import okio.ByteString;
import okio.C20173c;
import org.eclipse.jetty.http.AbstractC20557o;
import org.jsoup.helper.C21214b;

/* renamed from: okhttp3.y */
/* loaded from: classes3.dex */
public final class C20161y extends AbstractC19973ac {

    /* renamed from: a */
    public static final C20160x f62301a = C20160x.m7625a("multipart/mixed");

    /* renamed from: b */
    public static final C20160x f62302b = C20160x.m7625a("multipart/alternative");

    /* renamed from: c */
    public static final C20160x f62303c = C20160x.m7625a("multipart/digest");

    /* renamed from: d */
    public static final C20160x f62304d = C20160x.m7625a("multipart/parallel");

    /* renamed from: e */
    public static final C20160x f62305e = C20160x.m7625a(C21214b.f65834d);

    /* renamed from: f */
    private static final byte[] f62306f = {AbstractC20557o.f63714a, AbstractC20557o.f63715b};

    /* renamed from: g */
    private static final byte[] f62307g = {13, 10};

    /* renamed from: h */
    private static final byte[] f62308h = {45, 45};

    /* renamed from: i */
    private final ByteString f62309i;

    /* renamed from: j */
    private final C20160x f62310j;

    /* renamed from: k */
    private final C20160x f62311k;

    /* renamed from: l */
    private final List<C20163b> f62312l;

    /* renamed from: m */
    private long f62313m = -1;

    C20161y(ByteString byteString, C20160x xVar, List<C20163b> list) {
        this.f62309i = byteString;
        this.f62310j = xVar;
        this.f62311k = C20160x.m7625a(xVar + "; boundary=" + byteString.utf8());
        this.f62312l = C20026c.m8319a(list);
    }

    /* renamed from: a */
    public C20160x m7620a() {
        return this.f62310j;
    }

    /* renamed from: b */
    public String m7616b() {
        return this.f62309i.utf8();
    }

    /* renamed from: c */
    public int m7615c() {
        return this.f62312l.size();
    }

    /* renamed from: d */
    public List<C20163b> m7614d() {
        return this.f62312l;
    }

    /* renamed from: a */
    public C20163b m7619a(int i) {
        return this.f62312l.get(i);
    }

    @Override // okhttp3.AbstractC19973ac
    public C20160x contentType() {
        return this.f62311k;
    }

    @Override // okhttp3.AbstractC19973ac
    public long contentLength() throws IOException {
        long j = this.f62313m;
        if (j != -1) {
            return j;
        }
        long a = m7617a((AbstractC20177d) null, true);
        this.f62313m = a;
        return a;
    }

    @Override // okhttp3.AbstractC19973ac
    public void writeTo(AbstractC20177d dVar) throws IOException {
        m7617a(dVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private long m7617a(@Nullable AbstractC20177d dVar, boolean z) throws IOException {
        C20173c cVar;
        if (z) {
            dVar = new C20173c();
            cVar = dVar;
        } else {
            cVar = 0;
        }
        int size = this.f62312l.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            C20163b bVar = this.f62312l.get(i);
            C20154u uVar = bVar.f62317a;
            AbstractC19973ac acVar = bVar.f62318b;
            dVar.mo7378d(f62308h);
            dVar.mo7376g(this.f62309i);
            dVar.mo7378d(f62307g);
            if (uVar != null) {
                int a = uVar.m7750a();
                for (int i2 = 0; i2 < a; i2++) {
                    dVar.mo7384b(uVar.m7749a(i2)).mo7378d(f62306f).mo7384b(uVar.m7742b(i2)).mo7378d(f62307g);
                }
            }
            C20160x contentType = acVar.contentType();
            if (contentType != null) {
                dVar.mo7384b("Content-Type: ").mo7384b(contentType.toString()).mo7378d(f62307g);
            }
            long contentLength = acVar.contentLength();
            if (contentLength != -1) {
                dVar.mo7384b("Content-Length: ").mo7368o(contentLength).mo7378d(f62307g);
            } else if (z) {
                cVar.m7447x();
                return -1L;
            }
            dVar.mo7378d(f62307g);
            if (z) {
                j += contentLength;
            } else {
                acVar.writeTo(dVar);
            }
            dVar.mo7378d(f62307g);
        }
        dVar.mo7378d(f62308h);
        dVar.mo7376g(this.f62309i);
        dVar.mo7378d(f62308h);
        dVar.mo7378d(f62307g);
        if (!z) {
            return j;
        }
        long a2 = j + cVar.m7488a();
        cVar.m7447x();
        return a2;
    }

    /* renamed from: a */
    static StringBuilder m7618a(StringBuilder sb, String str) {
        sb.append(C19749ac.f60351a);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '\n') {
                sb.append("%0A");
            } else if (charAt == '\r') {
                sb.append("%0D");
            } else if (charAt != '\"') {
                sb.append(charAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append(C19749ac.f60351a);
        return sb;
    }

    /* renamed from: okhttp3.y$b */
    /* loaded from: classes3.dex */
    public static final class C20163b {
        @Nullable

        /* renamed from: a */
        final C20154u f62317a;

        /* renamed from: b */
        final AbstractC19973ac f62318b;

        /* renamed from: a */
        public static C20163b m7603a(AbstractC19973ac acVar) {
            return m7602a((C20154u) null, acVar);
        }

        /* renamed from: a */
        public static C20163b m7602a(@Nullable C20154u uVar, AbstractC19973ac acVar) {
            if (acVar == null) {
                throw new NullPointerException("body == null");
            } else if (uVar != null && uVar.m7748a("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            } else if (uVar == null || uVar.m7748a("Content-Length") == null) {
                return new C20163b(uVar, acVar);
            } else {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
        }

        /* renamed from: a */
        public static C20163b m7605a(String str, String str2) {
            return m7604a(str, null, AbstractC19973ac.create((C20160x) null, str2));
        }

        /* renamed from: a */
        public static C20163b m7604a(String str, @Nullable String str2, AbstractC19973ac acVar) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                C20161y.m7618a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    C20161y.m7618a(sb, str2);
                }
                return m7602a(C20154u.m7745a(Headers.f8278b, sb.toString()), acVar);
            }
            throw new NullPointerException("name == null");
        }

        private C20163b(@Nullable C20154u uVar, AbstractC19973ac acVar) {
            this.f62317a = uVar;
            this.f62318b = acVar;
        }

        @Nullable
        /* renamed from: a */
        public C20154u m7606a() {
            return this.f62317a;
        }

        /* renamed from: b */
        public AbstractC19973ac m7601b() {
            return this.f62318b;
        }
    }

    /* renamed from: okhttp3.y$a */
    /* loaded from: classes3.dex */
    public static final class C20162a {

        /* renamed from: a */
        private final ByteString f62314a;

        /* renamed from: b */
        private C20160x f62315b;

        /* renamed from: c */
        private final List<C20163b> f62316c;

        public C20162a() {
            this(UUID.randomUUID().toString());
        }

        public C20162a(String str) {
            this.f62315b = C20161y.f62301a;
            this.f62316c = new ArrayList();
            this.f62314a = ByteString.encodeUtf8(str);
        }

        /* renamed from: a */
        public C20162a m7608a(C20160x xVar) {
            if (xVar == null) {
                throw new NullPointerException("type == null");
            } else if (xVar.m7626a().equals("multipart")) {
                this.f62315b = xVar;
                return this;
            } else {
                throw new IllegalArgumentException("multipart != " + xVar);
            }
        }

        /* renamed from: a */
        public C20162a m7610a(AbstractC19973ac acVar) {
            return m7607a(C20163b.m7603a(acVar));
        }

        /* renamed from: a */
        public C20162a m7609a(@Nullable C20154u uVar, AbstractC19973ac acVar) {
            return m7607a(C20163b.m7602a(uVar, acVar));
        }

        /* renamed from: a */
        public C20162a m7612a(String str, String str2) {
            return m7607a(C20163b.m7605a(str, str2));
        }

        /* renamed from: a */
        public C20162a m7611a(String str, @Nullable String str2, AbstractC19973ac acVar) {
            return m7607a(C20163b.m7604a(str, str2, acVar));
        }

        /* renamed from: a */
        public C20162a m7607a(C20163b bVar) {
            if (bVar != null) {
                this.f62316c.add(bVar);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        /* renamed from: a */
        public C20161y m7613a() {
            if (!this.f62316c.isEmpty()) {
                return new C20161y(this.f62314a, this.f62315b, this.f62316c);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
    }
}
