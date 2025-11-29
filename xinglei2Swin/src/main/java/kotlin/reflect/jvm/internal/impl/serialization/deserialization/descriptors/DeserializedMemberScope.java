package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.resolve.MemberComparator.NameAndTypeMemberComparator;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class DeserializedMemberScope extends MemberScopeImpl {
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @NotNull
    private final DeserializationContext c;
    @NotNull
    private final NotNullLazyValue classNames$delegate;
    private final NullableLazyValue<Set<Name>> classifierNamesLazy;
    private final NotNullLazyValue functionNamesLazy$delegate;
    private final Map<Name, byte[]> functionProtosBytes;
    private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> functions;
    private final MemoizedFunctionToNotNull<Name, Collection<PropertyDescriptor>> properties;
    private final Map<Name, byte[]> propertyProtosBytes;
    private final MemoizedFunctionToNullable<Name, TypeAliasDescriptor> typeAliasByName;
    private final Map<Name, byte[]> typeAliasBytes;
    private final NotNullLazyValue variableNamesLazy$delegate;

    static {
        Class cls = DeserializedMemberScope.class;
        $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(cls), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(cls), "variableNamesLazy", "getVariableNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(cls), "classNames", "getClassNames$deserialization()Ljava/util/Set;"))};
    }

    private final Set<Name> getFunctionNamesLazy() {
        return (Set) StorageKt.getValue(this.functionNamesLazy$delegate, (Object) this, $$delegatedProperties[0]);
    }

    private final Set<Name> getVariableNamesLazy() {
        return (Set) StorageKt.getValue(this.variableNamesLazy$delegate, (Object) this, $$delegatedProperties[1]);
    }

    protected abstract void addEnumEntryDescriptors(@NotNull Collection<DeclarationDescriptor> collection, @NotNull Function1<? super Name, Boolean> function1);

    protected void computeNonDeclaredFunctions(@NotNull Name name, @NotNull Collection<SimpleFunctionDescriptor> collection) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(collection, "functions");
    }

    protected void computeNonDeclaredProperties(@NotNull Name name, @NotNull Collection<PropertyDescriptor> collection) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(collection, "descriptors");
    }

    @NotNull
    protected abstract ClassId createClassId(@NotNull Name name);

    @NotNull
    public final Set<Name> getClassNames$deserialization() {
        return (Set) StorageKt.getValue(this.classNames$delegate, (Object) this, $$delegatedProperties[2]);
    }

    @Nullable
    protected abstract Set<Name> getNonDeclaredClassifierNames();

    @NotNull
    protected abstract Set<Name> getNonDeclaredFunctionNames();

    @NotNull
    protected abstract Set<Name> getNonDeclaredVariableNames();

    @NotNull
    protected final DeserializationContext getC() {
        return this.c;
    }

    protected DeserializedMemberScope(@NotNull DeserializationContext deserializationContext, @NotNull Collection<ProtoBuf$Function> collection, @NotNull Collection<ProtoBuf$Property> collection2, @NotNull Collection<ProtoBuf$TypeAlias> collection3, @NotNull Function0<? extends Collection<Name>> function0) {
        Intrinsics.checkNotNullParameter(deserializationContext, "c");
        Intrinsics.checkNotNullParameter(collection, "functionList");
        Intrinsics.checkNotNullParameter(collection2, "propertyList");
        Intrinsics.checkNotNullParameter(collection3, "typeAliasList");
        Intrinsics.checkNotNullParameter(function0, "classNames");
        this.c = deserializationContext;
        deserializationContext = new LinkedHashMap();
        for (Object next : collection) {
            Name name = NameResolverUtilKt.getName(this.c.getNameResolver(), ((ProtoBuf$Function) next).getName());
            ArrayList arrayList = deserializationContext.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                deserializationContext.put(name, arrayList);
            }
            arrayList.add(next);
        }
        this.functionProtosBytes = packToByteArray(deserializationContext);
        deserializationContext = new LinkedHashMap();
        for (Collection<ProtoBuf$Property> collection22 : collection22) {
            Name name2 = NameResolverUtilKt.getName(this.c.getNameResolver(), ((ProtoBuf$Property) collection22).getName());
            ArrayList arrayList2 = deserializationContext.get(name2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                deserializationContext.put(name2, arrayList2);
            }
            arrayList2.add(collection22);
        }
        this.propertyProtosBytes = packToByteArray(deserializationContext);
        if (this.c.getComponents().getConfiguration().getTypeAliasesAllowed() != null) {
            deserializationContext = new LinkedHashMap();
            for (Collection<ProtoBuf$Property> collection222 : collection3) {
                collection3 = NameResolverUtilKt.getName(this.c.getNameResolver(), ((ProtoBuf$TypeAlias) collection222).getName());
                ArrayList arrayList3 = deserializationContext.get(collection3);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    deserializationContext.put(collection3, arrayList3);
                }
                arrayList3.add(collection222);
            }
            deserializationContext = packToByteArray(deserializationContext);
        } else {
            deserializationContext = MapsKt__MapsKt.emptyMap();
        }
        this.typeAliasBytes = deserializationContext;
        this.functions = this.c.getStorageManager().createMemoizedFunction(new DeserializedMemberScope$functions$1(this));
        this.properties = this.c.getStorageManager().createMemoizedFunction(new DeserializedMemberScope$properties$1(this));
        this.typeAliasByName = this.c.getStorageManager().createMemoizedFunctionWithNullableValues(new DeserializedMemberScope$typeAliasByName$1(this));
        this.functionNamesLazy$delegate = this.c.getStorageManager().createLazyValue(new DeserializedMemberScope$functionNamesLazy$2(this));
        this.variableNamesLazy$delegate = this.c.getStorageManager().createLazyValue(new DeserializedMemberScope$variableNamesLazy$2(this));
        this.classNames$delegate = this.c.getStorageManager().createLazyValue(new DeserializedMemberScope$classNames$2(function0));
        this.classifierNamesLazy = this.c.getStorageManager().createNullableLazyValue(new DeserializedMemberScope$classifierNamesLazy$1(this));
    }

    private final Set<Name> getTypeAliasNames() {
        return this.typeAliasBytes.keySet();
    }

    @NotNull
    public Set<Name> getFunctionNames() {
        return getFunctionNamesLazy();
    }

    @NotNull
    public Set<Name> getVariableNames() {
        return getVariableNamesLazy();
    }

    @Nullable
    public Set<Name> getClassifierNames() {
        return (Set) this.classifierNamesLazy.invoke();
    }

    private final Collection<SimpleFunctionDescriptor> computeFunctions(Name name) {
        Iterable toList;
        Object arrayList;
        Map map = this.functionProtosBytes;
        Parser parser = ProtoBuf$Function.PARSER;
        Intrinsics.checkNotNullExpressionValue(parser, "ProtoBuf.Function.PARSER");
        byte[] bArr = (byte[]) map.get(name);
        if (bArr != null) {
            toList = SequencesKt.toList(SequencesKt.generateSequence(new DeserializedMemberScope$computeDescriptors$$inlined$let$lambda$1(new ByteArrayInputStream(bArr), this, parser)));
            if (toList != null) {
                arrayList = new ArrayList();
                for (ProtoBuf$Function protoBuf$Function : r0) {
                    MemberDeserializer memberDeserializer = this.c.getMemberDeserializer();
                    Intrinsics.checkNotNullExpressionValue(protoBuf$Function, "it");
                    arrayList.add(memberDeserializer.loadFunction(protoBuf$Function));
                }
                computeNonDeclaredFunctions(name, arrayList);
                return CollectionsKt.compact(arrayList);
            }
        }
        toList = CollectionsKt__CollectionsKt.emptyList();
        arrayList = new ArrayList();
        for (ProtoBuf$Function protoBuf$Function2 : r0) {
            MemberDeserializer memberDeserializer2 = this.c.getMemberDeserializer();
            Intrinsics.checkNotNullExpressionValue(protoBuf$Function2, "it");
            arrayList.add(memberDeserializer2.loadFunction(protoBuf$Function2));
        }
        computeNonDeclaredFunctions(name, arrayList);
        return CollectionsKt.compact(arrayList);
    }

    @NotNull
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(lookupLocation, "location");
        if (getFunctionNames().contains(name) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return (Collection) this.functions.invoke(name);
    }

    private final Collection<PropertyDescriptor> computeProperties(Name name) {
        Iterable toList;
        Object arrayList;
        Map map = this.propertyProtosBytes;
        Parser parser = ProtoBuf$Property.PARSER;
        Intrinsics.checkNotNullExpressionValue(parser, "ProtoBuf.Property.PARSER");
        byte[] bArr = (byte[]) map.get(name);
        if (bArr != null) {
            toList = SequencesKt.toList(SequencesKt.generateSequence(new DeserializedMemberScope$computeDescriptors$$inlined$let$lambda$3(new ByteArrayInputStream(bArr), this, parser)));
            if (toList != null) {
                arrayList = new ArrayList();
                for (ProtoBuf$Property protoBuf$Property : r0) {
                    MemberDeserializer memberDeserializer = this.c.getMemberDeserializer();
                    Intrinsics.checkNotNullExpressionValue(protoBuf$Property, "it");
                    arrayList.add(memberDeserializer.loadProperty(protoBuf$Property));
                }
                computeNonDeclaredProperties(name, arrayList);
                return CollectionsKt.compact(arrayList);
            }
        }
        toList = CollectionsKt__CollectionsKt.emptyList();
        arrayList = new ArrayList();
        for (ProtoBuf$Property protoBuf$Property2 : r0) {
            MemberDeserializer memberDeserializer2 = this.c.getMemberDeserializer();
            Intrinsics.checkNotNullExpressionValue(protoBuf$Property2, "it");
            arrayList.add(memberDeserializer2.loadProperty(protoBuf$Property2));
        }
        computeNonDeclaredProperties(name, arrayList);
        return CollectionsKt.compact(arrayList);
    }

    private final TypeAliasDescriptor createTypeAlias(Name name) {
        byte[] bArr = (byte[]) this.typeAliasBytes.get(name);
        if (bArr != null) {
            name = ProtoBuf$TypeAlias.parseDelimitedFrom(new ByteArrayInputStream(bArr), this.c.getComponents().getExtensionRegistryLite());
            if (name != null) {
                return this.c.getMemberDeserializer().loadTypeAlias(name);
            }
        }
        return null;
    }

    @NotNull
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(lookupLocation, "location");
        if (getVariableNames().contains(name) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return (Collection) this.properties.invoke(name);
    }

    @NotNull
    protected final Collection<DeclarationDescriptor> computeDescriptors(@NotNull DescriptorKindFilter descriptorKindFilter, @NotNull Function1<? super Name, Boolean> function1, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(descriptorKindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(function1, "nameFilter");
        Intrinsics.checkNotNullParameter(lookupLocation, "location");
        Object arrayList = new ArrayList(0);
        if (descriptorKindFilter.acceptsKinds(DescriptorKindFilter.Companion.getSINGLETON_CLASSIFIERS_MASK())) {
            addEnumEntryDescriptors(arrayList, function1);
        }
        addFunctionsAndProperties(arrayList, descriptorKindFilter, function1, lookupLocation);
        if (descriptorKindFilter.acceptsKinds(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK()) != null) {
            for (Name name : getClassNames$deserialization()) {
                if (((Boolean) function1.invoke(name)).booleanValue()) {
                    CollectionsKt.addIfNotNull(arrayList, deserializeClass(name));
                }
            }
        }
        if (descriptorKindFilter.acceptsKinds(DescriptorKindFilter.Companion.getTYPE_ALIASES_MASK()) != null) {
            for (Name name2 : getTypeAliasNames()) {
                if (((Boolean) function1.invoke(name2)).booleanValue()) {
                    CollectionsKt.addIfNotNull(arrayList, this.typeAliasByName.invoke(name2));
                }
            }
        }
        return CollectionsKt.compact(arrayList);
    }

    private final void addFunctionsAndProperties(Collection<DeclarationDescriptor> collection, DescriptorKindFilter descriptorKindFilter, Function1<? super Name, Boolean> function1, LookupLocation lookupLocation) {
        String str = "MemberComparator.NameAnd…MemberComparator.INSTANCE";
        if (descriptorKindFilter.acceptsKinds(DescriptorKindFilter.Companion.getVARIABLES_MASK())) {
            Collection<Name> variableNames = getVariableNames();
            Collection arrayList = new ArrayList();
            for (Name name : variableNames) {
                if (((Boolean) function1.invoke(name)).booleanValue()) {
                    arrayList.addAll(getContributedVariables(name, lookupLocation));
                }
            }
            Comparator comparator = NameAndTypeMemberComparator.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(comparator, str);
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, comparator);
            collection.addAll(arrayList);
        }
        if (descriptorKindFilter.acceptsKinds(DescriptorKindFilter.Companion.getFUNCTIONS_MASK()) != null) {
            DescriptorKindFilter<Name> functionNames = getFunctionNames();
            Collection arrayList2 = new ArrayList();
            for (Name name2 : functionNames) {
                if (((Boolean) function1.invoke(name2)).booleanValue()) {
                    arrayList2.addAll(getContributedFunctions(name2, lookupLocation));
                }
            }
            descriptorKindFilter = NameAndTypeMemberComparator.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(descriptorKindFilter, str);
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, descriptorKindFilter);
            collection.addAll(arrayList2);
        }
    }

    @Nullable
    public ClassifierDescriptor getContributedClassifier(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(lookupLocation, "location");
        if (hasClass(name) != null) {
            return deserializeClass(name);
        }
        return getTypeAliasNames().contains(name) != null ? (ClassifierDescriptorWithTypeParameters) this.typeAliasByName.invoke(name) : null;
    }

    private final ClassDescriptor deserializeClass(Name name) {
        return this.c.getComponents().deserializeClass(createClassId(name));
    }

    protected boolean hasClass(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return getClassNames$deserialization().contains(name);
    }

    private final Map<Name, byte[]> packToByteArray(Map<Name, ? extends Collection<? extends AbstractMessageLite>> map) {
        Map<Name, byte[]> linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            Object key = entry.getKey();
            OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable<AbstractMessageLite> iterable = (Iterable) entry.getValue();
            Collection arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            for (AbstractMessageLite writeDelimitedTo : iterable) {
                writeDelimitedTo.writeDelimitedTo(byteArrayOutputStream);
                arrayList.add(Unit.INSTANCE);
            }
            linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
        }
        return linkedHashMap;
    }
}
