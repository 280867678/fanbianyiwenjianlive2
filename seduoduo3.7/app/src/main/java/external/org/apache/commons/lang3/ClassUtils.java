package external.org.apache.commons.lang3;

import com.swift.sandhook.annotation.MethodReflectParams;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ClassUtils {

    /* renamed from: a */
    public static final String f35193a = String.valueOf('.');

    /* renamed from: b */
    public static final String f35194b = String.valueOf('$');

    /* renamed from: c */
    public static final Map<Class<?>, Class<?>> f35195c = new HashMap();

    /* renamed from: d */
    public static final Map<Class<?>, Class<?>> f35196d = new HashMap();

    /* renamed from: e */
    public static final Map<String, String> f35197e;

    /* renamed from: f */
    public static final Map<String, String> f35198f;

    static {
        f35195c.put(Boolean.TYPE, Boolean.class);
        f35195c.put(Byte.TYPE, Byte.class);
        f35195c.put(Character.TYPE, Character.class);
        f35195c.put(Short.TYPE, Short.class);
        f35195c.put(Integer.TYPE, Integer.class);
        f35195c.put(Long.TYPE, Long.class);
        f35195c.put(Double.TYPE, Double.class);
        f35195c.put(Float.TYPE, Float.class);
        Map<Class<?>, Class<?>> map = f35195c;
        Class<?> cls = Void.TYPE;
        map.put(cls, cls);
        for (Class<?> cls2 : f35195c.keySet()) {
            Class<?> cls3 = f35195c.get(cls2);
            if (!cls2.equals(cls3)) {
                f35196d.put(cls3, cls2);
            }
        }
        f35197e = new HashMap();
        f35198f = new HashMap();
        m6057a(MethodReflectParams.INT, "I");
        m6057a(MethodReflectParams.BOOLEAN, "Z");
        m6057a(MethodReflectParams.FLOAT, "F");
        m6057a(MethodReflectParams.LONG, "J");
        m6057a(MethodReflectParams.SHORT, "S");
        m6057a(MethodReflectParams.BYTE, "B");
        m6057a(MethodReflectParams.DOUBLE, "D");
        m6057a(MethodReflectParams.CHAR, "C");
    }

    /* renamed from: a */
    public static void m6057a(String str, String str2) {
        f35197e.put(str, str2);
        f35198f.put(str2, str);
    }

    /* renamed from: b */
    public static Class<?> m6055b(Class<?> cls) {
        return (cls == null || !cls.isPrimitive()) ? cls : f35195c.get(cls);
    }

    /* renamed from: c */
    public static Class<?> m6053c(Class<?> cls) {
        return f35196d.get(cls);
    }

    /* renamed from: a */
    public static String m6062a(Class<?> cls) {
        return cls == null ? "" : m6058a(cls.getName());
    }

    /* renamed from: b */
    public static String m6054b(String str) {
        String a = StringUtils.m6047a(str);
        if (a == null) {
            throw new NullPointerException("className must not be null.");
        } else if (!a.endsWith("[]")) {
            return a;
        } else {
            StringBuilder sb = new StringBuilder();
            while (a.endsWith("[]")) {
                a = a.substring(0, a.length() - 2);
                sb.append("[");
            }
            String str2 = f35197e.get(a);
            if (str2 != null) {
                sb.append(str2);
            } else {
                sb.append("L");
                sb.append(a);
                sb.append(";");
            }
            return sb.toString();
        }
    }

    /* renamed from: a */
    public static String m6058a(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (str.startsWith("[")) {
            while (str.charAt(0) == '[') {
                str = str.substring(1);
                sb.append("[]");
            }
            if (str.charAt(0) == 'L' && str.charAt(str.length() - 1) == ';') {
                str = str.substring(1, str.length() - 1);
            }
        }
        if (f35198f.containsKey(str)) {
            str = f35198f.get(str);
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf != -1) {
            i = lastIndexOf + 1;
        }
        int indexOf = str.indexOf(36, i);
        String substring = str.substring(lastIndexOf + 1);
        if (indexOf != -1) {
            substring = substring.replace('$', '.');
        }
        return substring + ((Object) sb);
    }

    /* renamed from: a */
    public static boolean m6056a(Class<?>[] clsArr, Class<?>[] clsArr2, boolean z) {
        if (!ArrayUtils.m6063a(clsArr, clsArr2)) {
            return false;
        }
        if (clsArr == null) {
            clsArr = ArrayUtils.f35174b;
        }
        if (clsArr2 == null) {
            clsArr2 = ArrayUtils.f35174b;
        }
        for (int i = 0; i < clsArr.length; i++) {
            if (!m6060a(clsArr[i], clsArr2[i], z)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m6061a(Class<?> cls, Class<?> cls2) {
        return m6060a(cls, cls2, SystemUtils.m6046a(JavaVersion.JAVA_1_5));
    }

    /* renamed from: a */
    public static boolean m6060a(Class<?> cls, Class<?> cls2, boolean z) {
        if (cls2 == null) {
            return false;
        }
        if (cls == null) {
            return !cls2.isPrimitive();
        }
        if (z) {
            if (cls.isPrimitive() && !cls2.isPrimitive() && (cls = m6055b(cls)) == null) {
                return false;
            }
            if (cls2.isPrimitive() && !cls.isPrimitive() && (cls = m6053c(cls)) == null) {
                return false;
            }
        }
        if (cls.equals(cls2)) {
            return true;
        }
        if (!cls.isPrimitive()) {
            return cls2.isAssignableFrom(cls);
        }
        if (!cls2.isPrimitive()) {
            return false;
        }
        if (Integer.TYPE.equals(cls)) {
            return Long.TYPE.equals(cls2) || Float.TYPE.equals(cls2) || Double.TYPE.equals(cls2);
        }
        if (Long.TYPE.equals(cls)) {
            return Float.TYPE.equals(cls2) || Double.TYPE.equals(cls2);
        }
        if (Boolean.TYPE.equals(cls) || Double.TYPE.equals(cls)) {
            return false;
        }
        if (Float.TYPE.equals(cls)) {
            return Double.TYPE.equals(cls2);
        }
        if (Character.TYPE.equals(cls)) {
            return Integer.TYPE.equals(cls2) || Long.TYPE.equals(cls2) || Float.TYPE.equals(cls2) || Double.TYPE.equals(cls2);
        }
        if (Short.TYPE.equals(cls)) {
            return Integer.TYPE.equals(cls2) || Long.TYPE.equals(cls2) || Float.TYPE.equals(cls2) || Double.TYPE.equals(cls2);
        }
        if (Byte.TYPE.equals(cls)) {
            return Short.TYPE.equals(cls2) || Integer.TYPE.equals(cls2) || Long.TYPE.equals(cls2) || Float.TYPE.equals(cls2) || Double.TYPE.equals(cls2);
        }
        return false;
    }

    /* renamed from: a */
    public static Class<?> m6059a(ClassLoader classLoader, String str, boolean z) throws ClassNotFoundException {
        try {
            if (!f35197e.containsKey(str)) {
                return Class.forName(m6054b(str), z, classLoader);
            }
            return Class.forName("[" + f35197e.get(str), z, classLoader).getComponentType();
        } catch (ClassNotFoundException e) {
            int lastIndexOf = str.lastIndexOf(46);
            if (lastIndexOf != -1) {
                try {
                    return m6059a(classLoader, str.substring(0, lastIndexOf) + '$' + str.substring(lastIndexOf + 1), z);
                } catch (ClassNotFoundException unused) {
                    throw e;
                }
            }
            throw e;
        }
    }
}
