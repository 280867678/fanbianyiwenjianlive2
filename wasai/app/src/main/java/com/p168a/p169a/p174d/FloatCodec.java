package com.p168a.p169a.p174d;

import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.text.NumberFormat;

/* renamed from: com.a.a.d.aa */
/* loaded from: classes.dex */
public class FloatCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static FloatCodec f7626a = new FloatCodec();

    /* renamed from: b */
    private NumberFormat f7627b;

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 2;
    }

    public FloatCodec() {
    }

    public FloatCodec(DecimalFormat decimalFormat) {
        this.f7627b = decimalFormat;
    }

    public FloatCodec(String str) {
        this(new DecimalFormat(str));
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17004b(SerializerFeature.WriteNullNumberAsZero);
            return;
        }
        float floatValue = ((Float) obj).floatValue();
        NumberFormat numberFormat = this.f7627b;
        if (numberFormat != null) {
            baVar.write(numberFormat.format(floatValue));
        } else {
            baVar.m17021a(floatValue, true);
        }
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        return (T) m17090a(aVar);
    }

    /* renamed from: a */
    public static <T> T m17090a(DefaultJSONParser aVar) {
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 2) {
            String s = cVar.mo17150s();
            cVar.mo17221a(16);
            return (T) Float.valueOf(Float.parseFloat(s));
        } else if (cVar.mo17222a() == 3) {
            float u = cVar.mo17183u();
            cVar.mo17221a(16);
            return (T) Float.valueOf(u);
        } else {
            Object m = aVar.m17310m();
            if (m == null) {
                return null;
            }
            return (T) TypeUtils.m16867g(m);
        }
    }
}
