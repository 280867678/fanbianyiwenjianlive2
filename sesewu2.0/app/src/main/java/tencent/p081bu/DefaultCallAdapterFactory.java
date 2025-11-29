package tencent.p081bu;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import tencent.p081bu.CallAdapter;
import tencent.p081bu.DefaultCallAdapterFactory;
import tencent.p332jt.Request;

/* renamed from: tencent.bu.i */
/* loaded from: classes.dex */
public final class DefaultCallAdapterFactory extends CallAdapter.AbstractC1174a {
    @Nullable

    /* renamed from: a */
    public final Executor f6278a;

    /* compiled from: DefaultCallAdapterFactory.java */
    /* renamed from: tencent.bu.i$a */
    /* loaded from: classes.dex */
    public class C1184a implements CallAdapter<Object, Call<?>> {

        /* renamed from: a */
        public final /* synthetic */ Type f6279a;

        /* renamed from: b */
        public final /* synthetic */ Executor f6280b;

        public C1184a(DefaultCallAdapterFactory iVar, Type type, Executor executor) {
            this.f6279a = type;
            this.f6280b = executor;
        }

        @Override // tencent.p081bu.CallAdapter
        /* renamed from: a */
        public Type mo9307a() {
            return this.f6279a;
        }

        @Override // tencent.p081bu.CallAdapter
        /* renamed from: b */
        public Call<?> mo9306b(Call<Object> dVar) {
            Executor executor = this.f6280b;
            return executor == null ? dVar : new C1185b(executor, dVar);
        }
    }

    /* compiled from: DefaultCallAdapterFactory.java */
    /* renamed from: tencent.bu.i$b */
    /* loaded from: classes.dex */
    public static final class C1185b<T> implements Call<T> {

        /* renamed from: a */
        public final Executor f6281a;

        /* renamed from: b */
        public final Call<T> f6282b;

        /* compiled from: DefaultCallAdapterFactory.java */
        /* renamed from: tencent.bu.i$b$a */
        /* loaded from: classes.dex */
        public class C1186a implements Callback<T> {

            /* renamed from: a */
            public final /* synthetic */ Callback f6283a;

            public C1186a(Callback fVar) {
                this.f6283a = fVar;
            }

            @Override // tencent.p081bu.Callback
            /* renamed from: a */
            public void mo9582a(Call<T> dVar, final Response<T> a0Var) {
                Executor executor = C1185b.this.f6281a;
                final Callback fVar = this.f6283a;
                executor.execute(new Runnable() { // from class: tencent.bu.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultCallAdapterFactory.C1185b.C1186a aVar = DefaultCallAdapterFactory.C1185b.C1186a.this;
                        Callback fVar2 = fVar;
                        Response a0Var2 = a0Var;
                        if (DefaultCallAdapterFactory.C1185b.this.f6282b.mo9573d0()) {
                            fVar2.mo9581b(DefaultCallAdapterFactory.C1185b.this, new IOException("Canceled"));
                        } else {
                            fVar2.mo9582a(DefaultCallAdapterFactory.C1185b.this, a0Var2);
                        }
                    }
                });
            }

            @Override // tencent.p081bu.Callback
            /* renamed from: b */
            public void mo9581b(Call<T> dVar, final Throwable th) {
                Executor executor = C1185b.this.f6281a;
                final Callback fVar = this.f6283a;
                executor.execute(new Runnable() { // from class: tencent.bu.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultCallAdapterFactory.C1185b.C1186a aVar = DefaultCallAdapterFactory.C1185b.C1186a.this;
                        fVar.mo9581b(DefaultCallAdapterFactory.C1185b.this, th);
                    }
                });
            }
        }

        public C1185b(Executor executor, Call<T> dVar) {
            this.f6281a = executor;
            this.f6282b = dVar;
        }

        @Override // tencent.p081bu.Call
        /* renamed from: S */
        public Response<T> mo9580S() {
            return this.f6282b.mo9580S();
        }

        @Override // tencent.p081bu.Call
        /* renamed from: T */
        public Call<T> clone() {
            return new C1185b(this.f6281a, this.f6282b.mo9579T());
        }

        @Override // tencent.p081bu.Call
        /* renamed from: W */
        public Request mo9578W() {
            return this.f6282b.mo9578W();
        }

        @Override // tencent.p081bu.Call
        /* renamed from: a0 */
        public void mo9576a0(Callback<T> fVar) {
            this.f6282b.mo9576a0(new C1186a(fVar));
        }

        @Override // tencent.p081bu.Call
        public void cancel() {
            this.f6282b.cancel();
        }

        @Override // tencent.p081bu.Call
        /* renamed from: d0 */
        public boolean mo9573d0() {
            return this.f6282b.mo9573d0();
        }
    }

    public DefaultCallAdapterFactory(@Nullable Executor executor) {
        this.f6278a = executor;
    }

    @Override // tencent.p081bu.CallAdapter.AbstractC1174a
    @Nullable
    /* renamed from: a */
    public CallAdapter<?, ?> mo9305a(Type type, Annotation[] annotationArr, Retrofit b0Var) {
        Executor executor = null;
        if (Utils.m9596f(type) != Call.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type e = Utils.m9597e(0, (ParameterizedType) type);
            if (!Utils.m9593i(annotationArr, SkipCallbackExecutor.class)) {
                executor = this.f6278a;
            }
            return new C1184a(this, e, executor);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
