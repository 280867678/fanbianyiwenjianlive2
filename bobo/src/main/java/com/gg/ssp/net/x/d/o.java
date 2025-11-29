package com.gg.ssp.net.x.d;

import android.os.Parcelable;
import com.gg.ssp.net.x.a.b.f;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* access modifiers changed from: package-private */
/* compiled from: RequestParamsHelper */
public final class o {
    private static final ClassLoader a = String.class.getClassLoader();

    static void a(Object obj, Class<?> cls, q qVar) {
        ClassLoader classLoader;
        if (!(obj == null || cls == null || cls == m.class || cls == Object.class || (classLoader = cls.getClassLoader()) == null || classLoader == a)) {
            Field[] declaredFields = cls.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    String name = field.getName();
                    if (!Modifier.isTransient(field.getModifiers()) && !"serialVersionUID".equals(name) && field.getType() != Parcelable.Creator.class) {
                        try {
                            field.setAccessible(true);
                            Object obj2 = field.get(obj);
                            if (obj2 != null) {
                                qVar.a(name, obj2);
                            }
                        } catch (Throwable th) {
                            f.b(th.getMessage(), th);
                        }
                    }
                }
            }
            a(obj, cls.getSuperclass(), qVar);
        }
    }

    static Object a(Object obj) {
        if (obj == null) {
            return null;
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            JSONArray jSONArray = new JSONArray();
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                jSONArray.put(a(Array.get(obj, i)));
            }
            return jSONArray;
        } else if (obj instanceof Iterable) {
            JSONArray jSONArray2 = new JSONArray();
            for (Object obj2 : (Iterable) obj) {
                jSONArray2.put(a(obj2));
            }
            return jSONArray2;
        } else if (obj instanceof Map) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (!(key == null || value == null)) {
                    jSONObject.put(String.valueOf(key), a(value));
                }
            }
            return jSONObject;
        } else {
            ClassLoader classLoader = cls.getClassLoader();
            if (classLoader == null || classLoader == a) {
                return obj;
            }
            JSONObject jSONObject2 = new JSONObject();
            a(obj, cls, new p(jSONObject2));
            return jSONObject2;
        }
    }
}
