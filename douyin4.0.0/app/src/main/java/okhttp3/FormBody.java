package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.internal.C7516c;
import okio.BufferedSink;
import okio.C7593c;

/* renamed from: okhttp3.s */
/* loaded from: classes2.dex */
public final class FormBody extends RequestBody {

    /* renamed from: a */
    private static final MediaType f37297a = MediaType.m940a("application/x-www-form-urlencoded");

    /* renamed from: b */
    private final List<String> f37298b;

    /* renamed from: c */
    private final List<String> f37299c;

    FormBody(List<String> list, List<String> list2) {
        this.f37298b = C7516c.m1624a(list);
        this.f37299c = C7516c.m1624a(list2);
    }

    /* renamed from: c */
    public int m1079c() {
        return this.f37298b.size();
    }

    /* renamed from: a */
    public String m1082a(int i) {
        return this.f37298b.get(i);
    }

    /* renamed from: b */
    public String m1080b(int i) {
        return HttpUrl.m1030a(m1082a(i), true);
    }

    /* renamed from: c */
    public String m1078c(int i) {
        return this.f37299c.get(i);
    }

    /* renamed from: d */
    public String m1077d(int i) {
        return HttpUrl.m1030a(m1078c(i), true);
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public MediaType mo935a() {
        return f37297a;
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
        C7593c cVar;
        if (z) {
            cVar = new C7593c();
        } else {
            cVar = dVar.mo653c();
        }
        int size = this.f37298b.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                cVar.mo677m(38);
            }
            cVar.mo690b(this.f37298b.get(i));
            cVar.mo677m(61);
            cVar.mo690b(this.f37299c.get(i));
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
    public static final class C7579a {

        /* renamed from: a */
        private final List<String> f37300a;

        /* renamed from: b */
        private final List<String> f37301b;

        /* renamed from: c */
        private final Charset f37302c;

        public C7579a() {
            this(null);
        }

        public C7579a(Charset charset) {
            this.f37300a = new ArrayList();
            this.f37301b = new ArrayList();
            this.f37302c = charset;
        }

        /* renamed from: a */
        public C7579a m1075a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f37300a.add(HttpUrl.m1031a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f37302c));
                this.f37301b.add(HttpUrl.m1031a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f37302c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        /* renamed from: b */
        public C7579a m1074b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f37300a.add(HttpUrl.m1031a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f37302c));
                this.f37301b.add(HttpUrl.m1031a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f37302c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        /* renamed from: a */
        public FormBody m1076a() {
            return new FormBody(this.f37300a, this.f37301b);
        }
    }
}
