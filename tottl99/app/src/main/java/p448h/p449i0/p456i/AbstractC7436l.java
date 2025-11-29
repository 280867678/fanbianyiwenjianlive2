package p448h.p449i0.p456i;

import java.util.List;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p462i.AbstractC7561h;

/* renamed from: h.i0.i.l */
/* loaded from: classes2.dex */
public interface AbstractC7436l {

    /* renamed from: b */
    public static final C7437a f27193b = new C7437a(null);

    /* renamed from: a */
    public static final AbstractC7436l f27192a = new C7437a.C7438a();

    /* renamed from: h.i0.i.l$a */
    /* loaded from: classes2.dex */
    public static final class C7437a {

        /* renamed from: h.i0.i.l$a$a */
        /* loaded from: classes2.dex */
        private static final class C7438a implements AbstractC7436l {
            @Override // p448h.p449i0.p456i.AbstractC7436l
            /* renamed from: a */
            public boolean mo25706a(int i, List<C7396c> list) {
                C7234l.m30617e(list, "requestHeaders");
                return true;
            }

            @Override // p448h.p449i0.p456i.AbstractC7436l
            /* renamed from: b */
            public boolean mo25707b(int i, List<C7396c> list, boolean z) {
                C7234l.m30617e(list, "responseHeaders");
                return true;
            }

            @Override // p448h.p449i0.p456i.AbstractC7436l
            /* renamed from: c */
            public void mo25708c(int i, EnumC7394b enumC7394b) {
                C7234l.m30617e(enumC7394b, "errorCode");
            }

            @Override // p448h.p449i0.p456i.AbstractC7436l
            /* renamed from: d */
            public boolean mo25709d(int i, AbstractC7561h abstractC7561h, int i2, boolean z) {
                C7234l.m30617e(abstractC7561h, "source");
                abstractC7561h.skip(i2);
                return true;
            }
        }

        private C7437a() {
        }

        public /* synthetic */ C7437a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: a */
    boolean mo25706a(int i, List<C7396c> list);

    /* renamed from: b */
    boolean mo25707b(int i, List<C7396c> list, boolean z);

    /* renamed from: c */
    void mo25708c(int i, EnumC7394b enumC7394b);

    /* renamed from: d */
    boolean mo25709d(int i, AbstractC7561h abstractC7561h, int i2, boolean z);
}
