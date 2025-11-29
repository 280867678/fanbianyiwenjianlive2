package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.umeng.commonsdk.proguard.C16041ao;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/* renamed from: com.fasterxml.jackson.databind.util.d */
/* loaded from: classes3.dex */
public class C5102d {
    /* renamed from: a */
    public static String m52820a(AnnotatedMethod annotatedMethod, boolean z) {
        String name = annotatedMethod.getName();
        String b = m52817b(annotatedMethod, name, z);
        return b == null ? m52821a(annotatedMethod, name, z) : b;
    }

    /* renamed from: a */
    public static String m52821a(AnnotatedMethod annotatedMethod, String str, boolean z) {
        if (!str.startsWith("get")) {
            return null;
        }
        if ("getCallbacks".equals(str)) {
            if (m52822a(annotatedMethod)) {
                return null;
            }
        } else if ("getMetaClass".equals(str) && m52814c(annotatedMethod)) {
            return null;
        }
        if (z) {
            return m52815b(str, 3);
        }
        return m52819a(str, 3);
    }

    /* renamed from: b */
    public static String m52817b(AnnotatedMethod annotatedMethod, String str, boolean z) {
        if (!str.startsWith(C16041ao.f49850ac)) {
            return null;
        }
        Class<?> rawType = annotatedMethod.getRawType();
        if (rawType != Boolean.class && rawType != Boolean.TYPE) {
            return null;
        }
        if (z) {
            return m52815b(str, 2);
        }
        return m52819a(str, 2);
    }

    @Deprecated
    /* renamed from: b */
    public static String m52816b(AnnotatedMethod annotatedMethod, boolean z) {
        String c = m52813c(annotatedMethod, "set", z);
        if (c == null) {
            return null;
        }
        if (!"metaClass".equals(c) || !m52818b(annotatedMethod)) {
            return c;
        }
        return null;
    }

    /* renamed from: c */
    public static String m52813c(AnnotatedMethod annotatedMethod, String str, boolean z) {
        String name = annotatedMethod.getName();
        if (!name.startsWith(str)) {
            return null;
        }
        if (z) {
            return m52815b(name, str.length());
        }
        return m52819a(name, str.length());
    }

    /* renamed from: a */
    public static Object m52823a(JavaType javaType) {
        Class<?> rawClass = javaType.getRawClass();
        Class<?> l = C5105g.m52756l(rawClass);
        if (l != null) {
            return C5105g.m52758j(l);
        }
        if (javaType.isContainerType() || javaType.isReferenceType()) {
            return JsonInclude.Include.NON_EMPTY;
        }
        if (rawClass == String.class) {
            return "";
        }
        if (javaType.isTypeOrSubTypeOf(Date.class)) {
            return new Date(0L);
        }
        if (!javaType.isTypeOrSubTypeOf(Calendar.class)) {
            return null;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(0L);
        return gregorianCalendar;
    }

    /* renamed from: a */
    protected static boolean m52822a(AnnotatedMethod annotatedMethod) {
        String o;
        Class<?> rawType = annotatedMethod.getRawType();
        if (!rawType.isArray() || (o = C5105g.m52753o(rawType.getComponentType())) == null || !o.contains(".cglib")) {
            return false;
        }
        return o.startsWith("net.sf.cglib") || o.startsWith("org.hibernate.repackage.cglib") || o.startsWith("org.springframework.cglib");
    }

    /* renamed from: b */
    protected static boolean m52818b(AnnotatedMethod annotatedMethod) {
        String o = C5105g.m52753o(annotatedMethod.getRawParameterType(0));
        return o != null && o.startsWith("groovy.lang");
    }

    /* renamed from: c */
    protected static boolean m52814c(AnnotatedMethod annotatedMethod) {
        String o = C5105g.m52753o(annotatedMethod.getRawType());
        return o != null && o.startsWith("groovy.lang");
    }

    /* renamed from: a */
    protected static String m52819a(String str, int i) {
        int length = str.length();
        if (length == i) {
            return null;
        }
        char charAt = str.charAt(i);
        char lowerCase = Character.toLowerCase(charAt);
        if (charAt == lowerCase) {
            return str.substring(i);
        }
        StringBuilder sb = new StringBuilder(length - i);
        sb.append(lowerCase);
        while (true) {
            i++;
            if (i >= length) {
                break;
            }
            char charAt2 = str.charAt(i);
            char lowerCase2 = Character.toLowerCase(charAt2);
            if (charAt2 == lowerCase2) {
                sb.append((CharSequence) str, i, length);
                break;
            }
            sb.append(lowerCase2);
        }
        return sb.toString();
    }

    /* renamed from: b */
    protected static String m52815b(String str, int i) {
        int length = str.length();
        if (length == i) {
            return null;
        }
        char charAt = str.charAt(i);
        char lowerCase = Character.toLowerCase(charAt);
        if (charAt == lowerCase) {
            return str.substring(i);
        }
        int i2 = i + 1;
        if (i2 < length && Character.isUpperCase(str.charAt(i2))) {
            return str.substring(i);
        }
        StringBuilder sb = new StringBuilder(length - i);
        sb.append(lowerCase);
        sb.append((CharSequence) str, i2, length);
        return sb.toString();
    }
}
