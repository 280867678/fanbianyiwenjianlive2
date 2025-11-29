package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.Feature;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.ParseContext;
import com.p168a.p169a.p172c.ParserConfig;
import com.p168a.p169a.p177f.FieldInfo;
import com.p168a.p169a.p177f.ParameterizedTypeImpl;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.a.a.c.a.c */
/* loaded from: classes.dex */
public class ArrayListTypeFieldDeserializer extends FieldDeserializer {

    /* renamed from: a */
    private final Type f7482a;

    /* renamed from: d */
    private int f7483d;

    /* renamed from: e */
    private ObjectDeserializer f7484e;

    @Override // com.p168a.p169a.p172c.p173a.FieldDeserializer
    /* renamed from: a */
    public int mo17267a() {
        return 14;
    }

    public ArrayListTypeFieldDeserializer(ParserConfig iVar, Class<?> cls, FieldInfo cVar) {
        super(cls, cVar);
        if (cVar.f7801e instanceof ParameterizedType) {
            Type type = ((ParameterizedType) cVar.f7801e).getActualTypeArguments()[0];
            if (type instanceof WildcardType) {
                Type[] upperBounds = ((WildcardType) type).getUpperBounds();
                if (upperBounds.length == 1) {
                    type = upperBounds[0];
                }
            }
            this.f7482a = type;
            return;
        }
        this.f7482a = Object.class;
    }

    @Override // com.p168a.p169a.p172c.p173a.FieldDeserializer
    /* renamed from: a */
    public void mo17237a(DefaultJSONParser aVar, Object obj, Type type, Map<String, Object> map) {
        JSONLexer cVar = aVar.f7456d;
        int a = cVar.mo17222a();
        if (a == 8 || (a == 4 && cVar.mo17152l().length() == 0)) {
            m17264a(obj, (String) null);
            return;
        }
        Collection arrayList = new ArrayList();
        ParseContext g = aVar.m17316g();
        aVar.m17342a(g, obj, this.f7490b.f7797a);
        m17275a(aVar, type, arrayList);
        aVar.m17343a(g);
        if (obj == null) {
            map.put(this.f7490b.f7797a, arrayList);
        } else {
            mo17236a(obj, arrayList);
        }
    }

    /* renamed from: a */
    public final void m17275a(DefaultJSONParser aVar, Type type, Collection collection) {
        ObjectDeserializer sVar;
        int i;
        int i2;
        Type type2 = this.f7482a;
        ObjectDeserializer sVar2 = this.f7484e;
        int i3 = 0;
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
                    if (!type2.equals(this.f7482a)) {
                        sVar2 = aVar.m17319d().m17138a(type2);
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
        }
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 14) {
            if (sVar2 == null) {
                ObjectDeserializer a = aVar.m17319d().m17138a(type2);
                this.f7484e = a;
                this.f7483d = this.f7484e.mo16970b_();
                sVar = a;
            } else {
                sVar = sVar2;
            }
            cVar.mo17221a(this.f7483d);
            while (true) {
                if (cVar.mo17220a(Feature.AllowArbitraryCommas)) {
                    while (cVar.mo17222a() == 16) {
                        cVar.mo17205d();
                    }
                }
                if (cVar.mo17222a() == 15) {
                    cVar.mo17221a(16);
                    return;
                }
                collection.add(sVar.mo16974a(aVar, type2, Integer.valueOf(i3)));
                aVar.m17332a(collection);
                if (cVar.mo17222a() == 16) {
                    cVar.mo17221a(this.f7483d);
                }
                i3++;
            }
        } else {
            if (sVar2 == null) {
                sVar2 = aVar.m17319d().m17138a(type2);
                this.f7484e = sVar2;
            }
            collection.add(sVar2.mo16974a(aVar, type2, 0));
            aVar.m17332a(collection);
        }
    }
}
