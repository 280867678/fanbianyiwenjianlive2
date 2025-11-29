package p393d.p394a.p401r.p406e.p409c;

import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p401r.p402a.EnumC6922b;

/* renamed from: d.a.r.e.c.r */
/* loaded from: classes2.dex */
public final class C6987r<T> extends AbstractC6956a<T, T> {

    /* renamed from: b */
    final AbstractC6888k f26054b;

    /* renamed from: d.a.r.e.c.r$a */
    /* loaded from: classes2.dex */
    static final class C6988a<T> extends AtomicReference<AbstractC6901b> implements AbstractC6887j<T>, AbstractC6901b {

        /* renamed from: a */
        final AbstractC6887j<? super T> f26055a;

        /* renamed from: b */
        final AtomicReference<AbstractC6901b> f26056b = new AtomicReference<>();

        C6988a(AbstractC6887j<? super T> abstractC6887j) {
            this.f26055a = abstractC6887j;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            this.f26055a.mo10572a(th);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            EnumC6922b.setOnce(this.f26056b, abstractC6901b);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: c */
        public void mo10574c(T t) {
            this.f26055a.mo10574c(t);
        }

        /* renamed from: d */
        void mo24703d(AbstractC6901b abstractC6901b) {
            EnumC6922b.setOnce(this, abstractC6901b);
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            EnumC6922b.dispose(this.f26056b);
            EnumC6922b.dispose(this);
        }

        @Override // p393d.p394a.AbstractC6887j
        public void onComplete() {
            this.f26055a.onComplete();
        }
    }

    /* renamed from: d.a.r.e.c.r$b */
    /* loaded from: classes2.dex */
    final class RunnableC6989b implements Runnable {

        /* renamed from: a */
        private final C6988a<T> f26057a;

        RunnableC6989b(C6988a<T> c6988a) {
            this.f26057a = c6988a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6987r.this.f25966a.mo24598d(this.f26057a);
        }
    }

    public C6987r(AbstractC6885h<T> abstractC6885h, AbstractC6888k abstractC6888k) {
        super(abstractC6885h);
        this.f26054b = abstractC6888k;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    public void mo24613z(AbstractC6887j<? super T> abstractC6887j) {
        C6988a c6988a = new C6988a(abstractC6887j);
        abstractC6887j.mo10573b(c6988a);
        c6988a.mo24703d(this.f26054b.mo24615b(new RunnableC6989b(c6988a)));
    }
}
