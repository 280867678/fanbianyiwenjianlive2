package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class JavaTypeResolver {
    private final LazyJavaResolverContext c;
    private final TypeParameterResolver typeParameterResolver;

    public JavaTypeResolver(@NotNull LazyJavaResolverContext lazyJavaResolverContext, @NotNull TypeParameterResolver typeParameterResolver) {
        Intrinsics.checkNotNullParameter(lazyJavaResolverContext, "c");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        this.c = lazyJavaResolverContext;
        this.typeParameterResolver = typeParameterResolver;
    }

    @NotNull
    public final KotlinType transformJavaType(@Nullable JavaType javaType, @NotNull JavaTypeAttributes javaTypeAttributes) {
        Intrinsics.checkNotNullParameter(javaTypeAttributes, "attr");
        if (javaType instanceof JavaPrimitiveType) {
            javaType = ((JavaPrimitiveType) javaType).getType();
            if (javaType != null) {
                javaType = this.c.getModule().getBuiltIns().getPrimitiveKotlinType(javaType);
            } else {
                javaType = this.c.getModule().getBuiltIns().getUnitType();
            }
            Intrinsics.checkNotNullExpressionValue(javaType, "if (primitiveType != nul….module.builtIns.unitType");
            return javaType;
        } else if (javaType instanceof JavaClassifierType) {
            return transformJavaClassifierType((JavaClassifierType) javaType, javaTypeAttributes);
        } else {
            if (javaType instanceof JavaArrayType) {
                return transformArrayType$default(this, (JavaArrayType) javaType, javaTypeAttributes, false, 4, null);
            }
            String str = "c.module.builtIns.defaultBound";
            if (javaType instanceof JavaWildcardType) {
                javaType = ((JavaWildcardType) javaType).getBound();
                if (javaType != null) {
                    javaType = transformJavaType(javaType, javaTypeAttributes);
                    if (javaType != null) {
                        return javaType;
                    }
                }
                javaType = this.c.getModule().getBuiltIns().getDefaultBound();
                Intrinsics.checkNotNullExpressionValue(javaType, str);
                return javaType;
            } else if (javaType == null) {
                javaType = this.c.getModule().getBuiltIns().getDefaultBound();
                Intrinsics.checkNotNullExpressionValue(javaType, str);
                return javaType;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unsupported type: ");
                stringBuilder.append(javaType);
                throw new UnsupportedOperationException(stringBuilder.toString());
            }
        }
    }

    public static /* synthetic */ KotlinType transformArrayType$default(JavaTypeResolver javaTypeResolver, JavaArrayType javaArrayType, JavaTypeAttributes javaTypeAttributes, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return javaTypeResolver.transformArrayType(javaArrayType, javaTypeAttributes, z);
    }

    @NotNull
    public final KotlinType transformArrayType(@NotNull JavaArrayType javaArrayType, @NotNull JavaTypeAttributes javaTypeAttributes, boolean z) {
        Intrinsics.checkNotNullParameter(javaArrayType, "arrayType");
        Intrinsics.checkNotNullParameter(javaTypeAttributes, "attr");
        javaArrayType = javaArrayType.getComponentType();
        JavaPrimitiveType javaPrimitiveType = (JavaPrimitiveType) (!(javaArrayType instanceof JavaPrimitiveType) ? null : javaArrayType);
        PrimitiveType type = javaPrimitiveType != null ? javaPrimitiveType.getType() : null;
        if (type != null) {
            javaArrayType = this.c.getModule().getBuiltIns().getPrimitiveArrayKotlinType(type);
            Intrinsics.checkNotNullExpressionValue(javaArrayType, "c.module.builtIns.getPri…KotlinType(primitiveType)");
            if (javaTypeAttributes.isForAnnotationParameter() == null) {
                javaArrayType = KotlinTypeFactory.flexibleType(javaArrayType, javaArrayType.makeNullableAsSpecified(true));
            }
            return javaArrayType;
        }
        javaArrayType = transformJavaType(javaArrayType, JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, javaTypeAttributes.isForAnnotationParameter(), null, 2, null));
        if (javaTypeAttributes.isForAnnotationParameter() != null) {
            javaArrayType = this.c.getModule().getBuiltIns().getArrayType(z ? Variance.OUT_VARIANCE : Variance.INVARIANT, javaArrayType);
            Intrinsics.checkNotNullExpressionValue(javaArrayType, "c.module.builtIns.getArr…ctionKind, componentType)");
            return javaArrayType;
        }
        javaTypeAttributes = this.c.getModule().getBuiltIns().getArrayType(Variance.INVARIANT, javaArrayType);
        Intrinsics.checkNotNullExpressionValue(javaTypeAttributes, "c.module.builtIns.getArr…INVARIANT, componentType)");
        return KotlinTypeFactory.flexibleType(javaTypeAttributes, this.c.getModule().getBuiltIns().getArrayType(Variance.OUT_VARIANCE, javaArrayType).makeNullableAsSpecified(true));
    }

    private final KotlinType transformJavaClassifierType(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes) {
        JavaTypeResolver$transformJavaClassifierType$1 javaTypeResolver$transformJavaClassifierType$1 = new JavaTypeResolver$transformJavaClassifierType$1(javaClassifierType);
        Object obj = (javaTypeAttributes.isForAnnotationParameter() || javaTypeAttributes.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE) ? null : 1;
        boolean isRaw = javaClassifierType.isRaw();
        if (isRaw || obj != null) {
            SimpleType computeSimpleJavaClassifierType = computeSimpleJavaClassifierType(javaClassifierType, javaTypeAttributes.withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
            if (computeSimpleJavaClassifierType == null) {
                return javaTypeResolver$transformJavaClassifierType$1.invoke();
            }
            javaClassifierType = computeSimpleJavaClassifierType(javaClassifierType, javaTypeAttributes.withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), computeSimpleJavaClassifierType);
            if (javaClassifierType == null) {
                return javaTypeResolver$transformJavaClassifierType$1.invoke();
            }
            if (isRaw) {
                javaTypeAttributes = new RawTypeImpl(computeSimpleJavaClassifierType, javaClassifierType);
            } else {
                javaTypeAttributes = KotlinTypeFactory.flexibleType(computeSimpleJavaClassifierType, javaClassifierType);
            }
            return javaTypeAttributes;
        }
        javaClassifierType = computeSimpleJavaClassifierType(javaClassifierType, javaTypeAttributes, null);
        if (javaClassifierType == null) {
            javaClassifierType = javaTypeResolver$transformJavaClassifierType$1.invoke();
        }
        return javaClassifierType;
    }

    private final SimpleType computeSimpleJavaClassifierType(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes, SimpleType simpleType) {
        Annotations annotations;
        Annotations annotations2;
        Object computeTypeConstructor;
        Object obj;
        boolean isNullable;
        if (simpleType != null) {
            annotations = simpleType.getAnnotations();
            if (annotations != null) {
                annotations2 = annotations;
                computeTypeConstructor = computeTypeConstructor(javaClassifierType, javaTypeAttributes);
                obj = null;
                if (computeTypeConstructor != null) {
                    return null;
                }
                isNullable = isNullable(javaTypeAttributes);
                if (simpleType != null) {
                    obj = simpleType.getConstructor();
                }
                if (Intrinsics.areEqual(obj, computeTypeConstructor) || javaClassifierType.isRaw() || !isNullable) {
                    return KotlinTypeFactory.simpleType$default(annotations2, computeTypeConstructor, computeArguments(javaClassifierType, javaTypeAttributes, computeTypeConstructor), isNullable, null, 16, null);
                }
                return simpleType.makeNullableAsSpecified(true);
            }
        }
        annotations = new LazyJavaAnnotations(this.c, javaClassifierType);
        annotations2 = annotations;
        computeTypeConstructor = computeTypeConstructor(javaClassifierType, javaTypeAttributes);
        obj = null;
        if (computeTypeConstructor != null) {
            return null;
        }
        isNullable = isNullable(javaTypeAttributes);
        if (simpleType != null) {
            obj = simpleType.getConstructor();
        }
        if (Intrinsics.areEqual(obj, computeTypeConstructor)) {
        }
        return KotlinTypeFactory.simpleType$default(annotations2, computeTypeConstructor, computeArguments(javaClassifierType, javaTypeAttributes, computeTypeConstructor), isNullable, null, 16, null);
    }

    private final TypeConstructor computeTypeConstructor(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes) {
        JavaClassifier classifier = javaClassifierType.getClassifier();
        if (classifier == null) {
            return createNotFoundClass(javaClassifierType);
        }
        if (classifier instanceof JavaClass) {
            JavaClass javaClass = (JavaClass) classifier;
            FqName fqName = javaClass.getFqName();
            if (fqName != null) {
                javaTypeAttributes = mapKotlinClass(javaClassifierType, javaTypeAttributes, fqName);
                if (javaTypeAttributes == null) {
                    javaTypeAttributes = this.c.getComponents().getModuleClassResolver().resolveClass(javaClass);
                }
                if (javaTypeAttributes != null) {
                    javaTypeAttributes = javaTypeAttributes.getTypeConstructor();
                    if (javaTypeAttributes != null) {
                    }
                }
                javaTypeAttributes = createNotFoundClass(javaClassifierType);
            } else {
                javaClassifierType = new StringBuilder();
                javaClassifierType.append("Class type should have a FQ name: ");
                javaClassifierType.append(classifier);
                throw new AssertionError(javaClassifierType.toString());
            }
        } else if ((classifier instanceof JavaTypeParameter) != null) {
            javaClassifierType = this.typeParameterResolver.resolveTypeParameter((JavaTypeParameter) classifier);
            javaTypeAttributes = javaClassifierType != null ? javaClassifierType.getTypeConstructor() : null;
        } else {
            javaTypeAttributes = new StringBuilder();
            javaTypeAttributes.append("Unknown classifier kind: ");
            javaTypeAttributes.append(classifier);
            throw new IllegalStateException(javaTypeAttributes.toString());
        }
        return javaTypeAttributes;
    }

    private final TypeConstructor createNotFoundClass(JavaClassifierType javaClassifierType) {
        javaClassifierType = ClassId.topLevel(new FqName(javaClassifierType.getClassifierQualifiedName()));
        Intrinsics.checkNotNullExpressionValue(javaClassifierType, "ClassId.topLevel(FqName(…classifierQualifiedName))");
        javaClassifierType = this.c.getComponents().getDeserializedDescriptorResolver().getComponents().getNotFoundClasses().getClass(javaClassifierType, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(0))).getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(javaClassifierType, "c.components.deserialize…istOf(0)).typeConstructor");
        return javaClassifierType;
    }

    private final ClassDescriptor mapKotlinClass(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes, FqName fqName) {
        if (javaTypeAttributes.isForAnnotationParameter() && Intrinsics.areEqual((Object) fqName, JavaTypeResolverKt.JAVA_LANG_CLASS_FQ_NAME)) {
            return this.c.getComponents().getReflectionTypes().getKClass();
        }
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.INSTANCE;
        ClassDescriptor mapJavaToKotlin$default = JavaToKotlinClassMap.mapJavaToKotlin$default(javaToKotlinClassMap, fqName, this.c.getModule().getBuiltIns(), null, 4, null);
        if (mapJavaToKotlin$default != null) {
            return (javaToKotlinClassMap.isReadOnly(mapJavaToKotlin$default) && (javaTypeAttributes.getFlexibility() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || javaTypeAttributes.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE || argumentsMakeSenseOnlyForMutableContainer(javaClassifierType, mapJavaToKotlin$default) != null)) ? javaToKotlinClassMap.convertReadOnlyToMutable(mapJavaToKotlin$default) : mapJavaToKotlin$default;
        } else {
            return null;
        }
    }

    private final boolean argumentsMakeSenseOnlyForMutableContainer(JavaClassifierType javaClassifierType, ClassDescriptor classDescriptor) {
        boolean z = false;
        if (JavaTypeResolver$argumentsMakeSenseOnlyForMutableContainer$1.INSTANCE.invoke((JavaType) CollectionsKt___CollectionsKt.lastOrNull(javaClassifierType.getTypeArguments())) == null) {
            return false;
        }
        javaClassifierType = JavaToKotlinClassMap.INSTANCE.convertReadOnlyToMutable(classDescriptor).getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(javaClassifierType, "JavaToKotlinClassMap.con…         .typeConstructor");
        List parameters = javaClassifierType.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "JavaToKotlinClassMap.con…ypeConstructor.parameters");
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) CollectionsKt___CollectionsKt.lastOrNull(parameters);
        if (typeParameterDescriptor != null) {
            javaClassifierType = typeParameterDescriptor.getVariance();
            if (javaClassifierType != null) {
                Intrinsics.checkNotNullExpressionValue(javaClassifierType, "JavaToKotlinClassMap.con….variance ?: return false");
                if (javaClassifierType != Variance.OUT_VARIANCE) {
                    z = true;
                }
            }
        }
        return z;
    }

    private final List<TypeProjection> computeArguments(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes, TypeConstructor typeConstructor) {
        Object obj;
        List<TypeParameterDescriptor> parameters;
        String str;
        Iterable arrayList;
        JavaTypeAttributes withFlexibility;
        Iterable arrayList2;
        Iterable arrayList3;
        int component1;
        Object obj2;
        JavaTypeResolver javaTypeResolver = this;
        boolean isRaw = javaClassifierType.isRaw();
        String str2 = "constructor.parameters";
        if (!isRaw) {
            if (javaClassifierType.getTypeArguments().isEmpty()) {
                Collection parameters2 = typeConstructor.getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters2, str2);
                if ((parameters2.isEmpty() ^ 1) != 0) {
                }
            }
            obj = null;
            parameters = typeConstructor.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, str2);
            str = "parameter";
            if (obj != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10));
                for (TypeParameterDescriptor typeParameterDescriptor : parameters) {
                    KotlinType lazyWrappedType = new LazyWrappedType(javaTypeResolver.c.getStorageManager(), new JavaTypeResolver$computeArguments$$inlined$map$lambda$1(typeParameterDescriptor, this, javaTypeAttributes, typeConstructor, isRaw));
                    RawSubstitution rawSubstitution = RawSubstitution.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor, str);
                    if (isRaw) {
                        withFlexibility = javaTypeAttributes.withFlexibility(JavaTypeFlexibility.INFLEXIBLE);
                    } else {
                        withFlexibility = javaTypeAttributes;
                        JavaTypeAttributes javaTypeAttributes2 = withFlexibility;
                    }
                    arrayList.add(rawSubstitution.computeProjection(typeParameterDescriptor, withFlexibility, lazyWrappedType));
                }
                return CollectionsKt___CollectionsKt.toList(arrayList);
            } else if (parameters.size() == javaClassifierType.getTypeArguments().size()) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10));
                for (TypeParameterDescriptor typeParameterDescriptor2 : parameters) {
                    Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor2, "p");
                    arrayList2.add(new TypeProjectionImpl(ErrorUtils.createErrorType(typeParameterDescriptor2.getName().asString())));
                }
                return CollectionsKt___CollectionsKt.toList(arrayList2);
            } else {
                Iterable<IndexedValue> withIndex = CollectionsKt___CollectionsKt.withIndex(javaClassifierType.getTypeArguments());
                arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(withIndex, 10));
                for (IndexedValue indexedValue : withIndex) {
                    component1 = indexedValue.component1();
                    JavaType javaType = (JavaType) indexedValue.component2();
                    obj2 = component1 >= parameters.size() ? 1 : null;
                    if (!_Assertions.ENABLED) {
                        if (obj2 != null) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Argument index should be less then type parameters count, but ");
                            stringBuilder.append(component1);
                            stringBuilder.append(" > ");
                            stringBuilder.append(parameters.size());
                            throw new AssertionError(stringBuilder.toString());
                        }
                    }
                    TypeParameterDescriptor typeParameterDescriptor3 = (TypeParameterDescriptor) parameters.get(component1);
                    JavaTypeAttributes toAttributes$default = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null);
                    Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor3, str);
                    arrayList3.add(transformToTypeProjection(javaType, toAttributes$default, typeParameterDescriptor3));
                }
                return CollectionsKt___CollectionsKt.toList(arrayList3);
            }
        }
        obj = 1;
        parameters = typeConstructor.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, str2);
        str = "parameter";
        if (obj != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10));
            for (TypeParameterDescriptor typeParameterDescriptor4 : parameters) {
                KotlinType lazyWrappedType2 = new LazyWrappedType(javaTypeResolver.c.getStorageManager(), new JavaTypeResolver$computeArguments$$inlined$map$lambda$1(typeParameterDescriptor4, this, javaTypeAttributes, typeConstructor, isRaw));
                RawSubstitution rawSubstitution2 = RawSubstitution.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor4, str);
                if (isRaw) {
                    withFlexibility = javaTypeAttributes.withFlexibility(JavaTypeFlexibility.INFLEXIBLE);
                } else {
                    withFlexibility = javaTypeAttributes;
                    JavaTypeAttributes javaTypeAttributes22 = withFlexibility;
                }
                arrayList.add(rawSubstitution2.computeProjection(typeParameterDescriptor4, withFlexibility, lazyWrappedType2));
            }
            return CollectionsKt___CollectionsKt.toList(arrayList);
        } else if (parameters.size() == javaClassifierType.getTypeArguments().size()) {
            Iterable<IndexedValue> withIndex2 = CollectionsKt___CollectionsKt.withIndex(javaClassifierType.getTypeArguments());
            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(withIndex2, 10));
            for (IndexedValue indexedValue2 : withIndex2) {
                component1 = indexedValue2.component1();
                JavaType javaType2 = (JavaType) indexedValue2.component2();
                if (component1 >= parameters.size()) {
                }
                if (!_Assertions.ENABLED) {
                    if (obj2 != null) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Argument index should be less then type parameters count, but ");
                        stringBuilder2.append(component1);
                        stringBuilder2.append(" > ");
                        stringBuilder2.append(parameters.size());
                        throw new AssertionError(stringBuilder2.toString());
                    }
                }
                TypeParameterDescriptor typeParameterDescriptor32 = (TypeParameterDescriptor) parameters.get(component1);
                JavaTypeAttributes toAttributes$default2 = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null);
                Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor32, str);
                arrayList3.add(transformToTypeProjection(javaType2, toAttributes$default2, typeParameterDescriptor32));
            }
            return CollectionsKt___CollectionsKt.toList(arrayList3);
        } else {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10));
            for (TypeParameterDescriptor typeParameterDescriptor22 : parameters) {
                Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor22, "p");
                arrayList2.add(new TypeProjectionImpl(ErrorUtils.createErrorType(typeParameterDescriptor22.getName().asString())));
            }
            return CollectionsKt___CollectionsKt.toList(arrayList2);
        }
    }

    private final TypeProjection transformToTypeProjection(JavaType javaType, JavaTypeAttributes javaTypeAttributes, TypeParameterDescriptor typeParameterDescriptor) {
        if (!(javaType instanceof JavaWildcardType)) {
            return new TypeProjectionImpl(Variance.INVARIANT, transformJavaType(javaType, javaTypeAttributes));
        }
        JavaWildcardType javaWildcardType = (JavaWildcardType) javaType;
        JavaType bound = javaWildcardType.getBound();
        javaType = javaWildcardType.isExtends() != null ? Variance.OUT_VARIANCE : Variance.IN_VARIANCE;
        if (bound != null) {
            if (!isConflictingArgumentFor(javaType, typeParameterDescriptor)) {
                return TypeUtilsKt.createProjection(transformJavaType(bound, JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null)), javaType, typeParameterDescriptor);
            }
        }
        return JavaTypeResolverKt.makeStarProjection(typeParameterDescriptor, javaTypeAttributes);
    }

    private final boolean isConflictingArgumentFor(Variance variance, TypeParameterDescriptor typeParameterDescriptor) {
        boolean z = false;
        if (typeParameterDescriptor.getVariance() == Variance.INVARIANT) {
            return false;
        }
        if (variance != typeParameterDescriptor.getVariance()) {
            z = true;
        }
        return z;
    }

    private final boolean isNullable(JavaTypeAttributes javaTypeAttributes) {
        boolean z = false;
        if (javaTypeAttributes.getFlexibility() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND) {
            return false;
        }
        if (!(javaTypeAttributes.isForAnnotationParameter() || javaTypeAttributes.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE)) {
            z = true;
        }
        return z;
    }
}
