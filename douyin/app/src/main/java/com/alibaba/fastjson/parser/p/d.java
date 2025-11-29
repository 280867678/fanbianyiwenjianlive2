package com.alibaba.fastjson.parser.p;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.h.a;
import com.alibaba.fastjson.parser.b;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* compiled from: FieldDeserializer.java */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public final a f2979a;

    /* renamed from: b  reason: collision with root package name */
    public final Class<?> f2980b;

    /* renamed from: c  reason: collision with root package name */
    protected Enum[] f2981c;

    /* renamed from: d  reason: collision with root package name */
    protected long[] f2982d;

    public d(Class<?> cls, a aVar, int i) {
        this.f2980b = cls;
        this.f2979a = aVar;
        if (aVar != null) {
            Class<?> cls2 = aVar.u0;
            if (cls2.isEnum()) {
                Enum[] enumArr = (Enum[]) cls2.getEnumConstants();
                long[] jArr = new long[enumArr.length];
                this.f2982d = new long[enumArr.length];
                for (int i2 = 0; i2 < enumArr.length; i2++) {
                    String name = enumArr[i2].name();
                    long j = -3750763034362895579L;
                    for (int i3 = 0; i3 < name.length(); i3++) {
                        j = (j ^ name.charAt(i3)) * 1099511628211L;
                    }
                    jArr[i2] = j;
                    this.f2982d[i2] = j;
                }
                Arrays.sort(this.f2982d);
                this.f2981c = new Enum[enumArr.length];
                for (int i4 = 0; i4 < this.f2982d.length; i4++) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= jArr.length) {
                            break;
                        } else if (this.f2982d[i4] == jArr[i5]) {
                            this.f2981c[i4] = enumArr[i5];
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            }
        }
    }

    public Enum a(long j) {
        int binarySearch;
        if (this.f2981c != null && (binarySearch = Arrays.binarySearch(this.f2982d, j)) >= 0) {
            return this.f2981c[binarySearch];
        }
        return null;
    }

    public abstract void a(b bVar, Object obj, Type type, Map<String, Object> map);

    public void a(Object obj, int i) throws IllegalAccessException {
        this.f2979a.q0.setInt(obj, i);
    }

    public void a(Object obj, long j) throws IllegalAccessException {
        this.f2979a.q0.setLong(obj, j);
    }

    public void a(Object obj, float f) throws IllegalAccessException {
        this.f2979a.q0.setFloat(obj, f);
    }

    public void a(Object obj, double d2) throws IllegalAccessException {
        this.f2979a.q0.setDouble(obj, d2);
    }

    public void a(Object obj, Object obj2) {
        if (obj2 != null || !this.f2979a.u0.isPrimitive()) {
            a aVar = this.f2979a;
            Field field = aVar.q0;
            Method method = aVar.p0;
            try {
                if (aVar.r0) {
                    if (!aVar.x0) {
                        field.set(obj, obj2);
                    } else if (Map.class.isAssignableFrom(aVar.u0)) {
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
                } else if (!aVar.x0) {
                    method.invoke(obj, obj2);
                } else if (Map.class.isAssignableFrom(aVar.u0)) {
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
                throw new JSONException("set property error, " + this.f2979a.o0, e);
            }
        }
    }
}
