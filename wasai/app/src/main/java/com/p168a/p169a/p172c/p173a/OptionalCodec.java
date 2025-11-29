package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.JSONException;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p174d.JSONSerializer;
import com.p168a.p169a.p174d.ObjectSerializer;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;

/* renamed from: com.a.a.c.a.t */
/* loaded from: classes.dex */
public class OptionalCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static OptionalCodec f7522a = new OptionalCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 12;
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        if (type == OptionalInt.class) {
            Integer m = TypeUtils.m16859m(aVar.m17341a((Class<Object>) Integer.class));
            if (m == null) {
                return (T) OptionalInt.empty();
            }
            return (T) OptionalInt.of(m.intValue());
        } else if (type == OptionalLong.class) {
            Long l = TypeUtils.m16860l(aVar.m17341a((Class<Object>) Long.class));
            if (l == null) {
                return (T) OptionalLong.empty();
            }
            return (T) OptionalLong.of(l.longValue());
        } else if (type == OptionalDouble.class) {
            Double h = TypeUtils.m16865h(aVar.m17341a((Class<Object>) Double.class));
            if (h == null) {
                return (T) OptionalDouble.empty();
            }
            return (T) OptionalDouble.of(h.doubleValue());
        } else {
            Object a = aVar.m17336a(TypeUtils.m16876c(type));
            if (a == null) {
                return (T) Optional.empty();
            }
            return (T) Optional.of(a);
        }
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        if (obj == null) {
            agVar.m17069g();
        } else if (obj instanceof Optional) {
            Optional optional = (Optional) obj;
            agVar.m17073c(optional.isPresent() ? optional.get() : null);
        } else if (obj instanceof OptionalDouble) {
            OptionalDouble optionalDouble = (OptionalDouble) obj;
            if (optionalDouble.isPresent()) {
                agVar.m17073c(Double.valueOf(optionalDouble.getAsDouble()));
            } else {
                agVar.m17069g();
            }
        } else if (obj instanceof OptionalInt) {
            OptionalInt optionalInt = (OptionalInt) obj;
            if (optionalInt.isPresent()) {
                agVar.f7633b.m17001c(optionalInt.getAsInt());
            } else {
                agVar.m17069g();
            }
        } else if (obj instanceof OptionalLong) {
            OptionalLong optionalLong = (OptionalLong) obj;
            if (optionalLong.isPresent()) {
                agVar.f7633b.m17018a(optionalLong.getAsLong());
            } else {
                agVar.m17069g();
            }
        } else {
            throw new JSONException("not support optional : " + obj.getClass());
        }
    }
}
