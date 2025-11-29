package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record.Operation;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;

public final class JvmNameResolver implements NameResolver {
    public static final Companion Companion = new Companion();
    @NotNull
    private static final List<String> PREDEFINED_STRINGS;
    private static final Map<String, Integer> PREDEFINED_STRINGS_MAP;
    private static final String kotlin = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf(new Character[]{Character.valueOf('k'), Character.valueOf('o'), Character.valueOf('t'), Character.valueOf('l'), Character.valueOf('i'), Character.valueOf('n')}), "", null, null, 0, null, null, 62, null);
    private final Set<Integer> localNameIndices;
    private final List<Record> records;
    @NotNull
    private final String[] strings;
    @NotNull
    private final StringTableTypes types;

    public static final class Companion {
        private Companion() {
        }
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[Operation.values().length];

        static {
            $EnumSwitchMapping$0[Operation.NONE.ordinal()] = 1;
            $EnumSwitchMapping$0[Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            $EnumSwitchMapping$0[Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
        }
    }

    public JvmNameResolver(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes r4, @org.jetbrains.annotations.NotNull java.lang.String[] r5) {
        /* JADX: method processing error */
/*
Error: java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:410)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.fixIterableType(LoopRegionVisitor.java:308)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.checkIterableForEach(LoopRegionVisitor.java:249)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.processLoopRegion(LoopRegionVisitor.java:68)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.enterRegion(LoopRegionVisitor.java:52)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:56)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:18)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:46)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = "types";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0);
        r0 = "strings";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0);
        r3.<init>();
        r3.types = r4;
        r3.strings = r5;
        r4 = r3.types;
        r4 = r4.getLocalNameList();
        r5 = r4.isEmpty();
        if (r5 == 0) goto L_0x0022;
    L_0x001d:
        r4 = kotlin.collections.SetsKt__SetsKt.emptySet();
        goto L_0x0026;
    L_0x0022:
        r4 = kotlin.collections.CollectionsKt___CollectionsKt.toSet(r4);
    L_0x0026:
        r3.localNameIndices = r4;
        r4 = new java.util.ArrayList;
        r4.<init>();
        r5 = r3.types;
        r5 = r5.getRecordList();
        r0 = r5.size();
        r4.ensureCapacity(r0);
        r5 = r5.iterator();
    L_0x003e:
        r0 = r5.hasNext();
        if (r0 == 0) goto L_0x005c;
    L_0x0044:
        r0 = r5.next();
        r0 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record) r0;
        r1 = "record";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1);
        r1 = r0.getRange();
        r2 = 0;
    L_0x0054:
        if (r2 >= r1) goto L_0x003e;
    L_0x0056:
        r4.add(r0);
        r2 = r2 + 1;
        goto L_0x0054;
    L_0x005c:
        r4.trimToSize();
        r5 = kotlin.Unit.INSTANCE;
        r3.records = r4;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver.<init>(kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes, java.lang.String[]):void");
    }

    @NotNull
    public String getString(int i) {
        String string;
        int size;
        Integer num;
        int i2 = i;
        Record record = (Record) this.records.get(i2);
        if (record.hasString()) {
            string = record.getString();
        } else {
            if (record.hasPredefinedIndex()) {
                size = PREDEFINED_STRINGS.size();
                int predefinedIndex = record.getPredefinedIndex();
                if (predefinedIndex >= 0) {
                    if (size > predefinedIndex) {
                        string = (String) PREDEFINED_STRINGS.get(record.getPredefinedIndex());
                    }
                }
            }
            string = r0.strings[i2];
        }
        String str = "null cannot be cast to non-null type java.lang.String";
        String str2 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
        String str3 = "string";
        if (record.getSubstringIndexCount() >= 2) {
            List substringIndexList = record.getSubstringIndexList();
            Integer num2 = (Integer) substringIndexList.get(0);
            num = (Integer) substringIndexList.get(1);
            Intrinsics.checkNotNullExpressionValue(num2, "begin");
            if (num2.intValue() >= 0) {
                int intValue = num2.intValue();
                Intrinsics.checkNotNullExpressionValue(num, TtmlNode.END);
                if (intValue <= num.intValue() && num.intValue() <= string.length()) {
                    Intrinsics.checkNotNullExpressionValue(string, str3);
                    int intValue2 = num2.intValue();
                    size = num.intValue();
                    if (string != null) {
                        string = string.substring(intValue2, size);
                        Intrinsics.checkNotNullExpressionValue(string, str2);
                    } else {
                        throw new NullPointerException(str);
                    }
                }
            }
        }
        String str4 = string;
        if (record.getReplaceCharCount() >= 2) {
            List replaceCharList = record.getReplaceCharList();
            num = (Integer) replaceCharList.get(0);
            Integer num3 = (Integer) replaceCharList.get(1);
            Intrinsics.checkNotNullExpressionValue(str4, str3);
            str4 = StringsKt__StringsJVMKt.replace$default(str4, (char) num.intValue(), (char) num3.intValue(), false, 4, null);
        }
        String str5 = str4;
        Enum operation = record.getOperation();
        if (operation == null) {
            operation = Operation.NONE;
        }
        i2 = WhenMappings.$EnumSwitchMapping$0[operation.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                Intrinsics.checkNotNullExpressionValue(str5, str3);
                str5 = StringsKt__StringsJVMKt.replace$default(str5, (char) Typography.dollar, '.', false, 4, null);
            } else if (i2 == 3) {
                if (str5.length() >= 2) {
                    Intrinsics.checkNotNullExpressionValue(str5, str3);
                    i2 = str5.length() - 1;
                    if (str5 != null) {
                        str5 = str5.substring(1, i2);
                        Intrinsics.checkNotNullExpressionValue(str5, str2);
                    } else {
                        throw new NullPointerException(str);
                    }
                }
                str4 = str5;
                Intrinsics.checkNotNullExpressionValue(str4, str3);
                str5 = StringsKt__StringsJVMKt.replace$default(str4, (char) Typography.dollar, '.', false, 4, null);
            }
        }
        Intrinsics.checkNotNullExpressionValue(str5, str3);
        return str5;
    }

    @NotNull
    public String getQualifiedClassName(int i) {
        return getString(i);
    }

    public boolean isLocalClassName(int i) {
        return this.localNameIndices.contains(Integer.valueOf(i));
    }

    static {
        r1 = new String[44];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(kotlin);
        stringBuilder.append("/Any");
        r1[0] = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(kotlin);
        stringBuilder.append("/Nothing");
        r1[1] = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(kotlin);
        stringBuilder.append("/Unit");
        r1[2] = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(kotlin);
        stringBuilder.append("/Throwable");
        r1[3] = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(kotlin);
        stringBuilder.append("/Number");
        r1[4] = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(kotlin);
        stringBuilder.append("/Byte");
        r1[5] = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(kotlin);
        stringBuilder.append("/Double");
        r1[6] = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/Float");
        r1[7] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/Int");
        r1[8] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/Long");
        r1[9] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/Short");
        r1[10] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/Boolean");
        r1[11] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/Char");
        r1[12] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/CharSequence");
        r1[13] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/String");
        r1[14] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/Comparable");
        r1[15] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/Enum");
        r1[16] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/Array");
        r1[17] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/ByteArray");
        r1[18] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/DoubleArray");
        r1[19] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/FloatArray");
        r1[20] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/IntArray");
        r1[21] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/LongArray");
        r1[22] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/ShortArray");
        r1[23] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/BooleanArray");
        r1[24] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/CharArray");
        r1[25] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/Cloneable");
        r1[26] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/Annotation");
        r1[27] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/Iterable");
        r1[28] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/MutableIterable");
        r1[29] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/Collection");
        r1[30] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/MutableCollection");
        r1[31] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/List");
        r1[32] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/MutableList");
        r1[33] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/Set");
        r1[34] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/MutableSet");
        r1[35] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/Map");
        r1[36] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/MutableMap");
        r1[37] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/Map.Entry");
        r1[38] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/MutableMap.MutableEntry");
        r1[39] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/Iterator");
        r1[40] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/MutableIterator");
        r1[41] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/ListIterator");
        r1[42] = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(kotlin);
        stringBuilder2.append("/collections/MutableListIterator");
        r1[43] = stringBuilder2.toString();
        PREDEFINED_STRINGS = CollectionsKt__CollectionsKt.listOf(r1);
        Iterable<IndexedValue> withIndex = CollectionsKt___CollectionsKt.withIndex(PREDEFINED_STRINGS);
        Map linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(withIndex, 10)), 16));
        for (IndexedValue indexedValue : withIndex) {
            linkedHashMap.put((String) indexedValue.getValue(), Integer.valueOf(indexedValue.getIndex()));
        }
        PREDEFINED_STRINGS_MAP = linkedHashMap;
    }
}
