package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.coroutines.Continuation;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;
import retrofit2.Utils;

/* loaded from: classes3.dex */
public abstract class HttpServiceMethod<ResponseT, ReturnT> extends ServiceMethod<ReturnT> {

    /* renamed from: a */
    public final RequestFactory f44464a;

    /* renamed from: b */
    public final Call.Factory f44465b;

    /* renamed from: c */
    public final Converter<ResponseBody, ResponseT> f44466c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class CallAdapted<ResponseT, ReturnT> extends HttpServiceMethod<ResponseT, ReturnT> {

        /* renamed from: d */
        public final CallAdapter<ResponseT, ReturnT> f44467d;

        public CallAdapted(RequestFactory requestFactory, Call.Factory factory, Converter<ResponseBody, ResponseT> converter, CallAdapter<ResponseT, ReturnT> callAdapter) {
            super(requestFactory, factory, converter);
            this.f44467d = callAdapter;
        }

        @Override // retrofit2.HttpServiceMethod
        /* renamed from: a */
        public ReturnT mo246a(Call<ResponseT> call, Object[] objArr) {
            return this.f44467d.mo113a(call);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class SuspendForBody<ResponseT> extends HttpServiceMethod<ResponseT, Object> {

        /* renamed from: d */
        public final CallAdapter<ResponseT, Call<ResponseT>> f44468d;

        /* renamed from: e */
        public final boolean f44469e;

        public SuspendForBody(RequestFactory requestFactory, Call.Factory factory, Converter<ResponseBody, ResponseT> converter, CallAdapter<ResponseT, Call<ResponseT>> callAdapter, boolean z) {
            super(requestFactory, factory, converter);
            this.f44468d = callAdapter;
            this.f44469e = z;
        }

        @Override // retrofit2.HttpServiceMethod
        /* renamed from: a */
        public Object mo246a(Call<ResponseT> call, Object[] objArr) {
            Call<ResponseT> a = this.f44468d.mo113a(call);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                if (this.f44469e) {
                    return KotlinExtensions.m242b(a, continuation);
                }
                return KotlinExtensions.m243a(a, continuation);
            } catch (Exception e) {
                return KotlinExtensions.m244a(e, continuation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class SuspendForResponse<ResponseT> extends HttpServiceMethod<ResponseT, Object> {

        /* renamed from: d */
        public final CallAdapter<ResponseT, Call<ResponseT>> f44470d;

        public SuspendForResponse(RequestFactory requestFactory, Call.Factory factory, Converter<ResponseBody, ResponseT> converter, CallAdapter<ResponseT, Call<ResponseT>> callAdapter) {
            super(requestFactory, factory, converter);
            this.f44470d = callAdapter;
        }

        @Override // retrofit2.HttpServiceMethod
        /* renamed from: a */
        public Object mo246a(Call<ResponseT> call, Object[] objArr) {
            Call<ResponseT> a = this.f44470d.mo113a(call);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return KotlinExtensions.m241c(a, continuation);
            } catch (Exception e) {
                return KotlinExtensions.m244a(e, continuation);
            }
        }
    }

    public HttpServiceMethod(RequestFactory requestFactory, Call.Factory factory, Converter<ResponseBody, ResponseT> converter) {
        this.f44464a = requestFactory;
        this.f44465b = factory;
        this.f44466c = converter;
    }

    /* renamed from: a */
    public static <ResponseT, ReturnT> HttpServiceMethod<ResponseT, ReturnT> m247a(Retrofit retrofit, Method method, RequestFactory requestFactory) {
        Type type;
        boolean z;
        boolean z2 = requestFactory.f44568k;
        Annotation[] annotations = method.getAnnotations();
        if (z2) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type a = Utils.m147a(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (Utils.m131b(a) != Response.class || !(a instanceof ParameterizedType)) {
                z = false;
            } else {
                a = Utils.m132b(0, (ParameterizedType) a);
                z = true;
            }
            type = new Utils.ParameterizedTypeImpl(null, Call.class, a);
            annotations = SkipCallbackExecutorImpl.m148a(annotations);
        } else {
            type = method.getGenericReturnType();
            z = false;
        }
        CallAdapter a2 = m248a(retrofit, method, type, annotations);
        Type a3 = a2.mo114a();
        if (a3 == Response.class) {
            throw Utils.m144a(method, "'" + Utils.m131b(a3).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        } else if (a3 == Response.class) {
            throw Utils.m144a(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        } else if (!requestFactory.f44560c.equals("HEAD") || Void.class.equals(a3)) {
            Converter a4 = m249a(retrofit, method, a3);
            Call.Factory factory = retrofit.f44598b;
            if (!z2) {
                return new CallAdapted(requestFactory, factory, a4, a2);
            }
            if (z) {
                return new SuspendForResponse(requestFactory, factory, a4, a2);
            }
            return new SuspendForBody(requestFactory, factory, a4, a2, false);
        } else {
            throw Utils.m144a(method, "HEAD method must use Void as response type.", new Object[0]);
        }
    }

    /* renamed from: a */
    public abstract ReturnT mo246a(Call<ResponseT> call, Object[] objArr);

    /* renamed from: a */
    public static <ResponseT, ReturnT> CallAdapter<ResponseT, ReturnT> m248a(Retrofit retrofit, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (CallAdapter<ResponseT, ReturnT>) retrofit.m165a(type, annotationArr);
        } catch (RuntimeException e) {
            throw Utils.m142a(method, e, "Unable to create call adapter for %s", type);
        }
    }

    /* renamed from: a */
    public static <ResponseT> Converter<ResponseBody, ResponseT> m249a(Retrofit retrofit, Method method, Type type) {
        try {
            return retrofit.m159b(type, method.getAnnotations());
        } catch (RuntimeException e) {
            throw Utils.m142a(method, e, "Unable to create converter for %s", type);
        }
    }

    @Override // retrofit2.ServiceMethod
    /* renamed from: a */
    public final ReturnT mo149a(Object[] objArr) {
        return mo246a(new OkHttpCall(this.f44464a, objArr, this.f44465b, this.f44466c), objArr);
    }
}
