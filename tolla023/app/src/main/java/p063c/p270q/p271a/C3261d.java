package p063c.p270q.p271a;

import javax.annotation.CheckReturnValue;
import javax.annotation.Nonnull;
import p063c.p270q.p271a.p273f.C3270a;
import p397d.p398a.AbstractC7252g;
import p397d.p398a.p404q.AbstractC7284b;
import p397d.p398a.p404q.AbstractC7287e;
import p397d.p398a.p404q.AbstractC7289g;

/* renamed from: c.q.a.d */
/* loaded from: classes.dex */
public class C3261d {

    /* renamed from: c.q.a.d$a */
    /* loaded from: classes.dex */
    public static class C3262a implements AbstractC7289g<R> {

        /* renamed from: a */
        final /* synthetic */ Object f13343a;

        C3262a(Object obj) {
            this.f13343a = obj;
        }

        @Override // p397d.p398a.p404q.AbstractC7289g
        /* renamed from: a */
        public boolean mo2388a(R r) {
            return r.equals(this.f13343a);
        }
    }

    /* renamed from: c.q.a.d$b */
    /* loaded from: classes.dex */
    public static class C3263b implements AbstractC7284b<R, R, Boolean> {
        C3263b() {
        }

        @Override // p397d.p398a.p404q.AbstractC7284b
        /* renamed from: b */
        public Boolean mo2542a(R r, R r2) {
            return Boolean.valueOf(r2.equals(r));
        }
    }

    @Nonnull
    @CheckReturnValue
    /* renamed from: a */
    public static <T, R> C3259b<T> m15725a(@Nonnull AbstractC7252g<R> abstractC7252g) {
        return new C3259b<>(abstractC7252g);
    }

    @Nonnull
    @CheckReturnValue
    /* renamed from: b */
    public static <T, R> C3259b<T> m15724b(@Nonnull AbstractC7252g<R> abstractC7252g, @Nonnull AbstractC7287e<R, R> abstractC7287e) {
        C3270a.m15715a(abstractC7252g, "lifecycle == null");
        C3270a.m15715a(abstractC7287e, "correspondingEvents == null");
        return m15725a(m15722d(abstractC7252g.m2572v(), abstractC7287e));
    }

    @Nonnull
    @CheckReturnValue
    /* renamed from: c */
    public static <T, R> C3259b<T> m15723c(@Nonnull AbstractC7252g<R> abstractC7252g, @Nonnull R r) {
        C3270a.m15715a(abstractC7252g, "lifecycle == null");
        C3270a.m15715a(r, "event == null");
        return m15725a(m15721e(abstractC7252g, r));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    private static <R> AbstractC7252g<Boolean> m15722d(AbstractC7252g<R> abstractC7252g, AbstractC7287e<R, R> abstractC7287e) {
        return AbstractC7252g.m2586h(abstractC7252g.m2591B(1L).m2577q(abstractC7287e), abstractC7252g.m2569y(1L), new C3263b()).m2574t(C3255a.f13339a).m2579o(C3255a.f13340b);
    }

    /* renamed from: e */
    private static <R> AbstractC7252g<R> m15721e(AbstractC7252g<R> abstractC7252g, R r) {
        return abstractC7252g.m2579o(new C3262a(r));
    }
}
