package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.internal.C20026c;
import okio.AbstractC20177d;
import okio.C20173c;

/* renamed from: okhttp3.s */
/* loaded from: classes3.dex */
public final class C20151s extends AbstractC19973ac {

    /* renamed from: a */
    private static final C20160x f62251a = C20160x.m7625a("application/x-www-form-urlencoded");

    /* renamed from: b */
    private final List<String> f62252b;

    /* renamed from: c */
    private final List<String> f62253c;

    C20151s(List<String> list, List<String> list2) {
        this.f62252b = C20026c.m8319a(list);
        this.f62253c = C20026c.m8319a(list2);
    }

    /* renamed from: a */
    public int m7767a() {
        return this.f62252b.size();
    }

    /* renamed from: a */
    public String m7766a(int i) {
        return this.f62252b.get(i);
    }

    /* renamed from: b */
    public String m7764b(int i) {
        return C20156v.m7715a(m7766a(i), true);
    }

    /* renamed from: c */
    public String m7763c(int i) {
        return this.f62253c.get(i);
    }

    /* renamed from: d */
    public String m7762d(int i) {
        return C20156v.m7715a(m7763c(i), true);
    }

    @Override // okhttp3.AbstractC19973ac
    public C20160x contentType() {
        return f62251a;
    }

    @Override // okhttp3.AbstractC19973ac
    public long contentLength() {
        return m7765a(null, true);
    }

    @Override // okhttp3.AbstractC19973ac
    public void writeTo(AbstractC20177d dVar) throws IOException {
        m7765a(dVar, false);
    }

    /* renamed from: a */
    private long m7765a(@Nullable AbstractC20177d dVar, boolean z) {
        C20173c cVar;
        if (z) {
            cVar = new C20173c();
        } else {
            cVar = dVar.mo7351b();
        }
        int size = this.f62252b.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                cVar.mo7371m(38);
            }
            cVar.mo7384b(this.f62252b.get(i));
            cVar.mo7371m(61);
            cVar.mo7384b(this.f62253c.get(i));
        }
        if (!z) {
            return 0L;
        }
        long a = cVar.m7488a();
        cVar.m7447x();
        return a;
    }

    /* renamed from: okhttp3.s$a */
    /* loaded from: classes.dex */
    public static final class C20152a {

        /* renamed from: a */
        private final List<String> f62254a;

        /* renamed from: b */
        private final List<String> f62255b;

        /* renamed from: c */
        private final Charset f62256c;

        public C20152a() {
            this(null);
        }

        public C20152a(Charset charset) {
            this.f62254a = new ArrayList();
            this.f62255b = new ArrayList();
            this.f62256c = charset;
        }

        /* renamed from: a */
        public C20152a m7760a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f62254a.add(C20156v.m7716a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f62256c));
                this.f62255b.add(C20156v.m7716a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f62256c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        /* renamed from: b */
        public C20152a m7759b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f62254a.add(C20156v.m7716a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f62256c));
                this.f62255b.add(C20156v.m7716a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f62256c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        /* renamed from: a */
        public C20151s m7761a() {
            return new C20151s(this.f62254a, this.f62255b);
        }
    }
}
