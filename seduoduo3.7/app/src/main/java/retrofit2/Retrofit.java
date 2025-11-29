package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.BuiltInConverters;
import retrofit2.CallAdapter;
import retrofit2.Converter;

/* loaded from: classes3.dex */
public final class Retrofit {

    /* renamed from: a */
    public final Map<Method, ServiceMethod<?>> f44597a = new ConcurrentHashMap();

    /* renamed from: b */
    public final Call.Factory f44598b;

    /* renamed from: c */
    public final HttpUrl f44599c;

    /* renamed from: d */
    public final List<Converter.Factory> f44600d;

    /* renamed from: e */
    public final List<CallAdapter.Factory> f44601e;

    /* renamed from: f */
    public final Executor f44602f;

    /* renamed from: g */
    public final boolean f44603g;

    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a */
        public final Platform f44607a;

        /* renamed from: b */
        public Call.Factory f44608b;

        /* renamed from: c */
        public HttpUrl f44609c;

        /* renamed from: d */
        public final List<Converter.Factory> f44610d;

        /* renamed from: e */
        public final List<CallAdapter.Factory> f44611e;

        /* renamed from: f */
        public Executor f44612f;

        /* renamed from: g */
        public boolean f44613g;

        public Builder(Platform platform) {
            this.f44610d = new ArrayList();
            this.f44611e = new ArrayList();
            this.f44607a = platform;
        }

        /* renamed from: a */
        public Builder m153a(OkHttpClient okHttpClient) {
            return m155a((Call.Factory) Objects.requireNonNull(okHttpClient, "client == null"));
        }

        /* renamed from: a */
        public Builder m155a(Call.Factory factory) {
            this.f44608b = (Call.Factory) Objects.requireNonNull(factory, "factory == null");
            return this;
        }

        /* renamed from: a */
        public Builder m156a(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return m154a(HttpUrl.m3274b(str));
        }

        public Builder() {
            this(Platform.m205e());
        }

        /* renamed from: a */
        public Builder m154a(HttpUrl httpUrl) {
            Objects.requireNonNull(httpUrl, "baseUrl == null");
            List<String> j = httpUrl.m3261j();
            if ("".equals(j.get(j.size() - 1))) {
                this.f44609c = httpUrl;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
        }

        /* renamed from: a */
        public Builder m151a(Converter.Factory factory) {
            this.f44610d.add((Converter.Factory) Objects.requireNonNull(factory, "factory == null"));
            return this;
        }

        /* renamed from: a */
        public Builder m152a(CallAdapter.Factory factory) {
            this.f44611e.add((CallAdapter.Factory) Objects.requireNonNull(factory, "factory == null"));
            return this;
        }

        /* renamed from: a */
        public Retrofit m157a() {
            if (this.f44609c != null) {
                Call.Factory factory = this.f44608b;
                if (factory == null) {
                    factory = new OkHttpClient();
                }
                Call.Factory factory2 = factory;
                Executor executor = this.f44612f;
                if (executor == null) {
                    executor = this.f44607a.mo204a();
                }
                Executor executor2 = executor;
                ArrayList arrayList = new ArrayList(this.f44611e);
                arrayList.addAll(this.f44607a.m209a(executor2));
                ArrayList arrayList2 = new ArrayList(this.f44610d.size() + 1 + this.f44607a.m207c());
                arrayList2.add(new BuiltInConverters());
                arrayList2.addAll(this.f44610d);
                arrayList2.addAll(this.f44607a.m208b());
                return new Retrofit(factory2, this.f44609c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor2, this.f44613g);
            }
            throw new IllegalStateException("Base URL required.");
        }
    }

    public Retrofit(Call.Factory factory, HttpUrl httpUrl, List<Converter.Factory> list, List<CallAdapter.Factory> list2, Executor executor, boolean z) {
        this.f44598b = factory;
        this.f44599c = httpUrl;
        this.f44600d = list;
        this.f44601e = list2;
        this.f44602f = executor;
        this.f44603g = z;
    }

