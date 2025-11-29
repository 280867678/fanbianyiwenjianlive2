package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.annotation.C4861i;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.util.g */
/* loaded from: classes3.dex */
public final class C5105g {

    /* renamed from: a */
    private static final Class<?> f15057a = Object.class;

    /* renamed from: b */
    private static final Annotation[] f15058b = new Annotation[0];

    /* renamed from: c */
    private static final C5106a[] f15059c = new C5106a[0];

    /* renamed from: d */
    private static final Iterator<?> f15060d = Collections.emptyIterator();

    /* renamed from: a */
    public static <T> T m52794a(T t, T t2) {
        return t == null ? t2 : t;
    }

    /* renamed from: a */
    public static String m52792a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public static <T> Iterator<T> m52812a() {
        return (Iterator<T>) f15060d;
    }

    /* renamed from: a */
    public static List<JavaType> m52806a(JavaType javaType, Class<?> cls, boolean z) {
        if (javaType == null || javaType.hasRawClass(cls) || javaType.hasRawClass(Object.class)) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(8);
        m52807a(javaType, cls, arrayList, z);
        return arrayList;
    }

    /* renamed from: a */
    public static List<Class<?>> m52800a(Class<?> cls, Class<?> cls2, boolean z) {
        if (cls == null || cls == cls2 || cls == Object.class) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(8);
        m52802a(cls, cls2, arrayList, z);
        return arrayList;
    }

    /* renamed from: b */
    public static List<Class<?>> m52782b(Class<?> cls, Class<?> cls2, boolean z) {
        LinkedList linkedList = new LinkedList();
        if (cls != null && cls != cls2) {
            if (z) {
                linkedList.add(cls);
            }
            while (true) {
                cls = cls.getSuperclass();
                if (cls == null || cls == cls2) {
                    break;
                }
                linkedList.add(cls);
            }
        }
        return linkedList;
    }

    @Deprecated
    /* renamed from: a */
    public static List<Class<?>> m52803a(Class<?> cls, Class<?> cls2) {
        return m52801a(cls, cls2, new ArrayList(8));
    }

    @Deprecated
    /* renamed from: a */
    public static List<Class<?>> m52801a(Class<?> cls, Class<?> cls2, List<Class<?>> list) {
        m52802a(cls, cls2, (Collection<Class<?>>) list, false);
        return list;
    }

    /* renamed from: a */
    private static void m52807a(JavaType javaType, Class<?> cls, Collection<JavaType> collection, boolean z) {
        Class<?> rawClass;
        if (!(javaType == null || (rawClass = javaType.getRawClass()) == cls || rawClass == Object.class)) {
            if (z) {
                if (!collection.contains(javaType)) {
                    collection.add(javaType);
                } else {
                    return;
                }
            }
            for (JavaType javaType2 : javaType.getInterfaces()) {
                m52807a(javaType2, cls, collection, true);
            }
            m52807a(javaType.getSuperClass(), cls, collection, true);
        }
    }

    /* renamed from: a */
    private static void m52802a(Class<?> cls, Class<?> cls2, Collection<Class<?>> collection, boolean z) {
        if (!(cls == cls2 || cls == null || cls == Object.class)) {
            if (z) {
                if (!collection.contains(cls)) {
                    collection.add(cls);
                } else {
                    return;
                }
            }
            for (Class<?> cls3 : m52742z(cls)) {
                m52802a(cls3, cls2, collection, true);
            }
            m52802a((Class<?>) cls.getSuperclass(), cls2, collection, true);
        }
    }

    /* renamed from: a */
    public static String m52804a(Class<?> cls) {
        if (cls.isAnnotation()) {
            return "annotation";
        }
        if (cls.isArray()) {
            return "array";
        }
        if (cls.isEnum()) {
            return "enum";
        }
        if (cls.isPrimitive()) {
            return "primitive";
        }
        return null;
    }

