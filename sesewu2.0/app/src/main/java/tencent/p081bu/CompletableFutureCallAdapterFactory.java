package tencent.p081bu;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import tencent.p081bu.CallAdapter;

@IgnoreJRERequirement
/* renamed from: tencent.bu.g */
/* loaded from: classes.dex */
public final class CompletableFutureCallAdapterFactory extends CallAdapter.AbstractC1174a {

    /* renamed from: a */
    public static final CallAdapter.AbstractC1174a f6272a = new CompletableFutureCallAdapterFactory();

    /* compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    /* renamed from: tencent.bu.g$a */
    /* loaded from: classes.dex */
    public static final class C1178a<R> implements CallAdapter<R, CompletableFuture<R>> {

        /* renamed from: a */
        public final Type f6273a;

        /* compiled from: CompletableFutureCallAdapterFactory.java */
        @IgnoreJRERequirement
        /* renamed from: tencent.bu.g$a$a */
        /* loaded from: classes.dex */
        public class C1179a implements Callback<R> {

            /* renamed from: a */
            public final CompletableFuture<R> f6274a;

            public C1179a(C1178a aVar, CompletableFuture<R> completableFuture) {
                this.f6274a = completableFuture;
            }

            @Override // tencent.p081bu.Callback
            /* renamed from: a */
            public void mo9582a(Call<R> dVar, Response<R> a0Var) {
                if (a0Var.m9613a()) {
                    this.f6274a.complete(a0Var.f6239b);
                } else {
                    this.f6274a.completeExceptionally(new HttpException(a0Var));
                }
            }

            @Override // tencent.p081bu.Callback
            /* renamed from: b */
            public void mo9581b(Call<R> dVar, Throwable th) {
                this.f6274a.completeExceptionally(th);
            }
        }

        public C1178a(Type type) {
            this.f6273a = type;
        }

        @Override // tencent.p081bu.CallAdapter
        /* renamed from: a */
        public Type mo9307a() {
            return this.f6273a;
        }

        @Override // tencent.p081bu.CallAdapter
        /* renamed from: b */
        public Object mo9306b(Call dVar) {
            C1180b bVar = new C1180b(dVar);
            dVar.mo9576a0(new C1179a(this, bVar));
            return bVar;
        }
    }

    /* compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    /* renamed from: tencent.bu.g$b */
    /* loaded from: classes.dex */
    public static final class C1180b<T> extends CompletableFuture<T> {

        /* renamed from: a */
        public final Call<?> f6275a;

        public C1180b(Call<?> dVar) {
            this.f6275a = dVar;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z) {
            if (z) {
                this.f6275a.cancel();
            }
            return super.cancel(z);
        }
    }

    /* compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    /* renamed from: tencent.bu.g$c */
    /* loaded from: classes.dex */
    public static final class C1181c<R> implements CallAdapter<R, CompletableFuture<Response<R>>> {

        /* renamed from: a */
        public final Type f6276a;

        /* compiled from: CompletableFutureCallAdapterFactory.java */
        @IgnoreJRERequirement
        /* renamed from: tencent.bu.g$c$a */
        /* loaded from: classes.dex */
        public class C1182a implements Callback<R> {

            /* renamed from: a */
            public final CompletableFuture<Response<R>> f6277a;

            public C1182a(C1181c cVar, CompletableFuture<Response<R>> completableFuture) {
                this.f6277a = completableFuture;
            }

            @Override // tencent.p081bu.Callback
            /* renamed from: a */
            public void mo9582a(Call<R> dVar, Response<R> a0Var) {
                this.f6277a.complete(a0Var);
            }

            @Override // tencent.p081bu.Callback
            /* renamed from: b */
            public void mo9581b(Call<R> dVar, Throwable th) {
                this.f6277a.completeExceptionally(th);
            }
        }

        public C1181c(Type type) {
            this.f6276a = type;
        }

        @Override // tencent.p081bu.CallAdapter
        /* renamed from: a */
        public Type mo9307a() {
            return this.f6276a;
        }

        @Override // tencent.p081bu.CallAdapter
        /* renamed from: b */
        public Object mo9306b(Call dVar) {
            C1180b bVar = new C1180b(dVar);
            dVar.mo9576a0(new C1182a(this, bVar));
            return bVar;
        }
    }

    @Override // tencent.p081bu.CallAdapter.AbstractC1174a
    @Nullable
    /* renamed from: a */
    public CallAdapter<?, ?> mo9305a(Type type, Annotation[] annotationArr, Retrofit b0Var) {
        if (Utils.m9596f(type) != CompletableFuture.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type e = Utils.m9597e(0, (ParameterizedType) type);
            if (Utils.m9596f(e) != Response.class) {
                return new C1178a(e);
            }
            if (e instanceof ParameterizedType) {
                return new C1181c(Utils.m9597e(0, (ParameterizedType) e));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
