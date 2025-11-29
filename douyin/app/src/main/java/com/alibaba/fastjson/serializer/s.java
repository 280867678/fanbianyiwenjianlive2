package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.p.f;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DecimalFormat;

/* compiled from: NumberCodec.java */
/* loaded from: classes.dex */
public class s implements t, f {

    /* renamed from: b  reason: collision with root package name */
    public static final s f3013b = new s();

    /* renamed from: a  reason: collision with root package name */
    private DecimalFormat f3014a;

    private s() {
        this.f3014a = null;
    }

    @Override // com.alibaba.fastjson.serializer.t
    public void a(m mVar, Object obj, Object obj2, Type type) throws IOException {
        String str;
        z zVar = mVar.f3005b;
        if (obj == null) {
            if ((zVar.q0 & SerializerFeature.WriteNullNumberAsZero.mask) != 0) {
                zVar.write(48);
            } else {
                zVar.Q();
            }
        } else if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            if (Float.isNaN(floatValue)) {
                zVar.Q();
            } else if (Float.isInfinite(floatValue)) {
                zVar.Q();
            } else {
                String f = Float.toString(floatValue);
                if (f.endsWith(".0")) {
                    f = f.substring(0, f.length() - 2);
                }
                zVar.write(f);
                if ((zVar.q0 & SerializerFeature.WriteClassName.mask) != 0) {
                    zVar.write(70);
                }
            }
        } else {
            double doubleValue = ((Double) obj).doubleValue();
            if (Double.isNaN(doubleValue)) {
                zVar.Q();
            } else if (Double.isInfinite(doubleValue)) {
                zVar.Q();
            } else {
                DecimalFormat decimalFormat = this.f3014a;
                if (decimalFormat == null) {
                    str = Double.toString(doubleValue);
                    if (str.endsWith(".0")) {
                        str = str.substring(0, str.length() - 2);
                    }
                } else {
                    str = decimalFormat.format(doubleValue);
                }
                zVar.append((CharSequence) str);
                if ((zVar.q0 & SerializerFeature.WriteClassName.mask) != 0) {
                    zVar.write(68);
                }
            }
        }
    }

    public s(DecimalFormat decimalFormat) {
        this.f3014a = null;
        this.f3014a = decimalFormat;
    }

    public s(String str) {
        this(new DecimalFormat(str));
    }

    /* JADX WARN: Type inference failed for: r5v18, types: [java.math.BigDecimal, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.alibaba.fastjson.parser.p.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T a(com.alibaba.fastjson.parser.b r5, java.lang.reflect.Type r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.s.a(com.alibaba.fastjson.parser.b, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }
}
