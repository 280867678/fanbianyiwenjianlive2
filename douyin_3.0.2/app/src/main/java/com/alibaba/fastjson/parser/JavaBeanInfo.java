package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.p082a.FieldInfo;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alibaba.fastjson.parser.g */
/* loaded from: classes.dex */
public class JavaBeanInfo {

    /* renamed from: a */
    final Constructor<?> f9249a;

    /* renamed from: b */
    final int f9250b;

    /* renamed from: c */
    final Constructor<?> f9251c;

    /* renamed from: d */
    final Method f9252d;

    /* renamed from: e */
    final FieldInfo[] f9253e;

    /* renamed from: f */
    final FieldInfo[] f9254f;

    /* renamed from: g */
    final JSONType f9255g;

    /* renamed from: h */
    boolean f9256h = false;

    /* renamed from: i */
    final boolean f9257i;

    /* renamed from: j */
    public final String f9258j;

    /* renamed from: k */
    public final String f9259k;

    /* renamed from: l */
    public final int f9260l;

    /* renamed from: m */
    public final String[] f9261m;

    JavaBeanInfo(Class<?> cls, Constructor<?> constructor, Constructor<?> constructor2, Method method, FieldInfo[] aVarArr, FieldInfo[] aVarArr2, JSONType jSONType, String[] strArr) {
        int i;
        boolean z;
        int i2 = 0;
        this.f9249a = constructor;
        this.f9251c = constructor2;
        this.f9252d = method;
        this.f9253e = aVarArr;
        this.f9255g = jSONType;
        if (strArr == null || strArr.length != aVarArr.length) {
            this.f9261m = strArr;
        } else {
            this.f9261m = null;
        }
        if (jSONType != null) {
            String typeName = jSONType.typeName();
            this.f9258j = typeName.length() <= 0 ? cls.getName() : typeName;
            String typeKey = jSONType.typeKey();
            this.f9259k = typeKey.length() <= 0 ? null : typeKey;
            i = 0;
            for (Feature feature : jSONType.parseFeatures()) {
                i |= feature.mask;
            }
        } else {
            this.f9258j = cls.getName();
            this.f9259k = null;
            i = 0;
        }
        this.f9260l = i;
        if (jSONType != null) {
            Feature[] parseFeatures = jSONType.parseFeatures();
            z = false;
            for (Feature feature2 : parseFeatures) {
                if (feature2 == Feature.SupportArrayToBean) {
                    z = true;
                }
            }
        } else {
            z = false;
        }
        this.f9257i = z;
        FieldInfo[] a = m29418a(aVarArr, aVarArr2);
        this.f9254f = Arrays.equals(aVarArr, a) ? aVarArr : a;
        if (constructor != null) {
            i2 = constructor.getParameterTypes().length;
        } else if (method != null) {
            i2 = method.getParameterTypes().length;
        }
        this.f9250b = i2;
    }

    /* renamed from: a */
    private FieldInfo[] m29418a(FieldInfo[] aVarArr, FieldInfo[] aVarArr2) {
        String[] orders;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        JSONType jSONType = this.f9255g;
        if (!(jSONType == null || (orders = jSONType.orders()) == null || orders.length == 0)) {
            int i = 0;
            while (true) {
                if (i >= orders.length) {
                    z = true;
                    break;
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= aVarArr2.length) {
                        z4 = false;
                        break;
                    } else if (aVarArr2[i2].f9101a.equals(orders[i])) {
                        z4 = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (!z4) {
                    z = false;
                    break;
                }
                i++;
            }
            if (!z) {
                return aVarArr2;
            }
            if (orders.length == aVarArr.length) {
                int i3 = 0;
                while (true) {
                    if (i3 >= orders.length) {
                        z3 = true;
                        break;
                    } else if (!aVarArr2[i3].f9101a.equals(orders[i3])) {
                        z3 = false;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (z3) {
                    return aVarArr2;
                }
                FieldInfo[] aVarArr3 = new FieldInfo[aVarArr2.length];
                for (int i4 = 0; i4 < orders.length; i4++) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= aVarArr2.length) {
                            break;
                        } else if (aVarArr2[i5].f9101a.equals(orders[i4])) {
                            aVarArr3[i4] = aVarArr2[i5];
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
                this.f9256h = true;
                return aVarArr3;
            }
            FieldInfo[] aVarArr4 = new FieldInfo[aVarArr2.length];
            for (int i6 = 0; i6 < orders.length; i6++) {
                int i7 = 0;
                while (true) {
                    if (i7 >= aVarArr2.length) {
                        break;
                    } else if (aVarArr2[i7].f9101a.equals(orders[i6])) {
                        aVarArr4[i6] = aVarArr2[i7];
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            int length = orders.length;
            for (int i8 = 0; i8 < aVarArr2.length; i8++) {
                for (int i9 = 0; i9 < aVarArr4.length && i9 < length; i9++) {
                    if (aVarArr4[i8].m29618b(aVarArr2[i9])) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
                if (!z2) {
                    aVarArr4[length] = aVarArr2[i8];
                    length++;
                }
            }
            this.f9256h = true;
        }
        return aVarArr2;
    }

    /* renamed from: a */
    static boolean m29419a(List<FieldInfo> list, FieldInfo aVar, boolean z) {
        if (!z) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                FieldInfo aVar2 = list.get(i);
                if (aVar2.f9101a.equals(aVar.f9101a) && (!aVar2.f9109i || aVar.f9109i)) {
                    return false;
                }
            }
        }
        list.add(aVar);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0627  */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r0v79, types: [java.lang.reflect.Type[]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.alibaba.fastjson.parser.JavaBeanInfo m29420a(java.lang.Class<?> r38, int r39, java.lang.reflect.Type r40, boolean r41, boolean r42, boolean r43, boolean r44, com.alibaba.fastjson.PropertyNamingStrategy r45) {
        /*
            Method dump skipped, instructions count: 2210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JavaBeanInfo.m29420a(java.lang.Class, int, java.lang.reflect.Type, boolean, boolean, boolean, boolean, com.alibaba.fastjson.PropertyNamingStrategy):com.alibaba.fastjson.parser.g");
    }
}
