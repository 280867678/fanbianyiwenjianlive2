package p469k;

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
import p446h.AbstractC7313d0;
import p446h.AbstractC7318e;
import p446h.AbstractC7323f0;
import p446h.C7292a0;
import p446h.C7553w;
import p469k.AbstractC7687e;
import p469k.AbstractC7696h;
import p469k.C7679c;

/* renamed from: k.u */
/* loaded from: classes2.dex */
public final class C7750u {

    /* renamed from: a */
    private final Map<Method, AbstractC7753v<?>> f30598a = new ConcurrentHashMap();

    /* renamed from: b */
    final AbstractC7318e.AbstractC7319a f30599b;

    /* renamed from: c */
    final C7553w f30600c;

    /* renamed from: d */
    final List<AbstractC7696h.AbstractC7697a> f30601d;

    /* renamed from: e */
    final List<AbstractC7687e.AbstractC7688a> f30602e;
    @Nullable

    /* renamed from: f */
    final Executor f30603f;

    /* renamed from: g */
    final boolean f30604g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.u$a */
    /* loaded from: classes2.dex */
    public class C7751a implements InvocationHandler {

        /* renamed from: a */
        private final C7742q f30605a = C7742q.m302f();

        /* renamed from: b */
        private final Object[] f30606b = new Object[0];

        /* renamed from: c */
        final /* synthetic */ Class f30607c;

        C7751a(Class cls) {
            C7750u.this = r1;
            this.f30607c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(Object obj, Method method, @Nullable Object[] objArr) {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f30606b;
            }
            return this.f30605a.m301h(method) ? this.f30605a.mo299g(method, this.f30607c, obj, objArr) : C7750u.this.m262c(method).mo247a(objArr);
        }
    }

    /* renamed from: k.u$b */
    /* loaded from: classes2.dex */
    public static final class C7752b {

        /* renamed from: a */
        private final C7742q f30609a;
        @Nullable

        /* renamed from: b */
        private AbstractC7318e.AbstractC7319a f30610b;
        @Nullable

        /* renamed from: c */
        private C7553w f30611c;

        /* renamed from: d */
        private final List<AbstractC7696h.AbstractC7697a> f30612d;

        /* renamed from: e */
        private final List<AbstractC7687e.AbstractC7688a> f30613e;
        @Nullable

        /* renamed from: f */
        private Executor f30614f;

        /* renamed from: g */
        private boolean f30615g;

        public C7752b() {
            this(C7742q.m302f());
        }

        C7752b(C7742q c7742q) {
            this.f30612d = new ArrayList();
            this.f30613e = new ArrayList();
            this.f30609a = c7742q;
        }

        /* renamed from: a */
        public C7752b m254a(AbstractC7687e.AbstractC7688a abstractC7688a) {
            List<AbstractC7687e.AbstractC7688a> list = this.f30613e;
            Objects.requireNonNull(abstractC7688a, "factory == null");
            list.add(abstractC7688a);
            return this;
        }

        /* renamed from: b */
        public C7752b m253b(AbstractC7696h.AbstractC7697a abstractC7697a) {
            List<AbstractC7696h.AbstractC7697a> list = this.f30612d;
            Objects.requireNonNull(abstractC7697a, "factory == null");
            list.add(abstractC7697a);
            return this;
        }

        /* renamed from: c */
        public C7752b m252c(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return m251d(C7553w.m771h(str));
        }

        /* renamed from: d */
        public C7752b m251d(C7553w c7553w) {
            Objects.requireNonNull(c7553w, "baseUrl == null");
            List<String> m766m = c7553w.m766m();
            if ("".equals(m766m.get(m766m.size() - 1))) {
                this.f30611c = c7553w;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + c7553w);
        }

        /* renamed from: e */
        public C7750u m250e() {
            if (this.f30611c != null) {
                AbstractC7318e.AbstractC7319a abstractC7319a = this.f30610b;
                if (abstractC7319a == null) {
                    abstractC7319a = new C7292a0();
                }
                AbstractC7318e.AbstractC7319a abstractC7319a2 = abstractC7319a;
                Executor executor = this.f30614f;
                if (executor == null) {
                    executor = this.f30609a.mo300b();
                }
                Executor executor2 = executor;
                ArrayList arrayList = new ArrayList(this.f30613e);
                arrayList.addAll(this.f30609a.m306a(executor2));
                ArrayList arrayList2 = new ArrayList(this.f30612d.size() + 1 + this.f30609a.m304d());
                arrayList2.add(new C7679c());
                arrayList2.addAll(this.f30612d);
                arrayList2.addAll(this.f30609a.m305c());
                return new C7750u(abstractC7319a2, this.f30611c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor2, this.f30615g);
            }
            throw new IllegalStateException("Base URL required.");
        }

