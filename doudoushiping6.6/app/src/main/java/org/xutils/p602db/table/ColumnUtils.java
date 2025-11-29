package org.xutils.p602db.table;

import com.umeng.commonsdk.proguard.C16041ao;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import org.xutils.common.util.LogUtil;
import org.xutils.p602db.converter.ColumnConverterFactory;

/* renamed from: org.xutils.db.table.ColumnUtils */
/* loaded from: classes3.dex */
public final class ColumnUtils {

    /* renamed from: a */
    private static final HashSet<Class<?>> f66887a = new HashSet<>(2);

    /* renamed from: b */
    private static final HashSet<Class<?>> f66888b = new HashSet<>(2);

    /* renamed from: c */
    private static final HashSet<Class<?>> f66889c = new HashSet<>(4);

    private ColumnUtils() {
    }

    static {
        f66887a.add(Boolean.TYPE);
        f66887a.add(Boolean.class);
        f66888b.add(Integer.TYPE);
        f66888b.add(Integer.class);
        f66889c.addAll(f66888b);
        f66889c.add(Long.TYPE);
        f66889c.add(Long.class);
    }

    public static boolean isAutoIdType(Class<?> cls) {
        return f66889c.contains(cls);
    }

    public static boolean isInteger(Class<?> cls) {
        return f66888b.contains(cls);
    }

    public static boolean isBoolean(Class<?> cls) {
        return f66887a.contains(cls);
    }

    public static Object convert2DbValueIfNeeded(Object obj) {
        return obj != null ? ColumnConverterFactory.getColumnConverter(obj.getClass()).fieldValue2DbValue(obj) : obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Method m937a(Class<?> cls, Field field) {
        Method method = null;
        if (Object.class.equals(cls)) {
            return null;
        }
        String name = field.getName();
        if (isBoolean(field.getType())) {
            method = m939a(cls, name);
        }
        if (method == null) {
            String str = "get" + name.substring(0, 1).toUpperCase() + name.substring(1);
            try {
                method = cls.getDeclaredMethod(str, new Class[0]);
            } catch (NoSuchMethodException unused) {
                LogUtil.m976d(cls.getName() + "#" + str + " not exist");
            }
        }
        return method == null ? m937a(cls.getSuperclass(), field) : method;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Method m936b(Class<?> cls, Field field) {
        Method method = null;
        if (Object.class.equals(cls)) {
            return null;
        }
        String name = field.getName();
        Class<?> type = field.getType();
        if (isBoolean(type)) {
            method = m938a(cls, name, type);
        }
        if (method == null) {
            String str = "set" + name.substring(0, 1).toUpperCase() + name.substring(1);
            try {
                method = cls.getDeclaredMethod(str, type);
            } catch (NoSuchMethodException unused) {
                LogUtil.m976d(cls.getName() + "#" + str + " not exist");
            }
        }
        return method == null ? m936b(cls.getSuperclass(), field) : method;
    }

    /* renamed from: a */
    private static Method m939a(Class<?> cls, String str) {
        if (!str.startsWith(C16041ao.f49850ac)) {
            str = C16041ao.f49850ac + str.substring(0, 1).toUpperCase() + str.substring(1);
        }
        try {
            return cls.getDeclaredMethod(str, new Class[0]);
        } catch (NoSuchMethodException unused) {
            LogUtil.m976d(cls.getName() + "#" + str + " not exist");
            return null;
        }
    }

    /* renamed from: a */
    private static Method m938a(Class<?> cls, String str, Class<?> cls2) {
        String str2;
        if (str.startsWith(C16041ao.f49850ac)) {
            str2 = "set" + str.substring(2, 3).toUpperCase() + str.substring(3);
        } else {
            str2 = "set" + str.substring(0, 1).toUpperCase() + str.substring(1);
        }
        try {
            return cls.getDeclaredMethod(str2, cls2);
        } catch (NoSuchMethodException unused) {
            LogUtil.m976d(cls.getName() + "#" + str2 + " not exist");
            return null;
        }
    }
}
