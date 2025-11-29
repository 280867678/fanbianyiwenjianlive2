package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import retrofit2.CallAdapter;

/* loaded from: classes3.dex */
public final class CompletableFutureCallAdapterFactory extends CallAdapter.Factory {

    /* renamed from: a */
    public static final CallAdapter.Factory f44449a = new CompletableFutureCallAdapterFactory();

    /* loaded from: classes3.dex */
    private static final class BodyCallAdapter<R> implements CallAdapter<R, CompletableFuture<R>> {

        /* renamed from: a */
        public final Type f44450a;

        public BodyCallAdapter(Type type) {
            this.f44450a = type;
        }

        @Override // retrofit2.CallAdapter
        /* renamed from: a */
        public Type mo114a() {
            return this.f44450a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes3.dex */
        public class BodyCallback implements Callback<R> {

            /* renamed from: a */
            public final CompletableFuture<R> f44451a;

            public BodyCallback(CompletableFuture<R> completableFuture) {
                this.f44451a = completableFuture;
            }

            @Override // retrofit2.Callback
            /* renamed from: a */
            public void mo125a(Call<R> call, Response<R> response) {
                if (response.m170c()) {
                    this.f44451a.complete(response.m174a());
                } else {
                    this.f44451a.completeExceptionally(new HttpException(response));
                }
            }

            @Override // retrofit2.Callback
            /* renamed from: a */
            public void mo126a(Call<R> call, Throwable th) {
                this.f44451a.completeExceptionally(th);
            }
        }

        @Override // retrofit2.CallAdapter
        /* renamed from: a */
        public CompletableFuture<R> mo113a(Call<R> call) {
            CallCancelCompletableFuture callCancelCompletableFuture = new CallCancelCompletableFuture(call);
            call.mo232a(new BodyCallback(callCancelCompletableFuture));
            return callCancelCompletableFuture;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class CallCancelCompletableFuture<T> extends CompletableFuture<T> {

        /* renamed from: a */
        public final Call<?> f44452a;

        public CallCancelCompletableFuture(Call<?> call) {
            this.f44452a = call;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z) {
            if (z) {
                this.f44452a.cancel();
            }
            return super.cancel(z);
        }
    }

    /* loaded from: classes3.dex */
    private static final class ResponseCallAdapter<R> implements CallAdapter<R, CompletableFuture<Response<R>>> {

        /* renamed from: a */
        public final Type f44453a;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes3.dex */
        public class ResponseCallback implements Callback<R> {

            /* renamed from: a */
            public final CompletableFuture<Response<R>> f44454a;

            public ResponseCallback(CompletableFuture<Response<R>> completableFuture) {
                this.f44454a = completableFuture;
            }

            @Override // retrofit2.Callback
            /* renamed from: a */
            public void mo125a(Call<R> call, Response<R> response) {
                this.f44454a.complete(response);
            }

            @Override // retrofit2.Callback
            /* renamed from: a */
            public void mo126a(Call<R> call, Throwable th) {
                this.f44454a.completeExceptionally(th);
            }
        }

        public ResponseCallAdapter(Type type) {
            this.f44453a = type;
        }

        @Override // retrofit2.CallAdapter
        /* renamed from: a */
        public Type mo114a() {
            return this.f44453a;
        }

        @Override // retrofit2.CallAdapter
        /* renamed from: a */
        public CompletableFuture<Response<R>> mo113a(Call<R> call) {
            CallCancelCompletableFuture callCancelCompletableFuture = new CallCancelCompletableFuture(call);
            call.mo232a(new ResponseCallback(callCancelCompletableFuture));
            return callCancelCompletableFuture;
        }
    }

    @Override // retrofit2.CallAdapter.Factory
    /* renamed from: a */
    public CallAdapter<?, ?> mo111a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (CallAdapter.Factory.m257a(type) != CompletableFuture.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type a = CallAdapter.Factory.m258a(0, (ParameterizedType) type);
            if (CallAdapter.Factory.m257a(a) != Response.class) {
                return new BodyCallAdapter(a);
            }
            if (a instanceof ParameterizedType) {
                return new ResponseCallAdapter(CallAdapter.Factory.m258a(0, (ParameterizedType) a));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
