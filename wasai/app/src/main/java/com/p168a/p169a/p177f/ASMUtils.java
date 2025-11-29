package com.p168a.p169a.p177f;

import com.tencent.qcloud.core.util.IOUtils;
import java.lang.reflect.Method;

/* renamed from: com.a.a.f.b */
/* loaded from: classes.dex */
public class ASMUtils {

    /* renamed from: a */
    public static final String f7795a = System.getProperty("java.vm.name");

    /* renamed from: b */
    public static final boolean f7796b = m16951a(f7795a);

    /* renamed from: a */
    public static boolean m16951a(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("dalvik") || lowerCase.contains("lemur");
    }

    /* renamed from: a */
    public static String m16950a(Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        StringBuilder sb = new StringBuilder((parameterTypes.length + 1) << 4);
        sb.append('(');
        for (Class<?> cls : parameterTypes) {
            sb.append(m16952a(cls));
        }
        sb.append(')');
        sb.append(m16952a(method.getReturnType()));
        return sb.toString();
    }

    /* renamed from: a */
    public static String m16952a(Class<?> cls) {
        if (cls.isPrimitive()) {
            return m16947c(cls);
        }
        if (cls.isArray()) {
            return "[" + m16952a(cls.getComponentType());
        }
        return "L" + m16949b(cls) + ";";
    }

    /* renamed from: b */
    public static String m16949b(Class<?> cls) {
        if (cls.isArray()) {
            return "[" + m16952a(cls.getComponentType());
        } else if (!cls.isPrimitive()) {
            return cls.getName().replace('.', IOUtils.DIR_SEPARATOR_UNIX);
        } else {
            return m16947c(cls);
        }
    }

    /* renamed from: c */
    public static String m16947c(Class<?> cls) {
        if (Integer.TYPE == cls) {
            return "I";
        }
        if (Void.TYPE == cls) {
            return "V";
        }
        if (Boolean.TYPE == cls) {
            return "Z";
        }
        if (Character.TYPE == cls) {
            return "C";
        }
        if (Byte.TYPE == cls) {
            return "B";
        }
        if (Short.TYPE == cls) {
            return "S";
        }
        if (Float.TYPE == cls) {
            return "F";
        }
        if (Long.TYPE == cls) {
            return "J";
        }
        if (Double.TYPE == cls) {
            return "D";
        }
        throw new IllegalStateException("Type: " + cls.getCanonicalName() + " is not a primitive type");
    }

    /* renamed from: b */
    public static boolean m16948b(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt < 1 || charAt > 127 || charAt == '.') {
                return false;
            }
        }
        return true;
    }
}
