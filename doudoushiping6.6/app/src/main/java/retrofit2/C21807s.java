package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19979ae;
import okhttp3.AbstractC19999e;
import okhttp3.C20156v;
import okhttp3.C20164z;
import retrofit2.AbstractC21753d;
import retrofit2.AbstractC21763g;
import retrofit2.C21720b;

/* renamed from: retrofit2.s */
/* loaded from: classes3.dex */
public final class C21807s {

    /* renamed from: a */
    final AbstractC19999e.AbstractC20000a f67563a;

    /* renamed from: b */
    final C20156v f67564b;

    /* renamed from: c */
    final List<AbstractC21763g.AbstractC21764a> f67565c;

    /* renamed from: d */
    final List<AbstractC21753d.AbstractC21754a> f67566d;
    @Nullable

    /* renamed from: e */
    final Executor f67567e;

    /* renamed from: f */
    final boolean f67568f;

    /* renamed from: g */
    private final Map<Method, AbstractC21810t<?>> f67569g = new ConcurrentHashMap();

    C21807s(AbstractC19999e.AbstractC20000a aVar, C20156v vVar, List<AbstractC21763g.AbstractC21764a> list, List<AbstractC21753d.AbstractC21754a> list2, @Nullable Executor executor, boolean z) {
        this.f67563a = aVar;
        this.f67564b = vVar;
        this.f67565c = list;
        this.f67566d = list2;
        this.f67567e = executor;
        this.f67568f = z;
    }

