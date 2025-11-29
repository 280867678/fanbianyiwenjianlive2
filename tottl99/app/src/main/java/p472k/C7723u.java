package p472k;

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
import javax.annotation.Nullable;
import p448h.AbstractC7286d0;
import p448h.AbstractC7291e;
import p448h.AbstractC7296f0;
import p448h.C7265a0;
import p448h.C7526w;
import p472k.AbstractC7660e;
import p472k.AbstractC7669h;
import p472k.C7652c;

/* renamed from: k.u */
/* loaded from: classes2.dex */
public final class C7723u {

    /* renamed from: a */
    private final Map<Method, AbstractC7726v<?>> f27749a = new ConcurrentHashMap();

    /* renamed from: b */
    final AbstractC7291e.AbstractC7292a f27750b;

    /* renamed from: c */
    final C7526w f27751c;

    /* renamed from: d */
    final List<AbstractC7669h.AbstractC7670a> f27752d;

    /* renamed from: e */
    final List<AbstractC7660e.AbstractC7661a> f27753e;
    @Nullable

    /* renamed from: f */
    final Executor f27754f;

    /* renamed from: g */
    final boolean f27755g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.u$a */
    /* loaded from: classes2.dex */
    public class C7724a implements InvocationHandler {

        /* renamed from: a */
        private final C7715q f27756a = C7715q.m32545f();

        /* renamed from: b */
        private final Object[] f27757b = new Object[0];

        /* renamed from: c */
        final /* synthetic */ Class f27758c;

        C7724a(Class cls) {
            C7723u.this = r1;
            this.f27758c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(Object obj, Method method, @Nullable Object[] objArr) {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f27757b;
            }
            return this.f27756a.mo26331h(method) ? this.f27756a.mo26330g(method, this.f27758c, obj, objArr) : C7723u.this.mo26353c(method).mo26303a(objArr);
        }
    }

    /* renamed from: k.u$b */
    /* loaded from: classes2.dex */
    public static final class C7725b {

        /* renamed from: a */
        private final C7715q f27760a;
        @Nullable

        /* renamed from: b */
        private AbstractC7291e.AbstractC7292a f27761b;
        @Nullable

        /* renamed from: c */
        private C7526w f27762c;

        /* renamed from: d */
        private final List<AbstractC7669h.AbstractC7670a> f27763d;

        /* renamed from: e */
        private final List<AbstractC7660e.AbstractC7661a> f27764e;
        @Nullable

        /* renamed from: f */
        private Executor f27765f;

        /* renamed from: g */
        private boolean f27766g;

        public C7725b() {
            this(C7715q.m32545f());
        }

        C7725b(C7715q c7715q) {
            this.f27763d = new ArrayList();
            this.f27764e = new ArrayList();
            this.f27760a = c7715q;
        }

        /* renamed from: a */
        public C7725b mo26361a(AbstractC7660e.AbstractC7661a abstractC7661a) {
            List<AbstractC7660e.AbstractC7661a> list = this.f27764e;
            Objects.requireNonNull(abstractC7661a, "factory == null");
            list.add(abstractC7661a);
            return this;
        }

        /* renamed from: b */
        public C7725b mo26362b(AbstractC7669h.AbstractC7670a abstractC7670a) {
            List<AbstractC7669h.AbstractC7670a> list = this.f27763d;
            Objects.requireNonNull(abstractC7670a, "factory == null");
            list.add(abstractC7670a);
            return this;
        }

        /* renamed from: c */
        public C7725b mo26363c(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return mo26364d(C7526w.m31896h(str));
        }

        /* renamed from: d */
        public C7725b mo26364d(C7526w c7526w) {
            Objects.requireNonNull(c7526w, "baseUrl == null");
            List<String> mo25897m = c7526w.mo25897m();
            if ("".equals(mo25897m.get(mo25897m.size() - 1))) {
                this.f27762c = c7526w;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + c7526w);
        }

        /* renamed from: e */
        public C7723u mo26365e() {
            if (this.f27762c != null) {
                AbstractC7291e.AbstractC7292a abstractC7292a = this.f27761b;
                if (abstractC7292a == null) {
                    abstractC7292a = new C7265a0();
                }
                AbstractC7291e.AbstractC7292a abstractC7292a2 = abstractC7292a;
                Executor executor = this.f27765f;
                if (executor == null) {
                    executor = this.f27760a.mo26327b();
                }
                Executor executor2 = executor;
                ArrayList arrayList = new ArrayList(this.f27764e);
                arrayList.addAll(this.f27760a.mo26326a(executor2));
                ArrayList arrayList2 = new ArrayList(this.f27763d.size() + 1 + this.f27760a.mo26329d());
                arrayList2.add(new C7652c());
                arrayList2.addAll(this.f27763d);
                arrayList2.addAll(this.f27760a.mo26328c());
                return new C7723u(abstractC7292a2, this.f27762c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor2, this.f27766g);
            }
            throw new IllegalStateException("Base URL required.");
        }

