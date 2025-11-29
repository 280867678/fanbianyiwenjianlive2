package p448h;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.C7526w;
import p448h.p449i0.C7313b;
import p462i.AbstractC7560g;
import p462i.C7557f;

/* renamed from: h.t */
/* loaded from: classes2.dex */
public final class C7515t extends AbstractC7286d0 {

    /* renamed from: d */
    private final List<String> f27312d;

    /* renamed from: e */
    private final List<String> f27313e;

    /* renamed from: c */
    public static final C7517b f27311c = new C7517b(null);

    /* renamed from: b */
    private static final C7533y f27310b = C7533y.f27353c.mo25938a("application/x-www-form-urlencoded");

    /* renamed from: h.t$a */
    /* loaded from: classes2.dex */
    public static final class C7516a {

        /* renamed from: a */
        private final List<String> f27314a;

        /* renamed from: b */
        private final List<String> f27315b;

        /* renamed from: c */
        private final Charset f27316c;

        public C7516a() {
            this(null, 1, null);
        }

        public C7516a(Charset charset) {
            this.f27316c = charset;
            this.f27314a = new ArrayList();
            this.f27315b = new ArrayList();
        }

        public /* synthetic */ C7516a(Charset charset, int i, C7229g c7229g) {
            this((i & 1) != 0 ? null : charset);
        }

        /* renamed from: a */
        public final C7516a mo25849a(String str, String str2) {
            C7234l.m30617e(str, "name");
            C7234l.m30617e(str2, "value");
            List<String> list = this.f27314a;
            C7526w.C7529b c7529b = C7526w.f27329b;
            list.add(C7526w.C7529b.m31947b(c7529b, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.f27316c, 91, null));
            this.f27315b.add(C7526w.C7529b.m31947b(c7529b, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.f27316c, 91, null));
            return this;
        }

        /* renamed from: b */
        public final C7516a mo25850b(String str, String str2) {
            C7234l.m30617e(str, "name");
            C7234l.m30617e(str2, "value");
            List<String> list = this.f27314a;
            C7526w.C7529b c7529b = C7526w.f27329b;
            list.add(C7526w.C7529b.m31947b(c7529b, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.f27316c, 83, null));
            this.f27315b.add(C7526w.C7529b.m31947b(c7529b, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.f27316c, 83, null));
            return this;
        }

        /* renamed from: c */
        public final C7515t mo25851c() {
            return new C7515t(this.f27314a, this.f27315b);
        }
    }

    /* renamed from: h.t$b */
    /* loaded from: classes2.dex */
    public static final class C7517b {
        private C7517b() {
        }

        public /* synthetic */ C7517b(C7229g c7229g) {
            this();
        }
    }

    public C7515t(List<String> list, List<String> list2) {
        C7234l.m30617e(list, "encodedNames");
        C7234l.m30617e(list2, "encodedValues");
        this.f27312d = C7313b.m30991O(list);
        this.f27313e = C7313b.m30991O(list2);
    }

    /* renamed from: i */
    private final long m31851i(AbstractC7560g abstractC7560g, boolean z) {
        C7557f mo25998e;
        if (z) {
            mo25998e = new C7557f();
        } else {
            C7234l.m30615c(abstractC7560g);
            mo25998e = abstractC7560g.mo25998e();
        }
        int size = this.f27312d.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                mo25998e.writeByte(38);
            }
            mo25998e.mo26015m(this.f27312d.get(i));
            mo25998e.writeByte(61);
            mo25998e.mo26015m(this.f27313e.get(i));
        }
        if (z) {
            long mo25987X = mo25998e.mo25987X();
            mo25998e.mo25992b();
            return mo25987X;
        }
        return 0L;
    }

    @Override // p448h.AbstractC7286d0
    /* renamed from: a */
    public long mo25220a() {
        return m31851i(null, true);
    }

    @Override // p448h.AbstractC7286d0
    /* renamed from: b */
    public C7533y mo25221b() {
        return f27310b;
    }

    @Override // p448h.AbstractC7286d0
    /* renamed from: h */
    public void mo25224h(AbstractC7560g abstractC7560g) {
        C7234l.m30617e(abstractC7560g, "sink");
        m31851i(abstractC7560g, false);
    }
}
