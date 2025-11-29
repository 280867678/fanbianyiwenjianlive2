package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DecimalFormat;

/* renamed from: com.alibaba.fastjson.serializer.s */
/* loaded from: classes.dex */
public class NumberCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final NumberCodec f9341a = new NumberCodec();

    /* renamed from: b */
    private DecimalFormat f9342b;

    private NumberCodec() {
        this.f9342b = null;
    }

    public NumberCodec(DecimalFormat decimalFormat) {
        this.f9342b = null;
        this.f9342b = decimalFormat;
    }

    public NumberCodec(String str) {
        this(new DecimalFormat(str));
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public void mo29341a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        String str;
        SerializeWriter zVar = mVar.f9319b;
        if (obj == null) {
            if ((zVar.f9363c & SerializerFeature.WriteNullNumberAsZero.mask) != 0) {
                zVar.write(48);
            } else {
                zVar.m29331a();
            }
        } else if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            if (Float.isNaN(floatValue)) {
                zVar.m29331a();
            } else if (Float.isInfinite(floatValue)) {
                zVar.m29331a();
            } else {
                String f = Float.toString(floatValue);
                if (f.endsWith(".0")) {
                    f = f.substring(0, f.length() - 2);
                }
                zVar.write(f);
                if ((zVar.f9363c & SerializerFeature.WriteClassName.mask) != 0) {
                    zVar.write(70);
                }
            }
        } else {
            double doubleValue = ((Double) obj).doubleValue();
            if (Double.isNaN(doubleValue)) {
                zVar.m29331a();
            } else if (Double.isInfinite(doubleValue)) {
                zVar.m29331a();
            } else {
                DecimalFormat decimalFormat = this.f9342b;
                if (decimalFormat == null) {
                    str = Double.toString(doubleValue);
                    if (str.endsWith(".0")) {
                        str = str.substring(0, str.length() - 2);
                    }
                } else {
                    str = decimalFormat.format(doubleValue);
                }
                zVar.append((CharSequence) str);
                if ((zVar.f9363c & SerializerFeature.WriteClassName.mask) != 0) {
                    zVar.write(68);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v18, types: [java.math.BigDecimal, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.alibaba.fastjson.parser.p083a.ObjectDeserializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T mo29342a(com.alibaba.fastjson.parser.DefaultJSONParser r5, java.lang.reflect.Type r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.NumberCodec.mo29342a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }
}