    /* renamed from: a */
    public <T> T m167a(final Class<T> cls) {
        m160b(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: retrofit2.Retrofit.1

            /* renamed from: a */
            public final Platform f44604a = Platform.m205e();

            /* renamed from: b */
            public final Object[] f44605b = new Object[0];

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                if (method.getDeclaringClass() == Object.class) {
                    return method.invoke(this, objArr);
                }
                if (objArr == null) {
                    objArr = this.f44605b;
                }
                if (this.f44604a.m210a(method)) {
                    return this.f44604a.mo203a(method, cls, obj, objArr);
                }
                return Retrofit.this.m166a(method).mo149a(objArr);
            }
        });
    }

    /* renamed from: b */
    public final void m160b(Class<?> cls) {
        Method[] declaredMethods;
        if (cls.isInterface()) {
            ArrayDeque arrayDeque = new ArrayDeque(1);
            arrayDeque.add(cls);
            while (!arrayDeque.isEmpty()) {
                Class<?> cls2 = (Class) arrayDeque.removeFirst();
                if (cls2.getTypeParameters().length != 0) {
                    StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                    sb.append(cls2.getName());
                    if (cls2 != cls) {
                        sb.append(" which is an interface of ");
                        sb.append(cls.getName());
                    }
                    throw new IllegalArgumentException(sb.toString());
                }
                Collections.addAll(arrayDeque, cls2.getInterfaces());
            }
            if (this.f44603g) {
                Platform e = Platform.m205e();
                for (Method method : cls.getDeclaredMethods()) {
                    if (!e.m210a(method) && !Modifier.isStatic(method.getModifiers())) {
                        m166a(method);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    /* renamed from: c */
    public <T> Converter<T, String> m158c(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f44600d.size();
        for (int i = 0; i < size; i++) {
            Converter<T, String> converter = (Converter<T, String>) this.f44600d.get(i).m254b(type, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        return BuiltInConverters.ToStringConverter.f44446a;
    }

    /* renamed from: a */
    public ServiceMethod<?> m166a(Method method) {
        ServiceMethod<?> serviceMethod;
        ServiceMethod<?> serviceMethod2 = this.f44597a.get(method);
        if (serviceMethod2 != null) {
            return serviceMethod2;
        }
        synchronized (this.f44597a) {
            serviceMethod = this.f44597a.get(method);
            if (serviceMethod == null) {
                serviceMethod = ServiceMethod.m150a(this, method);
                this.f44597a.put(method, serviceMethod);
            }
        }
        return serviceMethod;
    }

    /* renamed from: a */
    public HttpUrl m168a() {
        return this.f44599c;
    }

    /* renamed from: a */
    public CallAdapter<?, ?> m165a(Type type, Annotation[] annotationArr) {
        return m163a((CallAdapter.Factory) null, type, annotationArr);
    }

    /* renamed from: a */
    public CallAdapter<?, ?> m163a(CallAdapter.Factory factory, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f44601e.indexOf(factory) + 1;
        int size = this.f44601e.size();
        for (int i = indexOf; i < size; i++) {
            CallAdapter<?, ?> a = this.f44601e.get(i).mo111a(type, annotationArr, this);
            if (a != null) {
                return a;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f44601e.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f44601e.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f44601e.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: b */
    public <T> Converter<ResponseBody, T> m159b(Type type, Annotation[] annotationArr) {
        return m162a((Converter.Factory) null, type, annotationArr);
    }

    /* renamed from: a */
    public <T> Converter<T, RequestBody> m164a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return m161a(null, type, annotationArr, annotationArr2);
    }

    /* renamed from: a */
    public <T> Converter<T, RequestBody> m161a(Converter.Factory factory, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int indexOf = this.f44600d.indexOf(factory) + 1;
        int size = this.f44600d.size();
        for (int i = indexOf; i < size; i++) {
            Converter<T, RequestBody> converter = (Converter<T, RequestBody>) this.f44600d.get(i).mo107a(type, annotationArr, annotationArr2, this);
            if (converter != null) {
                return converter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f44600d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f44600d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f44600d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: a */
    public <T> Converter<ResponseBody, T> m162a(Converter.Factory factory, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f44600d.indexOf(factory) + 1;
        int size = this.f44600d.size();
        for (int i = indexOf; i < size; i++) {
            Converter<ResponseBody, T> converter = (Converter<ResponseBody, T>) this.f44600d.get(i).mo108a(type, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f44600d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f44600d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f44600d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }
}
