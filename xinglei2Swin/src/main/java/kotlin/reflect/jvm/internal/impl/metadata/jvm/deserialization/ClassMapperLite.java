package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;

public final class ClassMapperLite {
    public static final ClassMapperLite INSTANCE = new ClassMapperLite();
    private static final String kotlin;
    private static final Map<String, String> map;

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static {
        /*
        r0 = new kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite;
        r0.<init>();
        INSTANCE = r0;
        r0 = 6;
        r0 = new java.lang.Character[r0];
        r1 = 107; // 0x6b float:1.5E-43 double:5.3E-322;
        r1 = java.lang.Character.valueOf(r1);
        r2 = 0;
        r0[r2] = r1;
        r1 = 111; // 0x6f float:1.56E-43 double:5.5E-322;
        r1 = java.lang.Character.valueOf(r1);
        r3 = 1;
        r0[r3] = r1;
        r1 = 116; // 0x74 float:1.63E-43 double:5.73E-322;
        r1 = java.lang.Character.valueOf(r1);
        r3 = 2;
        r0[r3] = r1;
        r1 = 108; // 0x6c float:1.51E-43 double:5.34E-322;
        r1 = java.lang.Character.valueOf(r1);
        r4 = 3;
        r0[r4] = r1;
        r1 = 105; // 0x69 float:1.47E-43 double:5.2E-322;
        r1 = java.lang.Character.valueOf(r1);
        r4 = 4;
        r0[r4] = r1;
        r1 = 110; // 0x6e float:1.54E-43 double:5.43E-322;
        r1 = java.lang.Character.valueOf(r1);
        r4 = 5;
        r0[r4] = r1;
        r5 = kotlin.collections.CollectionsKt__CollectionsKt.listOf(r0);
        r6 = "";
        r7 = 0;
        r8 = 0;
        r9 = 0;
        r10 = 0;
        r11 = 0;
        r12 = 62;
        r13 = 0;
        r0 = kotlin.collections.CollectionsKt___CollectionsKt.joinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13);
        kotlin = r0;
        r0 = new java.util.LinkedHashMap;
        r0.<init>();
        r4 = "Boolean";
        r5 = "Z";
        r6 = "Char";
        r7 = "C";
        r8 = "Byte";
        r9 = "B";
        r10 = "Short";
        r11 = "S";
        r12 = "Int";
        r13 = "I";
        r14 = "Float";
        r15 = "F";
        r16 = "Long";
        r17 = "J";
        r18 = "Double";
        r19 = "D";
        r1 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19};
        r1 = kotlin.collections.CollectionsKt__CollectionsKt.listOf(r1);
        r4 = kotlin.collections.CollectionsKt__CollectionsKt.getIndices(r1);
        r3 = kotlin.ranges.RangesKt___RangesKt.step(r4, r3);
        r4 = r3.getFirst();
        r5 = r3.getLast();
        r3 = r3.getStep();
        if (r3 < 0) goto L_0x009a;
    L_0x0097:
        if (r4 > r5) goto L_0x00fe;
    L_0x0099:
        goto L_0x009c;
    L_0x009a:
        if (r4 < r5) goto L_0x00fe;
    L_0x009c:
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r7 = kotlin;
        r6.append(r7);
        r7 = 47;
        r6.append(r7);
        r8 = r1.get(r4);
        r8 = (java.lang.String) r8;
        r6.append(r8);
        r6 = r6.toString();
        r8 = r4 + 1;
        r9 = r1.get(r8);
        r0.put(r6, r9);
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r9 = kotlin;
        r6.append(r9);
        r6.append(r7);
        r7 = r1.get(r4);
        r7 = (java.lang.String) r7;
        r6.append(r7);
        r7 = "Array";
        r6.append(r7);
        r6 = r6.toString();
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r9 = 91;
        r7.append(r9);
        r8 = r1.get(r8);
        r8 = (java.lang.String) r8;
        r7.append(r8);
        r7 = r7.toString();
        r0.put(r6, r7);
        if (r4 == r5) goto L_0x00fe;
    L_0x00fc:
        r4 = r4 + r3;
        goto L_0x009c;
    L_0x00fe:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r3 = kotlin;
        r1.append(r3);
        r3 = "/Unit";
        r1.append(r3);
        r1 = r1.toString();
        r3 = "V";
        r0.put(r1, r3);
        r1 = new kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite$map$1$1;
        r1.<init>(r0);
        r3 = "Any";
        r4 = "java/lang/Object";
        r1.invoke(r3, r4);
        r3 = "Nothing";
        r4 = "java/lang/Void";
        r1.invoke(r3, r4);
        r3 = "Annotation";
        r4 = "java/lang/annotation/Annotation";
        r1.invoke(r3, r4);
        r5 = "String";
        r6 = "CharSequence";
        r7 = "Throwable";
        r8 = "Cloneable";
        r9 = "Number";
        r10 = "Comparable";
        r11 = "Enum";
        r3 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11};
        r3 = kotlin.collections.CollectionsKt__CollectionsKt.listOf(r3);
        r3 = r3.iterator();
    L_0x014a:
        r4 = r3.hasNext();
        if (r4 == 0) goto L_0x016b;
    L_0x0150:
        r4 = r3.next();
        r4 = (java.lang.String) r4;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "java/lang/";
        r5.append(r6);
        r5.append(r4);
        r5 = r5.toString();
        r1.invoke(r4, r5);
        goto L_0x014a;
    L_0x016b:
        r6 = "Iterator";
        r7 = "Collection";
        r8 = "List";
        r9 = "Set";
        r10 = "Map";
        r11 = "ListIterator";
        r3 = new java.lang.String[]{r6, r7, r8, r9, r10, r11};
        r3 = kotlin.collections.CollectionsKt__CollectionsKt.listOf(r3);
        r3 = r3.iterator();
    L_0x0183:
        r4 = r3.hasNext();
        if (r4 == 0) goto L_0x01d8;
    L_0x0189:
        r4 = r3.next();
        r4 = (java.lang.String) r4;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "collections/";
        r5.append(r6);
        r5.append(r4);
        r5 = r5.toString();
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r7 = "java/util/";
        r6.append(r7);
        r6.append(r4);
        r6 = r6.toString();
        r1.invoke(r5, r6);
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "collections/Mutable";
        r5.append(r6);
        r5.append(r4);
        r5 = r5.toString();
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r6.append(r7);
        r6.append(r4);
        r4 = r6.toString();
        r1.invoke(r5, r4);
        goto L_0x0183;
    L_0x01d8:
        r3 = "java/lang/Iterable";
        r4 = "collections/Iterable";
        r1.invoke(r4, r3);
        r4 = "collections/MutableIterable";
        r1.invoke(r4, r3);
        r3 = "java/util/Map$Entry";
        r4 = "collections/Map.Entry";
        r1.invoke(r4, r3);
        r4 = "collections/MutableMap.MutableEntry";
        r1.invoke(r4, r3);
        r3 = 22;
    L_0x01f2:
        if (r2 > r3) goto L_0x0248;
    L_0x01f4:
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "Function";
        r4.append(r5);
        r4.append(r2);
        r4 = r4.toString();
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = kotlin;
        r5.append(r6);
        r6 = "/jvm/functions/Function";
        r5.append(r6);
        r5.append(r2);
        r5 = r5.toString();
        r1.invoke(r4, r5);
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "reflect/KFunction";
        r4.append(r5);
        r4.append(r2);
        r4 = r4.toString();
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = kotlin;
        r5.append(r6);
        r6 = "/reflect/KFunction";
        r5.append(r6);
        r5 = r5.toString();
        r1.invoke(r4, r5);
        r2 = r2 + 1;
        goto L_0x01f2;
    L_0x0248:
        r4 = "Char";
        r5 = "Byte";
        r6 = "Short";
        r7 = "Int";
        r8 = "Float";
        r9 = "Long";
        r10 = "Double";
        r11 = "String";
        r12 = "Enum";
        r2 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11, r12};
        r2 = kotlin.collections.CollectionsKt__CollectionsKt.listOf(r2);
        r2 = r2.iterator();
    L_0x0266:
        r3 = r2.hasNext();
        if (r3 == 0) goto L_0x02a2;
    L_0x026c:
        r3 = r2.next();
        r3 = (java.lang.String) r3;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r4.append(r3);
        r5 = ".Companion";
        r4.append(r5);
        r4 = r4.toString();
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = kotlin;
        r5.append(r6);
        r6 = "/jvm/internal/";
        r5.append(r6);
        r5.append(r3);
        r3 = "CompanionObject";
        r5.append(r3);
        r3 = r5.toString();
        r1.invoke(r4, r3);
        goto L_0x0266;
    L_0x02a2:
        map = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite.<clinit>():void");
    }

    private ClassMapperLite() {
    }

    @JvmStatic
    @NotNull
    public static final String mapClass(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "classId");
        String str2 = (String) map.get(str);
        if (str2 != null) {
            return str2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Matrix.MATRIX_TYPE_RANDOM_LT);
        stringBuilder.append(StringsKt__StringsJVMKt.replace$default(str, '.', (char) Typography.dollar, false, 4, null));
        stringBuilder.append(';');
        return stringBuilder.toString();
    }
}
