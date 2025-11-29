package com.p168a.p169a.p177f;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONException;
import com.p168a.p169a.JSONObject;
import com.p168a.p169a.PropertyNamingStrategy;
import com.p168a.p169a.p170a.JSONField;
import com.p168a.p169a.p170a.JSONType;
import com.p168a.p169a.p172c.Feature;
import com.p168a.p169a.p172c.JSONScanner;
import com.p168a.p169a.p172c.ParserConfig;
import com.p168a.p169a.p172c.p173a.JavaBeanDeserializer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p174d.CalendarCodec;
import com.p168a.p169a.p174d.SerializeBeanInfo;
import com.p168a.p169a.p174d.SerializerFeature;
import com.tencent.bugly.BUGLY;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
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
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.a.a.f.i */
/* loaded from: classes.dex */
public class TypeUtils {

    /* renamed from: a */
    public static boolean f7858a = false;

    /* renamed from: b */
    public static boolean f7859b = false;

    /* renamed from: c */
    private static boolean f7860c = true;

    /* renamed from: d */
    private static boolean f7861d = false;

    /* renamed from: e */
    private static Method f7862e = null;

    /* renamed from: f */
    private static boolean f7863f = false;

    /* renamed from: g */
    private static Method f7864g = null;

    /* renamed from: h */
    private static boolean f7865h = false;

    /* renamed from: i */
    private static Class<?> f7866i = null;

    /* renamed from: j */
    private static boolean f7867j = false;

    /* renamed from: k */
    private static Class<? extends Annotation> f7868k = null;

    /* renamed from: l */
    private static Class<? extends Annotation> f7869l = null;

    /* renamed from: m */
    private static boolean f7870m = false;

    /* renamed from: n */
    private static Method f7871n = null;

    /* renamed from: o */
    private static boolean f7872o = false;

    /* renamed from: p */
    private static ConcurrentMap<String, Class<?>> f7873p;

    /* renamed from: q */
    private static Class<?> f7874q;

    /* renamed from: r */
    private static boolean f7875r;

    static {
        try {
            f7858a = "true".equals(IOUtils.m16927a("fastjson.compatibleWithJavaBean"));
            f7859b = "true".equals(IOUtils.m16927a("fastjson.compatibleWithFieldName"));
        } catch (Throwable unused) {
        }
        f7873p = new ConcurrentHashMap(16, 0.75f, 1);
        m16907a();
        f7875r = false;
    }

