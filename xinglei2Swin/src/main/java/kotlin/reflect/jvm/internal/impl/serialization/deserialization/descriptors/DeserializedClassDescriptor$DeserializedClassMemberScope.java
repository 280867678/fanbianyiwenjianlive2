package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import com.alipay.sdk.util.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class DeserializedClassDescriptor$DeserializedClassMemberScope extends DeserializedMemberScope {
    private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
    private final KotlinTypeRefiner kotlinTypeRefiner;
    private final NotNullLazyValue<Collection<KotlinType>> refinedSupertypes;
    final /* synthetic */ DeserializedClassDescriptor this$0;

    public DeserializedClassDescriptor$DeserializedClassMemberScope(@NotNull DeserializedClassDescriptor deserializedClassDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.this$0 = deserializedClassDescriptor;
        DeserializationContext c = deserializedClassDescriptor.getC();
        Collection functionList = deserializedClassDescriptor.getClassProto().getFunctionList();
        Intrinsics.checkNotNullExpressionValue(functionList, "classProto.functionList");
        Collection propertyList = deserializedClassDescriptor.getClassProto().getPropertyList();
        Intrinsics.checkNotNullExpressionValue(propertyList, "classProto.propertyList");
        Collection typeAliasList = deserializedClassDescriptor.getClassProto().getTypeAliasList();
        Intrinsics.checkNotNullExpressionValue(typeAliasList, "classProto.typeAliasList");
        Iterable<Number> nestedClassNameList = deserializedClassDescriptor.getClassProto().getNestedClassNameList();
        Intrinsics.checkNotNullExpressionValue(nestedClassNameList, "classProto.nestedClassNameList");
        deserializedClassDescriptor = deserializedClassDescriptor.getC().getNameResolver();
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(nestedClassNameList, 10));
        for (Number intValue : nestedClassNameList) {
            arrayList.add(NameResolverUtilKt.getName(deserializedClassDescriptor, intValue.intValue()));
        }
        super(c, functionList, propertyList, typeAliasList, new DeserializedClassDescriptor$DeserializedClassMemberScope$2$1(arrayList));
        this.kotlinTypeRefiner = kotlinTypeRefiner;
        this.allDescriptors = getC().getStorageManager().createLazyValue(new DeserializedClassDescriptor$DeserializedClassMemberScope$allDescriptors$1(this));
        this.refinedSupertypes = getC().getStorageManager().createLazyValue(new DeserializedClassDescriptor$DeserializedClassMemberScope$refinedSupertypes$1(this));
    }

    private final DeserializedClassDescriptor getClassDescriptor() {
        return this.this$0;
    }

    @NotNull
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull DescriptorKindFilter descriptorKindFilter, @NotNull Function1<? super Name, Boolean> function1) {
        Intrinsics.checkNotNullParameter(descriptorKindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(function1, "nameFilter");
        return (Collection) this.allDescriptors.invoke();
    }

    @NotNull
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(lookupLocation, "location");
        recordLookup(name, lookupLocation);
        return super.getContributedFunctions(name, lookupLocation);
    }

    @NotNull
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(lookupLocation, "location");
        recordLookup(name, lookupLocation);
        return super.getContributedVariables(name, lookupLocation);
    }

    protected void computeNonDeclaredFunctions(@NotNull Name name, @NotNull Collection<SimpleFunctionDescriptor> collection) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(collection, "functions");
        Collection arrayList = new ArrayList();
        for (KotlinType memberScope : (Collection) this.refinedSupertypes.invoke()) {
            arrayList.addAll(memberScope.getMemberScope().getContributedFunctions(name, NoLookupLocation.FOR_ALREADY_TRACKED));
        }
        CollectionsKt__MutableCollectionsKt.retainAll(collection, new DeserializedClassDescriptor$DeserializedClassMemberScope$computeNonDeclaredFunctions$1(this));
        collection.addAll(getC().getComponents().getAdditionalClassPartsProvider().getFunctions(name, this.this$0));
        generateFakeOverrides(name, arrayList, collection);
    }

    protected void computeNonDeclaredProperties(@NotNull Name name, @NotNull Collection<PropertyDescriptor> collection) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(collection, "descriptors");
        Collection arrayList = new ArrayList();
        for (KotlinType memberScope : (Collection) this.refinedSupertypes.invoke()) {
            arrayList.addAll(memberScope.getMemberScope().getContributedVariables(name, NoLookupLocation.FOR_ALREADY_TRACKED));
        }
        generateFakeOverrides(name, arrayList, collection);
    }

    private final <D extends CallableMemberDescriptor> void generateFakeOverrides(Name name, Collection<? extends D> collection, Collection<D> collection2) {
        Name name2 = name;
        Collection<? extends D> collection3 = collection;
        getC().getComponents().getKotlinTypeChecker().getOverridingUtil().generateOverridesInFunctionGroup(name2, collection3, new ArrayList(collection2), getClassDescriptor(), new DeserializedClassDescriptor$DeserializedClassMemberScope$generateFakeOverrides$1(collection2));
    }

    @NotNull
    protected Set<Name> getNonDeclaredFunctionNames() {
        Iterable<KotlinType> supertypes = DeserializedClassDescriptor.access$getTypeConstructor$p(getClassDescriptor()).getSupertypes();
        Collection linkedHashSet = new LinkedHashSet();
        for (KotlinType memberScope : supertypes) {
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, memberScope.getMemberScope().getFunctionNames());
        }
        linkedHashSet.addAll(getC().getComponents().getAdditionalClassPartsProvider().getFunctionsNames(this.this$0));
        return linkedHashSet;
    }

    @NotNull
    protected Set<Name> getNonDeclaredVariableNames() {
        Iterable<KotlinType> supertypes = DeserializedClassDescriptor.access$getTypeConstructor$p(getClassDescriptor()).getSupertypes();
        Collection linkedHashSet = new LinkedHashSet();
        for (KotlinType memberScope : supertypes) {
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, memberScope.getMemberScope().getVariableNames());
        }
        return linkedHashSet;
    }

    @Nullable
    protected Set<Name> getNonDeclaredClassifierNames() {
        Iterable<KotlinType> supertypes = DeserializedClassDescriptor.access$getTypeConstructor$p(getClassDescriptor()).getSupertypes();
        Collection linkedHashSet = new LinkedHashSet();
        for (KotlinType memberScope : supertypes) {
            Iterable classifierNames = memberScope.getMemberScope().getClassifierNames();
            if (classifierNames == null) {
                return null;
            }
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, classifierNames);
        }
        return linkedHashSet;
    }

    @Nullable
    public ClassifierDescriptor getContributedClassifier(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(lookupLocation, "location");
        recordLookup(name, lookupLocation);
        DeserializedClassDescriptor$EnumEntryClassDescriptors access$getEnumEntries$p = DeserializedClassDescriptor.access$getEnumEntries$p(getClassDescriptor());
        if (access$getEnumEntries$p != null) {
            ClassifierDescriptor findEnumEntry = access$getEnumEntries$p.findEnumEntry(name);
            if (findEnumEntry != null) {
                return findEnumEntry;
            }
        }
        return super.getContributedClassifier(name, lookupLocation);
    }

    @NotNull
    protected ClassId createClassId(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        name = DeserializedClassDescriptor.access$getClassId$p(this.this$0).createNestedClassId(name);
        Intrinsics.checkNotNullExpressionValue(name, "classId.createNestedClassId(name)");
        return name;
    }

    protected void addEnumEntryDescriptors(@NotNull Collection<DeclarationDescriptor> collection, @NotNull Function1<? super Name, Boolean> function1) {
        Intrinsics.checkNotNullParameter(collection, l.c);
        Intrinsics.checkNotNullParameter(function1, "nameFilter");
        function1 = DeserializedClassDescriptor.access$getEnumEntries$p(getClassDescriptor());
        function1 = function1 != null ? function1.all() : null;
        if (function1 == null) {
            function1 = CollectionsKt__CollectionsKt.emptyList();
        }
        collection.addAll(function1);
    }

    public void recordLookup(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(lookupLocation, "location");
        UtilsKt.record(getC().getComponents().getLookupTracker(), lookupLocation, getClassDescriptor(), name);
    }
}
