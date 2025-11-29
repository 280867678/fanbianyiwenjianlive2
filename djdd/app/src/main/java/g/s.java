package g;

import g.k0.c;
import h.d;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: FormBody.java */
/* loaded from: classes.dex */
public final class s extends d0 {

    /* renamed from: c  reason: collision with root package name */
    private static final x f12377c = x.a("application/x-www-form-urlencoded");

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f12378a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f12379b;

    /* compiled from: FormBody.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f12380a;

        /* renamed from: b  reason: collision with root package name */
        private final List<String> f12381b;

        /* renamed from: c  reason: collision with root package name */
        private final Charset f12382c;

        public a() {
            this(null);
        }

        public a a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f12380a.add(v.a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f12382c));
                this.f12381b.add(v.a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f12382c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        public a b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f12380a.add(v.a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f12382c));
                this.f12381b.add(v.a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f12382c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        public a(Charset charset) {
            this.f12380a = new ArrayList();
            this.f12381b = new ArrayList();
            this.f12382c = charset;
        }

        public s a() {
            return new s(this.f12380a, this.f12381b);
        }
    }

    s(List<String> list, List<String> list2) {
        this.f12378a = c.a(list);
        this.f12379b = c.a(list2);
    }

    public String a(int i2) {
        return this.f12378a.get(i2);
    }

    public String b(int i2) {
        return this.f12379b.get(i2);
    }

    public int c() {
        return this.f12378a.size();
    }

    public String d(int i2) {
        return v.a(b(i2), true);
    }

    @Override // g.d0
    public long a() {
        return a((d) null, true);
    }

    @Override // g.d0
    public x b() {
        return f12377c;
    }

    public String c(int i2) {
        return v.a(a(i2), true);
    }

    @Override // g.d0
    public void a(d dVar) throws IOException {
        a(dVar, false);
    }

    private long a(@Nullable d dVar, boolean z) {
        h.c cVar;
        if (z) {
            cVar = new h.c();
        } else {
            cVar = dVar.a();
        }
        int size = this.f12378a.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                cVar.writeByte(38);
            }
            cVar.a(this.f12378a.get(i2));
            cVar.writeByte(61);
            cVar.a(this.f12379b.get(i2));
        }
        if (!z) {
            return 0L;
        }
        long A = cVar.A();
        cVar.r();
        return A;
    }
}