        /* renamed from: f */
        public C7725b mo26366f(AbstractC7291e.AbstractC7292a abstractC7292a) {
            Objects.requireNonNull(abstractC7292a, "factory == null");
            this.f27761b = abstractC7292a;
            return this;
        }

        /* renamed from: g */
        public C7725b mo26367g(C7265a0 c7265a0) {
            Objects.requireNonNull(c7265a0, "client == null");
            return mo26366f(c7265a0);
        }
    }

    C7723u(AbstractC7291e.AbstractC7292a abstractC7292a, C7526w c7526w, List<AbstractC7669h.AbstractC7670a> list, List<AbstractC7660e.AbstractC7661a> list2, @Nullable Executor executor, boolean z) {
        this.f27750b = abstractC7292a;
        this.f27751c = c7526w;
        this.f27752d = list;
        this.f27753e = list2;
        this.f27754f = executor;
        this.f27755g = z;
    }

    /* renamed from: j */
    private void m32588j(Class<?> cls) {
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
            if (!this.f27755g) {
                return;
            }
            C7715q m32545f = C7715q.m32545f();
            for (Method method : cls.getDeclaredMethods()) {
                if (!m32545f.mo26331h(method) && !Modifier.isStatic(method.getModifiers())) {
                    mo26353c(method);
                }
            }
            return;
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    /* renamed from: a */
    public AbstractC7660e<?, ?> mo26351a(Type type, Annotation[] annotationArr) {
        return mo26354d(null, type, annotationArr);
    }

    /* renamed from: b */
    public <T> T mo26352b(Class<T> cls) {
        m32588j(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C7724a(cls));
    }

    /* renamed from: c */
    AbstractC7726v<?> mo26353c(Method method) {
        AbstractC7726v<?> abstractC7726v;
        AbstractC7726v<?> abstractC7726v2 = this.f27749a.get(method);
        if (abstractC7726v2 != null) {
            return abstractC7726v2;
        }
        synchronized (this.f27749a) {
            abstractC7726v = this.f27749a.get(method);
            if (abstractC7726v == null) {
                abstractC7726v = AbstractC7726v.m32605b(this, method);
                this.f27749a.put(method, abstractC7726v);
            }
        }
        return abstractC7726v;
    }

    /* renamed from: d */
    public AbstractC7660e<?, ?> mo26354d(@Nullable AbstractC7660e.AbstractC7661a abstractC7661a, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f27753e.indexOf(abstractC7661a) + 1;
        int size = this.f27753e.size();
        for (int i = indexOf; i < size; i++) {
            AbstractC7660e<?, ?> mo26290a = this.f27753e.get(i).mo26290a(type, annotationArr, this);
            if (mo26290a != null) {
                return mo26290a;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (abstractC7661a != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f27753e.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f27753e.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f27753e.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: e */
    public <T> AbstractC7669h<T, AbstractC7286d0> mo26355e(@Nullable AbstractC7669h.AbstractC7670a abstractC7670a, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int indexOf = this.f27752d.indexOf(abstractC7670a) + 1;
        int size = this.f27752d.size();
        for (int i = indexOf; i < size; i++) {
            AbstractC7669h<T, AbstractC7286d0> abstractC7669h = (AbstractC7669h<T, AbstractC7286d0>) this.f27752d.get(i).mo21082c(type, annotationArr, annotationArr2, this);
            if (abstractC7669h != null) {
                return abstractC7669h;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (abstractC7670a != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f27752d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f27752d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f27752d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: f */
    public <T> AbstractC7669h<AbstractC7296f0, T> mo26356f(@Nullable AbstractC7669h.AbstractC7670a abstractC7670a, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f27752d.indexOf(abstractC7670a) + 1;
        int size = this.f27752d.size();
        for (int i = indexOf; i < size; i++) {
            AbstractC7669h<AbstractC7296f0, T> abstractC7669h = (AbstractC7669h<AbstractC7296f0, T>) this.f27752d.get(i).mo21083d(type, annotationArr, this);
            if (abstractC7669h != null) {
                return abstractC7669h;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (abstractC7670a != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f27752d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f27752d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f27752d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: g */
    public <T> AbstractC7669h<T, AbstractC7286d0> mo26357g(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return mo26355e(null, type, annotationArr, annotationArr2);
    }

    /* renamed from: h */
    public <T> AbstractC7669h<AbstractC7296f0, T> mo26358h(Type type, Annotation[] annotationArr) {
        return mo26356f(null, type, annotationArr);
    }

    /* renamed from: i */
    public <T> AbstractC7669h<T, String> mo26359i(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f27752d.size();
        for (int i = 0; i < size; i++) {
            AbstractC7669h<T, String> abstractC7669h = (AbstractC7669h<T, String>) this.f27752d.get(i).mo26296e(type, annotationArr, this);
            if (abstractC7669h != null) {
                return abstractC7669h;
            }
        }
        return C7652c.C7656d.f27586a;
    }
}
