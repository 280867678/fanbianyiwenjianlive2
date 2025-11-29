package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.Request;
import retrofit2.CallAdapter;
import retrofit2.DefaultCallAdapterFactory;

/* loaded from: classes3.dex */
public final class DefaultCallAdapterFactory extends CallAdapter.Factory {

    /* renamed from: a */
    public final Executor f44455a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class ExecutorCallbackCall<T> implements Call<T> {

        /* renamed from: a */
        public final Executor f44458a;

        /* renamed from: b */
        public final Call<T> f44459b;

        /* renamed from: retrofit2.DefaultCallAdapterFactory$ExecutorCallbackCall$1 */
        /* loaded from: classes3.dex */
        public class C53741 implements Callback<T> {

            /* renamed from: a */
            public final /* synthetic */ Callback f44460a;

            public C53741(Callback callback) {
                this.f44460a = callback;
            }

            @Override // retrofit2.Callback
            /* renamed from: a */
            public void mo125a(Call<T> call, final Response<T> response) {
                Executor executor = ExecutorCallbackCall.this.f44458a;
                final Callback callback = this.f44460a;
                executor.execute(new Runnable() { // from class: e.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultCallAdapterFactory.ExecutorCallbackCall.C53741.this.m252a(callback, response);
                    }
                });
            }

            /* renamed from: a */
            public /* synthetic */ void m252a(Callback callback, Response response) {
                if (ExecutorCallbackCall.this.f44459b.mo235C()) {
                    callback.mo126a(ExecutorCallbackCall.this, new IOException("Canceled"));
                } else {
                    callback.mo125a(ExecutorCallbackCall.this, response);
                }
            }

            /* renamed from: a */
            public /* synthetic */ void m253a(Callback callback, Throwable th) {
                callback.mo126a(ExecutorCallbackCall.this, th);
            }

            @Override // retrofit2.Callback
            /* renamed from: a */
            public void mo126a(Call<T> call, final Throwable th) {
                Executor executor = ExecutorCallbackCall.this.f44458a;
                final Callback callback = this.f44460a;
                executor.execute(new Runnable() { // from class: e.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultCallAdapterFactory.ExecutorCallbackCall.C53741.this.m253a(callback, th);
                    }
                });
            }
        }

        public ExecutorCallbackCall(Executor executor, Call<T> call) {
            this.f44458a = executor;
            this.f44459b = call;
        }

        @Override // retrofit2.Call
        /* renamed from: C */
        public boolean mo235C() {
            return this.f44459b.mo235C();
        }

        @Override // retrofit2.Call
        /* renamed from: a */
        public void mo232a(Callback<T> callback) {
            Objects.requireNonNull(callback, "callback == null");
            this.f44459b.mo232a(new C53741(callback));
        }

        @Override // retrofit2.Call
        public void cancel() {
            this.f44459b.cancel();
        }

        @Override // retrofit2.Call
        public Response<T> execute() throws IOException {
            return this.f44459b.execute();
        }

        @Override // retrofit2.Call
        /* renamed from: y */
        public Request mo230y() {
            return this.f44459b.mo230y();
        }

        @Override // retrofit2.Call
        public Call<T> clone() {
            return new ExecutorCallbackCall(this.f44458a, this.f44459b.clone());
        }
    }

    public DefaultCallAdapterFactory(Executor executor) {
        this.f44455a = executor;
    }

    @Override // retrofit2.CallAdapter.Factory
    /* renamed from: a */
    public CallAdapter<?, ?> mo111a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        final Executor executor = null;
        if (CallAdapter.Factory.m257a(type) != Call.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            final Type b = Utils.m132b(0, (ParameterizedType) type);
            if (!Utils.m133a(annotationArr, (Class<? extends Annotation>) SkipCallbackExecutor.class)) {
                executor = this.f44455a;
            }
            return new CallAdapter<Object, Call<?>>() { // from class: retrofit2.DefaultCallAdapterFactory.1
                @Override // retrofit2.CallAdapter
                /* renamed from: a */
                public Type mo114a() {
                    return b;
                }

                @Override // retrofit2.CallAdapter
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public Call<?> mo113a(Call<Object> call) {
                    Executor executor2 = executor;
                    return executor2 == null ? call : new ExecutorCallbackCall(executor2, call);
                }
            };
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
