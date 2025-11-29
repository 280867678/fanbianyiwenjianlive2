package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.c50;
import com.google.android.exoplayer2.util.ma0;
import com.google.android.exoplayer2.util.oa0;
import com.google.android.exoplayer2.util.ra0;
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

/* loaded from: classes6.dex */
public final class eb0 {
    public final Map<Method, fb0<?>> OooO00o = new ConcurrentHashMap();
    public final c50.OooO00o OooO0O0;
    public final s50 OooO0OO;
    public final List<ra0.OooO00o> OooO0Oo;
    public final boolean OooO0o;
    public final List<oa0.OooO00o> OooO0o0;

    /* loaded from: classes6.dex */
    public class OooO00o implements InvocationHandler {
        public final ab0 OooO00o = ab0.OooO0o();
        public final Object[] OooO0O0 = new Object[0];
        public final /* synthetic */ Class OooO0OO;

        public OooO00o(Class cls) {
            this.OooO0OO = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(Object obj, Method method, @Nullable Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.OooO0O0;
            }
            if (this.OooO00o.OooO0oo(method)) {
                return this.OooO00o.OooO0oO(method, this.OooO0OO, obj, objArr);
            }
            return eb0.this.OooO0OO(method).OooO00o(objArr);
        }
    }

    public eb0(c50.OooO00o oooO00o, s50 s50Var, List<ra0.OooO00o> list, List<oa0.OooO00o> list2, @Nullable Executor executor, boolean z) {
        this.OooO0O0 = oooO00o;
        this.OooO0OO = s50Var;
        this.OooO0Oo = list;
        this.OooO0o0 = list2;
        this.OooO0o = z;
    }

    public <T> ra0<T, String> OooO(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.OooO0Oo.size();
        for (int i = 0; i < size; i++) {
            ra0<T, String> ra0Var = (ra0<T, String>) this.OooO0Oo.get(i).OooO0o0(type, annotationArr, this);
            if (ra0Var != null) {
                return ra0Var;
            }
        }
        return ma0.OooO0o.OooO00o;
    }

    public oa0<?, ?> OooO00o(Type type, Annotation[] annotationArr) {
        return OooO0Oo(null, type, annotationArr);
    }

    public <T> T OooO0O0(Class<T> cls) {
        OooOO0(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new OooO00o(cls));
    }

    public fb0<?> OooO0OO(Method method) {
        fb0<?> fb0Var;
        fb0<?> fb0Var2 = this.OooO00o.get(method);
        if (fb0Var2 != null) {
            return fb0Var2;
        }
        synchronized (this.OooO00o) {
            fb0Var = this.OooO00o.get(method);
            if (fb0Var == null) {
                fb0Var = fb0.OooO0O0(this, method);
                this.OooO00o.put(method, fb0Var);
            }
        }
        return fb0Var;
    }

