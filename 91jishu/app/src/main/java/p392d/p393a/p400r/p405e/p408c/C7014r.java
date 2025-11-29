package p392d.p393a.p400r.p405e.p408c;

import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.AbstractC6915k;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p400r.p401a.EnumC6949b;

/* renamed from: d.a.r.e.c.r */
/* loaded from: classes2.dex */
public final class C7014r<T> extends AbstractC6983a<T, T> {

    /* renamed from: b */
    final AbstractC6915k f28903b;

    /* renamed from: d.a.r.e.c.r$a */
    /* loaded from: classes2.dex */
    static final class C7015a<T> extends AtomicReference<AbstractC6928b> implements AbstractC6914j<T>, AbstractC6928b {

        /* renamed from: a */
        final AbstractC6914j<? super T> f28904a;

        /* renamed from: b */
        final AtomicReference<AbstractC6928b> f28905b = new AtomicReference<>();

        C7015a(AbstractC6914j<? super T> abstractC6914j) {
            this.f28904a = abstractC6914j;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            this.f28904a.mo216a(th);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            EnumC6949b.setOnce(this.f28905b, abstractC6928b);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: c */
        public void mo214c(T t) {
            this.f28904a.mo214c(t);
        }

        /* renamed from: d */
        void m2362d(AbstractC6928b abstractC6928b) {
            EnumC6949b.setOnce(this, abstractC6928b);
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            EnumC6949b.dispose(this.f28905b);
            EnumC6949b.dispose(this);
        }

        @Override // p392d.p393a.AbstractC6914j
        public void onComplete() {
            this.f28904a.onComplete();
        }
    }

    /* renamed from: d.a.r.e.c.r$b */
    /* loaded from: classes2.dex */
    final class RunnableC7016b implements Runnable {

        /* renamed from: a */
        private final C7015a<T> f28906a;

        RunnableC7016b(C7015a<T> c7015a) {
            this.f28906a = c7015a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7014r.this.f28815a.mo2376d(this.f28906a);
        }
    }

    public C7014r(AbstractC6912h<T> abstractC6912h, AbstractC6915k abstractC6915k) {
        super(abstractC6912h);
        this.f28903b = abstractC6915k;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    public void mo217z(AbstractC6914j<? super T> abstractC6914j) {
        C7015a c7015a = new C7015a(abstractC6914j);
        abstractC6914j.mo215b(c7015a);
        c7015a.m2362d(this.f28903b.mo2316b(new RunnableC7016b(c7015a)));
    }
}
