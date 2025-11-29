package p063c.p266p.p267a;

import java.util.concurrent.CancellationException;
import p392d.p393a.AbstractC6905b;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p399q.AbstractC6945e;
import p392d.p393a.p399q.AbstractC6947g;

/* renamed from: c.p.a.a */
/* loaded from: classes.dex */
final class C3226a {

    /* renamed from: a */
    static final AbstractC6945e<Throwable, Boolean> f13284a = new C3227a();

    /* renamed from: b */
    static final AbstractC6947g<Boolean> f13285b = new C3228b();

    /* renamed from: c */
    static final AbstractC6945e<Object, AbstractC6905b> f13286c = new C3229c();

    /* renamed from: c.p.a.a$a */
    /* loaded from: classes.dex */
    static class C3227a implements AbstractC6945e<Throwable, Boolean> {
        C3227a() {
        }

        @Override // p392d.p393a.p399q.AbstractC6945e
        /* renamed from: a */
        public Boolean apply(Throwable th) {
            if (th instanceof C3231c) {
                return Boolean.TRUE;
            }
            C6937b.m2415a(th);
            return Boolean.FALSE;
        }
    }

    /* renamed from: c.p.a.a$b */
    /* loaded from: classes.dex */
    static class C3228b implements AbstractC6947g<Boolean> {
        C3228b() {
        }

        @Override // p392d.p393a.p399q.AbstractC6947g
        /* renamed from: b */
        public boolean mo2259a(Boolean bool) {
            return bool.booleanValue();
        }
    }

    /* renamed from: c.p.a.a$c */
    /* loaded from: classes.dex */
    static class C3229c implements AbstractC6945e<Object, AbstractC6905b> {
        C3229c() {
        }

        @Override // p392d.p393a.p399q.AbstractC6945e
        /* renamed from: a */
        public AbstractC6905b apply(Object obj) {
            return AbstractC6905b.m2473a(new CancellationException());
        }
    }
}
