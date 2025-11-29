package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.p089a.FieldInfo;
import com.alibaba.fastjson.p089a.ParameterizedTypeImpl;
import com.alibaba.fastjson.p089a.TypeUtils;
import com.alibaba.fastjson.parser.p090a.FieldDeserializer;
import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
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
    private final Type f10793a;

    /* renamed from: f */
    private ObjectDeserializer f10794f;

    /* renamed from: g */
    private final boolean f10795g;

    public ListTypeFieldDeserializer(ParserConfig lVar, Class<?> cls, FieldInfo aVar) {
        super(cls, aVar, 14);
        Type type = aVar.f10637g;
        Class<?> cls2 = aVar.f10636f;
        if (cls2.isArray()) {
            this.f10793a = cls2.getComponentType();
            this.f10795g = true;
            return;
        }
        this.f10793a = TypeUtils.m33424d(type);
        this.f10795g = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.alibaba.fastjson.parser.i] */
    @Override // com.alibaba.fastjson.parser.p090a.FieldDeserializer
    /* renamed from: a */
    public void mo33247a(DefaultJSONParser bVar, Object obj, Type type, Map<String, Object> map) {
        JSONArray jSONArray;
        JSONLexer dVar = bVar.f10696c;
        int a = dVar.m33332a();
        JSONArray jSONArray2 = null;
        if (a == 8 || (a == 4 && dVar.m33287m().length() == 0)) {
            mo33246a(obj, null);
            bVar.f10696c.m33303e();
            return;
        }
        if (this.f10795g) {
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.setComponentType(this.f10793a);
            jSONArray = jSONArray3;
            jSONArray2 = jSONArray3;
        } else {
            jSONArray = new ArrayList();
        }
        ParseContext kVar = bVar.f10697d;
        bVar.m33363a(kVar, obj, this.f10687b.f10631a);
        m33261a(bVar, type, jSONArray);
        bVar.m33364a(kVar);
        Object[] objArr = jSONArray;
        if (this.f10795g) {
            Object[] array = jSONArray.toArray((Object[]) Array.newInstance((Class) this.f10793a, jSONArray.size()));
            jSONArray2.setRelatedArray(array);
            objArr = array;
        }
        if (obj == null) {
            map.put(this.f10687b.f10631a, objArr);
        } else {
            mo33246a(obj, objArr);
        }
    }

    /* renamed from: a */
    final void m33261a(DefaultJSONParser bVar, Type type, Collection collection) {
        int i;
        int i2;
        Type type2 = this.f10793a;
        ObjectDeserializer fVar = this.f10794f;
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
                    if (!type2.equals(this.f10793a)) {
                        fVar = bVar.f10695b.m33251a(type2);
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
        JSONLexer dVar = bVar.f10696c;
        if (fVar == null) {
            fVar = bVar.f10695b.m33251a(type2);
            this.f10794f = fVar;
        }
        if (dVar.f10729g == 14) {
            int i4 = 0;
            char c = dVar.f10732j;
            int i5 = 15;
            char c2 = JSONLexer.f10722a;
            if (c == '[') {
                int i6 = dVar.f10733k + 1;
                dVar.f10733k = i6;
                dVar.f10732j = i6 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i6);
                dVar.f10729g = 14;
            } else if (c == '{') {
                int i7 = dVar.f10733k + 1;
                dVar.f10733k = i7;
                dVar.f10732j = i7 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i7);
                dVar.f10729g = 12;
            } else if (c == '\"') {
                dVar.m33293j();
            } else if (c == ']') {
                int i8 = dVar.f10733k + 1;
                dVar.f10733k = i8;
                dVar.f10732j = i8 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i8);
                dVar.f10729g = 15;
            } else {
                dVar.m33303e();
            }
            while (true) {
                if (dVar.f10729g == 16) {
                    dVar.m33303e();
                } else if (dVar.f10729g == i5) {
                    break;
                } else {
                    collection.add(fVar.mo33186a(bVar, type2, Integer.valueOf(i4)));
                    if (bVar.f10698h == 1) {
                        bVar.m33353a(collection);
                    }
                    if (dVar.f10729g == 16) {
                        char c3 = dVar.f10732j;
                        if (c3 == '[') {
                            int i9 = dVar.f10733k + 1;
                            dVar.f10733k = i9;
                            dVar.f10732j = i9 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i9);
                            dVar.f10729g = 14;
                        } else if (c3 == '{') {
                            int i10 = dVar.f10733k + 1;
                            dVar.f10733k = i10;
                            dVar.f10732j = i10 >= dVar.f10746x ? JSONLexer.f10722a : dVar.f10745w.charAt(i10);
                            dVar.f10729g = 12;
                        } else if (c3 == '\"') {
                            dVar.m33293j();
                        } else {
                            dVar.m33303e();
                        }
                    }
                    i4++;
                    i5 = 15;
                }
            }
            if (dVar.f10732j == ',') {
                int i11 = dVar.f10733k + 1;
                dVar.f10733k = i11;
                if (i11 < dVar.f10746x) {
                    c2 = dVar.f10745w.charAt(i11);
                }
                dVar.f10732j = c2;
                dVar.f10729g = 16;
                return;
            }
            dVar.m33303e();
        } else if (dVar.f10729g == 12) {
            collection.add(fVar.mo33186a(bVar, type2, 0));
        } else {
            String str = "exepct '[', but " + JSONToken.m33274a(dVar.f10729g);
            if (type != null) {
                str = str + ", type : " + type;
            }
            throw new JSONException(str);
        }
    }
}
