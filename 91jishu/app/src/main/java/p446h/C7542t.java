package p446h;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.C7553w;
import p446h.p447i0.C7340b;
import p460i.AbstractC7587g;
import p460i.C7584f;

/* renamed from: h.t */
/* loaded from: classes2.dex */
public final class C7542t extends AbstractC7313d0 {

    /* renamed from: d */
    private final List<String> f30161d;

    /* renamed from: e */
    private final List<String> f30162e;

    /* renamed from: c */
    public static final C7544b f30160c = new C7544b(null);

    /* renamed from: b */
    private static final C7560y f30159b = C7560y.f30202c.m703a("application/x-www-form-urlencoded");

    /* renamed from: h.t$a */
    /* loaded from: classes2.dex */
    public static final class C7543a {

        /* renamed from: a */
        private final List<String> f30163a;

        /* renamed from: b */
        private final List<String> f30164b;

        /* renamed from: c */
        private final Charset f30165c;

        public C7543a() {
            this(null, 1, null);
        }

        public C7543a(Charset charset) {
            this.f30165c = charset;
            this.f30163a = new ArrayList();
            this.f30164b = new ArrayList();
        }

        public /* synthetic */ C7543a(Charset charset, int i, C7256g c7256g) {
            this((i & 1) != 0 ? null : charset);
        }

        /* renamed from: a */
        public final C7543a m816a(String str, String str2) {
            C7261l.m1863e(str, "name");
            C7261l.m1863e(str2, "value");
            List<String> list = this.f30163a;
            C7553w.C7556b c7556b = C7553w.f30178b;
            list.add(C7553w.C7556b.m725b(c7556b, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.f30165c, 91, null));
            this.f30164b.add(C7553w.C7556b.m725b(c7556b, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.f30165c, 91, null));
            return this;
        }

        /* renamed from: b */
        public final C7543a m815b(String str, String str2) {
            C7261l.m1863e(str, "name");
            C7261l.m1863e(str2, "value");
            List<String> list = this.f30163a;
            C7553w.C7556b c7556b = C7553w.f30178b;
            list.add(C7553w.C7556b.m725b(c7556b, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.f30165c, 83, null));
            this.f30164b.add(C7553w.C7556b.m725b(c7556b, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.f30165c, 83, null));
            return this;
        }

        /* renamed from: c */
        public final C7542t m814c() {
            return new C7542t(this.f30163a, this.f30164b);
        }
    }

    /* renamed from: h.t$b */
    /* loaded from: classes2.dex */
    public static final class C7544b {
        private C7544b() {
        }

        public /* synthetic */ C7544b(C7256g c7256g) {
            this();
        }
    }

    public C7542t(List<String> list, List<String> list2) {
        C7261l.m1863e(list, "encodedNames");
        C7261l.m1863e(list2, "encodedValues");
        this.f30161d = C7340b.m1523O(list);
        this.f30162e = C7340b.m1523O(list2);
    }

    /* renamed from: i */
    private final long m817i(AbstractC7587g abstractC7587g, boolean z) {
        C7584f mo523e;
        if (z) {
            mo523e = new C7584f();
        } else {
            C7261l.m1865c(abstractC7587g);
            mo523e = abstractC7587g.mo523e();
        }
        int size = this.f30161d.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                mo523e.writeByte(38);
            }
            mo523e.mo534m(this.f30161d.get(i));
            mo523e.writeByte(61);
            mo523e.mo534m(this.f30162e.get(i));
        }
        if (z) {
            long m626X = mo523e.m626X();
            mo523e.m622b();
            return m626X;
        }
        return 0L;
    }

    @Override // p446h.AbstractC7313d0
    /* renamed from: a */
    public long mo285a() {
        return m817i(null, true);
    }

    @Override // p446h.AbstractC7313d0
    /* renamed from: b */
    public C7560y mo284b() {
        return f30159b;
    }

    @Override // p446h.AbstractC7313d0
    /* renamed from: h */
    public void mo283h(AbstractC7587g abstractC7587g) {
        C7261l.m1863e(abstractC7587g, "sink");
        m817i(abstractC7587g, false);
    }
}