    /* renamed from: a */
    public static String m16896a(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    /* renamed from: b */
    public static Byte m16884b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            return Byte.valueOf(Byte.parseByte(str));
        }
        throw new JSONException("can not cast to byte, value : " + obj);
    }

    /* renamed from: c */
    public static Character m16878c(Object obj) {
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
            throw new JSONException("can not cast to char, value : " + obj);
        }
        throw new JSONException("can not cast to char, value : " + obj);
    }

    /* renamed from: d */
    public static Short m16875d(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            return Short.valueOf(Short.parseShort(str));
        }
        throw new JSONException("can not cast to short, value : " + obj);
    }

    /* renamed from: e */
    public static BigDecimal m16872e(Object obj) {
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
        if (obj2.length() == 0) {
            return null;
        }
        if (!(obj instanceof Map) || ((Map) obj).size() != 0) {
            return new BigDecimal(obj2);
        }
        return null;
    }

    /* renamed from: f */
    public static BigInteger m16869f(Object obj) {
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
        if (obj2.length() == 0 || "null".equals(obj2) || "NULL".equals(obj2)) {
            return null;
        }
        return new BigInteger(obj2);
    }

    /* renamed from: g */
    public static Float m16867g(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (obj instanceof String) {
            String obj2 = obj.toString();
            if (obj2.length() == 0 || "null".equals(obj2) || "NULL".equals(obj2)) {
                return null;
            }
            if (obj2.indexOf(44) != 0) {
                obj2 = obj2.replaceAll(",", "");
            }
            return Float.valueOf(Float.parseFloat(obj2));
        }
        throw new JSONException("can not cast to float, value : " + obj);
    }

    /* renamed from: h */
    public static Double m16865h(Object obj) {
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
            if (obj2.indexOf(44) != 0) {
                obj2 = obj2.replaceAll(",", "");
            }
            return Double.valueOf(Double.parseDouble(obj2));
        }
        throw new JSONException("can not cast to double, value : " + obj);
    }

    /* renamed from: i */
    public static Date m16863i(Object obj) {
        String str;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof Calendar) {
            return ((Calendar) obj).getTime();
        }
        long j = -1;
        if (obj instanceof Number) {
            return new Date(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            JSONScanner fVar = new JSONScanner(str2);
            try {
                if (fVar.m17161b(false)) {
                    return fVar.m17229D().getTime();
                }
                fVar.close();
                if (str2.startsWith("/Date(") && str2.endsWith(")/")) {
                    str2 = str2.substring(6, str2.length() - 2);
                }
                if (str2.indexOf(45) != -1) {
                    if (str2.length() == JSON.f7384e.length()) {
                        str = JSON.f7384e;
                    } else if (str2.length() == 10) {
                        str = "yyyy-MM-dd";
                    } else if (str2.length() == 19) {
                        str = "yyyy-MM-dd HH:mm:ss";
                    } else {
                        str = (str2.length() == 29 && str2.charAt(26) == ':' && str2.charAt(28) == '0') ? "yyyy-MM-dd'T'HH:mm:ss.SSSXXX" : "yyyy-MM-dd HH:mm:ss.SSS";
                    }
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, JSON.f7381b);
                    simpleDateFormat.setTimeZone(JSON.f7380a);
                    try {
                        return simpleDateFormat.parse(str2);
                    } catch (ParseException unused) {
                        throw new JSONException("can not cast to Date, value : " + str2);
                    }
                } else if (str2.length() == 0) {
                    return null;
                } else {
                    j = Long.parseLong(str2);
                }
            } finally {
                fVar.close();
            }
        }
        if (j >= 0) {
            return new Date(j);
        }
        Class<?> cls = obj.getClass();
        if ("oracle.sql.TIMESTAMP".equals(cls.getName())) {
            if (f7862e == null && !f7861d) {
                try {
                    f7862e = cls.getMethod("toJdbc", new Class[0]);
                } catch (NoSuchMethodException unused2) {
                } catch (Throwable th) {
                    f7861d = true;
                    throw th;
                }
                f7861d = true;
            }
            try {
                return (Date) f7862e.invoke(obj, new Object[0]);
            } catch (Exception e) {
                throw new JSONException("can not cast oracle.sql.TIMESTAMP to Date", e);
            }
        } else if ("oracle.sql.DATE".equals(cls.getName())) {
            if (f7864g == null && !f7863f) {
                try {
                    f7864g = cls.getMethod("toJdbc", new Class[0]);
                } catch (NoSuchMethodException unused3) {
                } catch (Throwable th2) {
                    f7863f = true;
                    throw th2;
                }
                f7863f = true;
            }
            try {
                return (Date) f7864g.invoke(obj, new Object[0]);
            } catch (Exception e2) {
                throw new JSONException("can not cast oracle.sql.DATE to Date", e2);
            }
        } else {
            throw new JSONException("can not cast to Date, value : " + obj);
        }
    }

    /* renamed from: j */
    public static java.sql.Date m16862j(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.sql.Date) {
            return (java.sql.Date) obj;
        }
        if (obj instanceof Date) {
            return new java.sql.Date(((Date) obj).getTime());
        }
        if (obj instanceof Calendar) {
            return new java.sql.Date(((Calendar) obj).getTimeInMillis());
        }
        long longValue = obj instanceof Number ? ((Number) obj).longValue() : 0L;
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            if (m16892a(str)) {
                longValue = Long.parseLong(str);
            } else {
                JSONScanner fVar = new JSONScanner(str);
                if (fVar.m17161b(false)) {
                    longValue = fVar.m17229D().getTime().getTime();
                } else {
                    throw new JSONException("can not cast to Timestamp, value : " + str);
                }
            }
        }
        if (longValue > 0) {
            return new java.sql.Date(longValue);
        }
        throw new JSONException("can not cast to Date, value : " + obj);
    }

    /* renamed from: k */
    public static Timestamp m16861k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Calendar) {
            return new Timestamp(((Calendar) obj).getTimeInMillis());
        }
        if (obj instanceof Timestamp) {
            return (Timestamp) obj;
        }
        if (obj instanceof Date) {
            return new Timestamp(((Date) obj).getTime());
        }
        long longValue = obj instanceof Number ? ((Number) obj).longValue() : 0L;
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            if (m16892a(str)) {
                longValue = Long.parseLong(str);
            } else {
                JSONScanner fVar = new JSONScanner(str);
                if (fVar.m17161b(false)) {
                    longValue = fVar.m17229D().getTime().getTime();
                } else {
                    throw new JSONException("can not cast to Timestamp, value : " + str);
                }
            }
        }
        if (longValue > 0) {
            return new Timestamp(longValue);
        }
        throw new JSONException("can not cast to Timestamp, value : " + obj);
    }

    /* renamed from: a */
    public static boolean m16892a(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '+' || charAt == '-') {
                if (i != 0) {
                    return false;
                }
            } else if (charAt < '0' || charAt > '9') {
                return false;
            }
        }
        return true;
    }

    /* renamed from: l */
    public static Long m16860l(Object obj) {
        Calendar calendar = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            if (str.indexOf(44) != 0) {
                str = str.replaceAll(",", "");
            }
            try {
                return Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException unused) {
                JSONScanner fVar = new JSONScanner(str);
                if (fVar.m17161b(false)) {
                    calendar = fVar.m17229D();
                }
                fVar.close();
                if (calendar != null) {
                    return Long.valueOf(calendar.getTimeInMillis());
                }
            }
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.size() == 2 && map.containsKey("andIncrement") && map.containsKey("andDecrement")) {
                Iterator it2 = map.values().iterator();
                it2.next();
                return m16860l(it2.next());
            }
        }
        throw new JSONException("can not cast to long, value : " + obj);
    }

    /* renamed from: m */
    public static Integer m16859m(Object obj) {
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
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            if (str.indexOf(44) != 0) {
                str = str.replaceAll(",", "");
            }
            return Integer.valueOf(Integer.parseInt(str));
        } else if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        } else {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (map.size() == 2 && map.containsKey("andIncrement") && map.containsKey("andDecrement")) {
                    Iterator it2 = map.values().iterator();
                    it2.next();
                    return m16859m(it2.next());
                }
            }
            throw new JSONException("can not cast to int, value : " + obj);
        }
    }

    /* renamed from: n */
    public static byte[] m16858n(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            return IOUtils.m16923b((String) obj);
        }
        throw new JSONException("can not cast to int, value : " + obj);
    }

    /* renamed from: o */
    public static Boolean m16857o(Object obj) {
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
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            if ("true".equalsIgnoreCase(str) || "1".equals(str)) {
                return Boolean.TRUE;
            }
            if (BUGLY.SDK_IS_DEV.equalsIgnoreCase(str) || "0".equals(str)) {
                return Boolean.FALSE;
            }
            if ("Y".equalsIgnoreCase(str) || "T".equals(str)) {
                return Boolean.TRUE;
            }
            if ("F".equalsIgnoreCase(str) || "N".equals(str)) {
                return Boolean.FALSE;
            }
        }
        throw new JSONException("can not cast to boolean, value : " + obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T> T m16895a(Object obj, Class<T> cls, ParserConfig iVar) {
        T t;
        int i = 0;
        if (obj == 0) {
            if (cls == Integer.TYPE) {
                return (T) 0;
            }
            if (cls == Long.TYPE) {
                return (T) 0L;
            }
            if (cls == Short.TYPE) {
                return (T) (short) 0;
            }
            if (cls == Byte.TYPE) {
                return (T) (byte) 0;
            }
            if (cls == Float.TYPE) {
                return (T) Float.valueOf(0.0f);
            }
            if (cls == Double.TYPE) {
                return (T) Double.valueOf(0.0d);
            }
            if (cls == Boolean.TYPE) {
                return (T) Boolean.FALSE;
            }
            return null;
        } else if (cls == null) {
            throw new IllegalArgumentException("clazz is null");
        } else if (cls == obj.getClass()) {
            return obj;
        } else {
            if (!(obj instanceof Map)) {
                if (cls.isArray()) {
                    if (obj instanceof Collection) {
                        Collection<Object> collection = (Collection) obj;
                        T t2 = (T) Array.newInstance(cls.getComponentType(), collection.size());
                        for (Object obj2 : collection) {
                            Array.set(t2, i, m16895a(obj2, (Class<Object>) cls.getComponentType(), iVar));
                            i++;
                        }
                        return t2;
                    } else if (cls == byte[].class) {
                        return (T) m16858n(obj);
                    }
                }
                if (cls.isAssignableFrom(obj.getClass())) {
                    return obj;
                }
                if (cls == Boolean.TYPE || cls == Boolean.class) {
                    return (T) m16857o(obj);
                }
                if (cls == Byte.TYPE || cls == Byte.class) {
                    return (T) m16884b(obj);
                }
                if (cls == Character.TYPE || cls == Character.class) {
                    return (T) m16878c(obj);
                }
                if (cls == Short.TYPE || cls == Short.class) {
                    return (T) m16875d(obj);
                }
                if (cls == Integer.TYPE || cls == Integer.class) {
                    return (T) m16859m(obj);
                }
                if (cls == Long.TYPE || cls == Long.class) {
                    return (T) m16860l(obj);
                }
                if (cls == Float.TYPE || cls == Float.class) {
                    return (T) m16867g(obj);
                }
                if (cls == Double.TYPE || cls == Double.class) {
                    return (T) m16865h(obj);
                }
                if (cls == String.class) {
                    return (T) m16896a(obj);
                }
                if (cls == BigDecimal.class) {
                    return (T) m16872e(obj);
                }
                if (cls == BigInteger.class) {
                    return (T) m16869f(obj);
                }
                if (cls == Date.class) {
                    return (T) m16863i(obj);
                }
                if (cls == java.sql.Date.class) {
                    return (T) m16862j(obj);
                }
                if (cls == Timestamp.class) {
                    return (T) m16861k(obj);
                }
                if (cls.isEnum()) {
                    return (T) m16883b(obj, cls, iVar);
                }
                if (Calendar.class.isAssignableFrom(cls)) {
                    Date i2 = m16863i(obj);
                    if (cls == Calendar.class) {
                        t = (T) Calendar.getInstance(JSON.f7380a, JSON.f7381b);
                    } else {
                        try {
                            t = (T) ((Calendar) cls.newInstance());
                        } catch (Exception e) {
                            throw new JSONException("can not cast to : " + cls.getName(), e);
                        }
                    }
                    ((Calendar) t).setTime(i2);
                    return t;
                } else if (cls.getName().equals("javax.xml.datatype.XMLGregorianCalendar")) {
                    Date i3 = m16863i(obj);
                    Calendar instance = Calendar.getInstance(JSON.f7380a, JSON.f7381b);
                    instance.setTime(i3);
                    return (T) CalendarCodec.f7761a.m16976a(instance);
                } else {
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                            return null;
                        }
                        if (cls == Currency.class) {
                            return (T) Currency.getInstance(str);
                        }
                        if (cls == Locale.class) {
                            return (T) m16882b(str);
                        }
                    }
                    throw new JSONException("can not cast to : " + cls.getName());
                }
            } else if (cls == Map.class) {
                return obj;
            } else {
                Map map = (Map) obj;
                return (cls != Object.class || map.containsKey(JSON.f7382c)) ? (T) m16887a((Map<String, Object>) map, (Class<Object>) cls, iVar) : obj;
            }
        }
    }

    /* renamed from: b */
    public static Locale m16882b(String str) {
        String[] split = str.split("_");
        if (split.length == 1) {
            return new Locale(split[0]);
        }
        if (split.length == 2) {
            return new Locale(split[0], split[1]);
        }
        return new Locale(split[0], split[1], split[2]);
    }

    /* renamed from: b */
    public static <T> T m16883b(Object obj, Class<T> cls, ParserConfig iVar) {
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
        } catch (Exception e) {
            throw new JSONException("can not cast to : " + cls.getName(), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T> T m16893a(Object obj, Type type, ParserConfig iVar) {
        if (obj == 0) {
            return null;
        }
        if (type instanceof Class) {
            return (T) m16895a(obj, (Class<Object>) type, iVar);
        }
        if (type instanceof ParameterizedType) {
            return (T) m16894a(obj, (ParameterizedType) type, iVar);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> T m16894a(java.lang.Object r6, java.lang.reflect.ParameterizedType r7, com.p168a.p169a.p172c.ParserConfig r8) {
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
            java.lang.Object r0 = m16893a(r0, r1, r8)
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
            java.lang.Object r2 = m16893a(r2, r1, r8)
            java.lang.Object r0 = r0.getValue()
            java.lang.Object r0 = m16893a(r0, r4, r8)
            r7.put(r2, r0)
            goto L_0x0082
        L_0x00a2:
            return r7
        L_0x00a3:
            boolean r1 = r6 instanceof java.lang.String
            if (r1 == 0) goto L_0x00b2
            r1 = r6
            java.lang.String r1 = (java.lang.String) r1
            int r1 = r1.length()
            if (r1 != 0) goto L_0x00b2
            r6 = 0
            return r6
        L_0x00b2:
            java.lang.reflect.Type[] r1 = r7.getActualTypeArguments()
            int r1 = r1.length
            if (r1 != r3) goto L_0x00c8
            java.lang.reflect.Type[] r1 = r7.getActualTypeArguments()
            r1 = r1[r2]
            boolean r1 = r1 instanceof java.lang.reflect.WildcardType
            if (r1 == 0) goto L_0x00c8
            java.lang.Object r6 = m16893a(r6, r0, r8)
            return r6
        L_0x00c8:
            com.a.a.d r6 = new com.a.a.d
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "can not cast to : "
            r8.append(r0)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p177f.TypeUtils.m16894a(java.lang.Object, java.lang.reflect.ParameterizedType, com.a.a.c.i):java.lang.Object");
    }

    /* renamed from: a */
    public static <T> T m16887a(Map<String, Object> map, Class<T> cls, ParserConfig iVar) {
        JSONObject eVar;
        int i = 0;
        try {
            if (cls == StackTraceElement.class) {
                String str = (String) map.get("className");
                String str2 = (String) map.get("methodName");
                String str3 = (String) map.get("fileName");
                Number number = (Number) map.get("lineNumber");
                if (number != null) {
                    i = number.intValue();
                }
                return (T) new StackTraceElement(str, str2, str3, i);
            }
            Object obj = map.get(JSON.f7382c);
            JavaBeanDeserializer nVar = null;
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (iVar == null) {
                    iVar = ParserConfig.f7587c;
                }
                Class<?> a = iVar.m17140a(str4, (Class<?>) null);
                if (a == null) {
                    throw new ClassNotFoundException(str4 + " not found");
                } else if (!a.equals(cls)) {
                    return (T) m16887a(map, (Class<Object>) a, iVar);
                }
            }
            if (cls.isInterface()) {
                if (map instanceof JSONObject) {
                    eVar = (JSONObject) map;
                } else {
                    eVar = new JSONObject(map);
                }
                if (iVar == null) {
                    iVar = ParserConfig.m17146a();
                }
                return iVar.m17135b().m16921a((IdentityHashMap<Type, ObjectDeserializer>) cls) != null ? (T) JSON.m17440a(JSON.m17447a(eVar), cls) : (T) Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, eVar);
            }
            if (cls == Locale.class) {
                Object obj2 = map.get("language");
                Object obj3 = map.get("country");
                if (obj2 instanceof String) {
                    String str5 = (String) obj2;
                    if (obj3 instanceof String) {
                        return (T) new Locale(str5, (String) obj3);
                    }
                    if (obj3 == null) {
                        return (T) new Locale(str5);
                    }
                }
            }
            if (cls == String.class && (map instanceof JSONObject)) {
                return (T) map.toString();
            }
            if (iVar == null) {
                iVar = ParserConfig.m17146a();
            }
            ObjectDeserializer a2 = iVar.m17138a(cls);
            if (a2 instanceof JavaBeanDeserializer) {
                nVar = (JavaBeanDeserializer) a2;
            }
            if (nVar != null) {
                return (T) nVar.m17249a(map, iVar);
            }
            throw new JSONException("can not get javaBeanDeserializer. " + cls.getName());
        } catch (Exception e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    /* renamed from: a */
    private static void m16907a() {
        Class<?>[] clsArr;
        f7873p.put("byte", Byte.TYPE);
        f7873p.put("short", Short.TYPE);
        f7873p.put("int", Integer.TYPE);
        f7873p.put("long", Long.TYPE);
        f7873p.put("float", Float.TYPE);
        f7873p.put("double", Double.TYPE);
        f7873p.put("boolean", Boolean.TYPE);
        f7873p.put("char", Character.TYPE);
        f7873p.put("[byte", byte[].class);
        f7873p.put("[short", short[].class);
        f7873p.put("[int", int[].class);
        f7873p.put("[long", long[].class);
        f7873p.put("[float", float[].class);
        f7873p.put("[double", double[].class);
        f7873p.put("[boolean", boolean[].class);
        f7873p.put("[char", char[].class);
        f7873p.put("[B", byte[].class);
        f7873p.put("[S", short[].class);
        f7873p.put("[I", int[].class);
        f7873p.put("[J", long[].class);
        f7873p.put("[F", float[].class);
        f7873p.put("[D", double[].class);
        f7873p.put("[C", char[].class);
        f7873p.put("[Z", boolean[].class);
        for (Class<?> cls : new Class[]{Object.class, Cloneable.class, m16877c("java.lang.AutoCloseable"), Exception.class, RuntimeException.class, IllegalAccessError.class, IllegalAccessException.class, IllegalArgumentException.class, IllegalMonitorStateException.class, IllegalStateException.class, IllegalThreadStateException.class, IndexOutOfBoundsException.class, InstantiationError.class, InstantiationException.class, InternalError.class, InterruptedException.class, LinkageError.class, NegativeArraySizeException.class, NoClassDefFoundError.class, NoSuchFieldError.class, NoSuchFieldException.class, NoSuchMethodError.class, NoSuchMethodException.class, NullPointerException.class, NumberFormatException.class, OutOfMemoryError.class, SecurityException.class, StackOverflowError.class, StringIndexOutOfBoundsException.class, TypeNotPresentException.class, VerifyError.class, StackTraceElement.class, HashMap.class, Hashtable.class, TreeMap.class, IdentityHashMap.class, WeakHashMap.class, LinkedHashMap.class, HashSet.class, LinkedHashSet.class, TreeSet.class, TimeUnit.class, ConcurrentHashMap.class, m16877c("java.util.concurrent.ConcurrentSkipListMap"), m16877c("java.util.concurrent.ConcurrentSkipListSet"), AtomicInteger.class, AtomicLong.class, Collections.EMPTY_MAP.getClass(), BitSet.class, Calendar.class, Date.class, Locale.class, UUID.class, Time.class, java.sql.Date.class, Timestamp.class, SimpleDateFormat.class, JSONObject.class}) {
            if (cls != null) {
                f7873p.put(cls.getName(), cls);
            }
        }
        for (String str : new String[]{"java.awt.Rectangle", "java.awt.Point", "java.awt.Font", "java.awt.Color"}) {
            Class<?> c = m16877c(str);
            if (c == null) {
                break;
            }
            f7873p.put(c.getName(), c);
        }
        for (String str2 : new String[]{"org.springframework.util.LinkedMultiValueMap", "org.springframework.util.LinkedCaseInsensitiveMap", "org.springframework.remoting.support.RemoteInvocation", "org.springframework.remoting.support.RemoteInvocationResult"}) {
            Class<?> c2 = m16877c(str2);
            if (c2 != null) {
                f7873p.put(c2.getName(), c2);
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    public static Class<?> m16877c(String str) {
        return m16891a(str, (ClassLoader) null);
    }

    /* renamed from: a */
    public static boolean m16906a(Class<?> cls) {
        if (f7874q == null && !f7875r) {
            try {
                f7874q = Class.forName("java.nio.file.Path");
            } catch (Throwable unused) {
                f7875r = true;
            }
        }
        Class<?> cls2 = f7874q;
        if (cls2 != null) {
            return cls2.isAssignableFrom(cls);
        }
        return false;
    }

    /* renamed from: d */
    public static Class<?> m16874d(String str) {
        return f7873p.get(str);
    }

    /* renamed from: a */
    public static Class<?> m16891a(String str, ClassLoader classLoader) {
        if (str == null || str.length() == 0) {
            return null;
        }
        Class<?> cls = f7873p.get(str);
        if (cls != null) {
            return cls;
        }
        if (str.charAt(0) == '[') {
            return Array.newInstance(m16891a(str.substring(1), classLoader), 0).getClass();
        }
        if (str.startsWith("L") && str.endsWith(";")) {
            return m16891a(str.substring(1, str.length() - 1), classLoader);
        }
        if (classLoader != null) {
            try {
                cls = classLoader.loadClass(str);
                f7873p.put(str, cls);
                return cls;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (!(contextClassLoader == null || contextClassLoader == classLoader)) {
                Class<?> loadClass = contextClassLoader.loadClass(str);
                try {
                    f7873p.put(str, loadClass);
                    return loadClass;
                } catch (Throwable unused) {
                    cls = loadClass;
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            cls = Class.forName(str);
            f7873p.put(str, cls);
            return cls;
        } catch (Throwable unused3) {
            return cls;
        }
    }

    /* renamed from: a */
    public static SerializeBeanInfo m16901a(Class<?> cls, Map<String, String> map, PropertyNamingStrategy lVar) {
        return m16899a(cls, map, lVar, false);
    }

    /* renamed from: a */
    public static SerializeBeanInfo m16899a(Class<?> cls, Map<String, String> map, PropertyNamingStrategy lVar, boolean z) {
        String str;
        String str2;
        int i;
        String[] strArr;
        List<FieldInfo> list;
        List<FieldInfo> list2;
        JSONType dVar = (JSONType) cls.getAnnotation(JSONType.class);
        if (dVar != null) {
            String[] b = dVar.m17416b();
            String j = dVar.m17408j();
            if (j.length() == 0) {
                j = null;
            }
            int a = SerializerFeature.m16997a(dVar.m17413e());
            String str3 = null;
            for (Class<? super Object> superclass = cls.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                JSONType dVar2 = (JSONType) superclass.getAnnotation(JSONType.class);
                if (dVar2 == null) {
                    break;
                }
                str3 = dVar2.m17407k();
                if (str3.length() != 0) {
                    break;
                }
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                JSONType dVar3 = (JSONType) cls2.getAnnotation(JSONType.class);
                if (dVar3 != null) {
                    str3 = dVar3.m17407k();
                    if (str3.length() != 0) {
                        break;
                    }
                }
            }
            if (str3 == null || str3.length() != 0) {
                strArr = b;
                i = a;
                str = str3;
                str2 = j;
            } else {
                str = null;
                strArr = b;
                str2 = j;
                i = a;
            }
        } else {
            strArr = null;
            str2 = null;
            str = null;
            i = 0;
        }
        HashMap hashMap = new HashMap();
        ParserConfig.m17142a(cls, hashMap);
        if (z) {
            list = m16898a(cls, map, false, lVar);
        } else {
            list = m16905a(cls, dVar, map, hashMap, false, lVar);
        }
        FieldInfo[] cVarArr = new FieldInfo[list.size()];
        list.toArray(cVarArr);
        if (strArr == null || strArr.length == 0) {
            ArrayList arrayList = new ArrayList(list);
            Collections.sort(arrayList);
            list2 = arrayList;
        } else if (z) {
            list2 = m16898a(cls, map, true, lVar);
        } else {
            list2 = m16905a(cls, dVar, map, hashMap, true, lVar);
        }
        FieldInfo[] cVarArr2 = new FieldInfo[list2.size()];
        list2.toArray(cVarArr2);
        return new SerializeBeanInfo(cls, dVar, str2, str, i, cVarArr, Arrays.equals(cVarArr2, cVarArr) ? cVarArr : cVarArr2);
    }

    /* renamed from: a */
    public static List<FieldInfo> m16898a(Class<?> cls, Map<String, String> map, boolean z, PropertyNamingStrategy lVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
            m16900a(cls2, map, lVar, linkedHashMap, cls2.getDeclaredFields());
        }
        return m16897a(cls, z, linkedHashMap);
    }

    /* renamed from: a */
    public static List<FieldInfo> m16905a(Class<?> cls, JSONType dVar, Map<String, String> map, Map<String, Field> map2, boolean z, PropertyNamingStrategy lVar) {
        int i;
        int i2;
        int i3;
        int i4;
        LinkedHashMap linkedHashMap;
        String str;
        Method method;
        char c;
        LinkedHashMap linkedHashMap2;
        Class<?> cls2;
        String str2;
        JSONField bVar;
        int i5;
        int i6;
        int i7;
        String str3;
        String str4;
        JSONField bVar2;
        PropertyNamingStrategy lVar2;
        char charAt;
        String str5;
        String str6;
        Class<?> cls3 = cls;
        Map<String, String> map3 = map;
        Map<String, Field> map4 = map2;
        PropertyNamingStrategy lVar3 = lVar;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Method[] methods = cls.getMethods();
        int length = methods.length;
        int i8 = 0;
        while (i8 < length) {
            Method method2 = methods[i8];
            String name = method2.getName();
            String str7 = null;
            if (Modifier.isStatic(method2.getModifiers())) {
                i = i8;
                length = length;
                methods = methods;
                linkedHashMap3 = linkedHashMap3;
            } else if (method2.getReturnType().equals(Void.TYPE)) {
                i = i8;
                length = length;
                methods = methods;
                linkedHashMap3 = linkedHashMap3;
            } else if (method2.getParameterTypes().length != 0) {
                i = i8;
                length = length;
                methods = methods;
                linkedHashMap3 = linkedHashMap3;
            } else if (method2.getReturnType() == ClassLoader.class) {
                i = i8;
                length = length;
                methods = methods;
                linkedHashMap3 = linkedHashMap3;
            } else if (!method2.getName().equals("getMetaClass") || !method2.getReturnType().getName().equals("groovy.lang.MetaClass")) {
                JSONField bVar3 = (JSONField) method2.getAnnotation(JSONField.class);
                JSONField a = bVar3 == null ? m16902a(cls3, method2) : bVar3;
                if (a == null) {
                    i = i8;
                    length = length;
                    methods = methods;
                    linkedHashMap = linkedHashMap3;
                    i4 = 0;
                    i3 = 0;
                    i2 = 0;
                } else if (!a.m17429d()) {
                    i = i8;
                    length = length;
                    methods = methods;
                    linkedHashMap3 = linkedHashMap3;
                } else {
                    i4 = a.m17432a();
                    i3 = SerializerFeature.m16997a(a.m17427f());
                    i2 = Feature.m17232a(a.m17426g());
                    if (a.m17431b().length() != 0) {
                        String b = a.m17431b();
                        if (map3 != null) {
                            String str8 = map3.get(b);
                            if (str8 == null) {
                                i = i8;
                                length = length;
                                methods = methods;
                                linkedHashMap3 = linkedHashMap3;
                            } else {
                                str6 = str8;
                            }
                        } else {
                            str6 = b;
                        }
                        i = i8;
                        length = length;
                        methods = methods;
                        linkedHashMap3.put(str6, new FieldInfo(str6, method2, null, cls, null, i4, i3, i2, a, null, null));
                        linkedHashMap3 = linkedHashMap3;
                        lVar3 = lVar;
                    } else {
                        i = i8;
                        length = length;
                        methods = methods;
                        linkedHashMap = linkedHashMap3;
                        if (a.m17425h().length() != 0) {
                            str7 = a.m17425h();
                        }
                    }
                }
                if (!name.startsWith("get")) {
                    str = name;
                    method = method2;
                    linkedHashMap2 = linkedHashMap;
                    c = 'f';
                } else if (name.length() < 4) {
                    linkedHashMap3 = linkedHashMap;
                    lVar3 = lVar;
                } else if (name.equals("getClass")) {
                    linkedHashMap3 = linkedHashMap;
                    lVar3 = lVar;
                } else if (!name.equals("getDeclaringClass") || !cls.isEnum()) {
                    char charAt2 = name.charAt(3);
                    if (Character.isUpperCase(charAt2) || charAt2 > 512) {
                        if (f7858a) {
                            str5 = m16871e(name.substring(3));
                        } else {
                            str5 = Character.toLowerCase(name.charAt(3)) + name.substring(4);
                        }
                        str4 = m16886a(map4, name, str5, 3);
                    } else if (charAt2 == '_') {
                        str4 = name.substring(4);
                    } else if (charAt2 == 'f') {
                        str4 = name.substring(3);
                    } else if (name.length() < 5 || !Character.isUpperCase(name.charAt(4))) {
                        linkedHashMap3 = linkedHashMap;
                        lVar3 = lVar;
                    } else {
                        str4 = m16871e(name.substring(3));
                    }
                    if (m16904a(cls3, str4)) {
                        linkedHashMap3 = linkedHashMap;
                        lVar3 = lVar;
                    } else {
                        Field a2 = ParserConfig.m17139a(str4, map4);
                        Field a3 = (a2 != null || str4.length() <= 1 || (charAt = str4.charAt(1)) < 'A' || charAt > 'Z') ? a2 : ParserConfig.m17139a(m16871e(name.substring(3)), map4);
                        if (a3 != null) {
                            JSONField bVar4 = (JSONField) a3.getAnnotation(JSONField.class);
                            if (bVar4 == null) {
                                bVar2 = bVar4;
                            } else if (!bVar4.m17429d()) {
                                linkedHashMap3 = linkedHashMap;
                                lVar3 = lVar;
                            } else {
                                int a4 = bVar4.m17432a();
                                int a5 = SerializerFeature.m16997a(bVar4.m17427f());
                                int a6 = Feature.m17232a(bVar4.m17426g());
                                if (bVar4.m17431b().length() != 0) {
                                    str4 = bVar4.m17431b();
                                    if (map3 != null && (str4 = map3.get(str4)) == null) {
                                        linkedHashMap3 = linkedHashMap;
                                        lVar3 = lVar;
                                    }
                                }
                                if (bVar4.m17425h().length() != 0) {
                                    bVar2 = bVar4;
                                    i4 = a4;
                                    i3 = a5;
                                    i2 = a6;
                                    str7 = bVar4.m17425h();
                                } else {
                                    bVar2 = bVar4;
                                    i4 = a4;
                                    i3 = a5;
                                    i2 = a6;
                                }
                            }
                        } else {
                            bVar2 = null;
                        }
                        if (map3 != null) {
                            str4 = map3.get(str4);
                            if (str4 == null) {
                                linkedHashMap3 = linkedHashMap;
                                lVar3 = lVar;
                            } else {
                                linkedHashMap2 = linkedHashMap;
                                lVar2 = lVar;
                            }
                        } else {
                            linkedHashMap2 = linkedHashMap;
                            lVar2 = lVar;
                        }
                        String a7 = lVar2 != null ? lVar2.m16824a(str4) : str4;
                        str = name;
                        method = method2;
                        c = 'f';
                        linkedHashMap2.put(a7, new FieldInfo(a7, method2, a3, cls, null, i4, i3, i2, a, bVar2, str7));
                    }
                } else {
                    linkedHashMap3 = linkedHashMap;
                    lVar3 = lVar;
                }
                if (!str.startsWith("is")) {
                    linkedHashMap3 = linkedHashMap2;
                    map3 = map;
                    lVar3 = lVar;
                } else if (str.length() < 3) {
                    linkedHashMap3 = linkedHashMap2;
                    map3 = map;
                    lVar3 = lVar;
                } else if (method.getReturnType() == Boolean.TYPE || method.getReturnType() == Boolean.class) {
                    char charAt3 = str.charAt(2);
                    if (Character.isUpperCase(charAt3)) {
                        if (f7858a) {
                            str3 = m16871e(str.substring(2));
                        } else {
                            str3 = Character.toLowerCase(str.charAt(2)) + str.substring(3);
                        }
                        str2 = m16886a(map4, str, str3, 2);
                        cls2 = cls;
                    } else if (charAt3 == '_') {
                        str2 = str.substring(3);
                        cls2 = cls;
                    } else if (charAt3 == c) {
                        str2 = str.substring(2);
                        cls2 = cls;
                    } else {
                        linkedHashMap3 = linkedHashMap2;
                        map3 = map;
                        lVar3 = lVar;
                    }
                    if (m16904a(cls2, str2)) {
                        linkedHashMap3 = linkedHashMap2;
                        map3 = map;
                        lVar3 = lVar;
                    } else {
                        Field a8 = ParserConfig.m17139a(str2, map4);
                        Field a9 = a8 == null ? ParserConfig.m17139a(str, map4) : a8;
                        if (a9 != null) {
                            JSONField bVar5 = (JSONField) a9.getAnnotation(JSONField.class);
                            if (bVar5 == null) {
                                map3 = map;
                                bVar = bVar5;
                                i7 = i4;
                                i6 = i3;
                                i5 = i2;
                            } else if (!bVar5.m17429d()) {
                                linkedHashMap3 = linkedHashMap2;
                                map3 = map;
                                lVar3 = lVar;
                            } else {
                                int a10 = bVar5.m17432a();
                                int a11 = SerializerFeature.m16997a(bVar5.m17427f());
                                int a12 = Feature.m17232a(bVar5.m17426g());
                                if (bVar5.m17431b().length() != 0) {
                                    str2 = bVar5.m17431b();
                                    map3 = map;
                                    if (map3 != null && (str2 = map3.get(str2)) == null) {
                                        linkedHashMap3 = linkedHashMap2;
                                        lVar3 = lVar;
                                    }
                                } else {
                                    map3 = map;
                                }
                                if (bVar5.m17425h().length() != 0) {
                                    bVar = bVar5;
                                    i6 = a11;
                                    i5 = a12;
                                    str7 = bVar5.m17425h();
                                    i7 = a10;
                                } else {
                                    bVar = bVar5;
                                    i7 = a10;
                                    i6 = a11;
                                    i5 = a12;
                                }
                            }
                        } else {
                            map3 = map;
                            i7 = i4;
                            i6 = i3;
                            i5 = i2;
                            bVar = null;
                        }
                        if (map3 != null) {
                            str2 = map3.get(str2);
                            if (str2 == null) {
                                linkedHashMap3 = linkedHashMap2;
                                lVar3 = lVar;
                            } else {
                                lVar3 = lVar;
                            }
                        } else {
                            lVar3 = lVar;
                        }
                        String a13 = lVar3 != null ? lVar3.m16824a(str2) : str2;
                        if (linkedHashMap2.containsKey(a13)) {
                            linkedHashMap3 = linkedHashMap2;
                        } else {
                            linkedHashMap3 = linkedHashMap2;
                            linkedHashMap3.put(a13, new FieldInfo(a13, method, a9, cls, null, i7, i6, i5, a, bVar, str7));
                        }
                    }
                } else {
                    linkedHashMap3 = linkedHashMap2;
                    map3 = map;
                    lVar3 = lVar;
                }
            } else {
                i = i8;
                length = length;
                methods = methods;
                linkedHashMap3 = linkedHashMap3;
            }
            i8 = i + 1;
            cls3 = cls;
            map4 = map2;
        }
        m16900a(cls, map3, lVar3, linkedHashMap3, cls.getFields());
        return m16897a(cls, z, linkedHashMap3);
    }

    /* renamed from: a */
    private static List<FieldInfo> m16897a(Class<?> cls, boolean z, Map<String, FieldInfo> map) {
        String[] strArr;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        JSONType dVar = (JSONType) cls.getAnnotation(JSONType.class);
        if (dVar != null) {
            strArr = dVar.m17416b();
            if (strArr != null && strArr.length == map.size()) {
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z2 = true;
                        break;
                    } else if (!map.containsKey(strArr[i])) {
                        z2 = false;
                        break;
                    } else {
                        i++;
                    }
                }
            } else {
                z2 = false;
            }
        } else {
            strArr = null;
            z2 = false;
        }
        if (z2) {
            for (String str : strArr) {
                arrayList.add(map.get(str));
            }
        } else {
            for (FieldInfo cVar : map.values()) {
                arrayList.add(cVar);
            }
            if (z) {
                Collections.sort(arrayList);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static void m16900a(Class<?> cls, Map<String, String> map, PropertyNamingStrategy lVar, Map<String, FieldInfo> map2, Field[] fieldArr) {
        String str;
        int i;
        int i2;
        int i3;
        for (Field field : fieldArr) {
            if (!Modifier.isStatic(field.getModifiers())) {
                JSONField bVar = (JSONField) field.getAnnotation(JSONField.class);
                String name = field.getName();
                if (bVar == null) {
                    str = null;
                    i3 = 0;
                    i2 = 0;
                    i = 0;
                } else if (bVar.m17429d()) {
                    int a = bVar.m17432a();
                    int a2 = SerializerFeature.m16997a(bVar.m17427f());
                    int a3 = Feature.m17232a(bVar.m17426g());
                    if (bVar.m17431b().length() != 0) {
                        name = bVar.m17431b();
                    }
                    if (bVar.m17425h().length() != 0) {
                        str = bVar.m17425h();
                        i3 = a;
                        i2 = a2;
                        i = a3;
                    } else {
                        str = null;
                        i3 = a;
                        i2 = a2;
                        i = a3;
                    }
                }
                if (map == null || (name = map.get(name)) != null) {
                    String a4 = lVar != null ? lVar.m16824a(name) : name;
                    if (!map2.containsKey(a4)) {
                        map2.put(a4, new FieldInfo(a4, null, field, cls, null, i3, i2, i, null, bVar, str));
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static String m16886a(Map<String, Field> map, String str, String str2, int i) {
        if (!f7859b || map.containsKey(str2)) {
            return str2;
        }
        String substring = str.substring(i);
        return map.containsKey(substring) ? substring : str2;
    }

    /* renamed from: a */
    public static JSONField m16902a(Class<?> cls, Method method) {
        Method[] methods;
        boolean z;
        JSONField bVar;
        Method[] methods2;
        boolean z2;
        JSONField bVar2;
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length > 0) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            for (Class<?> cls2 : interfaces) {
                for (Method method2 : cls2.getMethods()) {
                    Class<?>[] parameterTypes2 = method2.getParameterTypes();
                    if (parameterTypes2.length == parameterTypes.length && method2.getName().equals(method.getName())) {
                        int i = 0;
                        while (true) {
                            if (i >= parameterTypes.length) {
                                z2 = true;
                                break;
                            } else if (!parameterTypes2[i].equals(parameterTypes[i])) {
                                z2 = false;
                                break;
                            } else {
                                i++;
                            }
                        }
                        if (z2 && (bVar2 = (JSONField) method2.getAnnotation(JSONField.class)) != null) {
                            return bVar2;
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
                    int i2 = 0;
                    while (true) {
                        if (i2 >= parameterTypes3.length) {
                            z = true;
                            break;
                        } else if (!parameterTypes4[i2].equals(parameterTypes3[i2])) {
                            z = false;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (z && (bVar = (JSONField) method3.getAnnotation(JSONField.class)) != null) {
                        return bVar;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m16904a(Class<?> cls, String str) {
        JSONType dVar = (JSONType) cls.getAnnotation(JSONType.class);
        if (dVar != null) {
            String[] c = dVar.m17415c();
            if (c.length > 0) {
                for (String str2 : c) {
                    if (str.equals(str2)) {
                        return false;
                    }
                }
                return true;
            }
            for (String str3 : dVar.m17414d()) {
                if (str.equals(str3)) {
                    return true;
                }
            }
        }
        return (cls.getSuperclass() == Object.class || cls.getSuperclass() == null || !m16904a(cls.getSuperclass(), str)) ? false : true;
    }

    /* renamed from: a */
    public static boolean m16888a(Type type) {
        Type genericSuperclass;
        if (type instanceof ParameterizedType) {
            return true;
        }
        if (!(type instanceof Class) || (genericSuperclass = ((Class) type).getGenericSuperclass()) == Object.class) {
            return false;
        }
        return m16888a(genericSuperclass);
    }

    /* renamed from: b */
    public static Type m16880b(Type type) {
        return (!(type instanceof ParameterizedType) && (type instanceof Class)) ? m16880b(((Class) type).getGenericSuperclass()) : type;
    }

    /* renamed from: c */
    public static Type m16876c(Type type) {
        if (!f7865h) {
            try {
                f7866i = Class.forName("java.util.Optional");
            } catch (Exception unused) {
            } catch (Throwable th) {
                f7865h = true;
                throw th;
            }
            f7865h = true;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            if (parameterizedType.getRawType() == f7866i) {
                return parameterizedType.getActualTypeArguments()[0];
            }
        }
        return type;
    }

    /* renamed from: d */
    public static Class<?> m16873d(Type type) {
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return m16873d(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            return (Class) ((TypeVariable) type).getBounds()[0];
        }
        return Object.class;
    }

    /* renamed from: a */
    public static Field m16903a(Class<?> cls, String str, Field[] fieldArr) {
        for (Field field : fieldArr) {
            if (str.equals(field.getName())) {
                return field;
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null || superclass == Object.class) {
            return null;
        }
        return m16903a(superclass, str, superclass.getDeclaredFields());
    }

    /* renamed from: b */
    public static int m16885b(Class<?> cls) {
        JSONType dVar = (JSONType) cls.getAnnotation(JSONType.class);
        if (dVar == null) {
            return 0;
        }
        return Feature.m17232a(dVar.m17412f());
    }

    /* renamed from: e */
    public static String m16871e(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        if (str.length() > 1 && Character.isUpperCase(str.charAt(1)) && Character.isUpperCase(str.charAt(0))) {
            return str;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = Character.toLowerCase(charArray[0]);
        return new String(charArray);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m16890a(AccessibleObject accessibleObject) {
        if (f7860c && !accessibleObject.isAccessible()) {
            try {
                accessibleObject.setAccessible(true);
            } catch (AccessControlException unused) {
                f7860c = false;
            }
        }
    }

    /* renamed from: e */
    public static Type m16870e(Type type) {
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
                    type2 = m16870e(cls.getGenericSuperclass());
                }
            }
            type2 = null;
        }
        return type2 == null ? Object.class : type2;
    }

    /* renamed from: f */
    public static Class<?> m16868f(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return Object.class;
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
            if (upperBounds.length == 1) {
                type2 = upperBounds[0];
            }
        }
        if (type2 instanceof Class) {
            Class<?> cls = (Class) type2;
            if (Modifier.isPublic(cls.getModifiers())) {
                return cls;
            }
            throw new JSONException("can not create ASMParser");
        }
        throw new JSONException("can not create ASMParser");
    }

    /* renamed from: g */
    public static Collection m16866g(Type type) {
        Type type2;
        Class<?> h = m16864h(type);
        if (h == AbstractCollection.class || h == Collection.class) {
            return new ArrayList();
        }
        if (h.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (h.isAssignableFrom(LinkedHashSet.class)) {
            return new LinkedHashSet();
        }
        if (h.isAssignableFrom(TreeSet.class)) {
            return new TreeSet();
        }
        if (h.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        if (h.isAssignableFrom(EnumSet.class)) {
            if (type instanceof ParameterizedType) {
                type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            } else {
                type2 = Object.class;
            }
            return EnumSet.noneOf(type2);
        }
        try {
            return (Collection) h.newInstance();
        } catch (Exception unused) {
            throw new JSONException("create instance error, class " + h.getName());
        }
    }

    /* renamed from: h */
    public static Class<?> m16864h(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return m16864h(((ParameterizedType) type).getRawType());
        }
        throw new JSONException("TODO");
    }

    /* renamed from: c */
    public static boolean m16879c(Class<?> cls) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            String name = cls2.getName();
            if (name.equals("net.sf.cglib.proxy.Factory") || name.equals("org.springframework.cglib.proxy.Factory") || name.equals("javassist.util.proxy.ProxyObject") || name.equals("org.apache.ibatis.javassist.util.proxy.ProxyObject")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m16889a(Method method) {
        if (method == null) {
            return false;
        }
        if (!f7867j) {
            try {
                f7868k = Class.forName("java.beans.Transient");
            } catch (Exception unused) {
            } catch (Throwable th) {
                f7867j = true;
                throw th;
            }
            f7867j = true;
        }
        Class<? extends Annotation> cls = f7868k;
        return (cls == null || method.getAnnotation(cls) == null) ? false : true;
    }

    /* renamed from: b */
    public static boolean m16881b(Method method) {
        if (method == null) {
            return false;
        }
        if (f7869l == null && !f7870m) {
            try {
                f7869l = Class.forName("javax.persistence.OneToMany");
            } catch (Throwable unused) {
                f7870m = true;
            }
        }
        Class<? extends Annotation> cls = f7869l;
        if (cls == null) {
            return false;
        }
        return method.isAnnotationPresent(cls);
    }

    /* renamed from: p */
    public static boolean m16856p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (f7871n == null && !f7872o) {
            try {
                f7871n = Class.forName("org.hibernate.Hibernate").getMethod("isInitialized", Object.class);
            } catch (Throwable unused) {
                f7872o = true;
            }
        }
        Method method = f7871n;
        if (method != null) {
            try {
                return ((Boolean) method.invoke(null, obj)).booleanValue();
            } catch (Throwable unused2) {
            }
        }
        return true;
    }
}
