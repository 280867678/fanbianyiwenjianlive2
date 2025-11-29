package p475k;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p475k.AbstractC8053e;

@IgnoreJRERequirement
/* renamed from: k.g */
/* loaded from: classes2.dex */
public final class C8056g extends AbstractC8053e.AbstractC8054a {

    /* renamed from: a */
    static final AbstractC8053e.AbstractC8054a f31310a = new C8056g();

    /* JADX INFO: Access modifiers changed from: private */
    @IgnoreJRERequirement
    /* renamed from: k.g$a */
    /* loaded from: classes2.dex */
    public static final class C8057a<R> implements AbstractC8053e<R, CompletableFuture<R>> {

        /* renamed from: a */
        private final Type f31311a;

        @IgnoreJRERequirement
        /* renamed from: k.g$a$a */
        /* loaded from: classes2.dex */
        public class C8058a implements AbstractC8055f<R> {

            /* renamed from: a */
            private final CompletableFuture<R> f31312a;

            public C8058a(CompletableFuture<R> completableFuture) {
                C8057a.this = r1;
                this.f31312a = completableFuture;
            }

            @Override // p475k.AbstractC8055f
            /* renamed from: a */
            public void mo255a(AbstractC8052d<R> abstractC8052d, Throwable th) {
                this.f31312a.completeExceptionally(th);
            }

            @Override // p475k.AbstractC8055f
            /* renamed from: b */
            public void mo254b(AbstractC8052d<R> abstractC8052d, C8115t<R> c8115t) {
                if (c8115t.m299d()) {
                    this.f31312a.complete(c8115t.m302a());
                } else {
                    this.f31312a.completeExceptionally(new C8068j(c8115t));
                }
            }
        }

        C8057a(Type type) {
            this.f31311a = type;
        }

        @Override // p475k.AbstractC8053e
        /* renamed from: a */
        public Type mo244a() {
            return this.f31311a;
        }

        @Override // p475k.AbstractC8053e
        /* renamed from: c */
        public CompletableFuture<R> mo243b(AbstractC8052d<R> abstractC8052d) {
            C8059b c8059b = new C8059b(abstractC8052d);
            abstractC8052d.mo357n(new C8058a(c8059b));
            return c8059b;
        }
    }

    @IgnoreJRERequirement
    /* renamed from: k.g$b */
    /* loaded from: classes2.dex */
    public static final class C8059b<T> extends CompletableFuture<T> {

        /* renamed from: a */
        private final AbstractC8052d<?> f31314a;

        C8059b(AbstractC8052d<?> abstractC8052d) {
            this.f31314a = abstractC8052d;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z) {
            if (z) {
                this.f31314a.cancel();
            }
            return super.cancel(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @IgnoreJRERequirement
    /* renamed from: k.g$c */
    /* loaded from: classes2.dex */
    public static final class C8060c<R> implements AbstractC8053e<R, CompletableFuture<C8115t<R>>> {

        /* renamed from: a */
        private final Type f31315a;

        @IgnoreJRERequirement
        /* renamed from: k.g$c$a */
        /* loaded from: classes2.dex */
        public class C8061a implements AbstractC8055f<R> {

            /* renamed from: a */
            private final CompletableFuture<C8115t<R>> f31316a;

            public C8061a(CompletableFuture<C8115t<R>> completableFuture) {
                C8060c.this = r1;
                this.f31316a = completableFuture;
            }

            @Override // p475k.AbstractC8055f
            /* renamed from: a */
            public void mo255a(AbstractC8052d<R> abstractC8052d, Throwable th) {
                this.f31316a.completeExceptionally(th);
            }

            @Override // p475k.AbstractC8055f
            /* renamed from: b */
            public void mo254b(AbstractC8052d<R> abstractC8052d, C8115t<R> c8115t) {
                this.f31316a.complete(c8115t);
            }
        }

        C8060c(Type type) {
            this.f31315a = type;
        }

        @Override // p475k.AbstractC8053e
        /* renamed from: a */
        public Type mo244a() {
            return this.f31315a;
        }

        @Override // p475k.AbstractC8053e
        /* renamed from: c */
        public CompletableFuture<C8115t<R>> mo243b(AbstractC8052d<R> abstractC8052d) {
            C8059b c8059b = new C8059b(abstractC8052d);
            abstractC8052d.mo357n(new C8061a(c8059b));
            return c8059b;
        }
    }

    C8056g() {
    }

    @Override // p475k.AbstractC8053e.AbstractC8054a
    @Nullable
    /* renamed from: a */
    public AbstractC8053e<?, ?> mo242a(Type type, Annotation[] annotationArr, C8116u c8116u) {
        if (AbstractC8053e.AbstractC8054a.m394c(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type m395b = AbstractC8053e.AbstractC8054a.m395b(0, (ParameterizedType) type);
        if (AbstractC8053e.AbstractC8054a.m394c(m395b) != C8115t.class) {
            return new C8057a(m395b);
        }
        if (!(m395b instanceof ParameterizedType)) {
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        return new C8060c(AbstractC8053e.AbstractC8054a.m395b(0, (ParameterizedType) m395b));
    }
}
