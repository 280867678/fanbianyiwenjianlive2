package p469k;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p469k.AbstractC7687e;

@IgnoreJRERequirement
/* renamed from: k.g */
/* loaded from: classes2.dex */
public final class C7690g extends AbstractC7687e.AbstractC7688a {

    /* renamed from: a */
    static final AbstractC7687e.AbstractC7688a f30438a = new C7690g();

    /* JADX INFO: Access modifiers changed from: private */
    @IgnoreJRERequirement
    /* renamed from: k.g$a */
    /* loaded from: classes2.dex */
    public static final class C7691a<R> implements AbstractC7687e<R, CompletableFuture<R>> {

        /* renamed from: a */
        private final Type f30439a;

        @IgnoreJRERequirement
        /* renamed from: k.g$a$a */
        /* loaded from: classes2.dex */
        public class C7692a implements AbstractC7689f<R> {

            /* renamed from: a */
            private final CompletableFuture<R> f30440a;

            public C7692a(CompletableFuture<R> completableFuture) {
                C7691a.this = r1;
                this.f30440a = completableFuture;
            }

            @Override // p469k.AbstractC7689f
            /* renamed from: a */
            public void mo223a(AbstractC7686d<R> abstractC7686d, Throwable th) {
                this.f30440a.completeExceptionally(th);
            }

            @Override // p469k.AbstractC7689f
            /* renamed from: b */
            public void mo222b(AbstractC7686d<R> abstractC7686d, C7749t<R> c7749t) {
                if (c7749t.m267d()) {
                    this.f30440a.complete(c7749t.m270a());
                } else {
                    this.f30440a.completeExceptionally(new C7702j(c7749t));
                }
            }
        }

        C7691a(Type type) {
            this.f30439a = type;
        }

        @Override // p469k.AbstractC7687e
        /* renamed from: a */
        public Type mo212a() {
            return this.f30439a;
        }

        @Override // p469k.AbstractC7687e
        /* renamed from: c */
        public CompletableFuture<R> mo211b(AbstractC7686d<R> abstractC7686d) {
            C7693b c7693b = new C7693b(abstractC7686d);
            abstractC7686d.mo325l(new C7692a(c7693b));
            return c7693b;
        }
    }

    @IgnoreJRERequirement
    /* renamed from: k.g$b */
    /* loaded from: classes2.dex */
    public static final class C7693b<T> extends CompletableFuture<T> {

        /* renamed from: a */
        private final AbstractC7686d<?> f30442a;

        C7693b(AbstractC7686d<?> abstractC7686d) {
            this.f30442a = abstractC7686d;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z) {
            if (z) {
                this.f30442a.cancel();
            }
            return super.cancel(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @IgnoreJRERequirement
    /* renamed from: k.g$c */
    /* loaded from: classes2.dex */
    public static final class C7694c<R> implements AbstractC7687e<R, CompletableFuture<C7749t<R>>> {

        /* renamed from: a */
        private final Type f30443a;

        @IgnoreJRERequirement
        /* renamed from: k.g$c$a */
        /* loaded from: classes2.dex */
        public class C7695a implements AbstractC7689f<R> {

            /* renamed from: a */
            private final CompletableFuture<C7749t<R>> f30444a;

            public C7695a(CompletableFuture<C7749t<R>> completableFuture) {
                C7694c.this = r1;
                this.f30444a = completableFuture;
            }

            @Override // p469k.AbstractC7689f
            /* renamed from: a */
            public void mo223a(AbstractC7686d<R> abstractC7686d, Throwable th) {
                this.f30444a.completeExceptionally(th);
            }

            @Override // p469k.AbstractC7689f
            /* renamed from: b */
            public void mo222b(AbstractC7686d<R> abstractC7686d, C7749t<R> c7749t) {
                this.f30444a.complete(c7749t);
            }
        }

        C7694c(Type type) {
            this.f30443a = type;
        }

        @Override // p469k.AbstractC7687e
        /* renamed from: a */
        public Type mo212a() {
            return this.f30443a;
        }

        @Override // p469k.AbstractC7687e
        /* renamed from: c */
        public CompletableFuture<C7749t<R>> mo211b(AbstractC7686d<R> abstractC7686d) {
            C7693b c7693b = new C7693b(abstractC7686d);
            abstractC7686d.mo325l(new C7695a(c7693b));
            return c7693b;
        }
    }

    C7690g() {
    }

    @Override // p469k.AbstractC7687e.AbstractC7688a
    @Nullable
    /* renamed from: a */
    public AbstractC7687e<?, ?> mo210a(Type type, Annotation[] annotationArr, C7750u c7750u) {
        if (AbstractC7687e.AbstractC7688a.m362c(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type m363b = AbstractC7687e.AbstractC7688a.m363b(0, (ParameterizedType) type);
        if (AbstractC7687e.AbstractC7688a.m362c(m363b) != C7749t.class) {
            return new C7691a(m363b);
        }
        if (!(m363b instanceof ParameterizedType)) {
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        return new C7694c(AbstractC7687e.AbstractC7688a.m363b(0, (ParameterizedType) m363b));
    }
}
