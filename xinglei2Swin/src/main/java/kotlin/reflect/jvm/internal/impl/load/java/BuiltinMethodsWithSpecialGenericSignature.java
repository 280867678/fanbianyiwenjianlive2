package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BuiltinMethodsWithSpecialGenericSignature {
    @NotNull
    private static final List<String> ERASED_COLLECTION_PARAMETER_NAMES;
    private static final List<NameAndSignature> ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES;
    private static final List<String> ERASED_COLLECTION_PARAMETER_SIGNATURES;
    private static final Set<Name> ERASED_VALUE_PARAMETERS_SHORT_NAMES;
    @NotNull
    private static final Set<String> ERASED_VALUE_PARAMETERS_SIGNATURES;
    private static final Map<NameAndSignature, TypeSafeBarrierDescription> GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP;
    public static final BuiltinMethodsWithSpecialGenericSignature INSTANCE = new BuiltinMethodsWithSpecialGenericSignature();
    private static final Map<String, TypeSafeBarrierDescription> SIGNATURE_TO_DEFAULT_VALUES_MAP;

    public enum SpecialSignatureInfo {
        ;
        
        private final boolean isObjectReplacedWithTypeParameter;
        @Nullable
        private final String valueParametersSignature;

        private SpecialSignatureInfo(String str, boolean z) {
            this.valueParametersSignature = str;
            this.isObjectReplacedWithTypeParameter = z;
        }
    }

    public enum TypeSafeBarrierDescription {
        ;
        
        @Nullable
        private final Object defaultValue;

        static final class MAP_GET_OR_DEFAULT extends TypeSafeBarrierDescription {
            MAP_GET_OR_DEFAULT(String str, int i) {
                super(str, i, null);
            }
        }

        private TypeSafeBarrierDescription(Object obj) {
            this.defaultValue = obj;
        }
    }

    static {
        String str;
        String desc;
        Iterable of = SetsKt__SetsKt.setOf("containsAll", "removeAll", "retainAll");
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(of, 10));
        Iterator it = of.iterator();
        while (true) {
            str = "JvmPrimitiveType.BOOLEAN.desc";
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            desc = JvmPrimitiveType.BOOLEAN.getDesc();
            Intrinsics.checkNotNullExpressionValue(desc, str);
            arrayList.add(SpecialBuiltinMembers.method("java/util/Collection", str2, "Ljava/util/Collection;", desc));
        }
        ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES = arrayList;
        Iterable<NameAndSignature> iterable = ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES;
        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (NameAndSignature signature : iterable) {
            arrayList.add(signature.getSignature());
        }
        ERASED_COLLECTION_PARAMETER_SIGNATURES = arrayList;
        iterable = ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES;
        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (NameAndSignature signature2 : iterable) {
            arrayList.add(signature2.getName().asString());
        }
        ERASED_COLLECTION_PARAMETER_NAMES = arrayList;
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
        Pair[] pairArr = new Pair[10];
        desc = "Collection";
        String javaUtil = signatureBuildingComponents.javaUtil(desc);
        String desc2 = JvmPrimitiveType.BOOLEAN.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc2, str);
        String str3 = "Ljava/lang/Object;";
        pairArr[0] = TuplesKt.to(SpecialBuiltinMembers.method(javaUtil, "contains", str3, desc2), TypeSafeBarrierDescription.FALSE);
        desc = signatureBuildingComponents.javaUtil(desc);
        javaUtil = JvmPrimitiveType.BOOLEAN.getDesc();
        Intrinsics.checkNotNullExpressionValue(javaUtil, str);
        desc2 = "remove";
        pairArr[1] = TuplesKt.to(SpecialBuiltinMembers.method(desc, desc2, str3, javaUtil), TypeSafeBarrierDescription.FALSE);
        desc = "Map";
        javaUtil = signatureBuildingComponents.javaUtil(desc);
        String desc3 = JvmPrimitiveType.BOOLEAN.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc3, str);
        pairArr[2] = TuplesKt.to(SpecialBuiltinMembers.method(javaUtil, "containsKey", str3, desc3), TypeSafeBarrierDescription.FALSE);
        javaUtil = signatureBuildingComponents.javaUtil(desc);
        desc3 = JvmPrimitiveType.BOOLEAN.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc3, str);
        pairArr[3] = TuplesKt.to(SpecialBuiltinMembers.method(javaUtil, "containsValue", str3, desc3), TypeSafeBarrierDescription.FALSE);
        javaUtil = signatureBuildingComponents.javaUtil(desc);
        desc3 = JvmPrimitiveType.BOOLEAN.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc3, str);
        str = "Ljava/lang/Object;Ljava/lang/Object;";
        pairArr[4] = TuplesKt.to(SpecialBuiltinMembers.method(javaUtil, desc2, str, desc3), TypeSafeBarrierDescription.FALSE);
        pairArr[5] = TuplesKt.to(SpecialBuiltinMembers.method(signatureBuildingComponents.javaUtil(desc), "getOrDefault", str, str3), TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT);
        pairArr[6] = TuplesKt.to(SpecialBuiltinMembers.method(signatureBuildingComponents.javaUtil(desc), "get", str3, str3), TypeSafeBarrierDescription.NULL);
        pairArr[7] = TuplesKt.to(SpecialBuiltinMembers.method(signatureBuildingComponents.javaUtil(desc), desc2, str3, str3), TypeSafeBarrierDescription.NULL);
        str = "List";
        desc = signatureBuildingComponents.javaUtil(str);
        javaUtil = JvmPrimitiveType.INT.getDesc();
        desc2 = "JvmPrimitiveType.INT.desc";
        Intrinsics.checkNotNullExpressionValue(javaUtil, desc2);
        pairArr[8] = TuplesKt.to(SpecialBuiltinMembers.method(desc, "indexOf", str3, javaUtil), TypeSafeBarrierDescription.INDEX);
        String javaUtil2 = signatureBuildingComponents.javaUtil(str);
        str = JvmPrimitiveType.INT.getDesc();
        Intrinsics.checkNotNullExpressionValue(str, desc2);
        pairArr[9] = TuplesKt.to(SpecialBuiltinMembers.method(javaUtil2, "lastIndexOf", str3, str), TypeSafeBarrierDescription.INDEX);
        GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP = MapsKt__MapsKt.mapOf(pairArr);
        Map map = GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP;
        Map linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Entry entry : map.entrySet()) {
            linkedHashMap.put(((NameAndSignature) entry.getKey()).getSignature(), entry.getValue());
        }
        SIGNATURE_TO_DEFAULT_VALUES_MAP = linkedHashMap;
        iterable = SetsKt___SetsKt.plus(GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP.keySet(), ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES);
        Iterable arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (NameAndSignature name : iterable) {
            arrayList2.add(name.getName());
        }
        ERASED_VALUE_PARAMETERS_SHORT_NAMES = CollectionsKt___CollectionsKt.toSet(arrayList2);
        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (NameAndSignature signature3 : iterable) {
            arrayList2.add(signature3.getSignature());
        }
        ERASED_VALUE_PARAMETERS_SIGNATURES = CollectionsKt___CollectionsKt.toSet(arrayList2);
    }

    private BuiltinMethodsWithSpecialGenericSignature() {
    }

    private final boolean getHasErasedValueParametersInJava(CallableMemberDescriptor callableMemberDescriptor) {
        return CollectionsKt___CollectionsKt.contains(ERASED_VALUE_PARAMETERS_SIGNATURES, MethodSignatureMappingKt.computeJvmSignature(callableMemberDescriptor));
    }

    @JvmStatic
    @Nullable
    public static final FunctionDescriptor getOverriddenBuiltinFunctionWithErasedValueParametersInJava(@NotNull FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = INSTANCE;
        Name name = functionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "functionDescriptor.name");
        if (builtinMethodsWithSpecialGenericSignature.getSameAsBuiltinMethodWithErasedValueParameters(name)) {
            return (FunctionDescriptor) DescriptorUtilsKt.firstOverridden$default(functionDescriptor, false, BuiltinMethodsWithSpecialGenericSignature$getOverriddenBuiltinFunctionWithErasedValueParametersInJava$1.INSTANCE, 1, null);
        }
        return null;
    }

    public final boolean getSameAsBuiltinMethodWithErasedValueParameters(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "$this$sameAsBuiltinMethodWithErasedValueParameters");
        return ERASED_VALUE_PARAMETERS_SHORT_NAMES.contains(name);
    }

    @JvmStatic
    @Nullable
    public static final SpecialSignatureInfo getSpecialSignatureInfo(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "$this$getSpecialSignatureInfo");
        if (!ERASED_VALUE_PARAMETERS_SHORT_NAMES.contains(callableMemberDescriptor.getName())) {
            return null;
        }
        callableMemberDescriptor = DescriptorUtilsKt.firstOverridden$default(callableMemberDescriptor, false, BuiltinMethodsWithSpecialGenericSignature$getSpecialSignatureInfo$builtinSignature$1.INSTANCE, 1, null);
        if (callableMemberDescriptor != null) {
            callableMemberDescriptor = MethodSignatureMappingKt.computeJvmSignature(callableMemberDescriptor);
            if (callableMemberDescriptor != null) {
                if (ERASED_COLLECTION_PARAMETER_SIGNATURES.contains(callableMemberDescriptor)) {
                    return SpecialSignatureInfo.ONE_COLLECTION_PARAMETER;
                }
                if (((TypeSafeBarrierDescription) MapsKt__MapsKt.getValue(SIGNATURE_TO_DEFAULT_VALUES_MAP, callableMemberDescriptor)) == TypeSafeBarrierDescription.NULL) {
                    callableMemberDescriptor = SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC;
                } else {
                    callableMemberDescriptor = SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC;
                }
                return callableMemberDescriptor;
            }
        }
        return null;
    }
}
