package p393d.p394a.p401r.p406e.p409c;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p401r.p402a.EnumC6922b;
import p393d.p394a.p401r.p412h.C7023b;
import p393d.p394a.p401r.p412h.C7026d;

/* renamed from: d.a.r.e.c.t */
/* loaded from: classes2.dex */
public final class C6992t<T, U> extends AbstractC6956a<T, T> {

    /* renamed from: b */
    final AbstractC6885h<? extends U> f26064b;

    /* renamed from: d.a.r.e.c.t$a */
    /* loaded from: classes2.dex */
    static final class C6993a<T, U> extends AtomicInteger implements AbstractC6887j<T>, AbstractC6901b {

        /* renamed from: a */
        final AbstractC6887j<? super T> f26065a;

        /* renamed from: b */
        final AtomicReference<AbstractC6901b> f26066b = new AtomicReference<>();

        /* renamed from: c */
        final C6993a<T, U>.C6994a f26067c = new C6994a();

        /* renamed from: d */
        final C7023b f26068d = new C7023b();

        /* renamed from: d.a.r.e.c.t$a$a */
        /* loaded from: classes2.dex */
        final class C6994a extends AtomicReference<AbstractC6901b> implements AbstractC6887j<U> {
            C6994a() {
            }

            @Override // p393d.p394a.AbstractC6887j
            /* renamed from: a */
            public void mo10572a(Throwable th) {
                C6993a.this.mo24706e(th);
            }

            @Override // p393d.p394a.AbstractC6887j
            /* renamed from: b */
            public void mo10573b(AbstractC6901b abstractC6901b) {
                EnumC6922b.setOnce(this, abstractC6901b);
            }

            @Override // p393d.p394a.AbstractC6887j
            /* renamed from: c */
            public void mo10574c(U u) {
                EnumC6922b.dispose(this);
                C6993a.this.mo24705d();
            }

            @Override // p393d.p394a.AbstractC6887j
            public void onComplete() {
                C6993a.this.mo24705d();
            }
        }

        C6993a(AbstractC6887j<? super T> abstractC6887j) {
            this.f26065a = abstractC6887j;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            EnumC6922b.dispose(this.f26067c);
            C7026d.m30152b(this.f26065a, th, this, this.f26068d);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            EnumC6922b.setOnce(this.f26066b, abstractC6901b);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: c */
        public void mo10574c(T t) {
            C7026d.m30153c(this.f26065a, t, this, this.f26068d);
        }

        /* renamed from: d */
        void mo24705d() {
            EnumC6922b.dispose(this.f26066b);
            C7026d.m30151a(this.f26065a, this, this.f26068d);
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            EnumC6922b.dispose(this.f26066b);
            EnumC6922b.dispose(this.f26067c);
        }

        /* renamed from: e */
        void mo24706e(Throwable th) {
            EnumC6922b.dispose(this.f26066b);
            C7026d.m30152b(this.f26065a, th, this, this.f26068d);
        }

        @Override // p393d.p394a.AbstractC6887j
        public void onComplete() {
            EnumC6922b.dispose(this.f26067c);
            C7026d.m30151a(this.f26065a, this, this.f26068d);
        }
    }

    public C6992t(AbstractC6885h<T> abstractC6885h, AbstractC6885h<? extends U> abstractC6885h2) {
        super(abstractC6885h);
        this.f26064b = abstractC6885h2;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    public void mo24613z(AbstractC6887j<? super T> abstractC6887j) {
        C6993a c6993a = new C6993a(abstractC6887j);
        abstractC6887j.mo10573b(c6993a);
        this.f26064b.mo24598d(c6993a.f26067c);
        this.f25966a.mo24598d(c6993a);
    }
}
