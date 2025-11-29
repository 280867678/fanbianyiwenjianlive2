package p475k;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import p451h.C7651c0;
import p475k.AbstractC8053e;
import p475k.C8064i;

/* renamed from: k.i */
/* loaded from: classes2.dex */
public final class C8064i extends AbstractC8053e.AbstractC8054a {
    @Nullable

    /* renamed from: a */
    private final Executor f31318a;

    /* renamed from: k.i$a */
    /* loaded from: classes2.dex */
    class C8065a implements AbstractC8053e<Object, AbstractC8052d<?>> {

        /* renamed from: a */
        final /* synthetic */ Type f31319a;

        /* renamed from: b */
        final /* synthetic */ Executor f31320b;

        C8065a(Type type, Executor executor) {
            C8064i.this = r1;
            this.f31319a = type;
            this.f31320b = executor;
        }

        @Override // p475k.AbstractC8053e
        /* renamed from: a */
        public Type mo244a() {
            return this.f31319a;
        }

        @Override // p475k.AbstractC8053e
        /* renamed from: c */
        public AbstractC8052d<Object> mo243b(AbstractC8052d<Object> abstractC8052d) {
            Executor executor = this.f31320b;
            return executor == null ? abstractC8052d : new C8066b(executor, abstractC8052d);
        }
    }

    /* renamed from: k.i$b */
    /* loaded from: classes2.dex */
    public static final class C8066b<T> implements AbstractC8052d<T> {

        /* renamed from: a */
        final Executor f31322a;

        /* renamed from: b */
        final AbstractC8052d<T> f31323b;

        /* renamed from: k.i$b$a */
        /* loaded from: classes2.dex */
        public class C8067a implements AbstractC8055f<T> {

            /* renamed from: a */
            final /* synthetic */ AbstractC8055f f31324a;

            C8067a(AbstractC8055f abstractC8055f) {
                C8066b.this = r1;
                this.f31324a = abstractC8055f;
            }

            /* renamed from: c */
            public /* synthetic */ void m385d(AbstractC8055f abstractC8055f, Throwable th) {
                abstractC8055f.mo255a(C8066b.this, th);
            }

            /* renamed from: e */
            public /* synthetic */ void m383f(AbstractC8055f abstractC8055f, C8115t c8115t) {
                if (C8066b.this.f31323b.mo364T()) {
                    abstractC8055f.mo255a(C8066b.this, new IOException("Canceled"));
                } else {
                    abstractC8055f.mo254b(C8066b.this, c8115t);
                }
            }

            @Override // p475k.AbstractC8055f
            /* renamed from: a */
            public void mo255a(AbstractC8052d<T> abstractC8052d, final Throwable th) {
                Executor executor = C8066b.this.f31322a;
                final AbstractC8055f abstractC8055f = this.f31324a;
                executor.execute(new Runnable() { // from class: k.a
                    {
                        C8064i.C8066b.C8067a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C8064i.C8066b.C8067a.this.m385d(abstractC8055f, th);
                    }
                });
            }

            @Override // p475k.AbstractC8055f
            /* renamed from: b */
            public void mo254b(AbstractC8052d<T> abstractC8052d, final C8115t<T> c8115t) {
                Executor executor = C8066b.this.f31322a;
                final AbstractC8055f abstractC8055f = this.f31324a;
                executor.execute(new Runnable() { // from class: k.b
                    {
                        C8064i.C8066b.C8067a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C8064i.C8066b.C8067a.this.m383f(abstractC8055f, c8115t);
                    }
                });
            }
        }

        C8066b(Executor executor, AbstractC8052d<T> abstractC8052d) {
            this.f31322a = executor;
            this.f31323b = abstractC8052d;
        }

        @Override // p475k.AbstractC8052d
        /* renamed from: S */
        public C7651c0 mo365S() {
            return this.f31323b.mo365S();
        }

        @Override // p475k.AbstractC8052d
        /* renamed from: T */
        public boolean mo364T() {
            return this.f31323b.mo364T();
        }

        @Override // p475k.AbstractC8052d
        /* renamed from: U */
        public C8115t<T> mo363U() {
            return this.f31323b.mo363U();
        }

        @Override // p475k.AbstractC8052d
        /* renamed from: W */
        public AbstractC8052d<T> clone() {
            return new C8066b(this.f31322a, this.f31323b.mo362W());
        }

        @Override // p475k.AbstractC8052d
        public void cancel() {
            this.f31323b.cancel();
        }

        @Override // p475k.AbstractC8052d
        /* renamed from: n */
        public void mo357n(AbstractC8055f<T> abstractC8055f) {
            Objects.requireNonNull(abstractC8055f, "callback == null");
            this.f31323b.mo357n(new C8067a(abstractC8055f));
        }
    }

    public C8064i(@Nullable Executor executor) {
        this.f31318a = executor;
    }

    @Override // p475k.AbstractC8053e.AbstractC8054a
    @Nullable
    /* renamed from: a */
    public AbstractC8053e<?, ?> mo242a(Type type, Annotation[] annotationArr, C8116u c8116u) {
        Executor executor = null;
        if (AbstractC8053e.AbstractC8054a.m394c(type) != AbstractC8052d.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        }
        Type m270g = C8122y.m270g(0, (ParameterizedType) type);
        if (!C8122y.m265l(annotationArr, AbstractC8120w.class)) {
            executor = this.f31318a;
        }
        return new C8065a(m270g, executor);
    }
}
