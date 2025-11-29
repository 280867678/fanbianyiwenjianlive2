package p063c.p270q.p271a;

import java.util.concurrent.CancellationException;
import p397d.p398a.AbstractC7247b;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p404q.AbstractC7287e;
import p397d.p398a.p404q.AbstractC7289g;

/* renamed from: c.q.a.a */
/* loaded from: classes.dex */
final class C3255a {

    /* renamed from: a */
    static final AbstractC7287e<Throwable, Boolean> f13339a = new C3256a();

    /* renamed from: b */
    static final AbstractC7289g<Boolean> f13340b = new C3257b();

    /* renamed from: c */
    static final AbstractC7287e<Object, AbstractC7247b> f13341c = new C3258c();

    /* renamed from: c.q.a.a$a */
    /* loaded from: classes.dex */
    static class C3256a implements AbstractC7287e<Throwable, Boolean> {
        C3256a() {
        }

        @Override // p397d.p398a.p404q.AbstractC7287e
        /* renamed from: a */
        public Boolean apply(Throwable th) {
            if (th instanceof C3260c) {
                return Boolean.TRUE;
            }
            C7279b.m2544a(th);
            return Boolean.FALSE;
        }
    }

    /* renamed from: c.q.a.a$b */
    /* loaded from: classes.dex */
    static class C3257b implements AbstractC7289g<Boolean> {
        C3257b() {
        }

        @Override // p397d.p398a.p404q.AbstractC7289g
        /* renamed from: b */
        public boolean mo2388a(Boolean bool) {
            return bool.booleanValue();
        }
    }

    /* renamed from: c.q.a.a$c */
    /* loaded from: classes.dex */
    static class C3258c implements AbstractC7287e<Object, AbstractC7247b> {
        C3258c() {
        }

        @Override // p397d.p398a.p404q.AbstractC7287e
        /* renamed from: a */
        public AbstractC7247b apply(Object obj) {
            return AbstractC7247b.m2602a(new CancellationException());
        }
    }
}
