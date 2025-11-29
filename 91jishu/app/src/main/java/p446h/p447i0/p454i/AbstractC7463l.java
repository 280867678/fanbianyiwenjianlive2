package p446h.p447i0.p454i;

import java.util.List;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p460i.AbstractC7588h;

/* renamed from: h.i0.i.l */
/* loaded from: classes2.dex */
public interface AbstractC7463l {

    /* renamed from: b */
    public static final C7464a f30042b = new C7464a(null);

    /* renamed from: a */
    public static final AbstractC7463l f30041a = new C7464a.C7465a();

    /* renamed from: h.i0.i.l$a */
    /* loaded from: classes2.dex */
    public static final class C7464a {

        /* renamed from: h.i0.i.l$a$a */
        /* loaded from: classes2.dex */
        private static final class C7465a implements AbstractC7463l {
            @Override // p446h.p447i0.p454i.AbstractC7463l
            /* renamed from: a */
            public boolean mo973a(int i, List<C7423c> list) {
                C7261l.m1863e(list, "requestHeaders");
                return true;
            }

            @Override // p446h.p447i0.p454i.AbstractC7463l
            /* renamed from: b */
            public boolean mo972b(int i, List<C7423c> list, boolean z) {
                C7261l.m1863e(list, "responseHeaders");
                return true;
            }

            @Override // p446h.p447i0.p454i.AbstractC7463l
            /* renamed from: c */
            public void mo971c(int i, EnumC7421b enumC7421b) {
                C7261l.m1863e(enumC7421b, "errorCode");
            }

            @Override // p446h.p447i0.p454i.AbstractC7463l
            /* renamed from: d */
            public boolean mo970d(int i, AbstractC7588h abstractC7588h, int i2, boolean z) {
                C7261l.m1863e(abstractC7588h, "source");
                abstractC7588h.skip(i2);
                return true;
            }
        }

        private C7464a() {
        }

        public /* synthetic */ C7464a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: a */
    boolean mo973a(int i, List<C7423c> list);

    /* renamed from: b */
    boolean mo972b(int i, List<C7423c> list, boolean z);

    /* renamed from: c */
    void mo971c(int i, EnumC7421b enumC7421b);

    /* renamed from: d */
    boolean mo970d(int i, AbstractC7588h abstractC7588h, int i2, boolean z);
}
