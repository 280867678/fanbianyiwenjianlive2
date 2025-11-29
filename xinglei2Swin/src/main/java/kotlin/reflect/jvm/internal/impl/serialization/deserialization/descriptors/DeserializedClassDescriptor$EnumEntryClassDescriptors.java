package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope.DefaultImpls;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class DeserializedClassDescriptor$EnumEntryClassDescriptors {
    private final MemoizedFunctionToNullable<Name, ClassDescriptor> enumEntryByName;
    private final Map<Name, ProtoBuf$EnumEntry> enumEntryProtos;
    private final NotNullLazyValue<Set<Name>> enumMemberNames;
    final /* synthetic */ DeserializedClassDescriptor this$0;

    public DeserializedClassDescriptor$EnumEntryClassDescriptors(DeserializedClassDescriptor deserializedClassDescriptor) {
        this.this$0 = deserializedClassDescriptor;
        Iterable enumEntryList = deserializedClassDescriptor.getClassProto().getEnumEntryList();
        Intrinsics.checkNotNullExpressionValue(enumEntryList, "classProto.enumEntryList");
        Map linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(enumEntryList, 10)), 16));
        for (Object next : enumEntryList) {
            ProtoBuf$EnumEntry protoBuf$EnumEntry = (ProtoBuf$EnumEntry) next;
            NameResolver nameResolver = this.this$0.getC().getNameResolver();
            Intrinsics.checkNotNullExpressionValue(protoBuf$EnumEntry, "it");
            linkedHashMap.put(NameResolverUtilKt.getName(nameResolver, protoBuf$EnumEntry.getName()), next);
        }
        this.enumEntryProtos = linkedHashMap;
        this.enumEntryByName = deserializedClassDescriptor.getC().getStorageManager().createMemoizedFunctionWithNullableValues(new DeserializedClassDescriptor$EnumEntryClassDescriptors$enumEntryByName$1(this));
        this.enumMemberNames = deserializedClassDescriptor.getC().getStorageManager().createLazyValue(new DeserializedClassDescriptor$EnumEntryClassDescriptors$enumMemberNames$1(this));
    }

    @Nullable
    public final ClassDescriptor findEnumEntry(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (ClassDescriptor) this.enumEntryByName.invoke(name);
    }

    private final Set<Name> computeEnumMemberNames() {
        Set hashSet = new HashSet();
        for (KotlinType memberScope : this.this$0.getTypeConstructor().getSupertypes()) {
            for (DeclarationDescriptor declarationDescriptor : DefaultImpls.getContributedDescriptors$default(memberScope.getMemberScope(), null, null, 3, null)) {
                if ((declarationDescriptor instanceof SimpleFunctionDescriptor) || (declarationDescriptor instanceof PropertyDescriptor)) {
                    hashSet.add(declarationDescriptor.getName());
                }
            }
        }
        Iterable functionList = this.this$0.getClassProto().getFunctionList();
        Intrinsics.checkNotNullExpressionValue(functionList, "classProto.functionList");
        Iterator it = functionList.iterator();
        while (true) {
            String str = "it";
            if (!it.hasNext()) {
                break;
            }
            ProtoBuf$Function protoBuf$Function = (ProtoBuf$Function) it.next();
            NameResolver nameResolver = this.this$0.getC().getNameResolver();
            Intrinsics.checkNotNullExpressionValue(protoBuf$Function, str);
            hashSet.add(NameResolverUtilKt.getName(nameResolver, protoBuf$Function.getName()));
        }
        Iterable<ProtoBuf$Property> propertyList = this.this$0.getClassProto().getPropertyList();
        Intrinsics.checkNotNullExpressionValue(propertyList, "classProto.propertyList");
        for (ProtoBuf$Property protoBuf$Property : propertyList) {
            nameResolver = this.this$0.getC().getNameResolver();
            Intrinsics.checkNotNullExpressionValue(protoBuf$Property, str);
            hashSet.add(NameResolverUtilKt.getName(nameResolver, protoBuf$Property.getName()));
        }
        return SetsKt___SetsKt.plus(hashSet, (Iterable) hashSet);
    }

    @NotNull
    public final Collection<ClassDescriptor> all() {
        Iterable<Name> keySet = this.enumEntryProtos.keySet();
        Collection<ClassDescriptor> arrayList = new ArrayList();
        for (Name findEnumEntry : keySet) {
            ClassDescriptor findEnumEntry2 = findEnumEntry(findEnumEntry);
            if (findEnumEntry2 != null) {
                arrayList.add(findEnumEntry2);
            }
        }
        return arrayList;
    }
}
