package p475k;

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
import p451h.AbstractC7656d0;
import p451h.AbstractC7661e;
import p451h.AbstractC7666f0;
import p451h.C7635a0;
import p451h.C7917w;
import p475k.AbstractC8053e;
import p475k.AbstractC8062h;
import p475k.C8045c;

/* renamed from: k.u */
/* loaded from: classes2.dex */
public final class C8116u {

    /* renamed from: a */
    private final Map<Method, AbstractC8119v<?>> f31470a = new ConcurrentHashMap();

    /* renamed from: b */
    final AbstractC7661e.AbstractC7662a f31471b;

    /* renamed from: c */
    final C7917w f31472c;

    /* renamed from: d */
    final List<AbstractC8062h.AbstractC8063a> f31473d;

    /* renamed from: e */
    final List<AbstractC8053e.AbstractC8054a> f31474e;
    @Nullable

    /* renamed from: f */
    final Executor f31475f;

    /* renamed from: g */
    final boolean f31476g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.u$a */
    /* loaded from: classes2.dex */
    public class C8117a implements InvocationHandler {

        /* renamed from: a */
        private final C8108q f31477a = C8108q.m334f();

        /* renamed from: b */
        private final Object[] f31478b = new Object[0];

        /* renamed from: c */
        final /* synthetic */ Class f31479c;

        C8117a(Class cls) {
            C8116u.this = r1;
            this.f31479c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(Object obj, Method method, @Nullable Object[] objArr) {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f31478b;
            }
            return this.f31477a.m333h(method) ? this.f31477a.mo331g(method, this.f31479c, obj, objArr) : C8116u.this.m294c(method).mo279a(objArr);
        }
    }

    /* renamed from: k.u$b */
    /* loaded from: classes2.dex */
    public static final class C8118b {

        /* renamed from: a */
        private final C8108q f31481a;
        @Nullable

        /* renamed from: b */
        private AbstractC7661e.AbstractC7662a f31482b;
        @Nullable

        /* renamed from: c */
        private C7917w f31483c;

        /* renamed from: d */
        private final List<AbstractC8062h.AbstractC8063a> f31484d;

        /* renamed from: e */
        private final List<AbstractC8053e.AbstractC8054a> f31485e;
        @Nullable

        /* renamed from: f */
        private Executor f31486f;

        /* renamed from: g */
        private boolean f31487g;

        public C8118b() {
            this(C8108q.m334f());
        }

        C8118b(C8108q c8108q) {
            this.f31484d = new ArrayList();
            this.f31485e = new ArrayList();
            this.f31481a = c8108q;
        }

        /* renamed from: a */
        public C8118b m286a(AbstractC8053e.AbstractC8054a abstractC8054a) {
            List<AbstractC8053e.AbstractC8054a> list = this.f31485e;
            Objects.requireNonNull(abstractC8054a, "factory == null");
            list.add(abstractC8054a);
            return this;
        }

        /* renamed from: b */
        public C8118b m285b(AbstractC8062h.AbstractC8063a abstractC8063a) {
            List<AbstractC8062h.AbstractC8063a> list = this.f31484d;
            Objects.requireNonNull(abstractC8063a, "factory == null");
            list.add(abstractC8063a);
            return this;
        }

        /* renamed from: c */
        public C8118b m284c(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return m283d(C7917w.m819h(str));
        }

        /* renamed from: d */
        public C8118b m283d(C7917w c7917w) {
            Objects.requireNonNull(c7917w, "baseUrl == null");
            List<String> m814m = c7917w.m814m();
            if ("".equals(m814m.get(m814m.size() - 1))) {
                this.f31483c = c7917w;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + c7917w);
        }

        /* renamed from: e */
        public C8116u m282e() {
            if (this.f31483c != null) {
                AbstractC7661e.AbstractC7662a abstractC7662a = this.f31482b;
                if (abstractC7662a == null) {
                    abstractC7662a = new C7635a0();
                }
                AbstractC7661e.AbstractC7662a abstractC7662a2 = abstractC7662a;
                Executor executor = this.f31486f;
                if (executor == null) {
                    executor = this.f31481a.mo332b();
                }
                Executor executor2 = executor;
                ArrayList arrayList = new ArrayList(this.f31485e);
                arrayList.addAll(this.f31481a.m338a(executor2));
                ArrayList arrayList2 = new ArrayList(this.f31484d.size() + 1 + this.f31481a.m336d());
                arrayList2.add(new C8045c());
                arrayList2.addAll(this.f31484d);
                arrayList2.addAll(this.f31481a.m337c());
                return new C8116u(abstractC7662a2, this.f31483c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor2, this.f31487g);
            }
            throw new IllegalStateException("Base URL required.");
        }