        /* renamed from: f */
        public C7752b m249f(AbstractC7318e.AbstractC7319a abstractC7319a) {
            Objects.requireNonNull(abstractC7319a, "factory == null");
            this.f30610b = abstractC7319a;
            return this;
        }

        /* renamed from: g */
        public C7752b m248g(C7292a0 c7292a0) {
            Objects.requireNonNull(c7292a0, "client == null");
            return m249f(c7292a0);
        }
    }

    C7750u(AbstractC7318e.AbstractC7319a abstractC7319a, C7553w c7553w, List<AbstractC7696h.AbstractC7697a> list, List<AbstractC7687e.AbstractC7688a> list2, @Nullable Executor executor, boolean z) {
        this.f30599b = abstractC7319a;
        this.f30600c = c7553w;
        this.f30601d = list;
        this.f30602e = list2;
        this.f30603f = executor;
        this.f30604g = z;
    }

    /* renamed from: j */
    private void m255j(Class<?> cls) {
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
            if (!this.f30604g) {
                return;
            }
            C7742q m302f = C7742q.m302f();
            for (Method method : cls.getDeclaredMethods()) {
                if (!m302f.m301h(method) && !Modifier.isStatic(method.getModifiers())) {
                    m262c(method);
                }
            }
            return;
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    /* renamed from: a */
    public AbstractC7687e<?, ?> m264a(Type type, Annotation[] annotationArr) {
        return m261d(null, type, annotationArr);
    }

    /* renamed from: b */
    public <T> T m263b(Class<T> cls) {
        m255j(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C7751a(cls));
    }

    /* renamed from: c */
    AbstractC7753v<?> m262c(Method method) {
        AbstractC7753v<?> abstractC7753v;
        AbstractC7753v<?> abstractC7753v2 = this.f30598a.get(method);
        if (abstractC7753v2 != null) {
            return abstractC7753v2;
        }
        synchronized (this.f30598a) {
            abstractC7753v = this.f30598a.get(method);
            if (abstractC7753v == null) {
                abstractC7753v = AbstractC7753v.m246b(this, method);
                this.f30598a.put(method, abstractC7753v);
            }
        }
        return abstractC7753v;
    }

    /* renamed from: d */
    public AbstractC7687e<?, ?> m261d(@Nullable AbstractC7687e.AbstractC7688a abstractC7688a, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f30602e.indexOf(abstractC7688a) + 1;
        int size = this.f30602e.size();
        for (int i = indexOf; i < size; i++) {
            AbstractC7687e<?, ?> mo210a = this.f30602e.get(i).mo210a(type, annotationArr, this);
            if (mo210a != null) {
                return mo210a;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (abstractC7688a != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f30602e.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f30602e.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f30602e.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: e */
    public <T> AbstractC7696h<T, AbstractC7313d0> m260e(@Nullable AbstractC7696h.AbstractC7697a abstractC7697a, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int indexOf = this.f30601d.indexOf(abstractC7697a) + 1;
        int size = this.f30601d.size();
        for (int i = indexOf; i < size; i++) {
            AbstractC7696h<T, AbstractC7313d0> abstractC7696h = (AbstractC7696h<T, AbstractC7313d0>) this.f30601d.get(i).mo357c(type, annotationArr, annotationArr2, this);
            if (abstractC7696h != null) {
                return abstractC7696h;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (abstractC7697a != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f30601d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f30601d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f30601d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: f */
    public <T> AbstractC7696h<AbstractC7323f0, T> m259f(@Nullable AbstractC7696h.AbstractC7697a abstractC7697a, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f30601d.indexOf(abstractC7697a) + 1;
        int size = this.f30601d.size();
        for (int i = indexOf; i < size; i++) {
            AbstractC7696h<AbstractC7323f0, T> abstractC7696h = (AbstractC7696h<AbstractC7323f0, T>) this.f30601d.get(i).mo319d(type, annotationArr, this);
            if (abstractC7696h != null) {
                return abstractC7696h;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (abstractC7697a != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f30601d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f30601d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f30601d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: g */
    public <T> AbstractC7696h<T, AbstractC7313d0> m258g(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return m260e(null, type, annotationArr, annotationArr2);
    }

    /* renamed from: h */
    public <T> AbstractC7696h<AbstractC7323f0, T> m257h(Type type, Annotation[] annotationArr) {
        return m259f(null, type, annotationArr);
    }

    /* renamed from: i */
    public <T> AbstractC7696h<T, String> m256i(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f30601d.size();
        for (int i = 0; i < size; i++) {
            AbstractC7696h<T, String> abstractC7696h = (AbstractC7696h<T, String>) this.f30601d.get(i).m356e(type, annotationArr, this);
            if (abstractC7696h != null) {
                return abstractC7696h;
            }
        }
        return C7679c.C7683d.f30435a;
    }
}
