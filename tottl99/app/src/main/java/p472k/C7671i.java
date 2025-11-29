package p472k;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import p448h.C7281c0;
import p472k.AbstractC7660e;
import p472k.C7671i;

/* renamed from: k.i */
/* loaded from: classes2.dex */
public final class C7671i extends AbstractC7660e.AbstractC7661a {
    @Nullable

    /* renamed from: a */
    private final Executor f27597a;

    /* renamed from: k.i$a */
    /* loaded from: classes2.dex */
    class C7672a implements AbstractC7660e<Object, AbstractC7659d<?>> {

        /* renamed from: a */
        final /* synthetic */ Type f27598a;

        /* renamed from: b */
        final /* synthetic */ Executor f27599b;

        C7672a(Type type, Executor executor) {
            C7671i.this = r1;
            this.f27598a = type;
            this.f27599b = executor;
        }

        @Override // p472k.AbstractC7660e
        /* renamed from: a */
        public Type mo26288a() {
            return this.f27598a;
        }

        @Override // p472k.AbstractC7660e
        /* renamed from: c */
        public AbstractC7659d<Object> mo26289b(AbstractC7659d<Object> abstractC7659d) {
            Executor executor = this.f27599b;
            return executor == null ? abstractC7659d : new C7673b(executor, abstractC7659d);
        }
    }

    /* renamed from: k.i$b */
    /* loaded from: classes2.dex */
    public static final class C7673b<T> implements AbstractC7659d<T> {

        /* renamed from: a */
        final Executor f27601a;

        /* renamed from: b */
        final AbstractC7659d<T> f27602b;

        /* renamed from: k.i$b$a */
        /* loaded from: classes2.dex */
        public class C7674a implements AbstractC7662f<T> {

            /* renamed from: a */
            final /* synthetic */ AbstractC7662f f27603a;

            C7674a(AbstractC7662f abstractC7662f) {
                C7673b.this = r1;
                this.f27603a = abstractC7662f;
            }

            /* renamed from: c */
            public /* synthetic */ void mo26299d(AbstractC7662f abstractC7662f, Throwable th) {
                abstractC7662f.mo26291a(C7673b.this, th);
            }

            /* renamed from: e */
            public /* synthetic */ void mo26300f(AbstractC7662f abstractC7662f, C7722t c7722t) {
                if (C7673b.this.f27602b.mo26283T()) {
                    abstractC7662f.mo26291a(C7673b.this, new IOException("Canceled"));
                } else {
                    abstractC7662f.mo26292b(C7673b.this, c7722t);
                }
            }

            @Override // p472k.AbstractC7662f
            /* renamed from: a */
            public void mo26291a(AbstractC7659d<T> abstractC7659d, final Throwable th) {
                Executor executor = C7673b.this.f27601a;
                final AbstractC7662f abstractC7662f = this.f27603a;
                executor.execute(new Runnable() { // from class: k.a
                    {
                        C7671i.C7673b.C7674a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C7671i.C7673b.C7674a.this.mo26299d(abstractC7662f, th);
                    }
                });
            }

            @Override // p472k.AbstractC7662f
            /* renamed from: b */
            public void mo26292b(AbstractC7659d<T> abstractC7659d, final C7722t<T> c7722t) {
                Executor executor = C7673b.this.f27601a;
                final AbstractC7662f abstractC7662f = this.f27603a;
                executor.execute(new Runnable() { // from class: k.b
                    {
                        C7671i.C7673b.C7674a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C7671i.C7673b.C7674a.this.mo26300f(abstractC7662f, c7722t);
                    }
                });
            }
        }

        C7673b(Executor executor, AbstractC7659d<T> abstractC7659d) {
            this.f27601a = executor;
            this.f27602b = abstractC7659d;
        }

        @Override // p472k.AbstractC7659d
        /* renamed from: S */
        public C7281c0 mo26282S() {
            return this.f27602b.mo26282S();
        }

        @Override // p472k.AbstractC7659d
        /* renamed from: T */
        public boolean mo26283T() {
            return this.f27602b.mo26283T();
        }

        @Override // p472k.AbstractC7659d
        /* renamed from: U */
        public C7722t<T> mo26284U() {
            return this.f27602b.mo26284U();
        }

        @Override // p472k.AbstractC7659d
        /* renamed from: W */
        public AbstractC7659d<T> clone() {
            return new C7673b(this.f27601a, this.f27602b.mo26285W());
        }

        @Override // p472k.AbstractC7659d
        public void cancel() {
            this.f27602b.cancel();
        }

        @Override // p472k.AbstractC7659d
        /* renamed from: l */
        public void mo26287l(AbstractC7662f<T> abstractC7662f) {
            Objects.requireNonNull(abstractC7662f, "callback == null");
            this.f27602b.mo26287l(new C7674a(abstractC7662f));
        }
    }

    public C7671i(@Nullable Executor executor) {
        this.f27597a = executor;
    }

    @Override // p472k.AbstractC7660e.AbstractC7661a
    @Nullable
    /* renamed from: a */
    public AbstractC7660e<?, ?> mo26290a(Type type, Annotation[] annotationArr, C7723u c7723u) {
        Executor executor = null;
        if (AbstractC7660e.AbstractC7661a.m32435c(type) != AbstractC7659d.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        }
        Type m32614g = C7729y.m32614g(0, (ParameterizedType) type);
        if (!C7729y.m32619l(annotationArr, AbstractC7727w.class)) {
            executor = this.f27597a;
        }
        return new C7672a(m32614g, executor);
    }
}