    public oa0<?, ?> OooO0Oo(@Nullable oa0.OooO00o oooO00o, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.OooO0o0.indexOf(oooO00o) + 1;
        int size = this.OooO0o0.size();
        for (int i = indexOf; i < size; i++) {
            oa0<?, ?> OooO00o2 = this.OooO0o0.get(i).OooO00o(type, annotationArr, this);
            if (OooO00o2 != null) {
                return OooO00o2;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (oooO00o != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.OooO0o0.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.OooO0o0.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.OooO0o0.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> ra0<c60, T> OooO0o(@Nullable ra0.OooO00o oooO00o, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.OooO0Oo.indexOf(oooO00o) + 1;
        int size = this.OooO0Oo.size();
        for (int i = indexOf; i < size; i++) {
            ra0<c60, T> ra0Var = (ra0<c60, T>) this.OooO0Oo.get(i).OooO0Oo(type, annotationArr, this);
            if (ra0Var != null) {
                return ra0Var;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (oooO00o != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.OooO0Oo.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.OooO0Oo.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.OooO0Oo.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> ra0<T, a60> OooO0o0(@Nullable ra0.OooO00o oooO00o, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int indexOf = this.OooO0Oo.indexOf(oooO00o) + 1;
        int size = this.OooO0Oo.size();
        for (int i = indexOf; i < size; i++) {
            ra0<T, a60> ra0Var = (ra0<T, a60>) this.OooO0Oo.get(i).OooO0OO(type, annotationArr, annotationArr2, this);
            if (ra0Var != null) {
                return ra0Var;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (oooO00o != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.OooO0Oo.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.OooO0Oo.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.OooO0Oo.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> ra0<T, a60> OooO0oO(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return OooO0o0(null, type, annotationArr, annotationArr2);
    }

    public <T> ra0<c60, T> OooO0oo(Type type, Annotation[] annotationArr) {
        return OooO0o(null, type, annotationArr);
    }

    public final void OooOO0(Class<?> cls) {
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
            if (this.OooO0o) {
                ab0 OooO0o = ab0.OooO0o();
                for (Method method : cls.getDeclaredMethods()) {
                    if (!OooO0o.OooO0oo(method) && !Modifier.isStatic(method.getModifiers())) {
                        OooO0OO(method);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0 {
        public final ab0 OooO00o;
        @Nullable
        public c50.OooO00o OooO0O0;
        @Nullable
        public s50 OooO0OO;
        public final List<ra0.OooO00o> OooO0Oo;
        @Nullable
        public Executor OooO0o;
        public final List<oa0.OooO00o> OooO0o0;
        public boolean OooO0oO;

        public OooO0O0(ab0 ab0Var) {
            this.OooO0Oo = new ArrayList();
            this.OooO0o0 = new ArrayList();
            this.OooO00o = ab0Var;
        }

        public OooO0O0 OooO00o(ra0.OooO00o oooO00o) {
            this.OooO0Oo.add((ra0.OooO00o) Objects.requireNonNull(oooO00o, "factory == null"));
            return this;
        }

        public OooO0O0 OooO0O0(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            OooO0OO(s50.OooOO0o(str));
            return this;
        }

        public OooO0O0 OooO0OO(s50 s50Var) {
            Objects.requireNonNull(s50Var, "baseUrl == null");
            List<String> OooOOo = s50Var.OooOOo();
            if ("".equals(OooOOo.get(OooOOo.size() - 1))) {
                this.OooO0OO = s50Var;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + s50Var);
        }

        public eb0 OooO0Oo() {
            if (this.OooO0OO != null) {
                c50.OooO00o oooO00o = this.OooO0O0;
                if (oooO00o == null) {
                    oooO00o = new w50();
                }
                c50.OooO00o oooO00o2 = oooO00o;
                Executor executor = this.OooO0o;
                if (executor == null) {
                    executor = this.OooO00o.OooO0O0();
                }
                Executor executor2 = executor;
                ArrayList arrayList = new ArrayList(this.OooO0o0);
                arrayList.addAll(this.OooO00o.OooO00o(executor2));
                ArrayList arrayList2 = new ArrayList(this.OooO0Oo.size() + 1 + this.OooO00o.OooO0Oo());
                arrayList2.add(new ma0());
                arrayList2.addAll(this.OooO0Oo);
                arrayList2.addAll(this.OooO00o.OooO0OO());
                return new eb0(oooO00o2, this.OooO0OO, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor2, this.OooO0oO);
            }
            throw new IllegalStateException("Base URL required.");
        }

        public OooO0O0 OooO0o(w50 w50Var) {
            OooO0o0((c50.OooO00o) Objects.requireNonNull(w50Var, "client == null"));
            return this;
        }

        public OooO0O0 OooO0o0(c50.OooO00o oooO00o) {
            this.OooO0O0 = (c50.OooO00o) Objects.requireNonNull(oooO00o, "factory == null");
            return this;
        }

        public OooO0O0() {
            this(ab0.OooO0o());
        }
    }
}
