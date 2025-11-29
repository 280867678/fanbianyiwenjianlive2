package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alibaba.fastjson.serializer.c */
/* loaded from: classes.dex */
public final class ArraySerializer implements ObjectSerializer {

    /* renamed from: a */
    private final Class<?> f10830a;

    /* renamed from: b */
    private final ObjectSerializer f10831b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArraySerializer(Class<?> cls, ObjectSerializer tVar) {
        this.f10830a = cls;
        this.f10831b = tVar;
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /* renamed from: a */
    public final void mo33185a(JSONSerializer mVar, Object obj, Object obj2, Type type) throws IOException {
        SerializeWriter zVar = mVar.f10849b;
        if (obj != null) {
            int i = 0;
            if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                zVar.write(91);
                while (i < zArr.length) {
                    if (i != 0) {
                        zVar.write(44);
                    }
                    zVar.m33160a(zArr[i]);
                    i++;
                }
                zVar.write(93);
            } else if (obj instanceof byte[]) {
                zVar.m33159a((byte[]) obj);
            } else if (obj instanceof char[]) {
                zVar.m33157b(new String((char[]) obj));
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length = dArr.length - 1;
                if (length == -1) {
                    zVar.append((CharSequence) "[]");
                    return;
                }
                zVar.write(91);
                while (i < length) {
                    double d = dArr[i];
                    if (Double.isNaN(d)) {
                        zVar.m33175a();
                    } else {
                        zVar.append((CharSequence) Double.toString(d));
                    }
                    zVar.write(44);
                    i++;
                }
                double d2 = dArr[length];
                if (Double.isNaN(d2)) {
                    zVar.m33175a();
                } else {
                    zVar.append((CharSequence) Double.toString(d2));
                }
                zVar.write(93);
            } else if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                int length2 = fArr.length - 1;
                if (length2 == -1) {
                    zVar.append((CharSequence) "[]");
                    return;
                }
                zVar.write(91);
                while (i < length2) {
                    float f = fArr[i];
                    if (Float.isNaN(f)) {
                        zVar.m33175a();
                    } else {
                        zVar.append((CharSequence) Float.toString(f));
                    }
                    zVar.write(44);
                    i++;
                }
                float f2 = fArr[length2];
                if (Float.isNaN(f2)) {
                    zVar.m33175a();
                } else {
                    zVar.append((CharSequence) Float.toString(f2));
                }
                zVar.write(93);
            } else if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                zVar.write(91);
                while (i < iArr.length) {
                    if (i != 0) {
                        zVar.write(44);
                    }
                    zVar.m33158b(iArr[i]);
                    i++;
                }
                zVar.write(93);
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                zVar.write(91);
                while (i < jArr.length) {
                    if (i != 0) {
                        zVar.write(44);
                    }
                    zVar.m33172a(jArr[i]);
                    i++;
                }
                zVar.write(93);
            } else if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                zVar.write(91);
                while (i < sArr.length) {
                    if (i != 0) {
                        zVar.write(44);
                    }
                    zVar.m33158b(sArr[i]);
                    i++;
                }
                zVar.write(93);
            } else {
                Object[] objArr = (Object[]) obj;
                int length3 = objArr.length;
                SerialContext wVar = mVar.f10857j;
                mVar.m33217a(wVar, obj, obj2, 0);
                try {
                    zVar.write(91);
                    while (i < length3) {
                        if (i != 0) {
                            zVar.write(44);
                        }
                        Object obj3 = objArr[i];
                        if (obj3 == null) {
                            if (!zVar.m33170a(SerializerFeature.WriteNullStringAsEmpty) || !(obj instanceof String[])) {
                                zVar.append((CharSequence) "null");
                            } else {
                                zVar.m33157b("");
                            }
                        } else if (obj3.getClass() == this.f10830a) {
                            this.f10831b.mo33185a(mVar, obj3, Integer.valueOf(i), null);
                        } else {
                            mVar.f10848a.m33176b(obj3.getClass()).mo33185a(mVar, obj3, Integer.valueOf(i), null);
                        }
                        i++;
                    }
                    zVar.write(93);
                } finally {
                    mVar.f10857j = wVar;
                }
            }
        } else if ((zVar.f10893c & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
            zVar.write("[]");
        } else {
            zVar.m33175a();
        }
    }
}
