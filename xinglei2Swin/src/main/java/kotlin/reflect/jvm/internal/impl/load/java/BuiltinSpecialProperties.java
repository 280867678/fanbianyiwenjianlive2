package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BuiltinSpecialProperties {
    private static final Map<Name, List<Name>> GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP;
    public static final BuiltinSpecialProperties INSTANCE = new BuiltinSpecialProperties();
    @NotNull
    private static final Map<FqName, Name> PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP;
    private static final Set<FqName> SPECIAL_FQ_NAMES = PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP.keySet();
    @NotNull
    private static final Set<Name> SPECIAL_SHORT_NAMES;

    static {
        Pair[] pairArr = new Pair[8];
        FqNameUnsafe fqNameUnsafe = KotlinBuiltIns.FQ_NAMES._enum;
        String str = "BUILTIN_NAMES._enum";
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafe, str);
        String str2 = "name";
        pairArr[0] = TuplesKt.to(SpecialBuiltinMembers.childSafe(fqNameUnsafe, str2), Name.identifier(str2));
        fqNameUnsafe = KotlinBuiltIns.FQ_NAMES._enum;
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafe, str);
        str = "ordinal";
        pairArr[1] = TuplesKt.to(SpecialBuiltinMembers.childSafe(fqNameUnsafe, str), Name.identifier(str));
        FqName fqName = KotlinBuiltIns.FQ_NAMES.collection;
        Intrinsics.checkNotNullExpressionValue(fqName, "BUILTIN_NAMES.collection");
        str = "size";
        pairArr[2] = TuplesKt.to(SpecialBuiltinMembers.child(fqName, str), Name.identifier(str));
        fqName = KotlinBuiltIns.FQ_NAMES.map;
        str2 = "BUILTIN_NAMES.map";
        Intrinsics.checkNotNullExpressionValue(fqName, str2);
        pairArr[3] = TuplesKt.to(SpecialBuiltinMembers.child(fqName, str), Name.identifier(str));
        fqNameUnsafe = KotlinBuiltIns.FQ_NAMES.charSequence;
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafe, "BUILTIN_NAMES.charSequence");
        str = "length";
        pairArr[4] = TuplesKt.to(SpecialBuiltinMembers.childSafe(fqNameUnsafe, str), Name.identifier(str));
        fqName = KotlinBuiltIns.FQ_NAMES.map;
        Intrinsics.checkNotNullExpressionValue(fqName, str2);
        pairArr[5] = TuplesKt.to(SpecialBuiltinMembers.child(fqName, "keys"), Name.identifier("keySet"));
        fqName = KotlinBuiltIns.FQ_NAMES.map;
        Intrinsics.checkNotNullExpressionValue(fqName, str2);
        str = "values";
        pairArr[6] = TuplesKt.to(SpecialBuiltinMembers.child(fqName, str), Name.identifier(str));
        fqName = KotlinBuiltIns.FQ_NAMES.map;
        Intrinsics.checkNotNullExpressionValue(fqName, str2);
        pairArr[7] = TuplesKt.to(SpecialBuiltinMembers.child(fqName, "entries"), Name.identifier("entrySet"));
        PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP = MapsKt__MapsKt.mapOf(pairArr);
        Iterable<Entry> entrySet = PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP.entrySet();
        Iterable<Pair> arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(entrySet, 10));
        for (Entry entry : entrySet) {
            arrayList.add(new Pair(((FqName) entry.getKey()).shortName(), entry.getValue()));
        }
        Map linkedHashMap = new LinkedHashMap();
        for (Pair pair : arrayList) {
            Object second = pair.getSecond();
            Intrinsics.checkNotNullExpressionValue(second, "it.second");
            Name name = (Name) second;
            ArrayList arrayList2 = linkedHashMap.get(name);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(name, arrayList2);
            }
            arrayList2.add((Name) pair.getFirst());
        }
        GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP = linkedHashMap;
        Iterable<FqName> iterable = SPECIAL_FQ_NAMES;
        Iterable arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (FqName shortName : iterable) {
            arrayList3.add(shortName.shortName());
        }
        SPECIAL_SHORT_NAMES = CollectionsKt___CollectionsKt.toSet(arrayList3);
    }

    private BuiltinSpecialProperties() {
    }

    @NotNull
    public final Set<Name> getSPECIAL_SHORT_NAMES$descriptors_jvm() {
        return SPECIAL_SHORT_NAMES;
    }

    public final boolean hasBuiltinSpecialPropertyFqName(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "callableMemberDescriptor");
        if (SPECIAL_SHORT_NAMES.contains(callableMemberDescriptor.getName())) {
            return hasBuiltinSpecialPropertyFqNameImpl(callableMemberDescriptor);
        }
        return null;
    }

    private final boolean hasBuiltinSpecialPropertyFqNameImpl(CallableMemberDescriptor callableMemberDescriptor) {
        if (CollectionsKt___CollectionsKt.contains(SPECIAL_FQ_NAMES, DescriptorUtilsKt.fqNameOrNull(callableMemberDescriptor)) && callableMemberDescriptor.getValueParameters().isEmpty()) {
            return true;
        }
        boolean z = false;
        if (!KotlinBuiltIns.isBuiltIn(callableMemberDescriptor)) {
            return false;
        }
        CallableMemberDescriptor<CallableMemberDescriptor> overriddenDescriptors = callableMemberDescriptor.getOverriddenDescriptors();
        Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "overriddenDescriptors");
        if (!(overriddenDescriptors instanceof Collection) || !overriddenDescriptors.isEmpty()) {
            for (CallableMemberDescriptor callableMemberDescriptor2 : overriddenDescriptors) {
                BuiltinSpecialProperties builtinSpecialProperties = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(callableMemberDescriptor2, "it");
                if (builtinSpecialProperties.hasBuiltinSpecialPropertyFqName(callableMemberDescriptor2)) {
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    @NotNull
    public final List<Name> getPropertyNameCandidatesBySpecialGetterName(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name1");
        List list = (List) GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP.get(name);
        return list != null ? list : CollectionsKt__CollectionsKt.emptyList();
    }

    @Nullable
    public final String getBuiltinSpecialPropertyGetterName(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "$this$getBuiltinSpecialPropertyGetterName");
        boolean isBuiltIn = KotlinBuiltIns.isBuiltIn(callableMemberDescriptor);
        if (_Assertions.ENABLED) {
            if (!isBuiltIn) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("This method is defined only for builtin members, but ");
                stringBuilder.append(callableMemberDescriptor);
                stringBuilder.append(" found");
                throw new AssertionError(stringBuilder.toString());
            }
        }
        callableMemberDescriptor = DescriptorUtilsKt.firstOverridden$default(DescriptorUtilsKt.getPropertyIfAccessor(callableMemberDescriptor), false, BuiltinSpecialProperties$getBuiltinSpecialPropertyGetterName$descriptor$1.INSTANCE, 1, null);
        if (callableMemberDescriptor == null) {
            return null;
        }
        Name name = (Name) PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP.get(DescriptorUtilsKt.getFqNameSafe(callableMemberDescriptor));
        if (name != null) {
            return name.asString();
        }
        return null;
    }
}
