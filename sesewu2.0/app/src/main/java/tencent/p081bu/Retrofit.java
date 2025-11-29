package tencent.p081bu;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import tencent.p081bu.BuiltInConverters;
import tencent.p081bu.CallAdapter;
import tencent.p081bu.Converter;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.HttpUrl;
import tencent.p332jt.OkHttpClient;

/* renamed from: tencent.bu.b0 */
/* loaded from: classes.dex */
public final class Retrofit {

    /* renamed from: a */
    public final Map<Method, ServiceMethod<?>> f6243a = new ConcurrentHashMap();

    /* renamed from: b */
    public final AbstractC2791i.AbstractC2792a f6244b;

    /* renamed from: c */
    public final HttpUrl f6245c;

    /* renamed from: d */
    public final List<Converter.AbstractC1183a> f6246d;

    /* renamed from: e */
    public final List<CallAdapter.AbstractC1174a> f6247e;

    /* renamed from: f */
    public final boolean f6248f;

    /* compiled from: Retrofit.java */
    /* renamed from: tencent.bu.b0$a */
    /* loaded from: classes.dex */
    public class C1166a implements InvocationHandler {

        /* renamed from: a */
        public final C1217x f6249a = C1217x.f6350c;

        /* renamed from: b */
        public final Object[] f6250b = new Object[0];

        /* renamed from: c */
        public final /* synthetic */ Class f6251c;

        public C1166a(Class cls) {
            this.f6251c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(Object obj, Method method, @Nullable Object[] objArr) {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f6250b;
            }
            if (this.f6249a.f6351a && method.isDefault()) {
                return this.f6249a.mo9570b(method, this.f6251c, obj, objArr);
            }
            return Retrofit.this.m9609c(method).mo9584a(objArr);
        }
    }

    /* compiled from: Retrofit.java */
    /* renamed from: tencent.bu.b0$b */
    /* loaded from: classes.dex */
    public static final class C1167b {

        /* renamed from: a */
        public final C1217x f6252a;
        @Nullable

        /* renamed from: b */
        public AbstractC2791i.AbstractC2792a f6253b;
        @Nullable

        /* renamed from: c */
        public HttpUrl f6254c;

        /* renamed from: d */
        public final List<Converter.AbstractC1183a> f6255d = new ArrayList();

        /* renamed from: e */
        public final List<CallAdapter.AbstractC1174a> f6256e = new ArrayList();

        public C1167b() {
            C1217x xVar = C1217x.f6350c;
            this.f6252a = xVar;
        }

        /* renamed from: a */
        public C1167b m9605a(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            HttpUrl j = HttpUrl.m7584j(str);
            List<String> list = j.f12295f;
            if ("".equals(list.get(list.size() - 1))) {
                this.f6254c = j;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + j);
        }

        /* renamed from: b */
        public Retrofit m9604b() {
            if (this.f6254c != null) {
                AbstractC2791i.AbstractC2792a aVar = this.f6253b;
                if (aVar == null) {
                    aVar = new OkHttpClient();
                }
                AbstractC2791i.AbstractC2792a aVar2 = aVar;
                Executor a = this.f6252a.mo9571a();
                ArrayList arrayList = new ArrayList(this.f6256e);
                C1217x xVar = this.f6252a;
                DefaultCallAdapterFactory iVar = new DefaultCallAdapterFactory(a);
                arrayList.addAll(xVar.f6351a ? Arrays.asList(CompletableFutureCallAdapterFactory.f6272a, iVar) : Collections.singletonList(iVar));
                ArrayList arrayList2 = new ArrayList(this.f6255d.size() + 1 + (this.f6252a.f6351a ? 1 : 0));
                arrayList2.add(new BuiltInConverters());
                arrayList2.addAll(this.f6255d);
                arrayList2.addAll(this.f6252a.f6351a ? Collections.singletonList(OptionalConverterFactory.f6309a) : Collections.emptyList());
                return new Retrofit(aVar2, this.f6254c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), a, false);
            }
            throw new IllegalStateException("Base URL required.");
        }

        /* renamed from: c */
        public C1167b m9603c(OkHttpClient a0Var) {
            Objects.requireNonNull(a0Var, "client == null");
            this.f6253b = a0Var;
            return this;
        }
    }

    public Retrofit(AbstractC2791i.AbstractC2792a aVar, HttpUrl wVar, List<Converter.AbstractC1183a> list, List<CallAdapter.AbstractC1174a> list2, @Nullable Executor executor, boolean z) {
        this.f6244b = aVar;
        this.f6245c = wVar;
        this.f6246d = list;
        this.f6247e = list2;
        this.f6248f = z;
    }

    /* renamed from: a */
    public CallAdapter<?, ?> m9611a(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f6247e.indexOf(null) + 1;
        int size = this.f6247e.size();
        for (int i = indexOf; i < size; i++) {
            CallAdapter<?, ?> a = this.f6247e.get(i).mo9305a(type, annotationArr, this);
            if (a != null) {
                return a;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        sb.append("  Tried:");
        int size2 = this.f6247e.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f6247e.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: b */
    public <T> T m9610b(Class<T> cls) {
        Method[] declaredMethods;
        if (cls.isInterface()) {
            ArrayDeque arrayDeque = new ArrayDeque(1);
            arrayDeque.add(cls);
            while (!arrayDeque.isEmpty()) {
                Class<T> cls2 = (Class) arrayDeque.removeFirst();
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
            if (this.f6248f) {
                C1217x xVar = C1217x.f6350c;
                for (Method method : cls.getDeclaredMethods()) {
                    if (!(xVar.f6351a && method.isDefault()) && !Modifier.isStatic(method.getModifiers())) {
                        m9609c(method);
                    }
                }
            }
            return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C1166a(cls));
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    /* renamed from: c */
    public ServiceMethod<?> m9609c(Method method) {
        ServiceMethod<?> c0Var;
        ServiceMethod<?> c0Var2 = this.f6243a.get(method);
        if (c0Var2 != null) {
            return c0Var2;
        }
        synchronized (this.f6243a) {
            c0Var = this.f6243a.get(method);
            if (c0Var == null) {
                c0Var = ServiceMethod.m9602b(this, method);
                this.f6243a.put(method, c0Var);
            }
        }
        return c0Var;
    }

    /* renamed from: d */
    public <T> Converter<T, AbstractC2790h0> m9608d(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int indexOf = this.f6246d.indexOf(null) + 1;
        int size = this.f6246d.size();
        for (int i = indexOf; i < size; i++) {
            Converter<T, AbstractC2790h0> hVar = (Converter<T, AbstractC2790h0>) this.f6246d.get(i).mo2207a(type, annotationArr, annotationArr2, this);
            if (hVar != null) {
                return hVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        sb.append("  Tried:");
        int size2 = this.f6246d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f6246d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: e */
    public <T> Converter<AbstractC2797k0, T> m9607e(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f6246d.indexOf(null) + 1;
        int size = this.f6246d.size();
        for (int i = indexOf; i < size; i++) {
            Converter<AbstractC2797k0, T> hVar = (Converter<AbstractC2797k0, T>) this.f6246d.get(i).mo2206b(type, annotationArr, this);
            if (hVar != null) {
                return hVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        sb.append("  Tried:");
        int size2 = this.f6246d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f6246d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: f */
    public <T> Converter<T, String> m9606f(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f6246d.size();
        for (int i = 0; i < size; i++) {
            Objects.requireNonNull(this.f6246d.get(i));
        }
        return BuiltInConverters.C1171d.f6261a;
    }
}
