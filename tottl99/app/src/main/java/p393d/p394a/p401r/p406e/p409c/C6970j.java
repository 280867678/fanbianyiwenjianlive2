package p393d.p394a.p401r.p406e.p409c;

import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6905a;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p400q.AbstractC6918e;
import p393d.p394a.p401r.p402a.EnumC6922b;

/* renamed from: d.a.r.e.c.j */
/* loaded from: classes2.dex */
public final class C6970j<T> extends AbstractC6956a<T, T> {

    /* renamed from: b */
    final AbstractC6918e<? super Throwable, ? extends T> f26008b;

    /* renamed from: d.a.r.e.c.j$a */
    /* loaded from: classes2.dex */
    static final class C6971a<T> implements AbstractC6887j<T>, AbstractC6901b {

        /* renamed from: a */
        final AbstractC6887j<? super T> f26009a;

        /* renamed from: b */
        final AbstractC6918e<? super Throwable, ? extends T> f26010b;

        /* renamed from: c */
        AbstractC6901b f26011c;

        C6971a(AbstractC6887j<? super T> abstractC6887j, AbstractC6918e<? super Throwable, ? extends T> abstractC6918e) {
            this.f26009a = abstractC6887j;
            this.f26010b = abstractC6918e;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            try {
                T apply = this.f26010b.apply(th);
                if (apply != null) {
                    this.f26009a.mo10574c(apply);
                    this.f26009a.onComplete();
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                nullPointerException.initCause(th);
                this.f26009a.mo10572a(nullPointerException);
            } catch (Throwable th2) {
                C6910b.m29955b(th2);
                this.f26009a.mo10572a(new C6905a(th, th2));
            }
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            if (EnumC6922b.validate(this.f26011c, abstractC6901b)) {
                this.f26011c = abstractC6901b;
                this.f26009a.mo10573b(this);
            }
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: c */
        public void mo10574c(T t) {
            this.f26009a.mo10574c(t);
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            this.f26011c.dispose();
        }

        @Override // p393d.p394a.AbstractC6887j
        public void onComplete() {
            this.f26009a.onComplete();
        }
    }

    public C6970j(AbstractC6885h<T> abstractC6885h, AbstractC6918e<? super Throwable, ? extends T> abstractC6918e) {
        super(abstractC6885h);
        this.f26008b = abstractC6918e;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    public void mo24613z(AbstractC6887j<? super T> abstractC6887j) {
        this.f25966a.mo24598d(new C6971a(abstractC6887j, this.f26008b));
    }
}
