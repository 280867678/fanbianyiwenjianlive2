package org.xutils.http;

import android.os.Parcelable;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.common.util.LogUtil;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.xutils.http.a */
/* loaded from: classes.dex */
public final class C21591a {

    /* renamed from: a */
    private static final ClassLoader f66937a = String.class.getClassLoader();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.xutils.http.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC21593a {
        void onParseKV(String str, Object obj);
    }

    private C21591a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m915a(Object obj, Class<?> cls, AbstractC21593a aVar) {
        ClassLoader classLoader;
        if (!(obj == null || cls == null || cls == RequestParams.class || cls == Object.class || (classLoader = cls.getClassLoader()) == null || classLoader == f66937a)) {
            Field[] declaredFields = cls.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    if (!Modifier.isTransient(field.getModifiers()) && field.getType() != Parcelable.Creator.class) {
                        field.setAccessible(true);
                        try {
                            String name = field.getName();
                            Object obj2 = field.get(obj);
                            if (obj2 != null) {
                                aVar.onParseKV(name, obj2);
                            }
                        } catch (IllegalAccessException e) {
                            LogUtil.m973e(e.getMessage(), e);
                        }
                    }
                }
            }
            m915a(obj, cls.getSuperclass(), aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Object m916a(Object obj) throws JSONException {
        if (obj == null) {
            return null;
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            JSONArray jSONArray = new JSONArray();
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                jSONArray.put(m916a(Array.get(obj, i)));
            }
            return jSONArray;
        } else if (obj instanceof Iterable) {
            JSONArray jSONArray2 = new JSONArray();
            for (Object obj2 : (Iterable) obj) {
                jSONArray2.put(m916a(obj2));
            }
            return jSONArray2;
        } else if (obj instanceof Map) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (!(key == null || value == null)) {
                    jSONObject.put(String.valueOf(key), m916a(value));
                }
            }
            return jSONObject;
        } else {
            ClassLoader classLoader = cls.getClassLoader();
            if (classLoader == null || classLoader == f66937a) {
                return obj;
            }
            final JSONObject jSONObject2 = new JSONObject();
            m915a(obj, cls, new AbstractC21593a() { // from class: org.xutils.http.a.1
                @Override // org.xutils.http.C21591a.AbstractC21593a
                public void onParseKV(String str, Object obj3) {
                    try {
                        jSONObject2.put(str, C21591a.m916a(obj3));
                    } catch (JSONException e) {
                        throw new IllegalArgumentException("parse RequestParams to json failed", e);
                    }
                }
            });
            return jSONObject2;
        }
    }
}
