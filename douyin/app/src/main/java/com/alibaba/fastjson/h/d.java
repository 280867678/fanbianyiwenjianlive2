package com.alibaba.fastjson.h;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.a;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.f;
import com.alibaba.fastjson.parser.l;
import com.alipay.sdk.util.g;
import com.lzy.okgo.model.Progress;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: TypeUtils.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f2936a = false;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f2937b = true;

    /* renamed from: c  reason: collision with root package name */
    private static volatile Class f2938c;

    /* renamed from: d  reason: collision with root package name */
    private static volatile boolean f2939d;
    private static volatile boolean e;
    private static volatile Constructor f;
    private static volatile Method g;
    private static volatile Method h;
    private static volatile Method i;
    private static volatile boolean j;
    private static volatile Map<Class, String[]> k;
    private static volatile boolean l;
    private static final ConcurrentMap<String, Class<?>> m = new ConcurrentHashMap(36, 0.75f, 1);

    static {
        m.put("byte", Byte.TYPE);
        m.put("short", Short.TYPE);
        m.put("int", Integer.TYPE);
        m.put("long", Long.TYPE);
        m.put("float", Float.TYPE);
        m.put("double", Double.TYPE);
        m.put("boolean", Boolean.TYPE);
        m.put("char", Character.TYPE);
        m.put("[byte", byte[].class);
        m.put("[short", short[].class);
        m.put("[int", int[].class);
        m.put("[long", long[].class);
        m.put("[float", float[].class);
        m.put("[double", double[].class);
        m.put("[boolean", boolean[].class);
        m.put("[char", char[].class);
        m.put("[B", byte[].class);
        m.put("[S", short[].class);
        m.put("[I", int[].class);
        m.put("[J", long[].class);
        m.put("[F", float[].class);
        m.put("[D", double[].class);
        m.put("[C", char[].class);
        m.put("[Z", boolean[].class);
        m.put("java.util.HashMap", HashMap.class);
        m.put("java.util.TreeMap", TreeMap.class);
        m.put("java.util.Date", Date.class);
        m.put("com.alibaba.fastjson.JSONObject", JSONObject.class);
        m.put("java.util.concurrent.ConcurrentHashMap", ConcurrentHashMap.class);
        m.put("java.text.SimpleDateFormat", SimpleDateFormat.class);
        m.put("java.lang.StackTraceElement", StackTraceElement.class);
        m.put("java.lang.RuntimeException", RuntimeException.class);
    }

    private static boolean a(Class cls, String str) {
        String[] strArr;
        if (k == null && !l) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put(Class.forName("kotlin.ranges.CharRange"), new String[]{"getEndInclusive", "isEmpty"});
                hashMap.put(Class.forName("kotlin.ranges.IntRange"), new String[]{"getEndInclusive", "isEmpty"});
                hashMap.put(Class.forName("kotlin.ranges.LongRange"), new String[]{"getEndInclusive", "isEmpty"});
                hashMap.put(Class.forName("kotlin.ranges.ClosedFloatRange"), new String[]{"getEndInclusive", "isEmpty"});
                hashMap.put(Class.forName("kotlin.ranges.ClosedDoubleRange"), new String[]{"getEndInclusive", "isEmpty"});
                k = hashMap;
            } catch (Throwable unused) {
                l = true;
            }
        }
        return (k == null || (strArr = k.get(cls)) == null || Arrays.binarySearch(strArr, str) < 0) ? false : true;
    }

    public static String[] b(Class cls) {
        if (f == null && !e) {
            try {
                Class<?> cls2 = Class.forName("kotlin.reflect.jvm.internal.KClassImpl");
                f = cls2.getConstructor(Class.class);
                g = cls2.getMethod("getConstructors", new Class[0]);
                h = Class.forName("kotlin.reflect.KFunction").getMethod("getParameters", new Class[0]);
                i = Class.forName("kotlin.reflect.KParameter").getMethod("getName", new Class[0]);
            } catch (Throwable unused) {
                e = true;
            }
        }
        if (f == null || j) {
            return null;
        }
        try {
            Iterator it = ((Iterable) g.invoke(f.newInstance(cls), new Object[0])).iterator();
            Object obj = null;
            while (it.hasNext()) {
                Object next = it.next();
                List list = (List) h.invoke(next, new Object[0]);
                if (obj == null || list.size() != 0) {
                    obj = next;
                }
                it.hasNext();
            }
            List list2 = (List) h.invoke(obj, new Object[0]);
            String[] strArr = new String[list2.size()];
            for (int i2 = 0; i2 < list2.size(); i2++) {
                strArr[i2] = (String) i.invoke(list2.get(i2), new Object[0]);
            }
            return strArr;
        } catch (Throwable unused2) {
            j = true;
            return null;
        }
    }

    public static boolean c(Class cls) {
        if (f2938c == null && !f2939d) {
            try {
                f2938c = Class.forName("kotlin.Metadata");
            } catch (Throwable unused) {
                f2939d = true;
            }
        }
        if (f2938c == null) {
            return false;
        }
        return cls.isAnnotationPresent(f2938c);
    }

    public static final Byte d(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            return Byte.valueOf(Byte.parseByte(str));
        }
        throw new JSONException("can not cast to byte, value : " + obj);
    }

    public static final byte[] e(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return com.alibaba.fastjson.parser.d.a(str, 0, str.length());
        }
        throw new JSONException("can not cast to int, value : " + obj);
    }

    public static final Character f(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return (Character) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0) {
                return null;
            }
            if (str.length() == 1) {
                return Character.valueOf(str.charAt(0));
            }
            throw new JSONException("can not cast to byte, value : " + obj);
        }
        throw new JSONException("can not cast to byte, value : " + obj);
    }

    public static final Date g(Object obj) {
        String str;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Calendar) {
            return ((Calendar) obj).getTime();
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        long j2 = -1;
        if (obj instanceof Number) {
            j2 = ((Number) obj).longValue();
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.indexOf(45) != -1) {
                if (str2.length() == a.DEFFAULT_DATE_FORMAT.length()) {
                    str = a.DEFFAULT_DATE_FORMAT;
                } else if (str2.length() == 10) {
                    str = "yyyy-MM-dd";
                } else if (str2.length() == 19) {
                    str = "yyyy-MM-dd HH:mm:ss";
                } else {
                    str = (str2.length() == 29 && str2.charAt(26) == ':' && str2.charAt(28) == '0') ? "yyyy-MM-dd'T'HH:mm:ss.SSSXXX" : "yyyy-MM-dd HH:mm:ss.SSS";
                }
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, a.defaultLocale);
                simpleDateFormat.setTimeZone(a.defaultTimeZone);
                try {
                    return simpleDateFormat.parse(str2);
                } catch (ParseException unused) {
                    throw new JSONException("can not cast to Date, value : " + str2);
                }
            } else if (str2.length() == 0 || "null".equals(str2)) {
                return null;
            } else {
                j2 = Long.parseLong(str2);
            }
        }
        if (j2 >= 0) {
            return new Date(j2);
        }
        throw new JSONException("can not cast to Date, value : " + obj);
    }

    public static final Double h(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof String) {
            String obj2 = obj.toString();
            if (obj2.length() == 0 || "null".equals(obj2) || "NULL".equals(obj2)) {
                return null;
            }
            return Double.valueOf(Double.parseDouble(obj2));
        }
        throw new JSONException("can not cast to double, value : " + obj);
    }

    public static final Float i(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (obj instanceof String) {
            String obj2 = obj.toString();
            if (obj2.length() == 0 || "null".equals(obj2)) {
                return null;
            }
            return Float.valueOf(Float.parseFloat(obj2));
        }
        throw new JSONException("can not cast to float, value : " + obj);
    }

    public static final Integer j(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt(str));
        }
        throw new JSONException("can not cast to int, value : " + obj);
    }

    public static final Long k(Object obj) {
        Calendar calendar = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            try {
                return Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException unused) {
                com.alibaba.fastjson.parser.d dVar = new com.alibaba.fastjson.parser.d(str);
                if (dVar.b(false)) {
                    calendar = dVar.o;
                }
                dVar.b();
                if (calendar != null) {
                    return Long.valueOf(calendar.getTimeInMillis());
                }
            }
        }
        throw new JSONException("can not cast to long, value : " + obj);
    }

    public static final Short l(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            return Short.valueOf(Short.parseShort(str));
        }
        throw new JSONException("can not cast to short, value : " + obj);
    }

    public static final String m(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public static final Boolean c(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof Number) {
            boolean z = true;
            if (((Number) obj).intValue() != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            if ("true".equalsIgnoreCase(str) || "1".equals(str)) {
                return Boolean.TRUE;
            }
            if ("false".equalsIgnoreCase(str) || "0".equals(str)) {
                return Boolean.FALSE;
            }
        }
        throw new JSONException("can not cast to int, value : " + obj);
    }

    public static boolean d(Type type) {
        Type genericSuperclass;
        if (type instanceof ParameterizedType) {
            return true;
        }
        return (type instanceof Class) && (genericSuperclass = ((Class) type).getGenericSuperclass()) != Object.class && d(genericSuperclass);
    }

    public static final BigDecimal a(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return (BigDecimal) obj;
        }
        if (obj instanceof BigInteger) {
            return new BigDecimal((BigInteger) obj);
        }
        String obj2 = obj.toString();
        if (obj2.length() == 0 || "null".equals(obj2)) {
            return null;
        }
        return new BigDecimal(obj2);
    }

    public static Class<?> c(String str) {
        return m.get(str);
    }

    public static Type c(Type type) {
        return type instanceof Class ? c(((Class) type).getGenericSuperclass()) : type;
    }

    public static final BigInteger b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        if ((obj instanceof Float) || (obj instanceof Double)) {
            return BigInteger.valueOf(((Number) obj).longValue());
        }
        String obj2 = obj.toString();
        if (obj2.length() == 0 || "null".equals(obj2)) {
            return null;
        }
        return new BigInteger(obj2);
    }

    public static final <T> T a(Object obj, Class<T> cls) {
        return (T) a(obj, (Class<Object>) cls, l.g);
    }

    public static final <T> T a(Object obj, Class<T> cls, l lVar) {
        return (T) a(obj, cls, lVar, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T a(Object obj, Class<T> cls, l lVar, int i2) {
        T t;
        if (obj == 0) {
            return null;
        }
        if (cls == null) {
            throw new IllegalArgumentException("clazz is null");
        } else if (cls == obj.getClass()) {
            return obj;
        } else {
            if (!(obj instanceof Map)) {
                int i3 = 0;
                if (cls.isArray()) {
                    if (obj instanceof Collection) {
                        Collection<Object> collection = (Collection) obj;
                        T t2 = (T) Array.newInstance(cls.getComponentType(), collection.size());
                        for (Object obj2 : collection) {
                            Array.set(t2, i3, a(obj2, (Class<Object>) cls.getComponentType(), lVar));
                            i3++;
                        }
                        return t2;
                    } else if (cls == byte[].class) {
                        return (T) e(obj);
                    }
                }
                if (cls.isAssignableFrom(obj.getClass())) {
                    return obj;
                }
                if (cls == Boolean.TYPE || cls == Boolean.class) {
                    return (T) c(obj);
                }
                if (cls == Byte.TYPE || cls == Byte.class) {
                    return (T) d(obj);
                }
                if ((cls == Character.TYPE || cls == Character.class) && (obj instanceof String)) {
                    String str = (String) obj;
                    if (str.length() == 1) {
                        return (T) Character.valueOf(str.charAt(0));
                    }
                }
                if (cls == Short.TYPE || cls == Short.class) {
                    return (T) l(obj);
                }
                if (cls == Integer.TYPE || cls == Integer.class) {
                    return (T) j(obj);
                }
                if (cls == Long.TYPE || cls == Long.class) {
                    return (T) k(obj);
                }
                if (cls == Float.TYPE || cls == Float.class) {
                    return (T) i(obj);
                }
                if (cls == Double.TYPE || cls == Double.class) {
                    return (T) h(obj);
                }
                if (cls == String.class) {
                    return (T) m(obj);
                }
                if (cls == BigDecimal.class) {
                    return (T) a(obj);
                }
                if (cls == BigInteger.class) {
                    return (T) b(obj);
                }
                if (cls == Date.class) {
                    return (T) g(obj);
                }
                if (cls.isEnum()) {
                    return (T) b(obj, cls, lVar);
                }
                if (Calendar.class.isAssignableFrom(cls)) {
                    Date g2 = g(obj);
                    if (cls == Calendar.class) {
                        t = (T) Calendar.getInstance(a.defaultTimeZone, a.defaultLocale);
                    } else {
                        try {
                            t = (T) ((Calendar) cls.newInstance());
                        } catch (Exception e2) {
                            throw new JSONException("can not cast to : " + cls.getName(), e2);
                        }
                    }
                    ((Calendar) t).setTime(g2);
                    return t;
                }
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (str2.length() == 0 || "null".equals(str2)) {
                        return null;
                    }
                    if (cls == Currency.class) {
                        return (T) Currency.getInstance(str2);
                    }
                }
                throw new JSONException("can not cast to : " + cls.getName());
            } else if (cls == Map.class) {
                return obj;
            } else {
                Map map = (Map) obj;
                return (cls != Object.class || map.containsKey(a.DEFAULT_TYPE_KEY)) ? (T) a((Map<String, Object>) map, (Class<Object>) cls, lVar, i2) : obj;
            }
        }
    }

    public static final <T> T b(Object obj, Class<T> cls, l lVar) {
        try {
            if (obj instanceof String) {
                String str = (String) obj;
                if (str.length() == 0) {
                    return null;
                }
                return (T) Enum.valueOf(cls, str);
            }
            if (obj instanceof Number) {
                int intValue = ((Number) obj).intValue();
                T[] enumConstants = cls.getEnumConstants();
                if (intValue < enumConstants.length) {
                    return enumConstants[intValue];
                }
            }
            throw new JSONException("can not cast to : " + cls.getName());
        } catch (Exception e2) {
            throw new JSONException("can not cast to : " + cls.getName(), e2);
        }
    }

    private static Field b(Class<?> cls, String str, Field[] fieldArr, Map<Class<?>, Field[]> map) {
        char charAt;
        char charAt2;
        for (Field field : fieldArr) {
            String name = field.getName();
            if (str.equals(name)) {
                return field;
            }
            if (str.length() > 2 && (charAt = str.charAt(0)) >= 'a' && charAt <= 'z' && (charAt2 = str.charAt(1)) >= 'A' && charAt2 <= 'Z' && str.equalsIgnoreCase(name)) {
                return field;
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        Field[] fieldArr2 = null;
        if (superclass == null || superclass == Object.class) {
            return null;
        }
        if (map != null) {
            fieldArr2 = map.get(superclass);
        }
        if (fieldArr2 == null) {
            fieldArr2 = superclass.getDeclaredFields();
            if (map != null) {
                map.put(superclass, fieldArr2);
            }
        }
        return a(superclass, str, fieldArr2, map);
    }

    public static Type b(Type type) {
        Type type2;
        if (type instanceof ParameterizedType) {
            type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof WildcardType) {
                Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
                if (upperBounds.length == 1) {
                    type2 = upperBounds[0];
                }
            }
        } else {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (!cls.getName().startsWith("java.")) {
                    type2 = b(cls.getGenericSuperclass());
                }
            }
            type2 = null;
        }
        return type2 == null ? Object.class : type2;
    }

    public static long b(String str) {
        long j2 = -3750763034362895579L;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (!(charAt == '_' || charAt == '-')) {
                if (charAt >= 'A' && charAt <= 'Z') {
                    charAt = (char) (charAt + ' ');
                }
                j2 = (j2 ^ charAt) * 1099511628211L;
            }
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T a(Object obj, Type type, l lVar) {
        if (obj == 0) {
            return null;
        }
        if (type instanceof Class) {
            return (T) a(obj, (Class<Object>) type, lVar);
        }
        if (type instanceof ParameterizedType) {
            return (T) a(obj, (ParameterizedType) type, lVar);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
        }
        if (type instanceof TypeVariable) {
            return obj;
        }
        throw new JSONException("can not cast to : " + type);
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [T, java.util.Map, java.util.HashMap] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> T a(java.lang.Object r6, java.lang.reflect.ParameterizedType r7, com.alibaba.fastjson.parser.l r8) {
        /*
            java.lang.reflect.Type r0 = r7.getRawType()
            java.lang.Class<java.util.Set> r1 = java.util.Set.class
            r2 = 0
            if (r0 == r1) goto L_0x0019
            java.lang.Class<java.util.HashSet> r1 = java.util.HashSet.class
            if (r0 == r1) goto L_0x0019
            java.lang.Class<java.util.TreeSet> r1 = java.util.TreeSet.class
            if (r0 == r1) goto L_0x0019
            java.lang.Class<java.util.List> r1 = java.util.List.class
            if (r0 == r1) goto L_0x0019
            java.lang.Class<java.util.ArrayList> r1 = java.util.ArrayList.class
            if (r0 != r1) goto L_0x005a
        L_0x0019:
            java.lang.reflect.Type[] r1 = r7.getActualTypeArguments()
            r1 = r1[r2]
            boolean r3 = r6 instanceof java.lang.Iterable
            if (r3 == 0) goto L_0x005a
            java.lang.Class<java.util.Set> r7 = java.util.Set.class
            if (r0 == r7) goto L_0x003c
            java.lang.Class<java.util.HashSet> r7 = java.util.HashSet.class
            if (r0 != r7) goto L_0x002c
            goto L_0x003c
        L_0x002c:
            java.lang.Class<java.util.TreeSet> r7 = java.util.TreeSet.class
            if (r0 != r7) goto L_0x0036
            java.util.TreeSet r7 = new java.util.TreeSet
            r7.<init>()
            goto L_0x0041
        L_0x0036:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            goto L_0x0041
        L_0x003c:
            java.util.HashSet r7 = new java.util.HashSet
            r7.<init>()
        L_0x0041:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x0047:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x0059
            java.lang.Object r0 = r6.next()
            java.lang.Object r0 = a(r0, r1, r8)
            r7.add(r0)
            goto L_0x0047
        L_0x0059:
            return r7
        L_0x005a:
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            r3 = 1
            if (r0 == r1) goto L_0x0063
            java.lang.Class<java.util.HashMap> r1 = java.util.HashMap.class
            if (r0 != r1) goto L_0x00a3
        L_0x0063:
            java.lang.reflect.Type[] r1 = r7.getActualTypeArguments()
            r1 = r1[r2]
            java.lang.reflect.Type[] r4 = r7.getActualTypeArguments()
            r4 = r4[r3]
            boolean r5 = r6 instanceof java.util.Map
            if (r5 == 0) goto L_0x00a3
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.util.Map r6 = (java.util.Map) r6
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0082:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x00a2
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r2 = a(r2, r1, r8)
            java.lang.Object r0 = r0.getValue()
            java.lang.Object r0 = a(r0, r4, r8)
            r7.put(r2, r0)
            goto L_0x0082
        L_0x00a2:
            return r7
        L_0x00a3:
            boolean r1 = r6 instanceof java.lang.String
            if (r1 == 0) goto L_0x00ba
            r1 = r6
            java.lang.String r1 = (java.lang.String) r1
            int r4 = r1.length()
            if (r4 == 0) goto L_0x00b8
            java.lang.String r4 = "null"
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x00ba
        L_0x00b8:
            r6 = 0
            return r6
        L_0x00ba:
            java.lang.reflect.Type[] r1 = r7.getActualTypeArguments()
            int r1 = r1.length
            if (r1 != r3) goto L_0x00d0
            java.lang.reflect.Type[] r1 = r7.getActualTypeArguments()
            r1 = r1[r2]
            boolean r1 = r1 instanceof java.lang.reflect.WildcardType
            if (r1 == 0) goto L_0x00d0
            java.lang.Object r6 = a(r6, r0, r8)
            return r6
        L_0x00d0:
            com.alibaba.fastjson.JSONException r6 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "can not cast to : "
            r8.append(r0)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.h.d.a(java.lang.Object, java.lang.reflect.ParameterizedType, com.alibaba.fastjson.parser.l):java.lang.Object");
    }

    public static final <T> T a(Map<String, Object> map, Class<T> cls, l lVar) {
        return (T) a(map, (Class<Object>) cls, lVar, 0);
    }

    public static final <T> T a(Map<String, Object> map, Class<T> cls, l lVar, int i2) {
        JSONObject jSONObject;
        int i3 = 0;
        try {
            if (cls == StackTraceElement.class) {
                String str = (String) map.get("className");
                String str2 = (String) map.get("methodName");
                String str3 = (String) map.get(Progress.FILE_NAME);
                Number number = (Number) map.get("lineNumber");
                if (number != null) {
                    i3 = number.intValue();
                }
                return (T) new StackTraceElement(str, str2, str3, i3);
            }
            Object obj = map.get(a.DEFAULT_TYPE_KEY);
            f fVar = null;
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (lVar == null) {
                    lVar = l.g;
                }
                Class<?> a2 = lVar.a(str4, (Class<?>) null, i2);
                if (a2 == null) {
                    throw new ClassNotFoundException(str4 + " not found");
                } else if (!a2.equals(cls)) {
                    return (T) a(map, (Class<Object>) a2, lVar, i2);
                }
            }
            if (cls.isInterface()) {
                if (map instanceof JSONObject) {
                    jSONObject = (JSONObject) map;
                } else {
                    jSONObject = new JSONObject(map);
                }
                if (lVar == null) {
                    lVar = l.a();
                }
                return lVar.a((Type) cls) != null ? (T) a.parseObject(a.toJSONString(jSONObject), cls) : (T) Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, jSONObject);
            } else if (cls == String.class && (map instanceof JSONObject)) {
                return (T) map.toString();
            } else {
                if (lVar == null) {
                    lVar = l.g;
                }
                com.alibaba.fastjson.parser.p.f a3 = lVar.a((Type) cls);
                if (a3 instanceof f) {
                    fVar = (f) a3;
                }
                if (fVar != null) {
                    return (T) fVar.a(map, lVar);
                }
                throw new JSONException("can not get javaBeanDeserializer");
            }
        } catch (Exception e2) {
            throw new JSONException(e2.getMessage(), e2);
        }
    }

    public static Class<?> a(String str, ClassLoader classLoader) {
        return a(str, classLoader, false);
    }

    public static Class<?> a(String str, ClassLoader classLoader, boolean z) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.length() < 256) {
            Class<?> cls = m.get(str);
            if (cls != null) {
                return cls;
            }
            if (str.charAt(0) == '[') {
                Class<?> a2 = a(str.substring(1), classLoader, false);
                if (a2 == null) {
                    return null;
                }
                return Array.newInstance(a2, 0).getClass();
            } else if (str.startsWith("L") && str.endsWith(g.f3193b)) {
                return a(str.substring(1, str.length() - 1), classLoader, false);
            } else {
                if (classLoader != null) {
                    try {
                        cls = classLoader.loadClass(str);
                        if (z) {
                            m.put(str, cls);
                        }
                        return cls;
                    } catch (Exception unused) {
                    }
                }
                try {
                    ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                    if (!(contextClassLoader == null || contextClassLoader == classLoader)) {
                        Class<?> loadClass = contextClassLoader.loadClass(str);
                        if (z) {
                            try {
                                m.put(str, loadClass);
                            } catch (Exception unused2) {
                                cls = loadClass;
                            }
                        }
                        return loadClass;
                    }
                } catch (Exception unused3) {
                }
                try {
                    cls = Class.forName(str);
                    m.put(str, cls);
                    return cls;
                } catch (Exception unused4) {
                    return cls;
                }
            }
        } else {
            throw new JSONException("className too long. " + str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x0305, code lost:
        if (r0 == null) goto L_0x0307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0412, code lost:
        if (r0 == null) goto L_0x03e7;
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<com.alibaba.fastjson.h.a> a(java.lang.Class<?> r43, int r44, boolean r45, com.alibaba.fastjson.annotation.JSONType r46, java.util.Map<java.lang.String, java.lang.String> r47, boolean r48, boolean r49, boolean r50, com.alibaba.fastjson.PropertyNamingStrategy r51) {
        /*
            Method dump skipped, instructions count: 1497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.h.d.a(java.lang.Class, int, boolean, com.alibaba.fastjson.annotation.JSONType, java.util.Map, boolean, boolean, boolean, com.alibaba.fastjson.PropertyNamingStrategy):java.util.List");
    }

    public static JSONField a(Class<?> cls, Method method) {
        Method[] methods;
        boolean z;
        JSONField jSONField;
        Method[] methods2;
        boolean z2;
        JSONField jSONField2;
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Method method2 : cls2.getMethods()) {
                if (method2.getName().equals(method.getName())) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    if (parameterTypes.length != parameterTypes2.length) {
                        continue;
                    } else {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= parameterTypes.length) {
                                z2 = true;
                                break;
                            } else if (!parameterTypes[i2].equals(parameterTypes2[i2])) {
                                z2 = false;
                                break;
                            } else {
                                i2++;
                            }
                        }
                        if (z2 && (jSONField2 = (JSONField) method2.getAnnotation(JSONField.class)) != null) {
                            return jSONField2;
                        }
                    }
                }
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && Modifier.isAbstract(superclass.getModifiers())) {
            Class<?>[] parameterTypes3 = method.getParameterTypes();
            for (Method method3 : superclass.getMethods()) {
                Class<?>[] parameterTypes4 = method3.getParameterTypes();
                if (parameterTypes4.length == parameterTypes3.length && method3.getName().equals(method.getName())) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= parameterTypes3.length) {
                            z = true;
                            break;
                        } else if (!parameterTypes4[i3].equals(parameterTypes3[i3])) {
                            z = false;
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (z && (jSONField = (JSONField) method3.getAnnotation(JSONField.class)) != null) {
                        return jSONField;
                    }
                }
            }
        }
        return null;
    }

    private static boolean a(Class<?> cls, JSONType jSONType, String str) {
        if (!(jSONType == null || jSONType.ignores() == null)) {
            for (String str2 : jSONType.ignores()) {
                if (str.equalsIgnoreCase(str2)) {
                    return true;
                }
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        return (superclass == Object.class || superclass == null || !a(superclass, (JSONType) superclass.getAnnotation(JSONType.class), str)) ? false : true;
    }

    public static Class<?> a(Type type) {
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return a(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            return (Class) ((TypeVariable) type).getBounds()[0];
        }
        if (!(type instanceof WildcardType)) {
            return Object.class;
        }
        Type[] upperBounds = ((WildcardType) type).getUpperBounds();
        if (upperBounds.length == 1) {
            return a(upperBounds[0]);
        }
        return Object.class;
    }

    public static String a(String str) {
        if (str == null || str.length() == 0 || (str.length() > 1 && Character.isUpperCase(str.charAt(1)) && Character.isUpperCase(str.charAt(0)))) {
            return str;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = Character.toLowerCase(charArray[0]);
        return new String(charArray);
    }

    public static boolean a(Class<?> cls, Member member, int i2) {
        if (member != null && f2937b) {
            Class<? super Object> superclass = cls.getSuperclass();
            if ((superclass == null || superclass == Object.class) && (member.getModifiers() & 1) != 0 && (i2 & 1) != 0) {
                return false;
            }
            try {
                ((AccessibleObject) member).setAccessible(true);
                return true;
            } catch (AccessControlException unused) {
                f2937b = false;
            }
        }
        return false;
    }

    public static Field a(Class<?> cls, String str, Field[] fieldArr) {
        return a(cls, str, fieldArr, (Map<Class<?>, Field[]>) null);
    }

    public static Field a(Class<?> cls, String str, Field[] fieldArr, Map<Class<?>, Field[]> map) {
        Field b2 = b(cls, str, fieldArr, map);
        if (b2 == null) {
            b2 = b(cls, "_" + str, fieldArr, map);
        }
        if (b2 == null) {
            b2 = b(cls, "m_" + str, fieldArr, map);
        }
        if (b2 != null) {
            return b2;
        }
        return b(cls, "m" + str.substring(0, 1).toUpperCase() + str.substring(1), fieldArr, map);
    }

    public static Object a(Class<?> cls) {
        if (cls == Byte.TYPE) {
            return (byte) 0;
        }
        if (cls == Short.TYPE) {
            return (short) 0;
        }
        if (cls == Integer.TYPE) {
            return 0;
        }
        if (cls == Long.TYPE) {
            return 0L;
        }
        if (cls == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (cls == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (cls == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        return cls == Character.TYPE ? '0' : null;
    }

    public static boolean a(Type[] typeArr, TypeVariable[] typeVariableArr, Type[] typeArr2) {
        if (typeArr2 == null || typeVariableArr.length == 0) {
            return false;
        }
        boolean z = false;
        for (int i2 = 0; i2 < typeArr.length; i2++) {
            Type type = typeArr[i2];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (a(actualTypeArguments, typeVariableArr, typeArr2)) {
                    typeArr[i2] = new c(actualTypeArguments, parameterizedType.getOwnerType(), parameterizedType.getRawType());
                    z = true;
                }
            } else if (type instanceof TypeVariable) {
                boolean z2 = z;
                for (int i3 = 0; i3 < typeVariableArr.length; i3++) {
                    if (type.equals(typeVariableArr[i3])) {
                        typeArr[i2] = typeArr2[i3];
                        z2 = true;
                    }
                }
                z = z2;
            }
        }
        return z;
    }

    public static void a(String str, Class<?> cls) {
        m.put(str, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Class] */
    public static Type a(GenericArrayType genericArrayType) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        String str = "[";
        while (genericComponentType instanceof GenericArrayType) {
            genericComponentType = ((GenericArrayType) genericComponentType).getGenericComponentType();
            str = str + str;
        }
        if (genericComponentType instanceof Class) {
            Class cls = (Class) genericComponentType;
            if (cls.isPrimitive()) {
                try {
                    if (cls == Boolean.TYPE) {
                        genericArrayType = Class.forName(str + "Z");
                    } else if (cls == Character.TYPE) {
                        genericArrayType = Class.forName(str + "C");
                    } else if (cls == Byte.TYPE) {
                        genericArrayType = Class.forName(str + "B");
                    } else if (cls == Short.TYPE) {
                        genericArrayType = Class.forName(str + ExifInterface.R4);
                    } else if (cls == Integer.TYPE) {
                        genericArrayType = Class.forName(str + "I");
                    } else if (cls == Long.TYPE) {
                        genericArrayType = Class.forName(str + "J");
                    } else if (cls == Float.TYPE) {
                        genericArrayType = Class.forName(str + "F");
                    } else {
                        genericArrayType = genericArrayType;
                        if (cls == Double.TYPE) {
                            genericArrayType = Class.forName(str + "D");
                        }
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
        }
        return genericArrayType;
    }
}
