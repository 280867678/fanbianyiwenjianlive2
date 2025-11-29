package p063c.p266p.p267a;

import java.util.concurrent.CancellationException;
import p393d.p394a.AbstractC6878b;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p400q.AbstractC6918e;
import p393d.p394a.p400q.AbstractC6920g;

/* renamed from: c.p.a.a */
/* loaded from: classes.dex */
final class C3208a {

    /* renamed from: a */
    static final AbstractC6918e<Throwable, Boolean> f13278a = new C3209a();

    /* renamed from: b */
    static final AbstractC6920g<Boolean> f13279b = new C3210b();

    /* renamed from: c */
    static final AbstractC6918e<Object, AbstractC6878b> f13280c = new C3211c();

    /* renamed from: c.p.a.a$a */
    /* loaded from: classes.dex */
    static class C3209a implements AbstractC6918e<Throwable, Boolean> {
        C3209a() {
        }

        @Override // p393d.p394a.p400q.AbstractC6918e
        /* renamed from: a */
        public Boolean apply(Throwable th) {
            if (th instanceof C3213c) {
                return Boolean.TRUE;
            }
            C6910b.m29954a(th);
            return Boolean.FALSE;
        }
    }

    /* renamed from: c.p.a.a$b */
    /* loaded from: classes.dex */
    static class C3210b implements AbstractC6920g<Boolean> {
        C3210b() {
        }

        @Override // p393d.p394a.p400q.AbstractC6920g
        /* renamed from: b */
        public boolean mo10719a(Boolean bool) {
            return bool.booleanValue();
        }
    }

    /* renamed from: c.p.a.a$c */
    /* loaded from: classes.dex */
    static class C3211c implements AbstractC6918e<Object, AbstractC6878b> {
        C3211c() {
        }

        @Override // p393d.p394a.p400q.AbstractC6918e
        /* renamed from: a */
        public AbstractC6878b apply(Object obj) {
            return AbstractC6878b.m29876a(new CancellationException());
        }
    }
}
