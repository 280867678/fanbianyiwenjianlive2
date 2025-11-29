package com.alibaba.fastjson.parser.p090a;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.p089a.FieldInfo;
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
    public final FieldInfo f10687b;

    /* renamed from: c */
    public final Class<?> f10688c;

    /* renamed from: d */
    protected Enum[] f10689d;

    /* renamed from: e */
    protected long[] f10690e;

    /* renamed from: a */
    public abstract void mo33247a(DefaultJSONParser bVar, Object obj, Type type, Map<String, Object> map);

    public FieldDeserializer(Class<?> cls, FieldInfo aVar, int i) {
        this.f10688c = cls;
        this.f10687b = aVar;
        if (aVar != null) {
            Class<?> cls2 = aVar.f10636f;
            if (cls2.isEnum()) {
                Enum[] enumArr = (Enum[]) cls2.getEnumConstants();
                long[] jArr = new long[enumArr.length];
                this.f10690e = new long[enumArr.length];
                for (int i2 = 0; i2 < enumArr.length; i2++) {
                    String name = enumArr[i2].name();
                    long j = -3750763034362895579L;
                    for (int i3 = 0; i3 < name.length(); i3++) {
                        j = (j ^ name.charAt(i3)) * 1099511628211L;
                    }
                    jArr[i2] = j;
                    this.f10690e[i2] = j;
                }
                Arrays.sort(this.f10690e);
                this.f10689d = new Enum[enumArr.length];
                for (int i4 = 0; i4 < this.f10690e.length; i4++) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= jArr.length) {
                            break;
                        } else if (this.f10690e[i4] == jArr[i5]) {
                            this.f10689d[i4] = enumArr[i5];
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
    public Enum m33374a(long j) {
        int binarySearch;
        if (this.f10689d != null && (binarySearch = Arrays.binarySearch(this.f10690e, j)) >= 0) {
            return this.f10689d[binarySearch];
        }
        return null;
    }

    /* renamed from: a */
    public void m33371a(Object obj, int i) throws IllegalAccessException {
        this.f10687b.f10633c.setInt(obj, i);
    }

    /* renamed from: a */
    public void m33370a(Object obj, long j) throws IllegalAccessException {
        this.f10687b.f10633c.setLong(obj, j);
    }

    /* renamed from: a */
    public void m33372a(Object obj, float f) throws IllegalAccessException {
        this.f10687b.f10633c.setFloat(obj, f);
    }

    /* renamed from: a */
    public void m33373a(Object obj, double d) throws IllegalAccessException {
        this.f10687b.f10633c.setDouble(obj, d);
    }

    /* renamed from: a */
    public void mo33246a(Object obj, Object obj2) {
        if (obj2 != null || !this.f10687b.f10636f.isPrimitive()) {
            Field field = this.f10687b.f10633c;
            Method method = this.f10687b.f10632b;
            try {
                if (this.f10687b.f10634d) {
                    if (!this.f10687b.f10639i) {
                        field.set(obj, obj2);
                    } else if (Map.class.isAssignableFrom(this.f10687b.f10636f)) {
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
                } else if (!this.f10687b.f10639i) {
                    method.invoke(obj, obj2);
                } else if (Map.class.isAssignableFrom(this.f10687b.f10636f)) {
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
                throw new JSONException("set property error, " + this.f10687b.f10631a, e);
            }
        }
    }
}
