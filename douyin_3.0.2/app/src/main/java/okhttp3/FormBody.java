package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.internal.C6448c;
import okio.BufferedSink;
import okio.C6525c;

/* renamed from: okhttp3.s */
/* loaded from: classes2.dex */
public final class FormBody extends RequestBody {

    /* renamed from: a */
    private static final MediaType f33779a = MediaType.m940a("application/x-www-form-urlencoded");

    /* renamed from: b */
    private final List<String> f33780b;

    /* renamed from: c */
    private final List<String> f33781c;

    FormBody(List<String> list, List<String> list2) {
        this.f33780b = C6448c.m1624a(list);
        this.f33781c = C6448c.m1624a(list2);
    }

    /* renamed from: c */
    public int m1079c() {
        return this.f33780b.size();
    }

    /* renamed from: a */
    public String m1082a(int i) {
        return this.f33780b.get(i);
    }

    /* renamed from: b */
    public String m1080b(int i) {
        return HttpUrl.m1030a(m1082a(i), true);
    }

    /* renamed from: c */
    public String m1078c(int i) {
        return this.f33781c.get(i);
    }

    /* renamed from: d */
    public String m1077d(int i) {
        return HttpUrl.m1030a(m1078c(i), true);
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public MediaType mo935a() {
        return f33779a;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: b */
    public long mo930b() {
        return m1081a((BufferedSink) null, true);
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public void mo932a(BufferedSink dVar) throws IOException {
        m1081a(dVar, false);
    }

    /* renamed from: a */
    private long m1081a(@Nullable BufferedSink dVar, boolean z) {
        C6525c cVar;
        if (z) {
            cVar = new C6525c();
        } else {
            cVar = dVar.mo653c();
        }
        int size = this.f33780b.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                cVar.mo677m(38);
            }
            cVar.mo690b(this.f33780b.get(i));
            cVar.mo677m(61);
            cVar.mo690b(this.f33781c.get(i));
        }
        if (!z) {
            return 0L;
        }
        long b = cVar.m777b();
        cVar.m753y();
        return b;
    }

    /* compiled from: FormBody.java */
    /* renamed from: okhttp3.s$a */
    /* loaded from: classes2.dex */
    public static final class C6511a {

        /* renamed from: a */
        private final List<String> f33782a;

        /* renamed from: b */
        private final List<String> f33783b;

        /* renamed from: c */
        private final Charset f33784c;

        public C6511a() {
            this(null);
        }

        public C6511a(Charset charset) {
            this.f33782a = new ArrayList();
            this.f33783b = new ArrayList();
            this.f33784c = charset;
        }

        /* renamed from: a */
        public C6511a m1075a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f33782a.add(HttpUrl.m1031a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f33784c));
                this.f33783b.add(HttpUrl.m1031a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f33784c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        /* renamed from: b */
        public C6511a m1074b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f33782a.add(HttpUrl.m1031a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f33784c));
                this.f33783b.add(HttpUrl.m1031a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f33784c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        /* renamed from: a */
        public FormBody m1076a() {
            return new FormBody(this.f33782a, this.f33783b);
        }
    }
}
