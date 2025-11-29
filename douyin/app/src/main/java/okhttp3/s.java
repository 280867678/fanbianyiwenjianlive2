package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.i0.c;
import okio.d;

/* compiled from: FormBody.java */
/* loaded from: classes2.dex */
public final class s extends c0 {

    /* renamed from: c  reason: collision with root package name */
    private static final x f10538c = x.a("application/x-www-form-urlencoded");

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f10539a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f10540b;

    /* compiled from: FormBody.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f10541a;

        /* renamed from: b  reason: collision with root package name */
        private final List<String> f10542b;

        /* renamed from: c  reason: collision with root package name */
        private final Charset f10543c;

        public a() {
            this(null);
        }

        public a a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f10541a.add(v.a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f10543c));
                this.f10542b.add(v.a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f10543c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        public a b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f10541a.add(v.a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f10543c));
                this.f10542b.add(v.a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f10543c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        public a(Charset charset) {
            this.f10541a = new ArrayList();
            this.f10542b = new ArrayList();
            this.f10543c = charset;
        }

        public s a() {
            return new s(this.f10541a, this.f10542b);
        }
    }

    s(List<String> list, List<String> list2) {
        this.f10539a = c.a(list);
        this.f10540b = c.a(list2);
    }

    public String a(int i) {
        return this.f10539a.get(i);
    }

    public String b(int i) {
        return this.f10540b.get(i);
    }

    public int c() {
        return this.f10539a.size();
    }

    public String d(int i) {
        return v.a(b(i), true);
    }

    @Override // okhttp3.c0
    public long a() {
        return a((d) null, true);
    }

    @Override // okhttp3.c0
    public x b() {
        return f10538c;
    }

    public String c(int i) {
        return v.a(a(i), true);
    }

    @Override // okhttp3.c0
    public void a(d dVar) throws IOException {
        a(dVar, false);
    }

    private long a(@Nullable d dVar, boolean z) {
        okio.c cVar;
        if (z) {
            cVar = new okio.c();
        } else {
            cVar = dVar.c();
        }
        int size = this.f10539a.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                cVar.writeByte(38);
            }
            cVar.a(this.f10539a.get(i));
            cVar.writeByte(61);
            cVar.a(this.f10540b.get(i));
        }
        if (!z) {
            return 0L;
        }
        long H = cVar.H();
        cVar.y();
        return H;
    }
}