    /* renamed from: a */
    public <T> T m285a(final Class<T> cls) {
        C21811u.m256a((Class) cls);
        if (this.f67568f) {
            m277b(cls);
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: retrofit2.s.1

            /* renamed from: c */
            private final C21798o f67572c = C21798o.m331a();

            /* renamed from: d */
            private final Object[] f67573d = new Object[0];

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, @Nullable Object[] objArr) throws Throwable {
                if (method.getDeclaringClass() == Object.class) {
                    return method.invoke(this, objArr);
                }
                if (this.f67572c.mo328a(method)) {
                    return this.f67572c.mo327a(method, cls, obj, objArr);
                }
                AbstractC21810t<?> a = C21807s.this.m284a(method);
                if (objArr == null) {
                    objArr = this.f67573d;
                }
                return a.mo258a(objArr);
            }
        });
    }

    /* renamed from: b */
    private void m277b(Class<?> cls) {
        Method[] declaredMethods;
        C21798o a = C21798o.m331a();
        for (Method method : cls.getDeclaredMethods()) {
            if (!a.mo328a(method)) {
                m284a(method);
            }
        }
    }

    /* renamed from: a */
    AbstractC21810t<?> m284a(Method method) {
        AbstractC21810t<?> tVar;
        AbstractC21810t<?> tVar2 = this.f67569g.get(method);
        if (tVar2 != null) {
            return tVar2;
        }
        synchronized (this.f67569g) {
            tVar = this.f67569g.get(method);
            if (tVar == null) {
                tVar = AbstractC21810t.m259a(this, method);
                this.f67569g.put(method, tVar);
            }
        }
        return tVar;
    }

    /* renamed from: a */
    public AbstractC19999e.AbstractC20000a m286a() {
        return this.f67563a;
    }

    /* renamed from: b */
    public C20156v m278b() {
        return this.f67564b;
    }

    /* renamed from: c */
    public List<AbstractC21753d.AbstractC21754a> m275c() {
        return this.f67566d;
    }

    /* renamed from: a */
    public AbstractC21753d<?, ?> m283a(Type type, Annotation[] annotationArr) {
        return m281a((AbstractC21753d.AbstractC21754a) null, type, annotationArr);
    }

    /* renamed from: a */
    public AbstractC21753d<?, ?> m281a(@Nullable AbstractC21753d.AbstractC21754a aVar, Type type, Annotation[] annotationArr) {
        C21811u.m255a(type, "returnType == null");
        C21811u.m255a(annotationArr, "annotations == null");
        int indexOf = this.f67566d.indexOf(aVar) + 1;
        int size = this.f67566d.size();
        for (int i = indexOf; i < size; i++) {
            AbstractC21753d<?, ?> a = this.f67566d.get(i).mo369a(type, annotationArr, this);
            if (a != null) {
                return a;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f67566d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f67566d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f67566d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: d */
    public List<AbstractC21763g.AbstractC21764a> m273d() {
        return this.f67565c;
    }

    /* renamed from: a */
    public <T> AbstractC21763g<T, AbstractC19973ac> m282a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return m279a(null, type, annotationArr, annotationArr2);
    }

    /* renamed from: a */
    public <T> AbstractC21763g<T, AbstractC19973ac> m279a(@Nullable AbstractC21763g.AbstractC21764a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        C21811u.m255a(type, "type == null");
        C21811u.m255a(annotationArr, "parameterAnnotations == null");
        C21811u.m255a(annotationArr2, "methodAnnotations == null");
        int indexOf = this.f67565c.indexOf(aVar) + 1;
        int size = this.f67565c.size();
        for (int i = indexOf; i < size; i++) {
            AbstractC21763g<T, AbstractC19973ac> gVar = (AbstractC21763g<T, AbstractC19973ac>) this.f67565c.get(i).requestBodyConverter(type, annotationArr, annotationArr2, this);
            if (gVar != null) {
                return gVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f67565c.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f67565c.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f67565c.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: b */
    public <T> AbstractC21763g<AbstractC19979ae, T> m276b(Type type, Annotation[] annotationArr) {
        return m280a((AbstractC21763g.AbstractC21764a) null, type, annotationArr);
    }

    /* renamed from: a */
    public <T> AbstractC21763g<AbstractC19979ae, T> m280a(@Nullable AbstractC21763g.AbstractC21764a aVar, Type type, Annotation[] annotationArr) {
        C21811u.m255a(type, "type == null");
        C21811u.m255a(annotationArr, "annotations == null");
        int indexOf = this.f67565c.indexOf(aVar) + 1;
        int size = this.f67565c.size();
        for (int i = indexOf; i < size; i++) {
            AbstractC21763g<AbstractC19979ae, T> gVar = (AbstractC21763g<AbstractC19979ae, T>) this.f67565c.get(i).responseBodyConverter(type, annotationArr, this);
            if (gVar != null) {
                return gVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.f67565c.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f67565c.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f67565c.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: c */
    public <T> AbstractC21763g<T, String> m274c(Type type, Annotation[] annotationArr) {
        C21811u.m255a(type, "type == null");
        C21811u.m255a(annotationArr, "annotations == null");
        int size = this.f67565c.size();
        for (int i = 0; i < size; i++) {
            AbstractC21763g<T, String> gVar = (AbstractC21763g<T, String>) this.f67565c.get(i).stringConverter(type, annotationArr, this);
            if (gVar != null) {
                return gVar;
            }
        }
        return C21720b.C21724d.f67431a;
    }

    @Nullable
    /* renamed from: e */
    public Executor m272e() {
        return this.f67567e;
    }

    /* renamed from: f */
    public C21809a m271f() {
        return new C21809a(this);
    }

    /* renamed from: retrofit2.s$a */
    /* loaded from: classes3.dex */
    public static final class C21809a {

        /* renamed from: a */
        private final C21798o f67574a;
        @Nullable

        /* renamed from: b */
        private AbstractC19999e.AbstractC20000a f67575b;
        @Nullable

        /* renamed from: c */
        private C20156v f67576c;

        /* renamed from: d */
        private final List<AbstractC21763g.AbstractC21764a> f67577d;

        /* renamed from: e */
        private final List<AbstractC21753d.AbstractC21754a> f67578e;
        @Nullable

        /* renamed from: f */
        private Executor f67579f;

        /* renamed from: g */
        private boolean f67580g;

        C21809a(C21798o oVar) {
            this.f67577d = new ArrayList();
            this.f67578e = new ArrayList();
            this.f67574a = oVar;
        }

        public C21809a() {
            this(C21798o.m331a());
        }

        C21809a(C21807s sVar) {
            this.f67577d = new ArrayList();
            this.f67578e = new ArrayList();
            this.f67574a = C21798o.m331a();
            this.f67575b = sVar.f67563a;
            this.f67576c = sVar.f67564b;
            int size = sVar.f67565c.size() - this.f67574a.mo323e();
            for (int i = 1; i < size; i++) {
                this.f67577d.add(sVar.f67565c.get(i));
            }
            int size2 = sVar.f67566d.size() - this.f67574a.mo325c();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f67578e.add(sVar.f67566d.get(i2));
            }
            this.f67579f = sVar.f67567e;
            this.f67580g = sVar.f67568f;
        }

        /* renamed from: a */
        public C21809a m265a(C20164z zVar) {
            return m267a((AbstractC19999e.AbstractC20000a) C21811u.m255a(zVar, "client == null"));
        }

        /* renamed from: a */
        public C21809a m267a(AbstractC19999e.AbstractC20000a aVar) {
            this.f67575b = (AbstractC19999e.AbstractC20000a) C21811u.m255a(aVar, "factory == null");
            return this;
        }

        /* renamed from: a */
        public C21809a m269a(String str) {
            C21811u.m255a(str, "baseUrl == null");
            return m266a(C20156v.m7693h(str));
        }

        /* renamed from: a */
        public C21809a m266a(C20156v vVar) {
            C21811u.m255a(vVar, "baseUrl == null");
            List<String> n = vVar.m7687n();
            if ("".equals(n.get(n.size() - 1))) {
                this.f67576c = vVar;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + vVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public C21809a m263a(AbstractC21763g.AbstractC21764a aVar) {
            this.f67577d.add(C21811u.m255a(aVar, "factory == null"));
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public C21809a m264a(AbstractC21753d.AbstractC21754a aVar) {
            this.f67578e.add(C21811u.m255a(aVar, "factory == null"));
            return this;
        }

        /* renamed from: a */
        public C21809a m268a(Executor executor) {
            this.f67579f = (Executor) C21811u.m255a(executor, "executor == null");
            return this;
        }

        /* renamed from: a */
        public List<AbstractC21753d.AbstractC21754a> m270a() {
            return this.f67578e;
        }

        /* renamed from: b */
        public List<AbstractC21763g.AbstractC21764a> m261b() {
            return this.f67577d;
        }

        /* renamed from: a */
        public C21809a m262a(boolean z) {
            this.f67580g = z;
            return this;
        }

        /* renamed from: c */
        public C21807s m260c() {
            if (this.f67576c != null) {
                AbstractC19999e.AbstractC20000a aVar = this.f67575b;
                if (aVar == null) {
                    aVar = new C20164z();
                }
                AbstractC19999e.AbstractC20000a aVar2 = aVar;
                Executor executor = this.f67579f;
                if (executor == null) {
                    executor = this.f67574a.mo329b();
                }
                Executor executor2 = executor;
                ArrayList arrayList = new ArrayList(this.f67578e);
                arrayList.addAll(this.f67574a.mo326a(executor2));
                ArrayList arrayList2 = new ArrayList(this.f67577d.size() + 1 + this.f67574a.mo323e());
                arrayList2.add(new C21720b());
                arrayList2.addAll(this.f67577d);
                arrayList2.addAll(this.f67574a.mo324d());
                return new C21807s(aVar2, this.f67576c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor2, this.f67580g);
            }
            throw new IllegalStateException("Base URL required.");
        }
    }
}
