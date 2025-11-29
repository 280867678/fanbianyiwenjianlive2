package p451h;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.C7917w;
import p451h.p452k0.C7687b;
import p466i.AbstractC7953g;
import p466i.C7949f;

/* renamed from: h.t */
/* loaded from: classes2.dex */
public final class C7906t extends AbstractC7656d0 {

    /* renamed from: d */
    private final List<String> f31023d;

    /* renamed from: e */
    private final List<String> f31024e;

    /* renamed from: c */
    public static final C7908b f31022c = new C7908b(null);

    /* renamed from: b */
    private static final C7924y f31021b = C7924y.f31064c.m751a("application/x-www-form-urlencoded");

    /* renamed from: h.t$a */
    /* loaded from: classes2.dex */
    public static final class C7907a {

        /* renamed from: a */
        private final List<String> f31025a;

        /* renamed from: b */
        private final List<String> f31026b;

        /* renamed from: c */
        private final Charset f31027c;

        public C7907a() {
            this(null, 1, null);
        }

        public C7907a(Charset charset) {
            this.f31027c = charset;
            this.f31025a = new ArrayList();
            this.f31026b = new ArrayList();
        }

        public /* synthetic */ C7907a(Charset charset, int i, C7598g c7598g) {
            this((i & 1) != 0 ? null : charset);
        }

        /* renamed from: a */
        public final C7907a m864a(String str, String str2) {
            C7603l.m1980e(str, "name");
            C7603l.m1980e(str2, "value");
            List<String> list = this.f31025a;
            C7917w.C7920b c7920b = C7917w.f31040b;
            list.add(C7917w.C7920b.m773b(c7920b, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.f31027c, 91, null));
            this.f31026b.add(C7917w.C7920b.m773b(c7920b, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.f31027c, 91, null));
            return this;
        }

        /* renamed from: b */
        public final C7907a m863b(String str, String str2) {
            C7603l.m1980e(str, "name");
            C7603l.m1980e(str2, "value");
            List<String> list = this.f31025a;
            C7917w.C7920b c7920b = C7917w.f31040b;
            list.add(C7917w.C7920b.m773b(c7920b, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.f31027c, 83, null));
            this.f31026b.add(C7917w.C7920b.m773b(c7920b, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.f31027c, 83, null));
            return this;
        }

        /* renamed from: c */
        public final C7906t m862c() {
            return new C7906t(this.f31025a, this.f31026b);
        }
    }

    /* renamed from: h.t$b */
    /* loaded from: classes2.dex */
    public static final class C7908b {
        private C7908b() {
        }

        public /* synthetic */ C7908b(C7598g c7598g) {
            this();
        }
    }

    public C7906t(List<String> list, List<String> list2) {
        C7603l.m1980e(list, "encodedNames");
        C7603l.m1980e(list2, "encodedValues");
        this.f31023d = C7687b.m1625Q(list);
        this.f31024e = C7687b.m1625Q(list2);
    }

    /* renamed from: j */
    private final long m865j(AbstractC7953g abstractC7953g, boolean z) {
        C7949f mo553e;
        if (z) {
            mo553e = new C7949f();
        } else {
            C7603l.m1982c(abstractC7953g);
            mo553e = abstractC7953g.mo553e();
        }
        int size = this.f31023d.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                mo553e.writeByte(38);
            }
            mo553e.mo567o(this.f31023d.get(i));
            mo553e.writeByte(61);
            mo553e.mo567o(this.f31024e.get(i));
        }
        if (z) {
            long m666d0 = mo553e.m666d0();
            mo553e.m670b();
            return m666d0;
        }
        return 0L;
    }

    @Override // p451h.AbstractC7656d0
    /* renamed from: a */
    public long mo317a() {
        return m865j(null, true);
    }

    @Override // p451h.AbstractC7656d0
    /* renamed from: b */
    public C7924y mo316b() {
        return f31021b;
    }

    @Override // p451h.AbstractC7656d0
    /* renamed from: i */
    public void mo315i(AbstractC7953g abstractC7953g) {
        C7603l.m1980e(abstractC7953g, "sink");
        m865j(abstractC7953g, false);
    }
}
