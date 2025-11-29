package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor$CopyBuilder;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilterKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope.Empty;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import org.jetbrains.annotations.NotNull;

public class JvmBuiltInsSettings implements AdditionalClassPartsProvider, PlatformDependentDeclarationFilter {
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @NotNull
    private static final Set<String> BLACK_LIST_CONSTRUCTOR_SIGNATURES;
    @NotNull
    private static final Set<String> BLACK_LIST_METHOD_SIGNATURES;
    public static final Companion Companion = new Companion();
    @NotNull
    private static final Set<String> DROP_LIST_METHOD_SIGNATURES;
    @NotNull
    private static final Set<String> MUTABLE_METHOD_SIGNATURES;
    @NotNull
    private static final Set<String> WHITE_LIST_CONSTRUCTOR_SIGNATURES;
    @NotNull
    private static final Set<String> WHITE_LIST_METHOD_SIGNATURES;
    private final NotNullLazyValue cloneableType$delegate;
    private final Lazy isAdditionalBuiltInsFeatureSupported$delegate;
    private final JavaToKotlinClassMap j2kClassMap = JavaToKotlinClassMap.INSTANCE;
    private final CacheWithNotNullValues<FqName, ClassDescriptor> javaAnalogueClassesWithCustomSupertypeCache;
    private final KotlinType mockSerializableType;
    private final ModuleDescriptor moduleDescriptor;
    private final NotNullLazyValue notConsideredDeprecation$delegate;
    private final Lazy ownerModuleDescriptor$delegate;

    public static final class Companion {
        private Companion() {
        }

