package com.alibaba.fastjson.parser.p083a;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.p082a.FieldInfo;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.alibaba.fastjson.parser.a.d */
/* loaded from: classes.dex */
public abstract class FieldDeserializer {

    /* renamed from: b */
    public final FieldInfo f9157b;

    /* renamed from: c */
    public final Class<?> f9158c;

    /* renamed from: d */
    protected Enum[] f9159d;

    /* renamed from: e */
    protected long[] f9160e;

    /* renamed from: a */
    public abstract void mo29403a(DefaultJSONParser bVar, Object obj, Type type, Map<String, Object> map);

    public FieldDeserializer(Class<?> cls, FieldInfo aVar, int i) {
        this.f9158c = cls;
        this.f9157b = aVar;
        if (aVar != null) {
            Class<?> cls2 = aVar.f9106f;
            if (cls2.isEnum()) {
                Enum[] enumArr = (Enum[]) cls2.getEnumConstants();
                long[] jArr = new long[enumArr.length];
                this.f9160e = new long[enumArr.length];
                for (int i2 = 0; i2 < enumArr.length; i2++) {
                    String name = enumArr[i2].name();
                    long j = -3750763034362895579L;
                    for (int i3 = 0; i3 < name.length(); i3++) {
                        j = (j ^ name.charAt(i3)) * 1099511628211L;
                    }
                    jArr[i2] = j;
                    this.f9160e[i2] = j;
                }
                Arrays.sort(this.f9160e);
                this.f9159d = new Enum[enumArr.length];
                for (int i4 = 0; i4 < this.f9160e.length; i4++) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= jArr.length) {
                            break;
                        } else if (this.f9160e[i4] == jArr[i5]) {
                            this.f9159d[i4] = enumArr[i5];
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public Enum m29530a(long j) {
        int binarySearch;
        if (this.f9159d != null && (binarySearch = Arrays.binarySearch(this.f9160e, j)) >= 0) {
            return this.f9159d[binarySearch];
        }
        return null;
    }

    /* renamed from: a */
    public void m29527a(Object obj, int i) throws IllegalAccessException {
        this.f9157b.f9103c.setInt(obj, i);
    }

    /* renamed from: a */
    public void m29526a(Object obj, long j) throws IllegalAccessException {
        this.f9157b.f9103c.setLong(obj, j);
    }

    /* renamed from: a */
    public void m29528a(Object obj, float f) throws IllegalAccessException {
        this.f9157b.f9103c.setFloat(obj, f);
    }

    /* renamed from: a */
    public void m29529a(Object obj, double d) throws IllegalAccessException {
        this.f9157b.f9103c.setDouble(obj, d);
    }

    /* renamed from: a */
    public void mo29402a(Object obj, Object obj2) {
        if (obj2 != null || !this.f9157b.f9106f.isPrimitive()) {
            Field field = this.f9157b.f9103c;
            Method method = this.f9157b.f9102b;
            try {
                if (this.f9157b.f9104d) {
                    if (!this.f9157b.f9109i) {
                        field.set(obj, obj2);
                    } else if (Map.class.isAssignableFrom(this.f9157b.f9106f)) {
                        Map map = (Map) field.get(obj);
                        if (map != null) {
                            map.putAll((Map) obj2);
                        }
                    } else {
                        Collection collection = (Collection) field.get(obj);
                        if (collection != null) {
                            collection.addAll((Collection) obj2);
                        }
                    }
                } else if (!this.f9157b.f9109i) {
                    method.invoke(obj, obj2);
                } else if (Map.class.isAssignableFrom(this.f9157b.f9106f)) {
                    Map map2 = (Map) method.invoke(obj, new Object[0]);
                    if (map2 != null) {
                        map2.putAll((Map) obj2);
                    }
                } else {
                    Collection collection2 = (Collection) method.invoke(obj, new Object[0]);
                    if (collection2 != null) {
                        collection2.addAll((Collection) obj2);
                    }
                }
            } catch (Exception e) {
                throw new JSONException("set property error, " + this.f9157b.f9101a, e);
            }
        }
    }
}
