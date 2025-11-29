package p063c.p266p.p267a;

import javax.annotation.CheckReturnValue;
import javax.annotation.Nonnull;
import p063c.p266p.p267a.p269f.C3223a;
import p393d.p394a.AbstractC6883g;
import p393d.p394a.p400q.AbstractC6915b;
import p393d.p394a.p400q.AbstractC6918e;
import p393d.p394a.p400q.AbstractC6920g;

/* renamed from: c.p.a.d */
/* loaded from: classes.dex */
public class C3214d {

    /* renamed from: c.p.a.d$a */
    /* loaded from: classes.dex */
    public static class C3215a implements AbstractC6920g<R> {

        /* renamed from: a */
        final /* synthetic */ Object f13282a;

        C3215a(Object obj) {
            this.f13282a = obj;
        }

        @Override // p393d.p394a.p400q.AbstractC6920g
        /* renamed from: a */
        public boolean mo10719a(R r) {
            return r.equals(this.f13282a);
        }
    }

    /* renamed from: c.p.a.d$b */
    /* loaded from: classes.dex */
    public static class C3216b implements AbstractC6915b<R, R, Boolean> {
        C3216b() {
        }

        @Override // p393d.p394a.p400q.AbstractC6915b
        /* renamed from: b */
        public Boolean mo10725a(R r, R r2) {
            return Boolean.valueOf(r2.equals(r));
        }
    }

    @Nonnull
    @CheckReturnValue
    /* renamed from: a */
    public static <T, R> C3212b<T> m15048a(@Nonnull AbstractC6883g<R> abstractC6883g) {
        return new C3212b<>(abstractC6883g);
    }

    @Nonnull
    @CheckReturnValue
    /* renamed from: b */
    public static <T, R> C3212b<T> m15049b(@Nonnull AbstractC6883g<R> abstractC6883g, @Nonnull AbstractC6918e<R, R> abstractC6918e) {
        C3223a.m15060a(abstractC6883g, "lifecycle == null");
        C3223a.m15060a(abstractC6918e, "correspondingEvents == null");
        return m15048a(m15051d(abstractC6883g.mo24609v(), abstractC6918e));
    }

    @Nonnull
    @CheckReturnValue
    /* renamed from: c */
    public static <T, R> C3212b<T> m15050c(@Nonnull AbstractC6883g<R> abstractC6883g, @Nonnull R r) {
        C3223a.m15060a(abstractC6883g, "lifecycle == null");
        C3223a.m15060a(r, "event == null");
        return m15048a(m15052e(abstractC6883g, r));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    private static <R> AbstractC6883g<Boolean> m15051d(AbstractC6883g<R> abstractC6883g, AbstractC6918e<R, R> abstractC6918e) {
        return AbstractC6883g.m29888h(abstractC6883g.mo24595B(1L).mo24604q(abstractC6918e), abstractC6883g.mo24612y(1L), new C3216b()).mo24607t(C3208a.f13278a).mo24602o(C3208a.f13279b);
    }

    /* renamed from: e */
    private static <R> AbstractC6883g<R> m15052e(AbstractC6883g<R> abstractC6883g, R r) {
        return abstractC6883g.mo24602o(new C3215a(r));
    }
}
