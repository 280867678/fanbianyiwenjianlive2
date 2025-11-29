package p472k;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p472k.AbstractC7660e;

@IgnoreJRERequirement
/* renamed from: k.g */
/* loaded from: classes2.dex */
public final class C7663g extends AbstractC7660e.AbstractC7661a {

    /* renamed from: a */
    static final AbstractC7660e.AbstractC7661a f27589a = new C7663g();

    /* JADX INFO: Access modifiers changed from: private */
    @IgnoreJRERequirement
    /* renamed from: k.g$a */
    /* loaded from: classes2.dex */
    public static final class C7664a<R> implements AbstractC7660e<R, CompletableFuture<R>> {

        /* renamed from: a */
        private final Type f27590a;

        @IgnoreJRERequirement
        /* renamed from: k.g$a$a */
        /* loaded from: classes2.dex */
        public class C7665a implements AbstractC7662f<R> {

            /* renamed from: a */
            private final CompletableFuture<R> f27591a;

            public C7665a(CompletableFuture<R> completableFuture) {
                C7664a.this = r1;
                this.f27591a = completableFuture;
            }

            @Override // p472k.AbstractC7662f
            /* renamed from: a */
            public void mo26291a(AbstractC7659d<R> abstractC7659d, Throwable th) {
                this.f27591a.completeExceptionally(th);
            }

            @Override // p472k.AbstractC7662f
            /* renamed from: b */
            public void mo26292b(AbstractC7659d<R> abstractC7659d, C7722t<R> c7722t) {
                if (c7722t.mo26348d()) {
                    this.f27591a.complete(c7722t.mo26346a());
                } else {
                    this.f27591a.completeExceptionally(new C7675j(c7722t));
                }
            }
        }

        C7664a(Type type) {
            this.f27590a = type;
        }

        @Override // p472k.AbstractC7660e
        /* renamed from: a */
        public Type mo26288a() {
            return this.f27590a;
        }

        @Override // p472k.AbstractC7660e
        /* renamed from: c */
        public CompletableFuture<R> mo26289b(AbstractC7659d<R> abstractC7659d) {
            C7666b c7666b = new C7666b(abstractC7659d);
            abstractC7659d.mo26287l(new C7665a(c7666b));
            return c7666b;
        }
    }

    @IgnoreJRERequirement
    /* renamed from: k.g$b */
    /* loaded from: classes2.dex */
    public static final class C7666b<T> extends CompletableFuture<T> {

        /* renamed from: a */
        private final AbstractC7659d<?> f27593a;

        C7666b(AbstractC7659d<?> abstractC7659d) {
            this.f27593a = abstractC7659d;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z) {
            if (z) {
                this.f27593a.cancel();
            }
            return super.cancel(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @IgnoreJRERequirement
    /* renamed from: k.g$c */
    /* loaded from: classes2.dex */
    public static final class C7667c<R> implements AbstractC7660e<R, CompletableFuture<C7722t<R>>> {

        /* renamed from: a */
        private final Type f27594a;

        @IgnoreJRERequirement
        /* renamed from: k.g$c$a */
        /* loaded from: classes2.dex */
        public class C7668a implements AbstractC7662f<R> {

            /* renamed from: a */
            private final CompletableFuture<C7722t<R>> f27595a;

            public C7668a(CompletableFuture<C7722t<R>> completableFuture) {
                C7667c.this = r1;
                this.f27595a = completableFuture;
            }

            @Override // p472k.AbstractC7662f
            /* renamed from: a */
            public void mo26291a(AbstractC7659d<R> abstractC7659d, Throwable th) {
                this.f27595a.completeExceptionally(th);
            }

            @Override // p472k.AbstractC7662f
            /* renamed from: b */
            public void mo26292b(AbstractC7659d<R> abstractC7659d, C7722t<R> c7722t) {
                this.f27595a.complete(c7722t);
            }
        }

        C7667c(Type type) {
            this.f27594a = type;
        }

        @Override // p472k.AbstractC7660e
        /* renamed from: a */
        public Type mo26288a() {
            return this.f27594a;
        }

        @Override // p472k.AbstractC7660e
        /* renamed from: c */
        public CompletableFuture<C7722t<R>> mo26289b(AbstractC7659d<R> abstractC7659d) {
            C7666b c7666b = new C7666b(abstractC7659d);
            abstractC7659d.mo26287l(new C7668a(c7666b));
            return c7666b;
        }
    }

    C7663g() {
    }

    @Override // p472k.AbstractC7660e.AbstractC7661a
    @Nullable
    /* renamed from: a */
    public AbstractC7660e<?, ?> mo26290a(Type type, Annotation[] annotationArr, C7723u c7723u) {
        if (AbstractC7660e.AbstractC7661a.m32435c(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type m32434b = AbstractC7660e.AbstractC7661a.m32434b(0, (ParameterizedType) type);
        if (AbstractC7660e.AbstractC7661a.m32435c(m32434b) != C7722t.class) {
            return new C7664a(m32434b);
        }
        if (!(m32434b instanceof ParameterizedType)) {
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        return new C7667c(AbstractC7660e.AbstractC7661a.m32434b(0, (ParameterizedType) m32434b));
    }
}
