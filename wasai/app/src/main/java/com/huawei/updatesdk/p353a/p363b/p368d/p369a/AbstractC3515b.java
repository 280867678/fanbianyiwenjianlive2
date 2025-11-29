package com.huawei.updatesdk.p353a.p363b.p368d.p369a;

import android.util.Log;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p354a.p359c.AbstractC3502f;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.updatesdk.a.b.d.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC3515b {

    /* renamed from: a */
    private static final String f16461a = "b";

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.huawei.updatesdk.a.b.d.a.b$a */
    /* loaded from: classes.dex */
    public static class C3516a implements PrivilegedAction {

        /* renamed from: a */
        private Field f16462a;

        C3516a(Field field) {
            this.f16462a = field;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            this.f16462a.setAccessible(true);
            return null;
        }
    }

    /* renamed from: a */
    private Object m7656a(Class cls, Class cls2, Object obj) throws IllegalAccessException, IllegalArgumentException, InstantiationException, ClassNotFoundException, JSONException {
        if (cls.isPrimitive() || cls.equals(String.class)) {
            return (!"float".equals(cls.getName()) || !(obj instanceof Double)) ? obj : Float.valueOf(((Double) obj).floatValue());
        }
        if (List.class.isAssignableFrom(cls)) {
            return m7655a(cls2, obj);
        }
        if (AbstractC3515b.class.isAssignableFrom(cls)) {
            if (!cls.equals(AbstractC3515b.class)) {
                return m7646c(cls, obj);
            }
            throw new IllegalArgumentException("error type, type:" + cls);
        } else if (Map.class.isAssignableFrom(cls)) {
            return m7648b(cls2, obj);
        } else {
            throw new IllegalArgumentException("unsupport type, Type:" + cls);
        }
    }

    /* renamed from: a */
    private String m7654a(Object obj) throws IllegalAccessException, IllegalArgumentException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return JSONObject.quote(obj.toString());
        }
        if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Boolean) || (obj instanceof Float) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Short)) {
            return String.valueOf(obj);
        }
        if (obj instanceof AbstractC3515b) {
            return ((AbstractC3515b) obj).m7657a();
        }
        if (obj instanceof List) {
            return m7651a((List) obj);
        }
        if (obj instanceof Map) {
            return m7650a((Map) obj);
        }
        if (obj.getClass().isArray()) {
            return m7647b(obj);
        }
        return null;
    }

    /* renamed from: a */
    private String m7650a(Map map) throws IllegalAccessException, IllegalArgumentException {
        if (map.size() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        Iterator it2 = map.entrySet().iterator();
        while (true) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            String a = m7654a(entry.getValue());
            if (a != null) {
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                sb.append(a);
            }
            if (!it2.hasNext()) {
                sb.append("}");
                return sb.toString();
            } else if (a != null) {
                sb.append(',');
            }
        }
    }

    /* renamed from: a */
    private void m7653a(StringBuilder sb) {
        int length = sb.length();
        if (length > 0) {
            int i = length - 1;
            if (sb.charAt(i) == ',') {
                sb.delete(i, length);
            }
        }
    }

    /* renamed from: a */
    private void m7652a(Field field, Object obj) {
        Object valueOf;
        if (obj != null && (obj instanceof String)) {
            try {
                Class<?> type = field.getType();
                if (type.isPrimitive()) {
                    String name = type.getName();
                    if ("int".equals(name)) {
                        valueOf = Integer.valueOf(Integer.parseInt((String) obj));
                    } else if ("float".equals(name)) {
                        valueOf = Float.valueOf(Float.parseFloat((String) obj));
                    } else if ("long".equals(name)) {
                        valueOf = Long.valueOf(Long.parseLong((String) obj));
                    } else if ("boolean".equals(name)) {
                        valueOf = Boolean.valueOf(Boolean.parseBoolean((String) obj));
                    } else if ("double".equals(name)) {
                        valueOf = Double.valueOf(Double.parseDouble((String) obj));
                    } else if ("short".equals(name)) {
                        valueOf = Short.valueOf(Short.parseShort((String) obj));
                    } else if ("byte".equals(name)) {
                        valueOf = Byte.valueOf(Byte.parseByte((String) obj));
                    } else if ("char".equals(name)) {
                        valueOf = Character.valueOf(((String) obj).charAt(0));
                    } else {
                        return;
                    }
                    field.set(this, valueOf);
                }
            } catch (IllegalAccessException e) {
                String str = f16461a;
                C3484a.m7777d(str, "processValueError Throwable:" + e.getMessage());
            }
        }
    }

    /* renamed from: b */
    private String m7647b(Object obj) throws IllegalAccessException, IllegalArgumentException {
        int length = Array.getLength(obj);
        if (length <= 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < length; i++) {
            String a = m7654a(Array.get(obj, i));
            if (a != null) {
                sb.append(a);
                sb.append(',');
            }
        }
        m7653a(sb);
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: c */
    private Object m7646c(Class cls, Object obj) throws InstantiationException, IllegalAccessException, ClassNotFoundException, IllegalArgumentException, JSONException {
        AbstractC3515b bVar = (AbstractC3515b) cls.newInstance();
        bVar.m7649a((JSONObject) obj);
        return bVar;
    }

    /* renamed from: a */
    protected Object m7655a(Class cls, Object obj) throws InstantiationException, IllegalAccessException, ClassNotFoundException, IllegalArgumentException, JSONException {
        if (cls == null) {
            throw new IllegalArgumentException("generic type is null");
        } else if (obj instanceof JSONArray) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = (JSONArray) obj;
            for (int i = 0; i < jSONArray.length(); i++) {
                Object a = m7656a(cls, null, jSONArray.get(i));
                if (a != null) {
                    if (cls.equals(a.getClass())) {
                        arrayList.add(a);
                    } else {
                        String str = f16461a;
                        C3484a.m7777d(str, "listFromJson error, memberClass:" + cls + ", valueClass:" + a.getClass());
                    }
                }
            }
            return arrayList;
        } else {
            throw new IllegalArgumentException("jsonobject is not JSONArray, jsonValue:" + obj);
        }
    }

    /* renamed from: a */
    public String m7657a() throws IllegalAccessException, IllegalArgumentException {
        Field[] a = AbstractC3502f.m7700a(getClass());
        if (a.length <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (int i = 0; i < a.length; i++) {
            AccessController.doPrivileged(new C3516a(a[i]));
            String name = a[i].getName();
            if (name != null && name.endsWith("_")) {
                String substring = name.substring(0, name.length() - 1);
                String a2 = m7654a(a[i].get(this));
                if (a2 != null) {
                    sb.append("\"");
                    sb.append(substring);
                    sb.append("\":");
                    sb.append(a2);
                    sb.append(',');
                }
            }
        }
        m7653a(sb);
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: a */
    protected String m7651a(List list) throws IllegalAccessException, IllegalArgumentException {
        if (list.size() <= 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < list.size(); i++) {
            String a = m7654a(list.get(i));
            if (a != null) {
                sb.append(a);
                sb.append(',');
            }
        }
        m7653a(sb);
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: a */
    public void m7649a(JSONObject jSONObject) throws IllegalArgumentException, IllegalAccessException, InstantiationException, ClassNotFoundException, JSONException {
        Field[] a = AbstractC3502f.m7700a(getClass());
        Object obj = null;
        for (int i = 0; i < a.length; i++) {
            AccessController.doPrivileged(new C3516a(a[i]));
            String name = a[i].getName();
            if (name.endsWith("_")) {
                String substring = name.substring(0, name.length() - 1);
                if (jSONObject.has(substring)) {
                    Object obj2 = jSONObject.get(substring);
                    if (!JSONObject.NULL.equals(obj2)) {
                        try {
                            obj = m7656a(a[i].getType(), AbstractC3502f.m7699a(a[i]), obj2);
                            a[i].set(this, obj);
                        } catch (Exception e) {
                            String str = f16461a;
                            Log.e(str, getClass().getName() + ".fromJson error, fieldName:" + substring + e.toString());
                            m7652a(a[i], obj);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    protected Object m7648b(Class cls, Object obj) throws InstantiationException, IllegalAccessException, ClassNotFoundException, IllegalArgumentException, JSONException {
        if (cls == null) {
            throw new IllegalArgumentException("generic type is null");
        } else if (obj instanceof JSONObject) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object a = m7656a(cls, null, jSONObject.get(next));
                if (a != null) {
                    if (cls.equals(a.getClass())) {
                        linkedHashMap.put(next, a);
                    } else {
                        String str = f16461a;
                        C3484a.m7777d(str, "mapFromJson error, memberClass:" + cls + ", valueClass:" + a.getClass());
                    }
                }
            }
            return linkedHashMap;
        } else {
            throw new IllegalArgumentException("jsonobject is not JSONObject, jsonValue:" + obj);
        }
    }
}