    /* renamed from: a */
    public static String m52798a(Class<?> cls, boolean z) {
        try {
            if (m52752p(cls)) {
                return "local/anonymous";
            }
            if (z || Modifier.isStatic(cls.getModifiers())) {
                return null;
            }
            if (m52743y(cls) != null) {
                return "non-static member class";
            }
            return null;
        } catch (NullPointerException | SecurityException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Class<?> m52784b(Class<?> cls) {
        try {
            if (!m52752p(cls) && !Modifier.isStatic(cls.getModifiers())) {
                return m52743y(cls);
            }
        } catch (SecurityException unused) {
        }
        return null;
    }

    /* renamed from: c */
    public static boolean m52775c(Class<?> cls) {
        String name = cls.getName();
        return name.startsWith("net.sf.cglib.proxy.") || name.startsWith("org.hibernate.proxy.");
    }

    /* renamed from: d */
    public static boolean m52771d(Class<?> cls) {
        return (cls.getModifiers() & 1536) == 0;
    }

    /* renamed from: a */
    public static boolean m52789a(Member member) {
        return (member.getModifiers() & 1536) == 0;
    }

    /* renamed from: e */
    public static boolean m52768e(Class<?> cls) {
        return cls.isArray() || Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls);
    }

    /* renamed from: f */
    public static boolean m52765f(Class<?> cls) {
        return cls == Void.class || cls == Void.TYPE || cls == C4861i.class;
    }

    /* renamed from: g */
    public static boolean m52763g(Class<?> cls) {
        return !Modifier.isStatic(cls.getModifiers()) && m52743y(cls) != null;
    }

    /* renamed from: h */
    public static boolean m52761h(Class<?> cls) {
        return cls == f15057a || cls.isPrimitive();
    }

    /* renamed from: a */
    public static boolean m52795a(Object obj, Class<?> cls) {
        return obj != null && obj.getClass() == cls;
    }

    /* renamed from: a */
    public static void m52799a(Class<?> cls, Object obj, String str) {
        if (obj.getClass() != cls) {
            throw new IllegalStateException(String.format("Sub-class %s (of class %s) must override method '%s'", obj.getClass().getName(), cls.getName(), str));
        }
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m52787a(Method method) {
        if (Modifier.isStatic(method.getModifiers())) {
            return false;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        return (parameterTypes == null || parameterTypes.length == 0) && Void.TYPE != method.getReturnType();
    }

    /* renamed from: a */
    public static Throwable m52791a(Throwable th) {
        if (!(th instanceof Error)) {
            return th;
        }
        throw ((Error) th);
    }

    /* renamed from: b */
    public static Throwable m52778b(Throwable th) {
        if (!(th instanceof RuntimeException)) {
            return th;
        }
        throw ((RuntimeException) th);
    }

    /* renamed from: c */
    public static Throwable m52772c(Throwable th) throws IOException {
        if (!(th instanceof IOException)) {
            return th;
        }
        throw ((IOException) th);
    }

    /* renamed from: d */
    public static Throwable m52769d(Throwable th) {
        while (th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }

    /* renamed from: e */
    public static Throwable m52766e(Throwable th) throws IOException {
        return m52772c(m52769d(th));
    }

    /* renamed from: f */
    public static void m52764f(Throwable th) {
        m52790a(th, th.getMessage());
    }

    /* renamed from: a */
    public static void m52790a(Throwable th, String str) {
        m52778b(th);
        m52791a(th);
        throw new IllegalArgumentException(str, th);
    }

    /* renamed from: a */
    public static <T> T m52809a(DeserializationContext deserializationContext, IOException iOException) throws JsonMappingException {
        if (iOException instanceof JsonMappingException) {
            throw ((JsonMappingException) iOException);
        }
        JsonMappingException from = JsonMappingException.from(deserializationContext, iOException.getMessage());
        from.initCause(iOException);
        throw from;
    }

    /* renamed from: g */
    public static void m52762g(Throwable th) {
        m52764f(m52769d(th));
    }

    /* renamed from: b */
    public static void m52777b(Throwable th, String str) {
        m52790a(m52769d(th), str);
    }

    /* renamed from: a */
    public static void m52810a(JsonGenerator jsonGenerator, Exception exc) throws IOException {
        jsonGenerator.mo52626b(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT);
        try {
            jsonGenerator.close();
        } catch (Exception e) {
            exc.addSuppressed(e);
        }
        m52772c((Throwable) exc);
        m52778b((Throwable) exc);
        throw new RuntimeException(exc);
    }

    /* renamed from: a */
    public static void m52811a(JsonGenerator jsonGenerator, Closeable closeable, Exception exc) throws IOException {
        if (jsonGenerator != null) {
            jsonGenerator.mo52626b(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT);
            try {
                jsonGenerator.close();
            } catch (Exception e) {
                exc.addSuppressed(e);
            }
        }
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e2) {
                exc.addSuppressed(e2);
            }
        }
        m52772c((Throwable) exc);
        m52778b((Throwable) exc);
        throw new RuntimeException(exc);
    }

    /* renamed from: b */
    public static <T> T m52781b(Class<T> cls, boolean z) throws IllegalArgumentException {
        Constructor c = m52774c(cls, z);
        if (c != null) {
            try {
                return (T) c.newInstance(new Object[0]);
            } catch (Exception e) {
                m52777b(e, "Failed to instantiate class " + cls.getName() + ", problem: " + e.getMessage());
                return null;
            }
        } else {
            throw new IllegalArgumentException("Class " + cls.getName() + " has no default (no arg) constructor");
        }
    }

    /* renamed from: c */
    public static <T> Constructor<T> m52774c(Class<T> cls, boolean z) throws IllegalArgumentException {
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (z) {
                m52788a(declaredConstructor, z);
            } else if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new IllegalArgumentException("Default constructor for " + cls.getName() + " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type");
            }
            return declaredConstructor;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (Exception e) {
            m52777b(e, "Failed to find default constructor of class " + cls.getName() + ", problem: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static Class<?> m52796a(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.getClass();
    }

    /* renamed from: a */
    public static Class<?> m52808a(JavaType javaType) {
        if (javaType == null) {
            return null;
        }
        return javaType.getRawClass();
    }

    /* renamed from: b */
    public static String m52780b(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    /* renamed from: a */
    public static String m52793a(Object obj, String str) {
        return obj == null ? str : String.format("\"%s\"", obj);
    }

    /* renamed from: c */
    public static String m52773c(Object obj) {
        if (obj == null) {
            return "unknown";
        }
        return m52759i(obj instanceof Class ? (Class) obj : obj.getClass());
    }

    /* renamed from: d */
    public static String m52770d(Object obj) {
        return obj == null ? "[null]" : m52759i(obj.getClass());
    }

    /* renamed from: i */
    public static String m52759i(Class<?> cls) {
        if (cls == null) {
            return "[null]";
        }
        int i = 0;
        while (cls.isArray()) {
            i++;
            cls = cls.getComponentType();
        }
        String simpleName = cls.isPrimitive() ? cls.getSimpleName() : cls.getName();
        if (i > 0) {
            StringBuilder sb = new StringBuilder(simpleName);
            do {
                sb.append("[]");
                i--;
            } while (i > 0);
            simpleName = sb.toString();
        }
        return m52779b(simpleName);
    }

    /* renamed from: a */
    public static String m52805a(AbstractC5115n nVar) {
        return nVar == null ? "[null]" : m52779b(nVar.getName());
    }

    /* renamed from: b */
    public static String m52779b(String str) {
        if (str == null) {
            return "[null]";
        }
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('`');
        sb.append(str);
        sb.append('`');
        return sb.toString();
    }

    /* renamed from: h */
    public static String m52760h(Throwable th) {
        if (th instanceof JsonProcessingException) {
            return ((JsonProcessingException) th).getOriginalMessage();
        }
        return th.getMessage();
    }

    /* renamed from: j */
    public static Object m52758j(Class<?> cls) {
        if (cls == Integer.TYPE) {
            return 0;
        }
        if (cls == Long.TYPE) {
            return 0L;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (cls == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (cls == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (cls == Byte.TYPE) {
            return (byte) 0;
        }
        if (cls == Short.TYPE) {
            return (short) 0;
        }
        if (cls == Character.TYPE) {
            return (char) 0;
        }
        throw new IllegalArgumentException("Class " + cls.getName() + " is not a primitive type");
    }

    /* renamed from: k */
    public static Class<?> m52757k(Class<?> cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        throw new IllegalArgumentException("Class " + cls.getName() + " is not a primitive type");
    }

    /* renamed from: l */
    public static Class<?> m52756l(Class<?> cls) {
        if (cls.isPrimitive()) {
            return cls;
        }
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        if (cls == Long.class) {
            return Long.TYPE;
        }
        if (cls == Boolean.class) {
            return Boolean.TYPE;
        }
        if (cls == Double.class) {
            return Double.TYPE;
        }
        if (cls == Float.class) {
            return Float.TYPE;
        }
        if (cls == Byte.class) {
            return Byte.TYPE;
        }
        if (cls == Short.class) {
            return Short.TYPE;
        }
        if (cls == Character.class) {
            return Character.TYPE;
        }
        return null;
    }

    @Deprecated
    /* renamed from: b */
    public static void m52776b(Member member) {
        m52788a(member, false);
    }

    /* renamed from: a */
    public static void m52788a(Member member, boolean z) {
        AccessibleObject accessibleObject = (AccessibleObject) member;
        if (!z) {
            try {
                if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                    return;
                }
            } catch (SecurityException e) {
                if (!accessibleObject.isAccessible()) {
                    Class<?> declaringClass = member.getDeclaringClass();
                    throw new IllegalArgumentException("Cannot access " + member + " (from class " + declaringClass.getName() + "; failed to set access: " + e.getMessage());
                }
                return;
            }
        }
        accessibleObject.setAccessible(true);
    }

    /* renamed from: a */
    public static Class<? extends Enum<?>> m52785a(EnumSet<?> enumSet) {
        if (!enumSet.isEmpty()) {
            return m52797a((Enum<?>) enumSet.iterator().next());
        }
        return C5107b.f15065a.m52733a(enumSet);
    }

    /* renamed from: a */
    public static Class<? extends Enum<?>> m52786a(EnumMap<?, ?> enumMap) {
        if (!enumMap.isEmpty()) {
            return m52797a((Enum<?>) enumMap.keySet().iterator().next());
        }
        return C5107b.f15065a.m52734a(enumMap);
    }

    /* renamed from: a */
    public static Class<? extends Enum<?>> m52797a(Enum<?> r2) {
        Class cls = r2.getClass();
        return cls.getSuperclass() != Enum.class ? cls.getSuperclass() : cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public static Class<? extends Enum<?>> m52755m(Class<?> cls) {
        return cls.getSuperclass() != Enum.class ? cls.getSuperclass() : cls;
    }

    /* renamed from: b */
    public static <T extends Annotation> Enum<?> m52783b(Class<Enum<?>> cls, Class<T> cls2) {
        Field[] q;
        Enum<?>[] enumConstants;
        for (Field field : m52751q(cls)) {
            if (field.isEnumConstant() && field.getAnnotation(cls2) != null) {
                String name = field.getName();
                for (Enum<?> r8 : cls.getEnumConstants()) {
                    if (name.equals(r8.name())) {
                        return r8;
                    }
                }
                continue;
            }
        }
        return null;
    }

    /* renamed from: e */
    public static boolean m52767e(Object obj) {
        return obj == null || m52754n(obj.getClass());
    }

    /* renamed from: n */
    public static boolean m52754n(Class<?> cls) {
        return cls.getAnnotation(AbstractC4850a.class) != null;
    }

    /* renamed from: o */
    public static String m52753o(Class<?> cls) {
        Package r0 = cls.getPackage();
        if (r0 == null) {
            return null;
        }
        return r0.getName();
    }

    /* renamed from: p */
    public static boolean m52752p(Class<?> cls) {
        return !m52761h(cls) && cls.getEnclosingMethod() != null;
    }

    /* renamed from: q */
    public static Field[] m52751q(Class<?> cls) {
        return cls.getDeclaredFields();
    }

    /* renamed from: r */
    public static Method[] m52750r(Class<?> cls) {
        return cls.getDeclaredMethods();
    }

    /* renamed from: s */
    public static Annotation[] m52749s(Class<?> cls) {
        if (m52761h(cls)) {
            return f15058b;
        }
        return cls.getDeclaredAnnotations();
    }

    /* renamed from: t */
    public static Method[] m52748t(Class<?> cls) {
        try {
            return m52750r(cls);
        } catch (NoClassDefFoundError e) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null) {
                try {
                    return contextClassLoader.loadClass(cls.getName()).getDeclaredMethods();
                } catch (ClassNotFoundException e2) {
                    e.addSuppressed(e2);
                    throw e;
                }
            } else {
                throw e;
            }
        }
    }

    /* renamed from: u */
    public static C5106a[] m52747u(Class<?> cls) {
        if (cls.isInterface() || m52761h(cls)) {
            return f15059c;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        C5106a[] aVarArr = new C5106a[length];
        for (int i = 0; i < length; i++) {
            aVarArr[i] = new C5106a(declaredConstructors[i]);
        }
        return aVarArr;
    }

    /* renamed from: v */
    public static Class<?> m52746v(Class<?> cls) {
        if (m52761h(cls)) {
            return null;
        }
        return cls.getDeclaringClass();
    }

    /* renamed from: w */
    public static Type m52745w(Class<?> cls) {
        return cls.getGenericSuperclass();
    }

    /* renamed from: x */
    public static Type[] m52744x(Class<?> cls) {
        return cls.getGenericInterfaces();
    }

    /* renamed from: y */
    public static Class<?> m52743y(Class<?> cls) {
        if (m52761h(cls)) {
            return null;
        }
        return cls.getEnclosingClass();
    }

    /* renamed from: z */
    private static Class<?>[] m52742z(Class<?> cls) {
        return cls.getInterfaces();
    }

    /* renamed from: com.fasterxml.jackson.databind.util.g$b */
    /* loaded from: classes2.dex */
    private static class C5107b {

        /* renamed from: a */
        static final C5107b f15065a = new C5107b();

        /* renamed from: b */
        private final Field f15066b = m52736a(EnumSet.class, AopConstants.ELEMENT_TYPE, Class.class);

        /* renamed from: c */
        private final Field f15067c = m52736a(EnumMap.class, AopConstants.ELEMENT_TYPE, Class.class);

        private C5107b() {
        }

        /* renamed from: a */
        public Class<? extends Enum<?>> m52733a(EnumSet<?> enumSet) {
            Field field = this.f15066b;
            if (field != null) {
                return (Class) m52735a(enumSet, field);
            }
            throw new IllegalStateException("Cannot figure out type for EnumSet (odd JDK platform?)");
        }

        /* renamed from: a */
        public Class<? extends Enum<?>> m52734a(EnumMap<?, ?> enumMap) {
            Field field = this.f15067c;
            if (field != null) {
                return (Class) m52735a(enumMap, field);
            }
            throw new IllegalStateException("Cannot figure out type for EnumMap (odd JDK platform?)");
        }

        /* renamed from: a */
        private Object m52735a(Object obj, Field field) {
            try {
                return field.get(obj);
            } catch (Exception e) {
                throw new IllegalArgumentException(e);
            }
        }

        /* renamed from: a */
        private static Field m52736a(Class<?> cls, String str, Class<?> cls2) {
            Field field;
            Field[] q = C5105g.m52751q(cls);
            int length = q.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    field = null;
                    break;
                }
                field = q[i];
                if (str.equals(field.getName()) && field.getType() == cls2) {
                    break;
                }
                i++;
            }
            if (field == null) {
                for (Field field2 : q) {
                    if (field2.getType() == cls2) {
                        if (field != null) {
                            return null;
                        }
                        field = field2;
                    }
                }
            }
            if (field != null) {
                try {
                    field.setAccessible(true);
                } catch (Throwable unused) {
                }
            }
            return field;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.g$a */
    /* loaded from: classes2.dex */
    public static final class C5106a {

        /* renamed from: a */
        public final Constructor<?> f15061a;

        /* renamed from: b */
        private Annotation[] f15062b;

        /* renamed from: c */
        private Annotation[][] f15063c;

        /* renamed from: d */
        private int f15064d = -1;

        public C5106a(Constructor<?> constructor) {
            this.f15061a = constructor;
        }

        /* renamed from: a */
        public Constructor<?> m52741a() {
            return this.f15061a;
        }

        /* renamed from: b */
        public int m52740b() {
            int i = this.f15064d;
            if (i >= 0) {
                return i;
            }
            int length = this.f15061a.getParameterTypes().length;
            this.f15064d = length;
            return length;
        }

        /* renamed from: c */
        public Class<?> m52739c() {
            return this.f15061a.getDeclaringClass();
        }

        /* renamed from: d */
        public Annotation[] m52738d() {
            Annotation[] annotationArr = this.f15062b;
            if (annotationArr != null) {
                return annotationArr;
            }
            Annotation[] declaredAnnotations = this.f15061a.getDeclaredAnnotations();
            this.f15062b = declaredAnnotations;
            return declaredAnnotations;
        }

        /* renamed from: e */
        public Annotation[][] m52737e() {
            Annotation[][] annotationArr = this.f15063c;
            if (annotationArr != null) {
                return annotationArr;
            }
            Annotation[][] parameterAnnotations = this.f15061a.getParameterAnnotations();
            this.f15063c = parameterAnnotations;
            return parameterAnnotations;
        }
    }
}