        /* renamed from: f */
        public C8118b m281f(AbstractC7661e.AbstractC7662a abstractC7662a) {
            Objects.requireNonNull(abstractC7662a, "factory == null");
            this.f31482b = abstractC7662a;
            return this;
        }

        /* renamed from: g */
        public C8118b m280g(C7635a0 c7635a0) {
            Objects.requireNonNull(c7635a0, "client == null");
            return m281f(c7635a0);
        }
    }

    C8116u(AbstractC7661e.AbstractC7662a abstractC7662a, C7917w c7917w, List<AbstractC8062h.AbstractC8063a> list, List<AbstractC8053e.AbstractC8054a> list2, @Nullable Executor executor, boolean z) {
        this.f31471b = abstractC7662a;
        this.f31472c = c7917w;
        this.f31473d = list;
        this.f31474e = list2;
        this.f31475f = executor;
        this.f31476g = z;
    }

    /* renamed from: j */
    private void m287j(Class<?> cls) {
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
            if (!this.f31476g) {
                return;
            }
            C8108q m334f = C8108q.m334f();
            for (Method method : cls.getDeclaredMethods()) {
                if (!m334f.m333h(method) && !Modifier.isStatic(method.getModifiers())) {
                    m294c(method);
                }
            }
            return;
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    /* renamed from: a */
    public AbstractC8053e<?, ?> m296a(Type type, Annotation[] annotationArr) {
        return m293d(null, type, annotationArr);
    }

    /* renamed from: b */
    public <T> T m295b(Class<T> cls) {
        m287j(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C8117a(cls));
    }

    /* renamed from: c */
    AbstractC8119v<?> m294c(Method method) {
        AbstractC8119v<?> abstractC8119v;
        AbstractC8119v<?> abstractC8119v2 = this.f31470a.get(method);
        if (abstractC8119v2 != null) {
            return abstractC8119v2;
        }
        synchronized (this.f31470a) {
            abstractC8119v = this.f31470a.get(method);
            if (abstractC8119v == null) {
                abstractC8119v = AbstractC8119v.m278b(this, method);
                this.f31470a.put(method, abstractC8119v);
            }
        }
        return abstractC8119v;
    }

    /* renamed from: d */
    public AbstractC8053e<?, ?> m293d(@Nullable AbstractC8053e.AbstractC8054a abstractC8054a, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f31474e.indexOf(abstractC8054a) + 1;
        int size = this.f31474e.size();
        for (int i = indexOf; i < size; i++) {
            AbstractC8053e<?, ?> mo242a = this.f31474e.get(i).mo242a(type, annotationArr, this);
            if (mo242a != null) {
                return mo242a;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (abstractC8054a != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f31474e.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f31474e.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f31474e.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: e */
    public <T> AbstractC8062h<T, AbstractC7656d0> m292e(@Nullable AbstractC8062h.AbstractC8063a abstractC8063a, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int indexOf = this.f31473d.indexOf(abstractC8063a) + 1;
        int size = this.f31473d.size();
        for (int i = indexOf; i < size; i++) {
            AbstractC8062h<T, AbstractC7656d0> abstractC8062h = (AbstractC8062h<T, AbstractC7656d0>) this.f31473d.get(i).mo389c(type, annotationArr, annotationArr2, this);
            if (abstractC8062h != null) {
                return abstractC8062h;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (abstractC8063a != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f31473d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f31473d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f31473d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: f */
    public <T> AbstractC8062h<AbstractC7666f0, T> m291f(@Nullable AbstractC8062h.AbstractC8063a abstractC8063a, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f31473d.indexOf(abstractC8063a) + 1;
        int size = this.f31473d.size();
        for (int i = indexOf; i < size; i++) {
            AbstractC8062h<AbstractC7666f0, T> abstractC8062h = (AbstractC8062h<AbstractC7666f0, T>) this.f31473d.get(i).mo351d(type, annotationArr, this);
            if (abstractC8062h != null) {
                return abstractC8062h;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (abstractC8063a != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f31473d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f31473d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f31473d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: g */
    public <T> AbstractC8062h<T, AbstractC7656d0> m290g(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return m292e(null, type, annotationArr, annotationArr2);
    }

    /* renamed from: h */
    public <T> AbstractC8062h<AbstractC7666f0, T> m289h(Type type, Annotation[] annotationArr) {
        return m291f(null, type, annotationArr);
    }

    /* renamed from: i */
    public <T> AbstractC8062h<T, String> m288i(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f31473d.size();
        for (int i = 0; i < size; i++) {
            AbstractC8062h<T, String> abstractC8062h = (AbstractC8062h<T, String>) this.f31473d.get(i).m388e(type, annotationArr, this);
            if (abstractC8062h != null) {
                return abstractC8062h;
            }
        }
        return C8045c.C8049d.f31307a;
    }
}
