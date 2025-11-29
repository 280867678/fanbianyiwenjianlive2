package com.p168a.p169a;

import com.p168a.p169a.p170a.JSONField;
import com.p168a.p169a.p172c.ParserConfig;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.a.a.e */
/* loaded from: classes.dex */
public class JSONObject extends JSON implements Serializable, Cloneable, InvocationHandler, Map<String, Object> {

    /* renamed from: h */
    private final Map<String, Object> f7787h;

    public JSONObject() {
        this(16, false);
    }

    public JSONObject(Map<String, Object> map) {
        this.f7787h = map;
    }

    public JSONObject(boolean z) {
        this(16, z);
    }

    public JSONObject(int i) {
        this(i, false);
    }

    public JSONObject(int i, boolean z) {
        if (z) {
            this.f7787h = new LinkedHashMap(i);
        } else {
            this.f7787h = new HashMap(i);
        }
    }

    @Override // java.util.Map
    public int size() {
        return this.f7787h.size();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f7787h.isEmpty();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f7787h.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f7787h.containsValue(obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f7787h.get(obj);
    }

    /* renamed from: d */
    public JSONObject m16963d(String str) {
        Object obj = this.f7787h.get(str);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        if (obj instanceof String) {
            return JSON.m17434b((String) obj);
        }
        return (JSONObject) m17435b(obj);
    }

    /* renamed from: e */
    public JSONArray m16962e(String str) {
        Object obj = this.f7787h.get(str);
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        if (obj instanceof String) {
            return (JSONArray) JSON.m17443a((String) obj);
        }
        return (JSONArray) m17435b(obj);
    }

    /* renamed from: f */
    public Integer m16961f(String str) {
        return TypeUtils.m16859m(get(str));
    }

    /* renamed from: g */
    public int m16960g(String str) {
        Object obj = get(str);
        if (obj == null) {
            return 0;
        }
        return TypeUtils.m16859m(obj).intValue();
    }

    /* renamed from: h */
    public String m16959h(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    /* renamed from: a */
    public Object put(String str, Object obj) {
        return this.f7787h.put(str, obj);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends Object> map) {
        this.f7787h.putAll(map);
    }

    @Override // java.util.Map
    public void clear() {
        this.f7787h.clear();
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return this.f7787h.remove(obj);
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        return this.f7787h.keySet();
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        return this.f7787h.values();
    }

    @Override // java.util.Map
    public Set<Map.Entry<String, Object>> entrySet() {
        return this.f7787h.entrySet();
    }

    public Object clone() {
        Map<String, Object> map = this.f7787h;
        return new JSONObject(map instanceof LinkedHashMap ? new LinkedHashMap(map) : new HashMap(map));
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.f7787h.equals(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f7787h.hashCode();
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String substring;
        String substring2;
        String substring3;
        Class<?>[] parameterTypes = method.getParameterTypes();
        String str = null;
        if (parameterTypes.length == 1) {
            if (method.getName().equals("equals")) {
                return Boolean.valueOf(equals(objArr[0]));
            }
            if (method.getReturnType() == Void.TYPE) {
                JSONField bVar = (JSONField) method.getAnnotation(JSONField.class);
                String b = (bVar == null || bVar.m17431b().length() == 0) ? null : bVar.m17431b();
                if (b == null) {
                    String name = method.getName();
                    if (name.startsWith("set")) {
                        if (name.substring(3).length() != 0) {
                            b = Character.toLowerCase(substring3.charAt(0)) + substring3.substring(1);
                        } else {
                            throw new JSONException("illegal setter");
                        }
                    } else {
                        throw new JSONException("illegal setter");
                    }
                }
                this.f7787h.put(b, objArr[0]);
                return null;
            }
            throw new JSONException("illegal setter");
        } else if (parameterTypes.length != 0) {
            throw new UnsupportedOperationException(method.toGenericString());
        } else if (method.getReturnType() != Void.TYPE) {
            JSONField bVar2 = (JSONField) method.getAnnotation(JSONField.class);
            if (!(bVar2 == null || bVar2.m17431b().length() == 0)) {
                str = bVar2.m17431b();
            }
            if (str == null) {
                String name2 = method.getName();
                if (name2.startsWith("get")) {
                    if (name2.substring(3).length() != 0) {
                        str = Character.toLowerCase(substring2.charAt(0)) + substring2.substring(1);
                    } else {
                        throw new JSONException("illegal getter");
                    }
                } else if (name2.startsWith("is")) {
                    if (name2.substring(2).length() != 0) {
                        str = Character.toLowerCase(substring.charAt(0)) + substring.substring(1);
                    } else {
                        throw new JSONException("illegal getter");
                    }
                } else if (name2.startsWith("hashCode")) {
                    return Integer.valueOf(hashCode());
                } else {
                    if (name2.startsWith("toString")) {
                        return toString();
                    }
                    throw new JSONException("illegal getter");
                }
            }
            return TypeUtils.m16893a(this.f7787h.get(str), method.getGenericReturnType(), ParserConfig.m17146a());
        } else {
            throw new JSONException("illegal getter");
        }
    }
}