        public final boolean isSerializableInJava(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe r3) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r2 = this;
            r0 = "fqName";
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0);
            r0 = r2.isArrayOrPrimitiveArray(r3);
            if (r0 == 0) goto L_0x000d;
        L_0x000b:
            r3 = 1;
            return r3;
        L_0x000d:
            r0 = kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap.INSTANCE;
            r3 = r0.mapKotlinToJava(r3);
            r0 = 0;
            if (r3 == 0) goto L_0x002e;
        L_0x0016:
            r3 = r3.asSingleFqName();	 Catch:{ ClassNotFoundException -> 0x002e }
            r3 = r3.asString();	 Catch:{ ClassNotFoundException -> 0x002e }
            r3 = java.lang.Class.forName(r3);	 Catch:{ ClassNotFoundException -> 0x002e }
            r1 = "Class.forName(javaClassI…ingleFqName().asString())";	 Catch:{ ClassNotFoundException -> 0x002e }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1);	 Catch:{ ClassNotFoundException -> 0x002e }
            r0 = java.io.Serializable.class;
            r3 = r0.isAssignableFrom(r3);
            return r3;
        L_0x002e:
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsSettings.Companion.isSerializableInJava(kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe):boolean");
        }

        private final boolean isArrayOrPrimitiveArray(FqNameUnsafe fqNameUnsafe) {
            if (!Intrinsics.areEqual((Object) fqNameUnsafe, KotlinBuiltIns.FQ_NAMES.array)) {
                if (KotlinBuiltIns.isPrimitiveArray(fqNameUnsafe) == null) {
                    return null;
                }
            }
            return true;
        }

        @NotNull
        public final Set<String> getDROP_LIST_METHOD_SIGNATURES() {
            return JvmBuiltInsSettings.DROP_LIST_METHOD_SIGNATURES;
        }

        @NotNull
        public final Set<String> getBLACK_LIST_METHOD_SIGNATURES() {
            return JvmBuiltInsSettings.BLACK_LIST_METHOD_SIGNATURES;
        }

        @NotNull
        public final Set<String> getWHITE_LIST_METHOD_SIGNATURES() {
            return JvmBuiltInsSettings.WHITE_LIST_METHOD_SIGNATURES;
        }

        private final Set<String> buildPrimitiveValueMethodsSet() {
            SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
            Iterable<JvmPrimitiveType> listOf = CollectionsKt__CollectionsKt.listOf(new JvmPrimitiveType[]{JvmPrimitiveType.BOOLEAN, JvmPrimitiveType.CHAR});
            Collection linkedHashSet = new LinkedHashSet();
            for (JvmPrimitiveType jvmPrimitiveType : listOf) {
                String asString = jvmPrimitiveType.getWrapperFqName().shortName().asString();
                Intrinsics.checkNotNullExpressionValue(asString, "it.wrapperFqName.shortName().asString()");
                String[] strArr = new String[1];
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(jvmPrimitiveType.getJavaKeywordName());
                stringBuilder.append("Value()");
                stringBuilder.append(jvmPrimitiveType.getDesc());
                strArr[0] = stringBuilder.toString();
                CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, signatureBuildingComponents.inJavaLang(asString, strArr));
            }
            return linkedHashSet;
        }

        private final Set<String> buildPrimitiveStringConstructorsSet() {
            SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
            Iterable<JvmPrimitiveType> listOf = CollectionsKt__CollectionsKt.listOf(new JvmPrimitiveType[]{JvmPrimitiveType.BOOLEAN, JvmPrimitiveType.BYTE, JvmPrimitiveType.DOUBLE, JvmPrimitiveType.FLOAT, JvmPrimitiveType.BYTE, JvmPrimitiveType.INT, JvmPrimitiveType.LONG, JvmPrimitiveType.SHORT});
            Collection linkedHashSet = new LinkedHashSet();
            for (JvmPrimitiveType wrapperFqName : listOf) {
                String asString = wrapperFqName.getWrapperFqName().shortName().asString();
                Intrinsics.checkNotNullExpressionValue(asString, "it.wrapperFqName.shortName().asString()");
                String[] constructors = signatureBuildingComponents.constructors("Ljava/lang/String;");
                CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, signatureBuildingComponents.inJavaLang(asString, (String[]) Arrays.copyOf(constructors, constructors.length)));
            }
            return linkedHashSet;
        }
    }

    private enum JDKMemberStatus {
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[JDKMemberStatus.values().length];

        static {
            $EnumSwitchMapping$0[JDKMemberStatus.BLACK_LIST.ordinal()] = 1;
            $EnumSwitchMapping$0[JDKMemberStatus.NOT_CONSIDERED.ordinal()] = 2;
            $EnumSwitchMapping$0[JDKMemberStatus.DROP.ordinal()] = 3;
            $EnumSwitchMapping$0[JDKMemberStatus.WHITE_LIST.ordinal()] = 4;
        }
    }

    private final SimpleType getCloneableType() {
        return (SimpleType) StorageKt.getValue(this.cloneableType$delegate, (Object) this, $$delegatedProperties[0]);
    }

    private final Annotations getNotConsideredDeprecation() {
        return (Annotations) StorageKt.getValue(this.notConsideredDeprecation$delegate, (Object) this, $$delegatedProperties[1]);
    }

    private final ModuleDescriptor getOwnerModuleDescriptor() {
        return (ModuleDescriptor) this.ownerModuleDescriptor$delegate.getValue();
    }

    private final boolean isAdditionalBuiltInsFeatureSupported() {
        return ((Boolean) this.isAdditionalBuiltInsFeatureSupported$delegate.getValue()).booleanValue();
    }

    public JvmBuiltInsSettings(@NotNull ModuleDescriptor moduleDescriptor, @NotNull StorageManager storageManager, @NotNull Function0<? extends ModuleDescriptor> function0, @NotNull Function0<Boolean> function02) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(function0, "deferredOwnerModuleDescriptor");
        Intrinsics.checkNotNullParameter(function02, "isAdditionalBuiltInsFeatureSupported");
        this.moduleDescriptor = moduleDescriptor;
        this.ownerModuleDescriptor$delegate = LazyKt__LazyJVMKt.lazy(function0);
        this.isAdditionalBuiltInsFeatureSupported$delegate = LazyKt__LazyJVMKt.lazy(function02);
        this.mockSerializableType = createMockJavaIoSerializableType(storageManager);
        this.cloneableType$delegate = storageManager.createLazyValue(new JvmBuiltInsSettings$cloneableType$2(this, storageManager));
        this.javaAnalogueClassesWithCustomSupertypeCache = storageManager.createCacheWithNotNullValues();
        this.notConsideredDeprecation$delegate = storageManager.createLazyValue(new JvmBuiltInsSettings$notConsideredDeprecation$2(this));
    }

    private final KotlinType createMockJavaIoSerializableType(StorageManager storageManager) {
        AbstractClassDescriptor classDescriptorImpl = new ClassDescriptorImpl(new JvmBuiltInsSettings$createMockJavaIoSerializableType$mockJavaIoPackageFragment$1(this, this.moduleDescriptor, new FqName("java.io")), Name.identifier("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, CollectionsKt__CollectionsJVMKt.listOf(new LazyWrappedType(storageManager, new JvmBuiltInsSettings$createMockJavaIoSerializableType$superTypes$1(this))), SourceElement.NO_SOURCE, false, storageManager);
        classDescriptorImpl.initialize(Empty.INSTANCE, SetsKt__SetsKt.emptySet(), null);
        storageManager = classDescriptorImpl.getDefaultType();
        Intrinsics.checkNotNullExpressionValue(storageManager, "mockSerializableClass.defaultType");
        return storageManager;
    }

    @NotNull
    public Collection<KotlinType> getSupertypes(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        classDescriptor = DescriptorUtilsKt.getFqNameUnsafe(classDescriptor);
        if (Companion.isArrayOrPrimitiveArray(classDescriptor)) {
            Object[] objArr = new KotlinType[2];
            SimpleType cloneableType = getCloneableType();
            Intrinsics.checkNotNullExpressionValue(cloneableType, "cloneableType");
            objArr[0] = cloneableType;
            objArr[1] = this.mockSerializableType;
            return CollectionsKt__CollectionsKt.listOf(objArr);
        } else if (Companion.isSerializableInJava(classDescriptor) != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(this.mockSerializableType);
        } else {
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @NotNull
    public Collection<SimpleFunctionDescriptor> getFunctions(@NotNull Name name, @NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (Intrinsics.areEqual((Object) name, CloneableClassScope.Companion.getCLONE_NAME()) && (classDescriptor instanceof DeserializedClassDescriptor) && KotlinBuiltIns.isArrayOrPrimitiveArray(classDescriptor)) {
            DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor) classDescriptor;
            Iterable<ProtoBuf$Function> functionList = deserializedClassDescriptor.getClassProto().getFunctionList();
            Intrinsics.checkNotNullExpressionValue(functionList, "classDescriptor.classProto.functionList");
            Object obj = null;
            if (!(functionList instanceof Collection) || !functionList.isEmpty()) {
                for (ProtoBuf$Function protoBuf$Function : functionList) {
                    NameResolver nameResolver = deserializedClassDescriptor.getC().getNameResolver();
                    Intrinsics.checkNotNullExpressionValue(protoBuf$Function, "functionProto");
                    if (Intrinsics.areEqual(NameResolverUtilKt.getName(nameResolver, protoBuf$Function.getName()), CloneableClassScope.Companion.getCLONE_NAME())) {
                        obj = 1;
                        break;
                    }
                }
            }
            if (obj != null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return CollectionsKt__CollectionsJVMKt.listOf(createCloneForArray(deserializedClassDescriptor, (SimpleFunctionDescriptor) CollectionsKt___CollectionsKt.single(getCloneableType().getMemberScope().getContributedFunctions(name, NoLookupLocation.FROM_BUILTINS))));
        } else if (!isAdditionalBuiltInsFeatureSupported()) {
            return CollectionsKt__CollectionsKt.emptyList();
        } else {
            Name<SimpleFunctionDescriptor> additionalFunctions = getAdditionalFunctions(classDescriptor, new JvmBuiltInsSettings$getFunctions$2(name));
            Collection<SimpleFunctionDescriptor> arrayList = new ArrayList();
            for (SimpleFunctionDescriptor simpleFunctionDescriptor : additionalFunctions) {
                DeclarationDescriptor containingDeclaration = simpleFunctionDescriptor.getContainingDeclaration();
                if (containingDeclaration != null) {
                    FunctionDescriptor substitute = simpleFunctionDescriptor.substitute(MappingUtilKt.createMappedTypeParametersSubstitution((ClassDescriptor) containingDeclaration, classDescriptor).buildSubstitutor());
                    if (substitute != null) {
                        FunctionDescriptor$CopyBuilder newCopyBuilder = ((SimpleFunctionDescriptor) substitute).newCopyBuilder();
                        newCopyBuilder.setOwner(classDescriptor);
                        newCopyBuilder.setDispatchReceiverParameter(classDescriptor.getThisAsReceiverParameter());
                        newCopyBuilder.setPreserveSourceElement();
                        int i = WhenMappings.$EnumSwitchMapping$0[getJdkMethodStatus(simpleFunctionDescriptor).ordinal()];
                        Object obj2 = null;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                }
                                if (obj2 == null) {
                                    arrayList.add(obj2);
                                }
                            } else {
                                Intrinsics.checkNotNullExpressionValue(newCopyBuilder.setAdditionalAnnotations(getNotConsideredDeprecation()), "setAdditionalAnnotations(notConsideredDeprecation)");
                            }
                        } else if (!ModalityKt.isFinalClass(classDescriptor)) {
                            Intrinsics.checkNotNullExpressionValue(newCopyBuilder.setHiddenForResolutionEverywhereBesideSupercalls(), "setHiddenForResolutionEverywhereBesideSupercalls()");
                        } else if (obj2 == null) {
                            arrayList.add(obj2);
                        }
                        FunctionDescriptor build = newCopyBuilder.build();
                        Intrinsics.checkNotNull(build);
                        obj2 = (SimpleFunctionDescriptor) build;
                        if (obj2 == null) {
                            arrayList.add(obj2);
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
                    }
                }
                throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            }
            return arrayList;
        }
    }

    @NotNull
    public Set<Name> getFunctionsNames(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (!isAdditionalBuiltInsFeatureSupported()) {
            return SetsKt__SetsKt.emptySet();
        }
        classDescriptor = getJavaAnalogue(classDescriptor);
        if (classDescriptor != null) {
            classDescriptor = classDescriptor.getUnsubstitutedMemberScope();
            if (classDescriptor != null) {
                classDescriptor = classDescriptor.getFunctionNames();
                if (classDescriptor != null) {
                    return classDescriptor;
                }
            }
        }
        classDescriptor = SetsKt__SetsKt.emptySet();
        return classDescriptor;
    }

    private final Collection<SimpleFunctionDescriptor> getAdditionalFunctions(ClassDescriptor classDescriptor, Function1<? super MemberScope, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        Object javaAnalogue = getJavaAnalogue(classDescriptor);
        if (javaAnalogue == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Iterable<ClassDescriptor> mapPlatformClass = this.j2kClassMap.mapPlatformClass(DescriptorUtilsKt.getFqNameSafe(javaAnalogue), FallbackBuiltIns.Companion.getInstance());
        ClassDescriptor classDescriptor2 = (ClassDescriptor) CollectionsKt___CollectionsKt.lastOrNull((Iterable) mapPlatformClass);
        if (classDescriptor2 == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        kotlin.reflect.jvm.internal.impl.utils.SmartSet.Companion companion = SmartSet.Companion;
        Collection arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mapPlatformClass, 10));
        for (ClassDescriptor fqNameSafe : mapPlatformClass) {
            arrayList.add(DescriptorUtilsKt.getFqNameSafe(fqNameSafe));
        }
        SmartSet create = companion.create(arrayList);
        classDescriptor = this.j2kClassMap.isMutable(classDescriptor);
        MemberScope unsubstitutedMemberScope = ((ClassDescriptor) this.javaAnalogueClassesWithCustomSupertypeCache.computeIfAbsent(DescriptorUtilsKt.getFqNameSafe(javaAnalogue), new JvmBuiltInsSettings$getAdditionalFunctions$fakeJavaClassDescriptor$1(javaAnalogue, classDescriptor2))).getUnsubstitutedMemberScope();
        Intrinsics.checkNotNullExpressionValue(unsubstitutedMemberScope, "fakeJavaClassDescriptor.unsubstitutedMemberScope");
        Iterable iterable = (Iterable) function1.invoke(unsubstitutedMemberScope);
        Collection<SimpleFunctionDescriptor> arrayList2 = new ArrayList();
        for (Object next : iterable) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) next;
            Object obj = null;
            if (simpleFunctionDescriptor.getKind() == CallableMemberDescriptor$Kind.DECLARATION) {
                if (simpleFunctionDescriptor.getVisibility().isPublicAPI()) {
                    if (!KotlinBuiltIns.isDeprecated(simpleFunctionDescriptor)) {
                        Object obj2;
                        Iterable<FunctionDescriptor> overriddenDescriptors = simpleFunctionDescriptor.getOverriddenDescriptors();
                        Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "analogueMember.overriddenDescriptors");
                        if (!((overriddenDescriptors instanceof Collection) && overriddenDescriptors.isEmpty())) {
                            for (FunctionDescriptor functionDescriptor : overriddenDescriptors) {
                                Intrinsics.checkNotNullExpressionValue(functionDescriptor, "it");
                                DeclarationDescriptor containingDeclaration = functionDescriptor.getContainingDeclaration();
                                Intrinsics.checkNotNullExpressionValue(containingDeclaration, "it.containingDeclaration");
                                if (create.contains(DescriptorUtilsKt.getFqNameSafe(containingDeclaration))) {
                                    obj2 = 1;
                                    break;
                                }
                            }
                        }
                        obj2 = null;
                        if (obj2 == null) {
                            if (!isMutabilityViolation(simpleFunctionDescriptor, classDescriptor)) {
                                obj = 1;
                            }
                        }
                    }
                }
            }
            if (obj != null) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    private final SimpleFunctionDescriptor createCloneForArray(DeserializedClassDescriptor deserializedClassDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor) {
        simpleFunctionDescriptor = simpleFunctionDescriptor.newCopyBuilder();
        simpleFunctionDescriptor.setOwner(deserializedClassDescriptor);
        simpleFunctionDescriptor.setVisibility(Visibilities.PUBLIC);
        simpleFunctionDescriptor.setReturnType(deserializedClassDescriptor.getDefaultType());
        simpleFunctionDescriptor.setDispatchReceiverParameter(deserializedClassDescriptor.getThisAsReceiverParameter());
        deserializedClassDescriptor = simpleFunctionDescriptor.build();
        Intrinsics.checkNotNull(deserializedClassDescriptor);
        return (SimpleFunctionDescriptor) deserializedClassDescriptor;
    }

    private final boolean isMutabilityViolation(SimpleFunctionDescriptor simpleFunctionDescriptor, boolean z) {
        DeclarationDescriptor containingDeclaration = simpleFunctionDescriptor.getContainingDeclaration();
        if (containingDeclaration != null) {
            if (z ^ MUTABLE_METHOD_SIGNATURES.contains(SignatureBuildingComponents.INSTANCE.signature((ClassDescriptor) containingDeclaration, MethodSignatureMappingKt.computeJvmDescriptor$default(simpleFunctionDescriptor, false, false, 3, null)))) {
                return true;
            }
            simpleFunctionDescriptor = DFS.ifAny(CollectionsKt__CollectionsJVMKt.listOf(simpleFunctionDescriptor), JvmBuiltInsSettings$isMutabilityViolation$1.INSTANCE, new JvmBuiltInsSettings$isMutabilityViolation$2(this));
            Intrinsics.checkNotNullExpressionValue(simpleFunctionDescriptor, "DFS.ifAny<CallableMember…lassDescriptor)\n        }");
            return simpleFunctionDescriptor.booleanValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
    }

    private final JDKMemberStatus getJdkMethodStatus(FunctionDescriptor functionDescriptor) {
        DeclarationDescriptor containingDeclaration = functionDescriptor.getContainingDeclaration();
        if (containingDeclaration != null) {
            Object obj = (ClassDescriptor) containingDeclaration;
            functionDescriptor = MethodSignatureMappingKt.computeJvmDescriptor$default(functionDescriptor, false, false, 3, null);
            ObjectRef objectRef = new ObjectRef();
            objectRef.element = null;
            functionDescriptor = DFS.dfs(CollectionsKt__CollectionsJVMKt.listOf(obj), new JvmBuiltInsSettings$getJdkMethodStatus$1(this), new JvmBuiltInsSettings$getJdkMethodStatus$2(functionDescriptor, objectRef));
            Intrinsics.checkNotNullExpressionValue(functionDescriptor, "DFS.dfs<ClassDescriptor,…CONSIDERED\n            })");
            return (JDKMemberStatus) functionDescriptor;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
    }

    private final LazyJavaClassDescriptor getJavaAnalogue(ClassDescriptor classDescriptor) {
        if (KotlinBuiltIns.isAny(classDescriptor) || !KotlinBuiltIns.isUnderKotlinPackage(classDescriptor)) {
            return null;
        }
        classDescriptor = DescriptorUtilsKt.getFqNameUnsafe(classDescriptor);
        if (!classDescriptor.isSafe()) {
            return null;
        }
        classDescriptor = this.j2kClassMap.mapKotlinToJava(classDescriptor);
        if (classDescriptor != null) {
            classDescriptor = classDescriptor.asSingleFqName();
            if (classDescriptor != null) {
                Intrinsics.checkNotNullExpressionValue(classDescriptor, "j2kClassMap.mapKotlinToJ…leFqName() ?: return null");
                classDescriptor = DescriptorUtilKt.resolveClassByFqName(getOwnerModuleDescriptor(), classDescriptor, NoLookupLocation.FROM_BUILTINS);
                if (!(classDescriptor instanceof LazyJavaClassDescriptor)) {
                    classDescriptor = null;
                }
                return (LazyJavaClassDescriptor) classDescriptor;
            }
        }
        return null;
    }

    @NotNull
    public Collection<ClassConstructorDescriptor> getConstructors(@NotNull ClassDescriptor classDescriptor) {
        JvmBuiltInsSettings jvmBuiltInsSettings = this;
        ClassDescriptor classDescriptor2 = classDescriptor;
        Intrinsics.checkNotNullParameter(classDescriptor2, "classDescriptor");
        if (classDescriptor.getKind() == ClassKind.CLASS) {
            if (isAdditionalBuiltInsFeatureSupported()) {
                ClassDescriptor javaAnalogue = getJavaAnalogue(classDescriptor);
                if (javaAnalogue == null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                ClassDescriptor mapJavaToKotlin$default = JavaToKotlinClassMap.mapJavaToKotlin$default(jvmBuiltInsSettings.j2kClassMap, DescriptorUtilsKt.getFqNameSafe(javaAnalogue), FallbackBuiltIns.Companion.getInstance(), null, 4, null);
                if (mapJavaToKotlin$default == null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                TypeSubstitutor buildSubstitutor = MappingUtilKt.createMappedTypeParametersSubstitution(mapJavaToKotlin$default, javaAnalogue).buildSubstitutor();
                JvmBuiltInsSettings$getConstructors$1 jvmBuiltInsSettings$getConstructors$1 = new JvmBuiltInsSettings$getConstructors$1(buildSubstitutor);
                Iterable constructors = javaAnalogue.getConstructors();
                Iterable<ClassConstructorDescriptor> arrayList = new ArrayList();
                for (Object next : constructors) {
                    Object obj;
                    ConstructorDescriptor constructorDescriptor = (ClassConstructorDescriptor) next;
                    if (constructorDescriptor.getVisibility().isPublicAPI()) {
                        Object obj2;
                        Iterable<ConstructorDescriptor> constructors2 = mapJavaToKotlin$default.getConstructors();
                        Intrinsics.checkNotNullExpressionValue(constructors2, "defaultKotlinVersion.constructors");
                        if (!((constructors2 instanceof Collection) && constructors2.isEmpty())) {
                            for (ConstructorDescriptor constructorDescriptor2 : constructors2) {
                                Intrinsics.checkNotNullExpressionValue(constructorDescriptor2, "it");
                                if (jvmBuiltInsSettings$getConstructors$1.invoke(constructorDescriptor2, constructorDescriptor)) {
                                    obj2 = null;
                                    break;
                                }
                            }
                        }
                        obj2 = 1;
                        if (!(obj2 == null || isTrivialCopyConstructorFor(constructorDescriptor, classDescriptor2) || KotlinBuiltIns.isDeprecated(constructorDescriptor) || BLACK_LIST_CONSTRUCTOR_SIGNATURES.contains(SignatureBuildingComponents.INSTANCE.signature(javaAnalogue, MethodSignatureMappingKt.computeJvmDescriptor$default(constructorDescriptor, false, false, 3, null))))) {
                            obj = 1;
                            if (obj != null) {
                                arrayList.add(next);
                            }
                        }
                    }
                    obj = null;
                    if (obj != null) {
                        arrayList.add(next);
                    }
                }
                Collection<ClassConstructorDescriptor> arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                for (ClassConstructorDescriptor classConstructorDescriptor : arrayList) {
                    FunctionDescriptor$CopyBuilder newCopyBuilder = classConstructorDescriptor.newCopyBuilder();
                    newCopyBuilder.setOwner(classDescriptor2);
                    newCopyBuilder.setReturnType(classDescriptor.getDefaultType());
                    newCopyBuilder.setPreserveSourceElement();
                    newCopyBuilder.setSubstitution(buildSubstitutor.getSubstitution());
                    if (!WHITE_LIST_CONSTRUCTOR_SIGNATURES.contains(SignatureBuildingComponents.INSTANCE.signature(javaAnalogue, MethodSignatureMappingKt.computeJvmDescriptor$default(classConstructorDescriptor, false, false, 3, null)))) {
                        newCopyBuilder.setAdditionalAnnotations(getNotConsideredDeprecation());
                    }
                    FunctionDescriptor build = newCopyBuilder.build();
                    if (build != null) {
                        arrayList2.add((ClassConstructorDescriptor) build);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                    }
                }
                return arrayList2;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public boolean isFunctionAvailable(@NotNull ClassDescriptor classDescriptor, @NotNull SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(simpleFunctionDescriptor, "functionDescriptor");
        classDescriptor = getJavaAnalogue(classDescriptor);
        if (classDescriptor == null || !simpleFunctionDescriptor.getAnnotations().hasAnnotation(PlatformDependentDeclarationFilterKt.getPLATFORM_DEPENDENT_ANNOTATION_FQ_NAME())) {
            return true;
        }
        boolean z = false;
        if (!isAdditionalBuiltInsFeatureSupported()) {
            return false;
        }
        Object computeJvmDescriptor$default = MethodSignatureMappingKt.computeJvmDescriptor$default(simpleFunctionDescriptor, false, false, 3, null);
        classDescriptor = classDescriptor.getUnsubstitutedMemberScope();
        simpleFunctionDescriptor = simpleFunctionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(simpleFunctionDescriptor, "functionDescriptor.name");
        ClassDescriptor<SimpleFunctionDescriptor> contributedFunctions = classDescriptor.getContributedFunctions(simpleFunctionDescriptor, NoLookupLocation.FROM_BUILTINS);
        if ((contributedFunctions instanceof Collection) == null || contributedFunctions.isEmpty() == null) {
            for (SimpleFunctionDescriptor simpleFunctionDescriptor2 : contributedFunctions) {
                if (Intrinsics.areEqual(MethodSignatureMappingKt.computeJvmDescriptor$default(simpleFunctionDescriptor2, false, false, 3, null), computeJvmDescriptor$default) != null) {
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    private final boolean isTrivialCopyConstructorFor(ConstructorDescriptor constructorDescriptor, ClassDescriptor classDescriptor) {
        if (constructorDescriptor.getValueParameters().size() == 1) {
            List valueParameters = constructorDescriptor.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(valueParameters, "valueParameters");
            constructorDescriptor = CollectionsKt___CollectionsKt.single(valueParameters);
            Intrinsics.checkNotNullExpressionValue(constructorDescriptor, "valueParameters.single()");
            constructorDescriptor = ((ValueParameterDescriptor) constructorDescriptor).getType().getConstructor().getDeclarationDescriptor();
            if (Intrinsics.areEqual(constructorDescriptor != null ? DescriptorUtilsKt.getFqNameUnsafe(constructorDescriptor) : null, DescriptorUtilsKt.getFqNameUnsafe(classDescriptor)) != null) {
                return true;
            }
        }
        return false;
    }

    static {
        Class cls = JvmBuiltInsSettings.class;
        $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(cls), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(cls), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};
        String str = "Collection";
        DROP_LIST_METHOD_SIGNATURES = SetsKt___SetsKt.plus(SignatureBuildingComponents.INSTANCE.inJavaUtil(str, "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), (Object) "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
        String str2 = "sort(Ljava/util/Comparator;)V";
        String str3 = "List";
        String str4 = "String";
        Set plus = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(Companion.buildPrimitiveValueMethodsSet(), signatureBuildingComponents.inJavaUtil(str3, str2)), signatureBuildingComponents.inJavaLang(str4, "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;"));
        String str5 = "isNaN()Z";
        String str6 = "isInfinite()Z";
        String[] strArr = new String[]{str6, str5};
        str6 = "Float";
        BLACK_LIST_METHOD_SIGNATURES = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(plus, signatureBuildingComponents.inJavaLang("Double", str6, str5)), signatureBuildingComponents.inJavaLang(str6, strArr)), signatureBuildingComponents.inJavaLang("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V"));
        signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
        str5 = "spliterator()Ljava/util/Spliterator;";
        String str7 = "Throwable";
        plus = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(signatureBuildingComponents.inJavaLang("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), signatureBuildingComponents.inJavaUtil("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), signatureBuildingComponents.inJavaLang("Iterable", "forEach(Ljava/util/function/Consumer;)V", str5)), signatureBuildingComponents.inJavaLang(str7, "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V"));
        String str8 = "removeIf(Ljava/util/function/Predicate;)Z";
        plus = SetsKt___SetsKt.plus(plus, signatureBuildingComponents.inJavaUtil(str, str5, "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", str8));
        str5 = "replaceAll(Ljava/util/function/UnaryOperator;)V";
        String str9 = "Map";
        WHITE_LIST_METHOD_SIGNATURES = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(plus, signatureBuildingComponents.inJavaUtil(str3, str5)), signatureBuildingComponents.inJavaUtil(str9, "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
        MUTABLE_METHOD_SIGNATURES = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(signatureBuildingComponents.inJavaUtil(str, str8), signatureBuildingComponents.inJavaUtil(str3, str5, str2)), signatureBuildingComponents.inJavaUtil(str9, "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
        plus = Companion.buildPrimitiveStringConstructorsSet();
        String[] constructors = signatureBuildingComponents.constructors("D");
        plus = SetsKt___SetsKt.plus(plus, signatureBuildingComponents.inJavaLang(str6, (String[]) Arrays.copyOf(constructors, constructors.length)));
        constructors = signatureBuildingComponents.constructors("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        BLACK_LIST_CONSTRUCTOR_SIGNATURES = SetsKt___SetsKt.plus(plus, signatureBuildingComponents.inJavaLang(str4, (String[]) Arrays.copyOf(constructors, constructors.length)));
        signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
        String[] constructors2 = signatureBuildingComponents.constructors("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        WHITE_LIST_CONSTRUCTOR_SIGNATURES = signatureBuildingComponents.inJavaLang(str7, (String[]) Arrays.copyOf(constructors2, constructors2.length));
    }
}
