package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.MappingUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses$MockClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.FakePureImplementationsProvider;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import org.jetbrains.annotations.NotNull;

final class LazyJavaClassDescriptor$LazyJavaClassTypeConstructor extends AbstractClassTypeConstructor {
    private final NotNullLazyValue<List<TypeParameterDescriptor>> parameters;
    final /* synthetic */ LazyJavaClassDescriptor this$0;

    public boolean isDenotable() {
        return true;
    }

    public LazyJavaClassDescriptor$LazyJavaClassTypeConstructor(LazyJavaClassDescriptor lazyJavaClassDescriptor) {
        this.this$0 = lazyJavaClassDescriptor;
        super(LazyJavaClassDescriptor.access$getC$p(lazyJavaClassDescriptor).getStorageManager());
        this.parameters = LazyJavaClassDescriptor.access$getC$p(lazyJavaClassDescriptor).getStorageManager().createLazyValue(new LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$parameters$1(this));
    }

    @NotNull
    public List<TypeParameterDescriptor> getParameters() {
        return (List) this.parameters.invoke();
    }

    @NotNull
    protected Collection<KotlinType> computeSupertypes() {
        Object obj;
        Collection supertypes = this.this$0.getJClass().getSupertypes();
        Iterable arrayList = new ArrayList(supertypes.size());
        Iterable<JavaType> arrayList2 = new ArrayList(0);
        KotlinType purelyImplementedSupertype = getPurelyImplementedSupertype();
        Iterator it = supertypes.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            JavaClassifierType javaClassifierType = (JavaClassifierType) it.next();
            KotlinType transformJavaType = LazyJavaClassDescriptor.access$getC$p(this.this$0).getTypeResolver().transformJavaType(javaClassifierType, JavaTypeResolverKt.toAttributes$default(TypeUsage.SUPERTYPE, false, null, 3, null));
            if (transformJavaType.getConstructor().getDeclarationDescriptor() instanceof NotFoundClasses$MockClassDescriptor) {
                arrayList2.add(javaClassifierType);
            }
            Object constructor = transformJavaType.getConstructor();
            if (purelyImplementedSupertype != null) {
                obj = purelyImplementedSupertype.getConstructor();
            }
            if (!Intrinsics.areEqual(constructor, obj)) {
                if (!KotlinBuiltIns.isAnyOrNullableAny(transformJavaType)) {
                    arrayList.add(transformJavaType);
                }
            }
        }
        ClassDescriptor access$getAdditionalSupertypeClassDescriptor$p = LazyJavaClassDescriptor.access$getAdditionalSupertypeClassDescriptor$p(this.this$0);
        if (access$getAdditionalSupertypeClassDescriptor$p != null) {
            obj = MappingUtilKt.createMappedTypeParametersSubstitution(access$getAdditionalSupertypeClassDescriptor$p, this.this$0).buildSubstitutor().substitute(access$getAdditionalSupertypeClassDescriptor$p.getDefaultType(), Variance.INVARIANT);
        }
        CollectionsKt.addIfNotNull(arrayList, obj);
        CollectionsKt.addIfNotNull(arrayList, purelyImplementedSupertype);
        if ((arrayList2.isEmpty() ^ 1) != 0) {
            ErrorReporter errorReporter = LazyJavaClassDescriptor.access$getC$p(this.this$0).getComponents().getErrorReporter();
            ClassDescriptor declarationDescriptor = getDeclarationDescriptor();
            Object arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            for (JavaType javaType : arrayList2) {
                if (javaType != null) {
                    arrayList3.add(((JavaClassifierType) javaType).getPresentableText());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                }
            }
            errorReporter.reportIncompleteHierarchy(declarationDescriptor, arrayList3);
        }
        return (arrayList.isEmpty() ^ 1) != 0 ? CollectionsKt___CollectionsKt.toList(arrayList) : CollectionsKt__CollectionsJVMKt.listOf(LazyJavaClassDescriptor.access$getC$p(this.this$0).getModule().getBuiltIns().getAnyType());
    }

    private final KotlinType getPurelyImplementedSupertype() {
        Object obj;
        FqName fqName;
        int size;
        List<TypeParameterDescriptor> parameters;
        int size2;
        List arrayList;
        TypeProjectionImpl typeProjectionImpl;
        Collection arrayList2;
        Iterator it;
        FqName purelyImplementsFqNameFromAnnotation = getPurelyImplementsFqNameFromAnnotation();
        if (purelyImplementsFqNameFromAnnotation != null) {
            obj = (purelyImplementsFqNameFromAnnotation.isRoot() || !purelyImplementsFqNameFromAnnotation.startsWith(KotlinBuiltIns.BUILT_INS_PACKAGE_NAME)) ? null : 1;
            if (obj != null) {
                if (purelyImplementsFqNameFromAnnotation == null) {
                    fqName = purelyImplementsFqNameFromAnnotation;
                } else {
                    fqName = FakePureImplementationsProvider.INSTANCE.getPurelyImplementedInterface(DescriptorUtilsKt.getFqNameSafe(this.this$0));
                }
                if (fqName != null) {
                    obj = DescriptorUtilsKt.resolveTopLevelClass(LazyJavaClassDescriptor.access$getC$p(this.this$0).getModule(), fqName, NoLookupLocation.FROM_JAVA_LOADER);
                    if (obj != null) {
                        TypeConstructor typeConstructor = obj.getTypeConstructor();
                        Intrinsics.checkNotNullExpressionValue(typeConstructor, "classDescriptor.typeConstructor");
                        size = typeConstructor.getParameters().size();
                        parameters = this.this$0.getTypeConstructor().getParameters();
                        Intrinsics.checkNotNullExpressionValue(parameters, "getTypeConstructor().parameters");
                        size2 = parameters.size();
                        if (size2 != size) {
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10));
                            for (TypeParameterDescriptor typeParameterDescriptor : parameters) {
                                Variance variance = Variance.INVARIANT;
                                Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor, "parameter");
                                arrayList.add(new TypeProjectionImpl(variance, typeParameterDescriptor.getDefaultType()));
                            }
                        } else if (size2 == 1 && size > 1 && purelyImplementsFqNameFromAnnotation == null) {
                            Variance variance2 = Variance.INVARIANT;
                            Object single = CollectionsKt___CollectionsKt.single((List) parameters);
                            Intrinsics.checkNotNullExpressionValue(single, "typeParameters.single()");
                            typeProjectionImpl = new TypeProjectionImpl(variance2, ((TypeParameterDescriptor) single).getDefaultType());
                            Iterable intRange = new IntRange(1, size);
                            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
                            it = intRange.iterator();
                            while (it.hasNext()) {
                                ((IntIterator) it).nextInt();
                                arrayList2.add(typeProjectionImpl);
                            }
                            arrayList = arrayList2;
                        }
                        return KotlinTypeFactory.simpleNotNullType(Annotations.Companion.getEMPTY(), obj, arrayList);
                    }
                }
                return null;
            }
        }
        purelyImplementsFqNameFromAnnotation = null;
        if (purelyImplementsFqNameFromAnnotation == null) {
            fqName = FakePureImplementationsProvider.INSTANCE.getPurelyImplementedInterface(DescriptorUtilsKt.getFqNameSafe(this.this$0));
        } else {
            fqName = purelyImplementsFqNameFromAnnotation;
        }
        if (fqName != null) {
            obj = DescriptorUtilsKt.resolveTopLevelClass(LazyJavaClassDescriptor.access$getC$p(this.this$0).getModule(), fqName, NoLookupLocation.FROM_JAVA_LOADER);
            if (obj != null) {
                TypeConstructor typeConstructor2 = obj.getTypeConstructor();
                Intrinsics.checkNotNullExpressionValue(typeConstructor2, "classDescriptor.typeConstructor");
                size = typeConstructor2.getParameters().size();
                parameters = this.this$0.getTypeConstructor().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "getTypeConstructor().parameters");
                size2 = parameters.size();
                if (size2 != size) {
                    Variance variance22 = Variance.INVARIANT;
                    Object single2 = CollectionsKt___CollectionsKt.single((List) parameters);
                    Intrinsics.checkNotNullExpressionValue(single2, "typeParameters.single()");
                    typeProjectionImpl = new TypeProjectionImpl(variance22, ((TypeParameterDescriptor) single2).getDefaultType());
                    Iterable intRange2 = new IntRange(1, size);
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange2, 10));
                    it = intRange2.iterator();
                    while (it.hasNext()) {
                        ((IntIterator) it).nextInt();
                        arrayList2.add(typeProjectionImpl);
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor2 : parameters) {
                        Variance variance3 = Variance.INVARIANT;
                        Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor2, "parameter");
                        arrayList.add(new TypeProjectionImpl(variance3, typeParameterDescriptor2.getDefaultType()));
                    }
                }
                return KotlinTypeFactory.simpleNotNullType(Annotations.Companion.getEMPTY(), obj, arrayList);
            }
        }
        return null;
    }

    private final FqName getPurelyImplementsFqNameFromAnnotation() {
        Annotations annotations = this.this$0.getAnnotations();
        FqName fqName = JvmAnnotationNames.PURELY_IMPLEMENTS_ANNOTATION;
        Intrinsics.checkNotNullExpressionValue(fqName, "JvmAnnotationNames.PURELY_IMPLEMENTS_ANNOTATION");
        AnnotationDescriptor findAnnotation = annotations.findAnnotation(fqName);
        fqName = null;
        if (findAnnotation != null) {
            Object singleOrNull = CollectionsKt___CollectionsKt.singleOrNull(findAnnotation.getAllValueArguments().values());
            if (!(singleOrNull instanceof StringValue)) {
                singleOrNull = null;
            }
            StringValue stringValue = (StringValue) singleOrNull;
            if (stringValue != null) {
                String str = (String) stringValue.getValue();
                if (str != null) {
                    if (!FqNamesUtilKt.isValidJavaFqName(str)) {
                        return null;
                    }
                    fqName = new FqName(str);
                }
            }
        }
        return fqName;
    }

    @NotNull
    protected SupertypeLoopChecker getSupertypeLoopChecker() {
        return LazyJavaClassDescriptor.access$getC$p(this.this$0).getComponents().getSupertypeLoopChecker();
    }

    @NotNull
    public ClassDescriptor getDeclarationDescriptor() {
        return this.this$0;
    }

    @NotNull
    public String toString() {
        String asString = this.this$0.getName().asString();
        Intrinsics.checkNotNullExpressionValue(asString, "name.asString()");
        return asString;
    }
}
