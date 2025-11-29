package p469k;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import p446h.C7308c0;
import p469k.AbstractC7687e;
import p469k.C7698i;

/* renamed from: k.i */
/* loaded from: classes2.dex */
public final class C7698i extends AbstractC7687e.AbstractC7688a {
    @Nullable

    /* renamed from: a */
    private final Executor f30446a;

    /* renamed from: k.i$a */
    /* loaded from: classes2.dex */
    class C7699a implements AbstractC7687e<Object, AbstractC7686d<?>> {

        /* renamed from: a */
        final /* synthetic */ Type f30447a;

        /* renamed from: b */
        final /* synthetic */ Executor f30448b;

        C7699a(Type type, Executor executor) {
            C7698i.this = r1;
            this.f30447a = type;
            this.f30448b = executor;
        }

        @Override // p469k.AbstractC7687e
        /* renamed from: a */
        public Type mo212a() {
            return this.f30447a;
        }

        @Override // p469k.AbstractC7687e
        /* renamed from: c */
        public AbstractC7686d<Object> mo211b(AbstractC7686d<Object> abstractC7686d) {
            Executor executor = this.f30448b;
            return executor == null ? abstractC7686d : new C7700b(executor, abstractC7686d);
        }
    }

    /* renamed from: k.i$b */
    /* loaded from: classes2.dex */
    public static final class C7700b<T> implements AbstractC7686d<T> {

        /* renamed from: a */
        final Executor f30450a;

        /* renamed from: b */
        final AbstractC7686d<T> f30451b;

        /* renamed from: k.i$b$a */
        /* loaded from: classes2.dex */
        public class C7701a implements AbstractC7689f<T> {

            /* renamed from: a */
            final /* synthetic */ AbstractC7689f f30452a;

            C7701a(AbstractC7689f abstractC7689f) {
                C7700b.this = r1;
                this.f30452a = abstractC7689f;
            }

            /* renamed from: c */
            public /* synthetic */ void m353d(AbstractC7689f abstractC7689f, Throwable th) {
                abstractC7689f.mo223a(C7700b.this, th);
            }

            /* renamed from: e */
            public /* synthetic */ void m351f(AbstractC7689f abstractC7689f, C7749t c7749t) {
                if (C7700b.this.f30451b.mo332T()) {
                    abstractC7689f.mo223a(C7700b.this, new IOException("Canceled"));
                } else {
                    abstractC7689f.mo222b(C7700b.this, c7749t);
                }
            }

            @Override // p469k.AbstractC7689f
            /* renamed from: a */
            public void mo223a(AbstractC7686d<T> abstractC7686d, final Throwable th) {
                Executor executor = C7700b.this.f30450a;
                final AbstractC7689f abstractC7689f = this.f30452a;
                executor.execute(new Runnable() { // from class: k.a
                    {
                        C7698i.C7700b.C7701a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C7698i.C7700b.C7701a.this.m353d(abstractC7689f, th);
                    }
                });
            }

            @Override // p469k.AbstractC7689f
            /* renamed from: b */
            public void mo222b(AbstractC7686d<T> abstractC7686d, final C7749t<T> c7749t) {
                Executor executor = C7700b.this.f30450a;
                final AbstractC7689f abstractC7689f = this.f30452a;
                executor.execute(new Runnable() { // from class: k.b
                    {
                        C7698i.C7700b.C7701a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C7698i.C7700b.C7701a.this.m351f(abstractC7689f, c7749t);
                    }
                });
            }
        }

        C7700b(Executor executor, AbstractC7686d<T> abstractC7686d) {
            this.f30450a = executor;
            this.f30451b = abstractC7686d;
        }

        @Override // p469k.AbstractC7686d
        /* renamed from: S */
        public C7308c0 mo333S() {
            return this.f30451b.mo333S();
        }

        @Override // p469k.AbstractC7686d
        /* renamed from: T */
        public boolean mo332T() {
            return this.f30451b.mo332T();
        }

        @Override // p469k.AbstractC7686d
        /* renamed from: U */
        public C7749t<T> mo331U() {
            return this.f30451b.mo331U();
        }

        @Override // p469k.AbstractC7686d
        /* renamed from: W */
        public AbstractC7686d<T> clone() {
            return new C7700b(this.f30450a, this.f30451b.mo330W());
        }

        @Override // p469k.AbstractC7686d
        public void cancel() {
            this.f30451b.cancel();
        }

        @Override // p469k.AbstractC7686d
        /* renamed from: l */
        public void mo325l(AbstractC7689f<T> abstractC7689f) {
            Objects.requireNonNull(abstractC7689f, "callback == null");
            this.f30451b.mo325l(new C7701a(abstractC7689f));
        }
    }

    public C7698i(@Nullable Executor executor) {
        this.f30446a = executor;
    }

    @Override // p469k.AbstractC7687e.AbstractC7688a
    @Nullable
    /* renamed from: a */
    public AbstractC7687e<?, ?> mo210a(Type type, Annotation[] annotationArr, C7750u c7750u) {
        Executor executor = null;
        if (AbstractC7687e.AbstractC7688a.m362c(type) != AbstractC7686d.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        }
        Type m238g = C7756y.m238g(0, (ParameterizedType) type);
        if (!C7756y.m233l(annotationArr, AbstractC7754w.class)) {
            executor = this.f30446a;
        }
        return new C7699a(m238g, executor);
    }
}
