package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.AbstractC21753d;

@IgnoreJRERequirement
/* renamed from: retrofit2.f */
/* loaded from: classes3.dex */
final class C21756f extends AbstractC21753d.AbstractC21754a {

    /* renamed from: a */
    static final AbstractC21753d.AbstractC21754a f67434a = new C21756f();

    C21756f() {
    }

    @Override // retrofit2.AbstractC21753d.AbstractC21754a
    @Nullable
    /* renamed from: a */
    public AbstractC21753d<?, ?> mo369a(Type type, Annotation[] annotationArr, C21807s sVar) {
        if (m373a(type) != CompletableFuture.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type a = m374a(0, (ParameterizedType) type);
            if (m373a(a) != C21806r.class) {
                return new C21757a(a);
            }
            if (a instanceof ParameterizedType) {
                return new C21760b(m374a(0, (ParameterizedType) a));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }

    @IgnoreJRERequirement
    /* renamed from: retrofit2.f$a */
    /* loaded from: classes.dex */
    private static final class C21757a<R> implements AbstractC21753d<R, CompletableFuture<R>> {

        /* renamed from: a */
        private final Type f67435a;

        C21757a(Type type) {
            this.f67435a = type;
        }

        @Override // retrofit2.AbstractC21753d
        /* renamed from: a */
        public Type mo368a() {
            return this.f67435a;
        }

        /* renamed from: b */
        public CompletableFuture<R> mo367a(final AbstractC21751c<R> cVar) {
            final CompletableFuture<R> completableFuture = new CompletableFuture<R>() { // from class: retrofit2.f.a.1
                @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
                public boolean cancel(boolean z) {
                    if (z) {
                        cVar.mo353c();
                    }
                    return super.cancel(z);
                }
            };
            cVar.mo355a(new AbstractC21755e<R>() { // from class: retrofit2.f.a.2
                @Override // retrofit2.AbstractC21755e
                /* renamed from: a */
                public void mo364a(AbstractC21751c<R> cVar2, C21806r<R> rVar) {
                    if (rVar.m289e()) {
                        completableFuture.complete(rVar.m288f());
                    } else {
                        completableFuture.completeExceptionally(new HttpException(rVar));
                    }
                }

                @Override // retrofit2.AbstractC21755e
                /* renamed from: a */
                public void mo365a(AbstractC21751c<R> cVar2, Throwable th) {
                    completableFuture.completeExceptionally(th);
                }
            });
            return completableFuture;
        }
    }

    @IgnoreJRERequirement
    /* renamed from: retrofit2.f$b */
    /* loaded from: classes.dex */
    private static final class C21760b<R> implements AbstractC21753d<R, CompletableFuture<C21806r<R>>> {

        /* renamed from: a */
        private final Type f67440a;

        C21760b(Type type) {
            this.f67440a = type;
        }

        @Override // retrofit2.AbstractC21753d
        /* renamed from: a */
        public Type mo368a() {
            return this.f67440a;
        }

        /* renamed from: b */
        public CompletableFuture<C21806r<R>> mo367a(final AbstractC21751c<R> cVar) {
            final CompletableFuture<C21806r<R>> completableFuture = new CompletableFuture<C21806r<R>>() { // from class: retrofit2.f.b.1
                @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
                public boolean cancel(boolean z) {
                    if (z) {
                        cVar.mo353c();
                    }
                    return super.cancel(z);
                }
            };
            cVar.mo355a(new AbstractC21755e<R>() { // from class: retrofit2.f.b.2
                @Override // retrofit2.AbstractC21755e
                /* renamed from: a */
                public void mo364a(AbstractC21751c<R> cVar2, C21806r<R> rVar) {
                    completableFuture.complete(rVar);
                }

                @Override // retrofit2.AbstractC21755e
                /* renamed from: a */
                public void mo365a(AbstractC21751c<R> cVar2, Throwable th) {
                    completableFuture.completeExceptionally(th);
                }
            });
            return completableFuture;
        }
    }
}
