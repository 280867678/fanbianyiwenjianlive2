package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.h.a;
import com.alibaba.fastjson.h.c;
import com.alibaba.fastjson.parser.p.d;
import com.alibaba.fastjson.parser.p.f;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ListTypeFieldDeserializer.java */
/* loaded from: classes.dex */
public class i extends d {
    private final Type e;
    private f f;
    private final boolean g;

    public i(l lVar, Class<?> cls, a aVar) {
        super(cls, aVar, 14);
        Type type = aVar.v0;
        Class<?> cls2 = aVar.u0;
        if (cls2.isArray()) {
            this.e = cls2.getComponentType();
            this.g = true;
            return;
        }
        this.e = com.alibaba.fastjson.h.d.b(type);
        this.g = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.alibaba.fastjson.parser.p.d, com.alibaba.fastjson.parser.i] */
    @Override // com.alibaba.fastjson.parser.p.d
    public void a(b bVar, Object obj, Type type, Map<String, Object> map) {
        JSONArray jSONArray;
        d dVar = bVar.s0;
        int u = dVar.u();
        JSONArray jSONArray2 = null;
        if (u == 8 || (u == 4 && dVar.t().length() == 0)) {
            a(obj, null);
            bVar.s0.k();
            return;
        }
        if (this.g) {
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.setComponentType(this.e);
            jSONArray = jSONArray3;
            jSONArray2 = jSONArray3;
        } else {
            jSONArray = new ArrayList();
        }
        k kVar = bVar.t0;
        bVar.a(kVar, obj, this.f2979a.o0);
        a(bVar, type, jSONArray);
        bVar.a(kVar);
        Object[] objArr = jSONArray;
        if (this.g) {
            Object[] array = jSONArray.toArray((Object[]) Array.newInstance((Class) this.e, jSONArray.size()));
            jSONArray2.setRelatedArray(array);
            objArr = array;
        }
        if (obj == null) {
            map.put(this.f2979a.o0, objArr);
        } else {
            a(obj, objArr);
        }
    }

    final void a(b bVar, Type type, Collection collection) {
        int i;
        int i2;
        Type type2 = this.e;
        f fVar = this.f;
        if (type instanceof ParameterizedType) {
            Class cls = null;
            if (type2 instanceof TypeVariable) {
                TypeVariable typeVariable = (TypeVariable) type2;
                ParameterizedType parameterizedType = (ParameterizedType) type;
                if (parameterizedType.getRawType() instanceof Class) {
                    cls = (Class) parameterizedType.getRawType();
                }
                if (cls != null) {
                    int length = cls.getTypeParameters().length;
                    i2 = 0;
                    while (i2 < length) {
                        if (cls.getTypeParameters()[i2].getName().equals(typeVariable.getName())) {
                            break;
                        }
                        i2++;
                    }
                }
                i2 = -1;
                if (i2 != -1) {
                    type2 = parameterizedType.getActualTypeArguments()[i2];
                    if (!type2.equals(this.e)) {
                        fVar = bVar.p0.a(type2);
                    }
                }
            } else if (type2 instanceof ParameterizedType) {
                ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                if (actualTypeArguments.length == 1 && (actualTypeArguments[0] instanceof TypeVariable)) {
                    TypeVariable typeVariable2 = (TypeVariable) actualTypeArguments[0];
                    ParameterizedType parameterizedType3 = (ParameterizedType) type;
                    if (parameterizedType3.getRawType() instanceof Class) {
                        cls = (Class) parameterizedType3.getRawType();
                    }
                    if (cls != null) {
                        int length2 = cls.getTypeParameters().length;
                        i = 0;
                        while (i < length2) {
                            if (cls.getTypeParameters()[i].getName().equals(typeVariable2.getName())) {
                                break;
                            }
                            i++;
                        }
                    }
                    i = -1;
                    if (i != -1) {
                        actualTypeArguments[0] = parameterizedType3.getActualTypeArguments()[i];
                        type2 = new c(actualTypeArguments, parameterizedType2.getOwnerType(), parameterizedType2.getRawType());
                    }
                }
            }
        } else if ((type2 instanceof TypeVariable) && (type instanceof Class)) {
            Class cls2 = (Class) type;
            TypeVariable typeVariable3 = (TypeVariable) type2;
            cls2.getTypeParameters();
            int length3 = cls2.getTypeParameters().length;
            int i3 = 0;
            while (true) {
                if (i3 >= length3) {
                    break;
                }
                TypeVariable typeVariable4 = cls2.getTypeParameters()[i3];
                if (typeVariable4.getName().equals(typeVariable3.getName())) {
                    Type[] bounds = typeVariable4.getBounds();
                    if (bounds.length == 1) {
                        type2 = bounds[0];
                    }
                } else {
                    i3++;
                }
            }
        }
        d dVar = bVar.s0;
        if (fVar == null) {
            fVar = bVar.p0.a(type2);
            this.f = fVar;
        }
        int i4 = dVar.f2948a;
        if (i4 == 14) {
            int i5 = 0;
            char c2 = dVar.f2951d;
            int i6 = 15;
            char c3 = d.v;
            if (c2 == '[') {
                int i7 = dVar.e + 1;
                dVar.e = i7;
                dVar.f2951d = i7 >= dVar.r ? d.v : dVar.q.charAt(i7);
                dVar.f2948a = 14;
            } else if (c2 == '{') {
                int i8 = dVar.e + 1;
                dVar.e = i8;
                dVar.f2951d = i8 >= dVar.r ? d.v : dVar.q.charAt(i8);
                dVar.f2948a = 12;
            } else if (c2 == '\"') {
                dVar.q();
            } else if (c2 == ']') {
                int i9 = dVar.e + 1;
                dVar.e = i9;
                dVar.f2951d = i9 >= dVar.r ? d.v : dVar.q.charAt(i9);
                dVar.f2948a = 15;
            } else {
                dVar.k();
            }
            while (true) {
                int i10 = dVar.f2948a;
                if (i10 == 16) {
                    dVar.k();
                } else if (i10 == i6) {
                    break;
                } else {
                    collection.add(fVar.a(bVar, type2, Integer.valueOf(i5)));
                    if (bVar.x0 == 1) {
                        bVar.a(collection);
                    }
                    if (dVar.f2948a == 16) {
                        char c4 = dVar.f2951d;
                        if (c4 == '[') {
                            int i11 = dVar.e + 1;
                            dVar.e = i11;
                            dVar.f2951d = i11 >= dVar.r ? d.v : dVar.q.charAt(i11);
                            dVar.f2948a = 14;
                        } else if (c4 == '{') {
                            int i12 = dVar.e + 1;
                            dVar.e = i12;
                            dVar.f2951d = i12 >= dVar.r ? d.v : dVar.q.charAt(i12);
                            dVar.f2948a = 12;
                        } else if (c4 == '\"') {
                            dVar.q();
                        } else {
                            dVar.k();
                        }
                    }
                    i5++;
                    i6 = 15;
                }
            }
            if (dVar.f2951d == ',') {
                int i13 = dVar.e + 1;
                dVar.e = i13;
                if (i13 < dVar.r) {
                    c3 = dVar.q.charAt(i13);
                }
                dVar.f2951d = c3;
                dVar.f2948a = 16;
                return;
            }
            dVar.k();
        } else if (i4 == 12) {
            collection.add(fVar.a(bVar, type2, 0));
        } else {
            String str = "exepct '[', but " + e.a(dVar.f2948a);
            if (type != null) {
                str = str + ", type : " + type;
            }
            throw new JSONException(str);
        }
    }
}
