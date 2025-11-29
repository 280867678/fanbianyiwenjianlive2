package com.p168a.p169a.p174d;

import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.ar */
/* loaded from: classes.dex */
public class PrimitiveArraySerializer implements ObjectSerializer {

    /* renamed from: a */
    public static PrimitiveArraySerializer f7652a = new PrimitiveArraySerializer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public final void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17004b(SerializerFeature.WriteNullListAsEmpty);
            return;
        }
        int i2 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            baVar.write(91);
            while (i2 < iArr.length) {
                if (i2 != 0) {
                    baVar.write(44);
                }
                baVar.m17001c(iArr[i2]);
                i2++;
            }
            baVar.write(93);
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            baVar.write(91);
            while (i2 < sArr.length) {
                if (i2 != 0) {
                    baVar.write(44);
                }
                baVar.m17001c(sArr[i2]);
                i2++;
            }
            baVar.write(93);
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            baVar.write(91);
            while (i2 < jArr.length) {
                if (i2 != 0) {
                    baVar.write(44);
                }
                baVar.m17018a(jArr[i2]);
                i2++;
            }
            baVar.write(93);
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            baVar.write(91);
            while (i2 < zArr.length) {
                if (i2 != 0) {
                    baVar.write(44);
                }
                baVar.m17009a(zArr[i2]);
                i2++;
            }
            baVar.write(93);
        } else if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            baVar.write(91);
            while (i2 < fArr.length) {
                if (i2 != 0) {
                    baVar.write(44);
                }
                float f = fArr[i2];
                if (Float.isNaN(f)) {
                    baVar.m17007b();
                } else {
                    baVar.append((CharSequence) Float.toString(f));
                }
                i2++;
            }
            baVar.write(93);
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            baVar.write(91);
            while (i2 < dArr.length) {
                if (i2 != 0) {
                    baVar.write(44);
                }
                double d = dArr[i2];
                if (Double.isNaN(d)) {
                    baVar.m17007b();
                } else {
                    baVar.append((CharSequence) Double.toString(d));
                }
                i2++;
            }
            baVar.write(93);
        } else if (obj instanceof byte[]) {
            baVar.m17008a((byte[]) obj);
        } else {
            baVar.m17012a(new String((char[]) obj));
        }
    }
}
