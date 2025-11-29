package com.p168a.p169a.p174d;

import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DecimalFormat;

/* renamed from: com.a.a.d.w */
/* loaded from: classes.dex */
public class DoubleSerializer implements ObjectSerializer {

    /* renamed from: a */
    public static final DoubleSerializer f7767a = new DoubleSerializer();

    /* renamed from: b */
    private DecimalFormat f7768b;

    public DoubleSerializer() {
        this.f7768b = null;
    }

    public DoubleSerializer(DecimalFormat decimalFormat) {
        this.f7768b = null;
        this.f7768b = decimalFormat;
    }

    public DoubleSerializer(String str) {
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
        double doubleValue = ((Double) obj).doubleValue();
        if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
            baVar.m17007b();
            return;
        }
        DecimalFormat decimalFormat = this.f7768b;
        if (decimalFormat == null) {
            baVar.m17022a(doubleValue, true);
        } else {
            baVar.write(decimalFormat.format(doubleValue));
        }
    }
}
