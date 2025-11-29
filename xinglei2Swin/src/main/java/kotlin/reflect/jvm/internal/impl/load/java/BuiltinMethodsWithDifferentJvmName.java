package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BuiltinMethodsWithDifferentJvmName {
    public static final BuiltinMethodsWithDifferentJvmName INSTANCE = new BuiltinMethodsWithDifferentJvmName();
    private static final Map<Name, List<Name>> JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP;
    private static final Map<NameAndSignature, Name> NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP;
    @NotNull
    private static final List<Name> ORIGINAL_SHORT_NAMES;
    private static final NameAndSignature REMOVE_AT_NAME_AND_SIGNATURE;
    private static final Map<String, Name> SIGNATURE_TO_JVM_REPRESENTATION_NAME;

    static {
        String desc = JvmPrimitiveType.INT.getDesc();
        String str = "JvmPrimitiveType.INT.desc";
        Intrinsics.checkNotNullExpressionValue(desc, str);
        REMOVE_AT_NAME_AND_SIGNATURE = SpecialBuiltinMembers.method("java/util/List", "removeAt", desc, "Ljava/lang/Object;");
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
        Pair[] pairArr = new Pair[8];
        String str2 = "Number";
        String javaLang = signatureBuildingComponents.javaLang(str2);
        String desc2 = JvmPrimitiveType.BYTE.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc2, "JvmPrimitiveType.BYTE.desc");
        String str3 = "";
        pairArr[0] = TuplesKt.to(SpecialBuiltinMembers.method(javaLang, "toByte", str3, desc2), Name.identifier("byteValue"));
        javaLang = signatureBuildingComponents.javaLang(str2);
        desc2 = JvmPrimitiveType.SHORT.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc2, "JvmPrimitiveType.SHORT.desc");
        pairArr[1] = TuplesKt.to(SpecialBuiltinMembers.method(javaLang, "toShort", str3, desc2), Name.identifier("shortValue"));
        javaLang = signatureBuildingComponents.javaLang(str2);
        desc2 = JvmPrimitiveType.INT.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc2, str);
        pairArr[2] = TuplesKt.to(SpecialBuiltinMembers.method(javaLang, "toInt", str3, desc2), Name.identifier("intValue"));
        javaLang = signatureBuildingComponents.javaLang(str2);
        desc2 = JvmPrimitiveType.LONG.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc2, "JvmPrimitiveType.LONG.desc");
        pairArr[3] = TuplesKt.to(SpecialBuiltinMembers.method(javaLang, "toLong", str3, desc2), Name.identifier("longValue"));
        javaLang = signatureBuildingComponents.javaLang(str2);
        desc2 = JvmPrimitiveType.FLOAT.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc2, "JvmPrimitiveType.FLOAT.desc");
        pairArr[4] = TuplesKt.to(SpecialBuiltinMembers.method(javaLang, "toFloat", str3, desc2), Name.identifier("floatValue"));
        str2 = signatureBuildingComponents.javaLang(str2);
        javaLang = JvmPrimitiveType.DOUBLE.getDesc();
        Intrinsics.checkNotNullExpressionValue(javaLang, "JvmPrimitiveType.DOUBLE.desc");
        pairArr[5] = TuplesKt.to(SpecialBuiltinMembers.method(str2, "toDouble", str3, javaLang), Name.identifier("doubleValue"));
        pairArr[6] = TuplesKt.to(REMOVE_AT_NAME_AND_SIGNATURE, Name.identifier("remove"));
        desc = signatureBuildingComponents.javaLang("CharSequence");
        str2 = JvmPrimitiveType.INT.getDesc();
        Intrinsics.checkNotNullExpressionValue(str2, str);
        str = JvmPrimitiveType.CHAR.getDesc();
        Intrinsics.checkNotNullExpressionValue(str, "JvmPrimitiveType.CHAR.desc");
        pairArr[7] = TuplesKt.to(SpecialBuiltinMembers.method(desc, "get", str2, str), Name.identifier("charAt"));
        NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP = MapsKt__MapsKt.mapOf(pairArr);
        Map map = NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP;
        Map linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Entry entry : map.entrySet()) {
            linkedHashMap.put(((NameAndSignature) entry.getKey()).getSignature(), entry.getValue());
        }
        SIGNATURE_TO_JVM_REPRESENTATION_NAME = linkedHashMap;
        Iterable<NameAndSignature> keySet = NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP.keySet();
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(keySet, 10));
        for (NameAndSignature name : keySet) {
            arrayList.add(name.getName());
        }
        ORIGINAL_SHORT_NAMES = arrayList;
        Iterable<Entry> entrySet = NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP.entrySet();
        Iterable<Pair> arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(entrySet, 10));
        for (Entry entry2 : entrySet) {
            arrayList2.add(new Pair(((NameAndSignature) entry2.getKey()).getName(), entry2.getValue()));
        }
        map = new LinkedHashMap();
        for (Pair pair : arrayList2) {
            Name name2 = (Name) pair.getSecond();
            ArrayList arrayList3 = map.get(name2);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                map.put(name2, arrayList3);
            }
            arrayList3.add((Name) pair.getFirst());
        }
        JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP = map;
    }

    private BuiltinMethodsWithDifferentJvmName() {
    }

    @NotNull
    public final List<Name> getORIGINAL_SHORT_NAMES() {
        return ORIGINAL_SHORT_NAMES;
    }

    public final boolean getSameAsRenamedInJvmBuiltin(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "$this$sameAsRenamedInJvmBuiltin");
        return ORIGINAL_SHORT_NAMES.contains(name);
    }

    @Nullable
    public final Name getJvmName(@NotNull SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Intrinsics.checkNotNullParameter(simpleFunctionDescriptor, "functionDescriptor");
        Map map = SIGNATURE_TO_JVM_REPRESENTATION_NAME;
        simpleFunctionDescriptor = MethodSignatureMappingKt.computeJvmSignature(simpleFunctionDescriptor);
        return simpleFunctionDescriptor != null ? (Name) map.get(simpleFunctionDescriptor) : null;
    }

    public final boolean isBuiltinFunctionWithDifferentNameInJvm(@NotNull SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Intrinsics.checkNotNullParameter(simpleFunctionDescriptor, "functionDescriptor");
        return KotlinBuiltIns.isBuiltIn(simpleFunctionDescriptor) && DescriptorUtilsKt.firstOverridden$default(simpleFunctionDescriptor, false, new BuiltinMethodsWithDifferentJvmName$isBuiltinFunctionWithDifferentNameInJvm$1(simpleFunctionDescriptor), 1, null) != null;
    }

    @NotNull
    public final List<Name> getBuiltinFunctionNamesByJvmName(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List list = (List) JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP.get(name);
        return list != null ? list : CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean isRemoveAtByIndex(@NotNull SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Intrinsics.checkNotNullParameter(simpleFunctionDescriptor, "$this$isRemoveAtByIndex");
        return (!Intrinsics.areEqual(simpleFunctionDescriptor.getName().asString(), (Object) "removeAt") || Intrinsics.areEqual(MethodSignatureMappingKt.computeJvmSignature(simpleFunctionDescriptor), REMOVE_AT_NAME_AND_SIGNATURE.getSignature()) == null) ? null : true;
    }
}
