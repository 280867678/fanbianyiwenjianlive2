package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.p082a.FieldInfo;
import com.alibaba.fastjson.p082a.ParameterizedTypeImpl;
import com.alibaba.fastjson.p082a.TypeUtils;
import com.alibaba.fastjson.parser.p083a.FieldDeserializer;
import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alibaba.fastjson.parser.i */
/* loaded from: classes.dex */
public class ListTypeFieldDeserializer extends FieldDeserializer {

    /* renamed from: a */
    private final Type f9263a;

    /* renamed from: f */
    private ObjectDeserializer f9264f;

    /* renamed from: g */
    private final boolean f9265g;

    public ListTypeFieldDeserializer(ParserConfig lVar, Class<?> cls, FieldInfo aVar) {
        super(cls, aVar, 14);
        Type type = aVar.f9107g;
        Class<?> cls2 = aVar.f9106f;
        if (cls2.isArray()) {
            this.f9263a = cls2.getComponentType();
            this.f9265g = true;
            return;
        }
        this.f9263a = TypeUtils.m29580d(type);
        this.f9265g = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.alibaba.fastjson.parser.i] */
    @Override // com.alibaba.fastjson.parser.p083a.FieldDeserializer
    /* renamed from: a */
    public void mo29403a(DefaultJSONParser bVar, Object obj, Type type, Map<String, Object> map) {
        JSONArray jSONArray;
        JSONLexer dVar = bVar.f9166c;
        int a = dVar.m29488a();
        JSONArray jSONArray2 = null;
        if (a == 8 || (a == 4 && dVar.m29443m().length() == 0)) {
            mo29402a(obj, null);
            bVar.f9166c.m29459e();
            return;
        }
        if (this.f9265g) {
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.setComponentType(this.f9263a);
            jSONArray = jSONArray3;
            jSONArray2 = jSONArray3;
        } else {
            jSONArray = new ArrayList();
        }
        ParseContext kVar = bVar.f9167d;
        bVar.m29519a(kVar, obj, this.f9157b.f9101a);
        m29417a(bVar, type, jSONArray);
        bVar.m29520a(kVar);
        Object[] objArr = jSONArray;
        if (this.f9265g) {
            Object[] array = jSONArray.toArray((Object[]) Array.newInstance((Class) this.f9263a, jSONArray.size()));
            jSONArray2.setRelatedArray(array);
            objArr = array;
        }
        if (obj == null) {
            map.put(this.f9157b.f9101a, objArr);
        } else {
            mo29402a(obj, objArr);
        }
    }

    /* renamed from: a */
    final void m29417a(DefaultJSONParser bVar, Type type, Collection collection) {
        int i;
        int i2;
        Type type2 = this.f9263a;
        ObjectDeserializer fVar = this.f9264f;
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
                    if (!type2.equals(this.f9263a)) {
                        fVar = bVar.f9165b.m29407a(type2);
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
                        type2 = new ParameterizedTypeImpl(actualTypeArguments, parameterizedType2.getOwnerType(), parameterizedType2.getRawType());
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
        JSONLexer dVar = bVar.f9166c;
        if (fVar == null) {
            fVar = bVar.f9165b.m29407a(type2);
            this.f9264f = fVar;
        }
        if (dVar.f9199g == 14) {
            int i4 = 0;
            char c = dVar.f9202j;
            int i5 = 15;
            char c2 = JSONLexer.f9192a;
            if (c == '[') {
                int i6 = dVar.f9203k + 1;
                dVar.f9203k = i6;
                dVar.f9202j = i6 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i6);
                dVar.f9199g = 14;
            } else if (c == '{') {
                int i7 = dVar.f9203k + 1;
                dVar.f9203k = i7;
                dVar.f9202j = i7 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i7);
                dVar.f9199g = 12;
            } else if (c == '\"') {
                dVar.m29449j();
            } else if (c == ']') {
                int i8 = dVar.f9203k + 1;
                dVar.f9203k = i8;
                dVar.f9202j = i8 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i8);
                dVar.f9199g = 15;
            } else {
                dVar.m29459e();
            }
            while (true) {
                if (dVar.f9199g == 16) {
                    dVar.m29459e();
                } else if (dVar.f9199g == i5) {
                    break;
                } else {
                    collection.add(fVar.mo29342a(bVar, type2, Integer.valueOf(i4)));
                    if (bVar.f9168h == 1) {
                        bVar.m29509a(collection);
                    }
                    if (dVar.f9199g == 16) {
                        char c3 = dVar.f9202j;
                        if (c3 == '[') {
                            int i9 = dVar.f9203k + 1;
                            dVar.f9203k = i9;
                            dVar.f9202j = i9 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i9);
                            dVar.f9199g = 14;
                        } else if (c3 == '{') {
                            int i10 = dVar.f9203k + 1;
                            dVar.f9203k = i10;
                            dVar.f9202j = i10 >= dVar.f9216x ? JSONLexer.f9192a : dVar.f9215w.charAt(i10);
                            dVar.f9199g = 12;
                        } else if (c3 == '\"') {
                            dVar.m29449j();
                        } else {
                            dVar.m29459e();
                        }
                    }
                    i4++;
                    i5 = 15;
                }
            }
            if (dVar.f9202j == ',') {
                int i11 = dVar.f9203k + 1;
                dVar.f9203k = i11;
                if (i11 < dVar.f9216x) {
                    c2 = dVar.f9215w.charAt(i11);
                }
                dVar.f9202j = c2;
                dVar.f9199g = 16;
                return;
            }
            dVar.m29459e();
        } else if (dVar.f9199g == 12) {
            collection.add(fVar.mo29342a(bVar, type2, 0));
        } else {
            String str = "exepct '[', but " + JSONToken.m29430a(dVar.f9199g);
            if (type != null) {
                str = str + ", type : " + type;
            }
            throw new JSONException(str);
        }
    }
}
