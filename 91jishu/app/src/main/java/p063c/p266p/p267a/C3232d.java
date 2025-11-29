package p063c.p266p.p267a;

import javax.annotation.CheckReturnValue;
import javax.annotation.Nonnull;
import p063c.p266p.p267a.p269f.C3241a;
import p392d.p393a.AbstractC6910g;
import p392d.p393a.p399q.AbstractC6942b;
import p392d.p393a.p399q.AbstractC6945e;
import p392d.p393a.p399q.AbstractC6947g;

/* renamed from: c.p.a.d */
/* loaded from: classes.dex */
public class C3232d {

    /* renamed from: c.p.a.d$a */
    /* loaded from: classes.dex */
    public static class C3233a implements AbstractC6947g<R> {

        /* renamed from: a */
        final /* synthetic */ Object f13288a;

        C3233a(Object obj) {
            this.f13288a = obj;
        }

        @Override // p392d.p393a.p399q.AbstractC6947g
        /* renamed from: a */
        public boolean mo2259a(R r) {
            return r.equals(this.f13288a);
        }
    }

    /* renamed from: c.p.a.d$b */
    /* loaded from: classes.dex */
    public static class C3234b implements AbstractC6942b<R, R, Boolean> {
        C3234b() {
        }

        @Override // p392d.p393a.p399q.AbstractC6942b
        /* renamed from: b */
        public Boolean mo2413a(R r, R r2) {
            return Boolean.valueOf(r2.equals(r));
        }
    }

    @Nonnull
    @CheckReturnValue
    /* renamed from: a */
    public static <T, R> C3230b<T> m14738a(@Nonnull AbstractC6910g<R> abstractC6910g) {
        return new C3230b<>(abstractC6910g);
    }

    @Nonnull
    @CheckReturnValue
    /* renamed from: b */
    public static <T, R> C3230b<T> m14737b(@Nonnull AbstractC6910g<R> abstractC6910g, @Nonnull AbstractC6945e<R, R> abstractC6945e) {
        C3241a.m14728a(abstractC6910g, "lifecycle == null");
        C3241a.m14728a(abstractC6945e, "correspondingEvents == null");
        return m14738a(m14735d(abstractC6910g.m2443v(), abstractC6945e));
    }

    @Nonnull
    @CheckReturnValue
    /* renamed from: c */
    public static <T, R> C3230b<T> m14736c(@Nonnull AbstractC6910g<R> abstractC6910g, @Nonnull R r) {
        C3241a.m14728a(abstractC6910g, "lifecycle == null");
        C3241a.m14728a(r, "event == null");
        return m14738a(m14734e(abstractC6910g, r));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    private static <R> AbstractC6910g<Boolean> m14735d(AbstractC6910g<R> abstractC6910g, AbstractC6945e<R, R> abstractC6945e) {
        return AbstractC6910g.m2457h(abstractC6910g.m2462B(1L).m2448q(abstractC6945e), abstractC6910g.m2440y(1L), new C3234b()).m2445t(C3226a.f13284a).m2450o(C3226a.f13285b);
    }

    /* renamed from: e */
    private static <R> AbstractC6910g<R> m14734e(AbstractC6910g<R> abstractC6910g, R r) {
        return abstractC6910g.m2450o(new C3233a(r));
    }
}
