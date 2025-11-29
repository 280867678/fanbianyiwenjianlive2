package com.p168a.p169a.p174d;

import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.a.a.d.au */
/* loaded from: classes.dex */
public class ReferenceCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final ReferenceCodec f7653a = new ReferenceCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 12;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        Object obj3;
        if (obj instanceof AtomicReference) {
            obj3 = ((AtomicReference) obj).get();
        } else {
            obj3 = ((Reference) obj).get();
        }
        agVar.m17073c(obj3);
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Object a = aVar.m17336a(parameterizedType.getActualTypeArguments()[0]);
        Type rawType = parameterizedType.getRawType();
        if (rawType == AtomicReference.class) {
            return (T) new AtomicReference(a);
        }
        if (rawType == WeakReference.class) {
            return (T) new WeakReference(a);
        }
        if (rawType == SoftReference.class) {
            return (T) new SoftReference(a);
        }
        throw new UnsupportedOperationException(rawType.toString());
    }
}
