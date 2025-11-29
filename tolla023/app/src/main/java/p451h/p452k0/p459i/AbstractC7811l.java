package p451h.p452k0.p459i;

import java.util.List;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p466i.AbstractC7954h;

/* renamed from: h.k0.i.l */
/* loaded from: classes2.dex */
public interface AbstractC7811l {

    /* renamed from: b */
    public static final C7812a f30805b = new C7812a(null);

    /* renamed from: a */
    public static final AbstractC7811l f30804a = new C7812a.C7813a();

    /* renamed from: h.k0.i.l$a */
    /* loaded from: classes2.dex */
    public static final class C7812a {

        /* renamed from: h.k0.i.l$a$a */
        /* loaded from: classes2.dex */
        private static final class C7813a implements AbstractC7811l {
            @Override // p451h.p452k0.p459i.AbstractC7811l
            /* renamed from: a */
            public boolean mo1073a(int i, List<C7771c> list) {
                C7603l.m1980e(list, "requestHeaders");
                return true;
            }

            @Override // p451h.p452k0.p459i.AbstractC7811l
            /* renamed from: b */
            public boolean mo1072b(int i, List<C7771c> list, boolean z) {
                C7603l.m1980e(list, "responseHeaders");
                return true;
            }

            @Override // p451h.p452k0.p459i.AbstractC7811l
            /* renamed from: c */
            public void mo1071c(int i, EnumC7769b enumC7769b) {
                C7603l.m1980e(enumC7769b, "errorCode");
            }

            @Override // p451h.p452k0.p459i.AbstractC7811l
            /* renamed from: d */
            public boolean mo1070d(int i, AbstractC7954h abstractC7954h, int i2, boolean z) {
                C7603l.m1980e(abstractC7954h, "source");
                abstractC7954h.skip(i2);
                return true;
            }
        }

        private C7812a() {
        }

        public /* synthetic */ C7812a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: a */
    boolean mo1073a(int i, List<C7771c> list);

    /* renamed from: b */
    boolean mo1072b(int i, List<C7771c> list, boolean z);

    /* renamed from: c */
    void mo1071c(int i, EnumC7769b enumC7769b);

    /* renamed from: d */
    boolean mo1070d(int i, AbstractC7954h abstractC7954h, int i2, boolean z);
}
