package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyAccessorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver.QualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.DeprecationCausedByFunctionN;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNamesKt;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.NullDefaultValue;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.StringDefaultValue;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.ValueParameterData;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JavaDescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DeprecationKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.Jsr305State;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SignatureEnhancement {
    private final AnnotationTypeQualifierResolver annotationTypeQualifierResolver;
    private final Jsr305State jsr305State;

    private static class PartEnhancementResult {
        private final boolean containsFunctionN;
        @NotNull
        private final KotlinType type;
        private final boolean wereChanges;

        public PartEnhancementResult(@NotNull KotlinType kotlinType, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(kotlinType, "type");
            this.type = kotlinType;
            this.wereChanges = z;
            this.containsFunctionN = z2;
        }

        @NotNull
        public final KotlinType getType() {
            return this.type;
        }

        public final boolean getWereChanges() {
            return this.wereChanges;
        }

        public final boolean getContainsFunctionN() {
            return this.containsFunctionN;
        }
    }

    private final class SignatureParts {
        private final QualifierApplicabilityType containerApplicabilityType;
        private final LazyJavaResolverContext containerContext;
        private final Collection<KotlinType> fromOverridden;
        private final KotlinType fromOverride;
        private final boolean isCovariant;
        final /* synthetic */ SignatureEnhancement this$0;
        private final Annotated typeContainer;

        public SignatureParts(@Nullable SignatureEnhancement signatureEnhancement, @NotNull Annotated annotated, @NotNull KotlinType kotlinType, Collection<? extends KotlinType> collection, @NotNull boolean z, @NotNull LazyJavaResolverContext lazyJavaResolverContext, QualifierApplicabilityType qualifierApplicabilityType) {
            Intrinsics.checkNotNullParameter(kotlinType, "fromOverride");
            Intrinsics.checkNotNullParameter(collection, "fromOverridden");
            Intrinsics.checkNotNullParameter(lazyJavaResolverContext, "containerContext");
            Intrinsics.checkNotNullParameter(qualifierApplicabilityType, "containerApplicabilityType");
            this.this$0 = signatureEnhancement;
            this.typeContainer = annotated;
            this.fromOverride = kotlinType;
            this.fromOverridden = collection;
            this.isCovariant = z;
            this.containerContext = lazyJavaResolverContext;
            this.containerApplicabilityType = qualifierApplicabilityType;
        }

        private final boolean isForVarargParameter() {
            Annotated annotated = this.typeContainer;
            KotlinType kotlinType = null;
            if (!(annotated instanceof ValueParameterDescriptor)) {
                annotated = null;
            }
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) annotated;
            if (valueParameterDescriptor != null) {
                kotlinType = valueParameterDescriptor.getVarargElementType();
            }
            return kotlinType != null;
        }

        public static /* synthetic */ PartEnhancementResult enhance$default(SignatureParts signatureParts, TypeEnhancementInfo typeEnhancementInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                typeEnhancementInfo = null;
            }
            return signatureParts.enhance(typeEnhancementInfo);
        }

        @NotNull
        public final PartEnhancementResult enhance(@Nullable TypeEnhancementInfo typeEnhancementInfo) {
            Function1 computeIndexedQualifiersForOverride = computeIndexedQualifiersForOverride();
            typeEnhancementInfo = typeEnhancementInfo != null ? new SignatureEnhancement$SignatureParts$enhance$$inlined$let$lambda$1(typeEnhancementInfo, computeIndexedQualifiersForOverride) : null;
            boolean contains = TypeUtils.contains(this.fromOverride, SignatureEnhancement$SignatureParts$enhance$containsFunctionN$1.INSTANCE);
            KotlinType kotlinType = this.fromOverride;
            if (typeEnhancementInfo == null) {
                typeEnhancementInfo = computeIndexedQualifiersForOverride;
            }
            typeEnhancementInfo = TypeEnhancementKt.enhance(kotlinType, typeEnhancementInfo);
            if (typeEnhancementInfo != null) {
                return new PartEnhancementResult(typeEnhancementInfo, true, contains);
            }
            return new PartEnhancementResult(this.fromOverride, false, contains);
        }

        private final JavaTypeQualifiers extractQualifiers(KotlinType kotlinType) {
            Pair pair;
            NullabilityQualifier nullabilityQualifier;
            NullabilityQualifier nullabilityQualifier2;
            MutabilityQualifier mutabilityQualifier;
            if (FlexibleTypesKt.isFlexible(kotlinType)) {
                FlexibleType asFlexibleType = FlexibleTypesKt.asFlexibleType(kotlinType);
                pair = new Pair(asFlexibleType.getLowerBound(), asFlexibleType.getUpperBound());
            } else {
                pair = new Pair(kotlinType, kotlinType);
            }
            KotlinType kotlinType2 = (KotlinType) pair.component1();
            KotlinType kotlinType3 = (KotlinType) pair.component2();
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.INSTANCE;
            if (kotlinType2.isMarkedNullable()) {
                nullabilityQualifier = NullabilityQualifier.NULLABLE;
            } else if (kotlinType3.isMarkedNullable()) {
                nullabilityQualifier2 = null;
                mutabilityQualifier = javaToKotlinClassMap.isReadOnly(kotlinType2) ? MutabilityQualifier.READ_ONLY : javaToKotlinClassMap.isMutable(kotlinType3) ? MutabilityQualifier.MUTABLE : null;
                return new JavaTypeQualifiers(nullabilityQualifier2, mutabilityQualifier, kotlinType.unwrap() instanceof NotNullTypeParameter, false, 8, null);
            } else {
                nullabilityQualifier = NullabilityQualifier.NOT_NULL;
            }
            nullabilityQualifier2 = nullabilityQualifier;
            if (javaToKotlinClassMap.isReadOnly(kotlinType2)) {
            }
            return new JavaTypeQualifiers(nullabilityQualifier2, mutabilityQualifier, kotlinType.unwrap() instanceof NotNullTypeParameter, false, 8, null);
        }

        private final JavaTypeQualifiers extractQualifiersFromAnnotations(KotlinType kotlinType, boolean z, JavaTypeQualifiers javaTypeQualifiers) {
            Annotations composeAnnotations;
            SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1 signatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1;
            SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$2 signatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$2;
            NullabilityQualifier nullabilityQualifier;
            NullabilityQualifier qualifier;
            MutabilityQualifier mutabilityQualifier;
            boolean z2;
            if (z) {
                Annotated annotated = this.typeContainer;
                if (annotated != null) {
                    composeAnnotations = AnnotationsKt.composeAnnotations(annotated.getAnnotations(), kotlinType.getAnnotations());
                    signatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1 = new SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1(composeAnnotations);
                    signatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$2 = SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$2.INSTANCE;
                    nullabilityQualifier = null;
                    if (z) {
                        z = this.containerContext.getDefaultTypeQualifiers();
                        javaTypeQualifiers = z ? z.get(this.containerApplicabilityType) : null;
                    }
                    z = extractNullability(composeAnnotations);
                    if (z) {
                        z = (javaTypeQualifiers == null && javaTypeQualifiers.getNullability()) ? new NullabilityQualifierWithMigrationStatus(javaTypeQualifiers.getNullability(), javaTypeQualifiers.isNullabilityQualifierForWarning()) : false;
                    }
                    qualifier = z ? z.getQualifier() : null;
                    mutabilityQualifier = (MutabilityQualifier) signatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$2.invoke(signatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1.invoke(JvmAnnotationNamesKt.getREAD_ONLY_ANNOTATIONS(), MutabilityQualifier.READ_ONLY), signatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1.invoke(JvmAnnotationNamesKt.getMUTABLE_ANNOTATIONS(), MutabilityQualifier.MUTABLE));
                    if (z) {
                        nullabilityQualifier = z.getQualifier();
                    }
                    z2 = false;
                    kotlinType = (nullabilityQualifier == NullabilityQualifier.NOT_NULL || TypeUtilsKt.isTypeParameter(kotlinType) == null) ? null : true;
                    if (z && z.isForWarningOnly()) {
                        z2 = true;
                    }
                    return new JavaTypeQualifiers(qualifier, mutabilityQualifier, kotlinType, z2);
                }
            }
            composeAnnotations = kotlinType.getAnnotations();
            signatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1 = new SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1(composeAnnotations);
            signatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$2 = SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$2.INSTANCE;
            nullabilityQualifier = null;
            if (z) {
                z = this.containerContext.getDefaultTypeQualifiers();
                if (z) {
                }
            }
            z = extractNullability(composeAnnotations);
            if (z) {
                if (javaTypeQualifiers == null) {
                }
            }
            if (z) {
            }
            mutabilityQualifier = (MutabilityQualifier) signatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$2.invoke(signatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1.invoke(JvmAnnotationNamesKt.getREAD_ONLY_ANNOTATIONS(), MutabilityQualifier.READ_ONLY), signatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1.invoke(JvmAnnotationNamesKt.getMUTABLE_ANNOTATIONS(), MutabilityQualifier.MUTABLE));
            if (z) {
                nullabilityQualifier = z.getQualifier();
            }
            z2 = false;
            if (nullabilityQualifier == NullabilityQualifier.NOT_NULL) {
            }
            z2 = true;
            return new JavaTypeQualifiers(qualifier, mutabilityQualifier, kotlinType, z2);
        }

        private final NullabilityQualifierWithMigrationStatus extractNullability(Annotations annotations) {
            SignatureEnhancement signatureEnhancement = this.this$0;
            for (AnnotationDescriptor extractNullability : annotations) {
                NullabilityQualifierWithMigrationStatus extractNullability2 = signatureEnhancement.extractNullability(extractNullability);
                if (extractNullability2 != null) {
                    return extractNullability2;
                }
            }
            return null;
        }

        private final Function1<Integer, JavaTypeQualifiers> computeIndexedQualifiersForOverride() {
            Object obj;
            int i;
            JavaTypeQualifiers[] javaTypeQualifiersArr;
            int i2;
            boolean z;
            Object obj2;
            TypeAndDefaultQualifiers typeAndDefaultQualifiers;
            KotlinType component1;
            JavaTypeQualifiers component2;
            Collection arrayList;
            TypeAndDefaultQualifiers typeAndDefaultQualifiers2;
            Object type;
            Iterable<KotlinType> iterable = this.fromOverridden;
            Iterable<List> arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            for (KotlinType toIndexed : iterable) {
                arrayList2.add(toIndexed(toIndexed));
            }
            List toIndexed2 = toIndexed(this.fromOverride);
            if (this.isCovariant) {
                Iterable<KotlinType> iterable2 = this.fromOverridden;
                if (!((iterable2 instanceof Collection) && iterable2.isEmpty())) {
                    for (KotlinType equalTypes : iterable2) {
                        if ((KotlinTypeChecker.DEFAULT.equalTypes(equalTypes, this.fromOverride) ^ 1) != 0) {
                            obj = 1;
                            break;
                        }
                    }
                }
                obj = null;
                if (obj != null) {
                    obj = 1;
                    if (obj == null) {
                        i = 1;
                    } else {
                        i = toIndexed2.size();
                    }
                    javaTypeQualifiersArr = new JavaTypeQualifiers[i];
                    i2 = 0;
                    while (i2 < i) {
                        z = i2 != 0;
                        if (!z) {
                            if (obj == null) {
                                obj2 = null;
                                if (_Assertions.ENABLED) {
                                    if (obj2 == null) {
                                        throw new AssertionError("Only head type constructors should be computed");
                                    }
                                }
                                typeAndDefaultQualifiers = (TypeAndDefaultQualifiers) toIndexed2.get(i2);
                                component1 = typeAndDefaultQualifiers.component1();
                                component2 = typeAndDefaultQualifiers.component2();
                                arrayList = new ArrayList();
                                for (List orNull : arrayList2) {
                                    typeAndDefaultQualifiers2 = (TypeAndDefaultQualifiers) CollectionsKt___CollectionsKt.getOrNull(orNull, i2);
                                    type = typeAndDefaultQualifiers2 == null ? typeAndDefaultQualifiers2.getType() : null;
                                    if (type == null) {
                                        arrayList.add(type);
                                    }
                                }
                                javaTypeQualifiersArr[i2] = computeQualifiersForOverride(component1, arrayList, component2, z);
                                i2++;
                            }
                        }
                        obj2 = 1;
                        if (_Assertions.ENABLED) {
                            if (obj2 == null) {
                                throw new AssertionError("Only head type constructors should be computed");
                            }
                        }
                        typeAndDefaultQualifiers = (TypeAndDefaultQualifiers) toIndexed2.get(i2);
                        component1 = typeAndDefaultQualifiers.component1();
                        component2 = typeAndDefaultQualifiers.component2();
                        arrayList = new ArrayList();
                        while (r12.hasNext()) {
                            typeAndDefaultQualifiers2 = (TypeAndDefaultQualifiers) CollectionsKt___CollectionsKt.getOrNull(orNull, i2);
                            if (typeAndDefaultQualifiers2 == null) {
                            }
                            if (type == null) {
                                arrayList.add(type);
                            }
                        }
                        javaTypeQualifiersArr[i2] = computeQualifiersForOverride(component1, arrayList, component2, z);
                        i2++;
                    }
                    return new SignatureEnhancement$SignatureParts$computeIndexedQualifiersForOverride$1(javaTypeQualifiersArr);
                }
            }
            obj = null;
            if (obj == null) {
                i = toIndexed2.size();
            } else {
                i = 1;
            }
            javaTypeQualifiersArr = new JavaTypeQualifiers[i];
            i2 = 0;
            while (i2 < i) {
                if (i2 != 0) {
                }
                if (z) {
                    if (obj == null) {
                        obj2 = null;
                        if (_Assertions.ENABLED) {
                            if (obj2 == null) {
                                throw new AssertionError("Only head type constructors should be computed");
                            }
                        }
                        typeAndDefaultQualifiers = (TypeAndDefaultQualifiers) toIndexed2.get(i2);
                        component1 = typeAndDefaultQualifiers.component1();
                        component2 = typeAndDefaultQualifiers.component2();
                        arrayList = new ArrayList();
                        while (r12.hasNext()) {
                            typeAndDefaultQualifiers2 = (TypeAndDefaultQualifiers) CollectionsKt___CollectionsKt.getOrNull(orNull, i2);
                            if (typeAndDefaultQualifiers2 == null) {
                            }
                            if (type == null) {
                                arrayList.add(type);
                            }
                        }
                        javaTypeQualifiersArr[i2] = computeQualifiersForOverride(component1, arrayList, component2, z);
                        i2++;
                    }
                }
                obj2 = 1;
                if (_Assertions.ENABLED) {
                    if (obj2 == null) {
                        throw new AssertionError("Only head type constructors should be computed");
                    }
                }
                typeAndDefaultQualifiers = (TypeAndDefaultQualifiers) toIndexed2.get(i2);
                component1 = typeAndDefaultQualifiers.component1();
                component2 = typeAndDefaultQualifiers.component2();
                arrayList = new ArrayList();
                while (r12.hasNext()) {
                    typeAndDefaultQualifiers2 = (TypeAndDefaultQualifiers) CollectionsKt___CollectionsKt.getOrNull(orNull, i2);
                    if (typeAndDefaultQualifiers2 == null) {
                    }
                    if (type == null) {
                        arrayList.add(type);
                    }
                }
                javaTypeQualifiersArr[i2] = computeQualifiersForOverride(component1, arrayList, component2, z);
                i2++;
            }
            return new SignatureEnhancement$SignatureParts$computeIndexedQualifiersForOverride$1(javaTypeQualifiersArr);
        }

        private final List<TypeAndDefaultQualifiers> toIndexed(KotlinType kotlinType) {
            List arrayList = new ArrayList(1);
            new SignatureEnhancement$SignatureParts$toIndexed$1(arrayList).invoke(kotlinType, this.containerContext);
            return arrayList;
        }

        private final JavaTypeQualifiers computeQualifiersForOverride(KotlinType kotlinType, Collection<? extends KotlinType> collection, JavaTypeQualifiers javaTypeQualifiers, boolean z) {
            NullabilityQualifier nullability;
            Iterable<JavaTypeQualifiers> arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
            for (KotlinType extractQualifiers : collection) {
                arrayList.add(extractQualifiers(extractQualifiers));
            }
            Iterable arrayList2 = new ArrayList();
            for (JavaTypeQualifiers mutability : arrayList) {
                MutabilityQualifier mutability2 = mutability.getMutability();
                if (mutability2 != null) {
                    arrayList2.add(mutability2);
                }
            }
            Set toSet = CollectionsKt___CollectionsKt.toSet(arrayList2);
            Iterable arrayList3 = new ArrayList();
            for (JavaTypeQualifiers nullability2 : arrayList) {
                nullability = nullability2.getNullability();
                if (nullability != null) {
                    arrayList3.add(nullability);
                }
            }
            Object toSet2 = CollectionsKt___CollectionsKt.toSet(arrayList3);
            Iterable arrayList4 = new ArrayList();
            for (KotlinType unwrapEnhancement : collection) {
                nullability = extractQualifiers(TypeWithEnhancementKt.unwrapEnhancement(unwrapEnhancement)).getNullability();
                if (nullability != null) {
                    arrayList4.add(nullability);
                }
            }
            Object toSet3 = CollectionsKt___CollectionsKt.toSet(arrayList4);
            kotlinType = extractQualifiersFromAnnotations(kotlinType, z, javaTypeQualifiers);
            boolean z2 = true;
            nullability = null;
            javaTypeQualifiers = (kotlinType.isNullabilityQualifierForWarning() ^ 1) != null ? kotlinType : null;
            NullabilityQualifier nullability3 = javaTypeQualifiers != null ? javaTypeQualifiers.getNullability() : null;
            NullabilityQualifier nullability4 = kotlinType.getNullability();
            boolean z3 = this.isCovariant && z;
            NullabilityQualifier select = SignatureEnhancementKt.select(toSet2, nullability3, z3);
            if (select != null) {
                z = isForVarargParameter() && z && select == NullabilityQualifier.NULLABLE;
                if (!z) {
                    nullability = select;
                }
            }
            MutabilityQualifier mutabilityQualifier = (MutabilityQualifier) SignatureEnhancementKt.select(toSet, MutabilityQualifier.MUTABLE, MutabilityQualifier.READ_ONLY, kotlinType.getMutability(), z3);
            if (nullability4 == nullability3) {
                if ((Intrinsics.areEqual(toSet3, toSet2) ^ 1) == null) {
                    javaTypeQualifiers = null;
                    if (kotlinType.isNotNullTypeParameter() == null) {
                        if (arrayList.isEmpty() == null) {
                            for (JavaTypeQualifiers isNotNullTypeParameter : arrayList) {
                                if (isNotNullTypeParameter.isNotNullTypeParameter()) {
                                    kotlinType = true;
                                    break;
                                }
                            }
                        }
                        kotlinType = null;
                        if (kotlinType != null) {
                            kotlinType = null;
                            if (nullability != null && r13 != null) {
                                return SignatureEnhancementKt.createJavaTypeQualifiers(SignatureEnhancementKt.select(toSet3, nullability4, z3), mutabilityQualifier, true, kotlinType);
                            }
                            if (nullability != null) {
                                z2 = false;
                            }
                            return SignatureEnhancementKt.createJavaTypeQualifiers(nullability, mutabilityQualifier, z2, kotlinType);
                        }
                    }
                    kotlinType = true;
                    if (nullability != null) {
                    }
                    if (nullability != null) {
                        z2 = false;
                    }
                    return SignatureEnhancementKt.createJavaTypeQualifiers(nullability, mutabilityQualifier, z2, kotlinType);
                }
            }
            javaTypeQualifiers = true;
            if (kotlinType.isNotNullTypeParameter() == null) {
                if (arrayList.isEmpty() == null) {
                    while (kotlinType.hasNext()) {
                        if (isNotNullTypeParameter.isNotNullTypeParameter()) {
                            kotlinType = true;
                            break;
                        }
                    }
                }
                kotlinType = null;
                if (kotlinType != null) {
                    kotlinType = null;
                    if (nullability != null) {
                    }
                    if (nullability != null) {
                        z2 = false;
                    }
                    return SignatureEnhancementKt.createJavaTypeQualifiers(nullability, mutabilityQualifier, z2, kotlinType);
                }
            }
            kotlinType = true;
            if (nullability != null) {
            }
            if (nullability != null) {
                z2 = false;
            }
            return SignatureEnhancementKt.createJavaTypeQualifiers(nullability, mutabilityQualifier, z2, kotlinType);
        }
    }

    private static final class ValueParameterEnhancementResult extends PartEnhancementResult {
        private final boolean hasDefaultValue;

        public final boolean getHasDefaultValue() {
            return this.hasDefaultValue;
        }

        public ValueParameterEnhancementResult(@NotNull KotlinType kotlinType, boolean z, boolean z2, boolean z3) {
            Intrinsics.checkNotNullParameter(kotlinType, "type");
            super(kotlinType, z2, z3);
            this.hasDefaultValue = z;
        }
    }

    public SignatureEnhancement(@NotNull AnnotationTypeQualifierResolver annotationTypeQualifierResolver, @NotNull Jsr305State jsr305State) {
        Intrinsics.checkNotNullParameter(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        Intrinsics.checkNotNullParameter(jsr305State, "jsr305State");
        this.annotationTypeQualifierResolver = annotationTypeQualifierResolver;
        this.jsr305State = jsr305State;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus extractNullabilityTypeFromArgument(kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor r5) {
        /*
        r4 = this;
        r5 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.firstArgument(r5);
        r0 = r5 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
        r1 = 0;
        if (r0 != 0) goto L_0x000a;
    L_0x0009:
        r5 = r1;
    L_0x000a:
        r5 = (kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue) r5;
        r0 = 2;
        r2 = 0;
        if (r5 == 0) goto L_0x005b;
    L_0x0010:
        r5 = r5.getEnumEntryName();
        r5 = r5.asString();
        r3 = r5.hashCode();
        switch(r3) {
            case 73135176: goto L_0x0049;
            case 74175084: goto L_0x0040;
            case 433141802: goto L_0x0030;
            case 1933739535: goto L_0x0020;
            default: goto L_0x001f;
        };
    L_0x001f:
        goto L_0x0059;
    L_0x0020:
        r3 = "ALWAYS";
        r5 = r5.equals(r3);
        if (r5 == 0) goto L_0x0059;
    L_0x0028:
        r5 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
        r3 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.NOT_NULL;
        r5.<init>(r3, r2, r0, r1);
        goto L_0x005a;
    L_0x0030:
        r3 = "UNKNOWN";
        r5 = r5.equals(r3);
        if (r5 == 0) goto L_0x0059;
    L_0x0038:
        r5 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
        r3 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.FORCE_FLEXIBILITY;
        r5.<init>(r3, r2, r0, r1);
        goto L_0x005a;
    L_0x0040:
        r3 = "NEVER";
        r5 = r5.equals(r3);
        if (r5 == 0) goto L_0x0059;
    L_0x0048:
        goto L_0x0051;
    L_0x0049:
        r3 = "MAYBE";
        r5 = r5.equals(r3);
        if (r5 == 0) goto L_0x0059;
    L_0x0051:
        r5 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
        r3 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.NULLABLE;
        r5.<init>(r3, r2, r0, r1);
        goto L_0x005a;
    L_0x0059:
        r5 = r1;
    L_0x005a:
        return r5;
    L_0x005b:
        r5 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
        r3 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.NOT_NULL;
        r5.<init>(r3, r2, r0, r1);
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement.extractNullabilityTypeFromArgument(kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor):kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus");
    }

    @Nullable
    public final NullabilityQualifierWithMigrationStatus extractNullability(@NotNull AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        NullabilityQualifierWithMigrationStatus extractNullabilityFromKnownAnnotations = extractNullabilityFromKnownAnnotations(annotationDescriptor);
        if (extractNullabilityFromKnownAnnotations != null) {
            return extractNullabilityFromKnownAnnotations;
        }
        AnnotationDescriptor resolveTypeQualifierAnnotation = this.annotationTypeQualifierResolver.resolveTypeQualifierAnnotation(annotationDescriptor);
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = null;
        if (resolveTypeQualifierAnnotation != null) {
            annotationDescriptor = this.annotationTypeQualifierResolver.resolveJsr305AnnotationState(annotationDescriptor);
            if (annotationDescriptor.isIgnore()) {
                return null;
            }
            extractNullabilityFromKnownAnnotations = extractNullabilityFromKnownAnnotations(resolveTypeQualifierAnnotation);
            if (extractNullabilityFromKnownAnnotations != null) {
                nullabilityQualifierWithMigrationStatus = NullabilityQualifierWithMigrationStatus.copy$default(extractNullabilityFromKnownAnnotations, null, annotationDescriptor.isWarning(), 1, null);
            }
        }
        return nullabilityQualifierWithMigrationStatus;
    }

    private final NullabilityQualifierWithMigrationStatus extractNullabilityFromKnownAnnotations(AnnotationDescriptor annotationDescriptor) {
        Object fqName = annotationDescriptor.getFqName();
        if (fqName == null) {
            return null;
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = JvmAnnotationNamesKt.getNULLABLE_ANNOTATIONS().contains(fqName) ? new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, false, 2, null) : JvmAnnotationNamesKt.getNOT_NULL_ANNOTATIONS().contains(fqName) ? new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null) : Intrinsics.areEqual(fqName, JvmAnnotationNamesKt.getJAVAX_NONNULL_ANNOTATION()) ? extractNullabilityTypeFromArgument(annotationDescriptor) : (Intrinsics.areEqual(fqName, JvmAnnotationNamesKt.getCOMPATQUAL_NULLABLE_ANNOTATION()) && this.jsr305State.getEnableCompatqualCheckerFrameworkAnnotations()) ? new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, false, 2, null) : (Intrinsics.areEqual(fqName, JvmAnnotationNamesKt.getCOMPATQUAL_NONNULL_ANNOTATION()) && this.jsr305State.getEnableCompatqualCheckerFrameworkAnnotations()) ? new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, false, 2, null) : Intrinsics.areEqual(fqName, JvmAnnotationNamesKt.getANDROIDX_RECENTLY_NON_NULL_ANNOTATION()) ? new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, true) : Intrinsics.areEqual(fqName, JvmAnnotationNamesKt.getANDROIDX_RECENTLY_NULLABLE_ANNOTATION()) ? new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, true) : null;
        if (nullabilityQualifierWithMigrationStatus != null) {
            return (nullabilityQualifierWithMigrationStatus.isForWarningOnly() || !(annotationDescriptor instanceof PossiblyExternalAnnotationDescriptor) || ((PossiblyExternalAnnotationDescriptor) annotationDescriptor).isIdeExternalAnnotation() == null) ? nullabilityQualifierWithMigrationStatus : NullabilityQualifierWithMigrationStatus.copy$default(nullabilityQualifierWithMigrationStatus, null, true, 1, null);
        } else {
            return null;
        }
    }

    private final <D extends CallableMemberDescriptor> D enhanceSignature(D d, LazyJavaResolverContext lazyJavaResolverContext) {
        SignatureEnhancement signatureEnhancement = this;
        D d2 = d;
        if (!(d2 instanceof JavaCallableMemberDescriptor)) {
            return d2;
        }
        Annotated annotated;
        TypeEnhancementInfo typeEnhancementInfo;
        PartEnhancementResult enhance$default;
        JavaMethodDescriptor javaMethodDescriptor;
        boolean z;
        SignatureBuildingComponents signatureBuildingComponents;
        DeclarationDescriptor containingDeclaration;
        String signature;
        PredefinedFunctionEnhancementInfo predefinedFunctionEnhancementInfo;
        Object obj;
        StringBuilder stringBuilder;
        Iterable<ValueParameterDescriptor> valueParameters;
        Iterable<ValueParameterEnhancementResult> arrayList;
        SignatureParts partsForValueParameter;
        List parametersInfo;
        TypeEnhancementInfo typeEnhancementInfo2;
        PartEnhancementResult enhance;
        String str;
        KotlinType type;
        boolean hasDefaultValueInAnnotation;
        boolean z2;
        PropertyDescriptor propertyDescriptor;
        QualifierApplicabilityType qualifierApplicabilityType;
        PartEnhancementResult enhance2;
        Object obj2;
        Pair to;
        KotlinType type2;
        Object arrayList2;
        D enhance3;
        JavaCallableMemberDescriptor javaCallableMemberDescriptor = (JavaCallableMemberDescriptor) d2;
        if (javaCallableMemberDescriptor.getKind() == CallableMemberDescriptor$Kind.FAKE_OVERRIDE) {
            CallableMemberDescriptor original = javaCallableMemberDescriptor.getOriginal();
            Intrinsics.checkNotNullExpressionValue(original, "original");
            if (original.getOverriddenDescriptors().size() == 1) {
                return d2;
            }
        }
        LazyJavaResolverContext copyWithNewDefaultTypeQualifiers = ContextKt.copyWithNewDefaultTypeQualifiers(lazyJavaResolverContext, d.getAnnotations());
        if (d2 instanceof JavaPropertyDescriptor) {
            JavaPropertyDescriptor javaPropertyDescriptor = (JavaPropertyDescriptor) d2;
            PropertyAccessorDescriptorImpl getter = javaPropertyDescriptor.getGetter();
            if (!(getter == null || getter.isDefault())) {
                PropertyGetterDescriptorImpl getter2 = javaPropertyDescriptor.getGetter();
                Intrinsics.checkNotNull(getter2);
                Intrinsics.checkNotNullExpressionValue(getter2, "getter!!");
                annotated = getter2;
                typeEnhancementInfo = null;
                if (javaCallableMemberDescriptor.getExtensionReceiverParameter() == null) {
                    FunctionDescriptor functionDescriptor = (FunctionDescriptor) (annotated instanceof FunctionDescriptor ? null : annotated);
                    enhance$default = SignatureParts.enhance$default(partsForValueParameter(d2, functionDescriptor == null ? (ValueParameterDescriptor) functionDescriptor.getUserData(JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER) : null, copyWithNewDefaultTypeQualifiers, SignatureEnhancement$enhanceSignature$receiverTypeEnhancement$1.INSTANCE), null, 1, null);
                } else {
                    enhance$default = null;
                }
                javaMethodDescriptor = (JavaMethodDescriptor) (d2 instanceof JavaMethodDescriptor ? null : d2);
                z = false;
                if (javaMethodDescriptor != null) {
                    signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
                    containingDeclaration = javaMethodDescriptor.getContainingDeclaration();
                    if (containingDeclaration == null) {
                        signature = signatureBuildingComponents.signature((ClassDescriptor) containingDeclaration, MethodSignatureMappingKt.computeJvmDescriptor$default(javaMethodDescriptor, false, false, 3, null));
                        if (signature != null) {
                            predefinedFunctionEnhancementInfo = (PredefinedFunctionEnhancementInfo) PredefinedEnhancementInfoKt.getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE().get(signature);
                            if (predefinedFunctionEnhancementInfo != null) {
                                obj = predefinedFunctionEnhancementInfo.getParametersInfo().size() != javaCallableMemberDescriptor.getValueParameters().size() ? 1 : null;
                                if (_Assertions.ENABLED) {
                                    if (obj == null) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append("Predefined enhancement info for ");
                                        stringBuilder.append(d2);
                                        stringBuilder.append(" has ");
                                        stringBuilder.append(predefinedFunctionEnhancementInfo.getParametersInfo().size());
                                        stringBuilder.append(", but ");
                                        stringBuilder.append(javaCallableMemberDescriptor.getValueParameters().size());
                                        stringBuilder.append(" expected");
                                        throw new AssertionError(stringBuilder.toString());
                                    }
                                }
                            }
                            valueParameters = annotated.getValueParameters();
                            Intrinsics.checkNotNullExpressionValue(valueParameters, "annotationOwnerForMember.valueParameters");
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(valueParameters, 10));
                            for (ValueParameterDescriptor valueParameterDescriptor : valueParameters) {
                                partsForValueParameter = partsForValueParameter(d2, valueParameterDescriptor, copyWithNewDefaultTypeQualifiers, new SignatureEnhancement$enhanceSignature$valueParameterEnhancements$1$enhancementResult$1(valueParameterDescriptor));
                                if (predefinedFunctionEnhancementInfo != null) {
                                    parametersInfo = predefinedFunctionEnhancementInfo.getParametersInfo();
                                    if (parametersInfo != null) {
                                        typeEnhancementInfo2 = (TypeEnhancementInfo) CollectionsKt___CollectionsKt.getOrNull(parametersInfo, valueParameterDescriptor.getIndex());
                                        enhance = partsForValueParameter.enhance(typeEnhancementInfo2);
                                        str = "p";
                                        if (enhance.getWereChanges()) {
                                            Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, str);
                                            type = valueParameterDescriptor.getType();
                                            Intrinsics.checkNotNullExpressionValue(type, "p.type");
                                        } else {
                                            type = enhance.getType();
                                        }
                                        Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, str);
                                        hasDefaultValueInAnnotation = hasDefaultValueInAnnotation(valueParameterDescriptor, type);
                                        if (!enhance.getWereChanges()) {
                                            if (hasDefaultValueInAnnotation == valueParameterDescriptor.declaresDefaultValue()) {
                                                z2 = false;
                                                arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                                                typeEnhancementInfo = null;
                                            }
                                        }
                                        z2 = true;
                                        arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                                        typeEnhancementInfo = null;
                                    }
                                }
                                typeEnhancementInfo2 = typeEnhancementInfo;
                                enhance = partsForValueParameter.enhance(typeEnhancementInfo2);
                                str = "p";
                                if (enhance.getWereChanges()) {
                                    Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, str);
                                    type = valueParameterDescriptor.getType();
                                    Intrinsics.checkNotNullExpressionValue(type, "p.type");
                                } else {
                                    type = enhance.getType();
                                }
                                Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, str);
                                hasDefaultValueInAnnotation = hasDefaultValueInAnnotation(valueParameterDescriptor, type);
                                if (enhance.getWereChanges()) {
                                    if (hasDefaultValueInAnnotation == valueParameterDescriptor.declaresDefaultValue()) {
                                        z2 = false;
                                        arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                                        typeEnhancementInfo = null;
                                    }
                                }
                                z2 = true;
                                arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                                typeEnhancementInfo = null;
                            }
                            propertyDescriptor = (PropertyDescriptor) (d2 instanceof PropertyDescriptor ? null : d2);
                            if (propertyDescriptor == null && JavaDescriptorUtilKt.isJavaField(propertyDescriptor)) {
                                qualifierApplicabilityType = QualifierApplicabilityType.FIELD;
                            } else {
                                qualifierApplicabilityType = QualifierApplicabilityType.METHOD_RETURN_TYPE;
                            }
                            enhance2 = parts(d, annotated, true, copyWithNewDefaultTypeQualifiers, qualifierApplicabilityType, SignatureEnhancement$enhanceSignature$returnTypeEnhancement$1.INSTANCE).enhance(predefinedFunctionEnhancementInfo == null ? predefinedFunctionEnhancementInfo.getReturnTypeInfo() : null);
                            if ((enhance$default == null || !enhance$default.getContainsFunctionN()) && !enhance2.getContainsFunctionN()) {
                                if (!arrayList.isEmpty()) {
                                    for (ValueParameterEnhancementResult containsFunctionN : arrayList) {
                                        if (containsFunctionN.getContainsFunctionN()) {
                                            obj2 = 1;
                                            break;
                                        }
                                    }
                                }
                                obj2 = null;
                                if (obj2 != null) {
                                    obj2 = null;
                                    if ((enhance$default == null || !enhance$default.getWereChanges()) && !enhance2.getWereChanges()) {
                                        if (!arrayList.isEmpty()) {
                                            for (ValueParameterEnhancementResult wereChanges : arrayList) {
                                                if (wereChanges.getWereChanges()) {
                                                    z = true;
                                                    break;
                                                }
                                            }
                                        }
                                        if (!z) {
                                            if (obj2 == null) {
                                                return d2;
                                            }
                                        }
                                    }
                                    to = obj2 == null ? TuplesKt.to(DeprecationKt.getDEPRECATED_FUNCTION_KEY(), new DeprecationCausedByFunctionN(d2)) : null;
                                    if (enhance$default == null) {
                                        type2 = enhance$default.getType();
                                    } else {
                                        type2 = null;
                                    }
                                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                    for (ValueParameterEnhancementResult valueParameterEnhancementResult : arrayList) {
                                        arrayList2.add(new ValueParameterData(valueParameterEnhancementResult.getType(), valueParameterEnhancementResult.getHasDefaultValue()));
                                    }
                                    enhance3 = javaCallableMemberDescriptor.enhance(type2, arrayList2, enhance2.getType(), to);
                                    if (enhance3 == null) {
                                        return enhance3;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type D");
                                }
                            }
                            obj2 = 1;
                            if (!arrayList.isEmpty()) {
                                while (r2.hasNext()) {
                                    if (wereChanges.getWereChanges()) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                            if (z) {
                                if (obj2 == null) {
                                    return d2;
                                }
                            }
                            if (obj2 == null) {
                            }
                            if (enhance$default == null) {
                                type2 = null;
                            } else {
                                type2 = enhance$default.getType();
                            }
                            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            for (ValueParameterEnhancementResult valueParameterEnhancementResult2 : arrayList) {
                                arrayList2.add(new ValueParameterData(valueParameterEnhancementResult2.getType(), valueParameterEnhancementResult2.getHasDefaultValue()));
                            }
                            enhance3 = javaCallableMemberDescriptor.enhance(type2, arrayList2, enhance2.getType(), to);
                            if (enhance3 == null) {
                                return enhance3;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type D");
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                }
                predefinedFunctionEnhancementInfo = null;
                if (predefinedFunctionEnhancementInfo != null) {
                    if (predefinedFunctionEnhancementInfo.getParametersInfo().size() != javaCallableMemberDescriptor.getValueParameters().size()) {
                    }
                    if (_Assertions.ENABLED) {
                        if (obj == null) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Predefined enhancement info for ");
                            stringBuilder.append(d2);
                            stringBuilder.append(" has ");
                            stringBuilder.append(predefinedFunctionEnhancementInfo.getParametersInfo().size());
                            stringBuilder.append(", but ");
                            stringBuilder.append(javaCallableMemberDescriptor.getValueParameters().size());
                            stringBuilder.append(" expected");
                            throw new AssertionError(stringBuilder.toString());
                        }
                    }
                }
                valueParameters = annotated.getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters, "annotationOwnerForMember.valueParameters");
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(valueParameters, 10));
                for (ValueParameterDescriptor valueParameterDescriptor2 : valueParameters) {
                    partsForValueParameter = partsForValueParameter(d2, valueParameterDescriptor2, copyWithNewDefaultTypeQualifiers, new SignatureEnhancement$enhanceSignature$valueParameterEnhancements$1$enhancementResult$1(valueParameterDescriptor2));
                    if (predefinedFunctionEnhancementInfo != null) {
                        parametersInfo = predefinedFunctionEnhancementInfo.getParametersInfo();
                        if (parametersInfo != null) {
                            typeEnhancementInfo2 = (TypeEnhancementInfo) CollectionsKt___CollectionsKt.getOrNull(parametersInfo, valueParameterDescriptor2.getIndex());
                            enhance = partsForValueParameter.enhance(typeEnhancementInfo2);
                            str = "p";
                            if (enhance.getWereChanges()) {
                                type = enhance.getType();
                            } else {
                                Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor2, str);
                                type = valueParameterDescriptor2.getType();
                                Intrinsics.checkNotNullExpressionValue(type, "p.type");
                            }
                            Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor2, str);
                            hasDefaultValueInAnnotation = hasDefaultValueInAnnotation(valueParameterDescriptor2, type);
                            if (enhance.getWereChanges()) {
                                if (hasDefaultValueInAnnotation == valueParameterDescriptor2.declaresDefaultValue()) {
                                    z2 = false;
                                    arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                                    typeEnhancementInfo = null;
                                }
                            }
                            z2 = true;
                            arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                            typeEnhancementInfo = null;
                        }
                    }
                    typeEnhancementInfo2 = typeEnhancementInfo;
                    enhance = partsForValueParameter.enhance(typeEnhancementInfo2);
                    str = "p";
                    if (enhance.getWereChanges()) {
                        Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor2, str);
                        type = valueParameterDescriptor2.getType();
                        Intrinsics.checkNotNullExpressionValue(type, "p.type");
                    } else {
                        type = enhance.getType();
                    }
                    Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor2, str);
                    hasDefaultValueInAnnotation = hasDefaultValueInAnnotation(valueParameterDescriptor2, type);
                    if (enhance.getWereChanges()) {
                        if (hasDefaultValueInAnnotation == valueParameterDescriptor2.declaresDefaultValue()) {
                            z2 = false;
                            arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                            typeEnhancementInfo = null;
                        }
                    }
                    z2 = true;
                    arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                    typeEnhancementInfo = null;
                }
                if (d2 instanceof PropertyDescriptor) {
                }
                propertyDescriptor = (PropertyDescriptor) (d2 instanceof PropertyDescriptor ? null : d2);
                if (propertyDescriptor == null) {
                }
                qualifierApplicabilityType = QualifierApplicabilityType.METHOD_RETURN_TYPE;
                if (predefinedFunctionEnhancementInfo == null) {
                }
                enhance2 = parts(d, annotated, true, copyWithNewDefaultTypeQualifiers, qualifierApplicabilityType, SignatureEnhancement$enhanceSignature$returnTypeEnhancement$1.INSTANCE).enhance(predefinedFunctionEnhancementInfo == null ? predefinedFunctionEnhancementInfo.getReturnTypeInfo() : null);
                if (arrayList.isEmpty()) {
                    while (r1.hasNext()) {
                        if (containsFunctionN.getContainsFunctionN()) {
                            obj2 = 1;
                            break;
                        }
                    }
                }
                obj2 = null;
                if (obj2 != null) {
                    obj2 = null;
                    if (!arrayList.isEmpty()) {
                        while (r2.hasNext()) {
                            if (wereChanges.getWereChanges()) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (z) {
                        if (obj2 == null) {
                            return d2;
                        }
                    }
                    if (obj2 == null) {
                    }
                    if (enhance$default == null) {
                        type2 = enhance$default.getType();
                    } else {
                        type2 = null;
                    }
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    for (ValueParameterEnhancementResult valueParameterEnhancementResult22 : arrayList) {
                        arrayList2.add(new ValueParameterData(valueParameterEnhancementResult22.getType(), valueParameterEnhancementResult22.getHasDefaultValue()));
                    }
                    enhance3 = javaCallableMemberDescriptor.enhance(type2, arrayList2, enhance2.getType(), to);
                    if (enhance3 == null) {
                        return enhance3;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type D");
                }
                obj2 = 1;
                if (!arrayList.isEmpty()) {
                    while (r2.hasNext()) {
                        if (wereChanges.getWereChanges()) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    if (obj2 == null) {
                        return d2;
                    }
                }
                if (obj2 == null) {
                }
                if (enhance$default == null) {
                    type2 = null;
                } else {
                    type2 = enhance$default.getType();
                }
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                for (ValueParameterEnhancementResult valueParameterEnhancementResult222 : arrayList) {
                    arrayList2.add(new ValueParameterData(valueParameterEnhancementResult222.getType(), valueParameterEnhancementResult222.getHasDefaultValue()));
                }
                enhance3 = javaCallableMemberDescriptor.enhance(type2, arrayList2, enhance2.getType(), to);
                if (enhance3 == null) {
                    return enhance3;
                }
                throw new NullPointerException("null cannot be cast to non-null type D");
            }
        }
        annotated = d2;
        typeEnhancementInfo = null;
        if (javaCallableMemberDescriptor.getExtensionReceiverParameter() == null) {
            enhance$default = null;
        } else {
            if (annotated instanceof FunctionDescriptor) {
            }
            FunctionDescriptor functionDescriptor2 = (FunctionDescriptor) (annotated instanceof FunctionDescriptor ? null : annotated);
            if (functionDescriptor2 == null) {
            }
            enhance$default = SignatureParts.enhance$default(partsForValueParameter(d2, functionDescriptor2 == null ? (ValueParameterDescriptor) functionDescriptor2.getUserData(JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER) : null, copyWithNewDefaultTypeQualifiers, SignatureEnhancement$enhanceSignature$receiverTypeEnhancement$1.INSTANCE), null, 1, null);
        }
        if (d2 instanceof JavaMethodDescriptor) {
        }
        javaMethodDescriptor = (JavaMethodDescriptor) (d2 instanceof JavaMethodDescriptor ? null : d2);
        z = false;
        if (javaMethodDescriptor != null) {
            signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
            containingDeclaration = javaMethodDescriptor.getContainingDeclaration();
            if (containingDeclaration == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            }
            signature = signatureBuildingComponents.signature((ClassDescriptor) containingDeclaration, MethodSignatureMappingKt.computeJvmDescriptor$default(javaMethodDescriptor, false, false, 3, null));
            if (signature != null) {
                predefinedFunctionEnhancementInfo = (PredefinedFunctionEnhancementInfo) PredefinedEnhancementInfoKt.getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE().get(signature);
                if (predefinedFunctionEnhancementInfo != null) {
                    if (predefinedFunctionEnhancementInfo.getParametersInfo().size() != javaCallableMemberDescriptor.getValueParameters().size()) {
                    }
                    if (_Assertions.ENABLED) {
                        if (obj == null) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Predefined enhancement info for ");
                            stringBuilder.append(d2);
                            stringBuilder.append(" has ");
                            stringBuilder.append(predefinedFunctionEnhancementInfo.getParametersInfo().size());
                            stringBuilder.append(", but ");
                            stringBuilder.append(javaCallableMemberDescriptor.getValueParameters().size());
                            stringBuilder.append(" expected");
                            throw new AssertionError(stringBuilder.toString());
                        }
                    }
                }
                valueParameters = annotated.getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters, "annotationOwnerForMember.valueParameters");
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(valueParameters, 10));
                for (ValueParameterDescriptor valueParameterDescriptor22 : valueParameters) {
                    partsForValueParameter = partsForValueParameter(d2, valueParameterDescriptor22, copyWithNewDefaultTypeQualifiers, new SignatureEnhancement$enhanceSignature$valueParameterEnhancements$1$enhancementResult$1(valueParameterDescriptor22));
                    if (predefinedFunctionEnhancementInfo != null) {
                        parametersInfo = predefinedFunctionEnhancementInfo.getParametersInfo();
                        if (parametersInfo != null) {
                            typeEnhancementInfo2 = (TypeEnhancementInfo) CollectionsKt___CollectionsKt.getOrNull(parametersInfo, valueParameterDescriptor22.getIndex());
                            enhance = partsForValueParameter.enhance(typeEnhancementInfo2);
                            str = "p";
                            if (enhance.getWereChanges()) {
                                type = enhance.getType();
                            } else {
                                Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor22, str);
                                type = valueParameterDescriptor22.getType();
                                Intrinsics.checkNotNullExpressionValue(type, "p.type");
                            }
                            Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor22, str);
                            hasDefaultValueInAnnotation = hasDefaultValueInAnnotation(valueParameterDescriptor22, type);
                            if (enhance.getWereChanges()) {
                                if (hasDefaultValueInAnnotation == valueParameterDescriptor22.declaresDefaultValue()) {
                                    z2 = false;
                                    arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                                    typeEnhancementInfo = null;
                                }
                            }
                            z2 = true;
                            arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                            typeEnhancementInfo = null;
                        }
                    }
                    typeEnhancementInfo2 = typeEnhancementInfo;
                    enhance = partsForValueParameter.enhance(typeEnhancementInfo2);
                    str = "p";
                    if (enhance.getWereChanges()) {
                        Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor22, str);
                        type = valueParameterDescriptor22.getType();
                        Intrinsics.checkNotNullExpressionValue(type, "p.type");
                    } else {
                        type = enhance.getType();
                    }
                    Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor22, str);
                    hasDefaultValueInAnnotation = hasDefaultValueInAnnotation(valueParameterDescriptor22, type);
                    if (enhance.getWereChanges()) {
                        if (hasDefaultValueInAnnotation == valueParameterDescriptor22.declaresDefaultValue()) {
                            z2 = false;
                            arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                            typeEnhancementInfo = null;
                        }
                    }
                    z2 = true;
                    arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                    typeEnhancementInfo = null;
                }
                if (d2 instanceof PropertyDescriptor) {
                }
                propertyDescriptor = (PropertyDescriptor) (d2 instanceof PropertyDescriptor ? null : d2);
                if (propertyDescriptor == null) {
                }
                qualifierApplicabilityType = QualifierApplicabilityType.METHOD_RETURN_TYPE;
                if (predefinedFunctionEnhancementInfo == null) {
                }
                enhance2 = parts(d, annotated, true, copyWithNewDefaultTypeQualifiers, qualifierApplicabilityType, SignatureEnhancement$enhanceSignature$returnTypeEnhancement$1.INSTANCE).enhance(predefinedFunctionEnhancementInfo == null ? predefinedFunctionEnhancementInfo.getReturnTypeInfo() : null);
                if (arrayList.isEmpty()) {
                    while (r1.hasNext()) {
                        if (containsFunctionN.getContainsFunctionN()) {
                            obj2 = 1;
                            break;
                        }
                    }
                }
                obj2 = null;
                if (obj2 != null) {
                    obj2 = 1;
                    if (!arrayList.isEmpty()) {
                        while (r2.hasNext()) {
                            if (wereChanges.getWereChanges()) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (z) {
                        if (obj2 == null) {
                            return d2;
                        }
                    }
                    if (obj2 == null) {
                    }
                    if (enhance$default == null) {
                        type2 = enhance$default.getType();
                    } else {
                        type2 = null;
                    }
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    for (ValueParameterEnhancementResult valueParameterEnhancementResult2222 : arrayList) {
                        arrayList2.add(new ValueParameterData(valueParameterEnhancementResult2222.getType(), valueParameterEnhancementResult2222.getHasDefaultValue()));
                    }
                    enhance3 = javaCallableMemberDescriptor.enhance(type2, arrayList2, enhance2.getType(), to);
                    if (enhance3 == null) {
                        return enhance3;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type D");
                }
                obj2 = null;
                if (!arrayList.isEmpty()) {
                    while (r2.hasNext()) {
                        if (wereChanges.getWereChanges()) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    if (obj2 == null) {
                        return d2;
                    }
                }
                if (obj2 == null) {
                }
                if (enhance$default == null) {
                    type2 = null;
                } else {
                    type2 = enhance$default.getType();
                }
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                for (ValueParameterEnhancementResult valueParameterEnhancementResult22222 : arrayList) {
                    arrayList2.add(new ValueParameterData(valueParameterEnhancementResult22222.getType(), valueParameterEnhancementResult22222.getHasDefaultValue()));
                }
                enhance3 = javaCallableMemberDescriptor.enhance(type2, arrayList2, enhance2.getType(), to);
                if (enhance3 == null) {
                    return enhance3;
                }
                throw new NullPointerException("null cannot be cast to non-null type D");
            }
        }
        predefinedFunctionEnhancementInfo = null;
        if (predefinedFunctionEnhancementInfo != null) {
            if (predefinedFunctionEnhancementInfo.getParametersInfo().size() != javaCallableMemberDescriptor.getValueParameters().size()) {
            }
            if (_Assertions.ENABLED) {
                if (obj == null) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Predefined enhancement info for ");
                    stringBuilder.append(d2);
                    stringBuilder.append(" has ");
                    stringBuilder.append(predefinedFunctionEnhancementInfo.getParametersInfo().size());
                    stringBuilder.append(", but ");
                    stringBuilder.append(javaCallableMemberDescriptor.getValueParameters().size());
                    stringBuilder.append(" expected");
                    throw new AssertionError(stringBuilder.toString());
                }
            }
        }
        valueParameters = annotated.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "annotationOwnerForMember.valueParameters");
        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(valueParameters, 10));
        for (ValueParameterDescriptor valueParameterDescriptor222 : valueParameters) {
            partsForValueParameter = partsForValueParameter(d2, valueParameterDescriptor222, copyWithNewDefaultTypeQualifiers, new SignatureEnhancement$enhanceSignature$valueParameterEnhancements$1$enhancementResult$1(valueParameterDescriptor222));
            if (predefinedFunctionEnhancementInfo != null) {
                parametersInfo = predefinedFunctionEnhancementInfo.getParametersInfo();
                if (parametersInfo != null) {
                    typeEnhancementInfo2 = (TypeEnhancementInfo) CollectionsKt___CollectionsKt.getOrNull(parametersInfo, valueParameterDescriptor222.getIndex());
                    enhance = partsForValueParameter.enhance(typeEnhancementInfo2);
                    str = "p";
                    if (enhance.getWereChanges()) {
                        type = enhance.getType();
                    } else {
                        Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor222, str);
                        type = valueParameterDescriptor222.getType();
                        Intrinsics.checkNotNullExpressionValue(type, "p.type");
                    }
                    Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor222, str);
                    hasDefaultValueInAnnotation = hasDefaultValueInAnnotation(valueParameterDescriptor222, type);
                    if (enhance.getWereChanges()) {
                        if (hasDefaultValueInAnnotation == valueParameterDescriptor222.declaresDefaultValue()) {
                            z2 = false;
                            arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                            typeEnhancementInfo = null;
                        }
                    }
                    z2 = true;
                    arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                    typeEnhancementInfo = null;
                }
            }
            typeEnhancementInfo2 = typeEnhancementInfo;
            enhance = partsForValueParameter.enhance(typeEnhancementInfo2);
            str = "p";
            if (enhance.getWereChanges()) {
                Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor222, str);
                type = valueParameterDescriptor222.getType();
                Intrinsics.checkNotNullExpressionValue(type, "p.type");
            } else {
                type = enhance.getType();
            }
            Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor222, str);
            hasDefaultValueInAnnotation = hasDefaultValueInAnnotation(valueParameterDescriptor222, type);
            if (enhance.getWereChanges()) {
                if (hasDefaultValueInAnnotation == valueParameterDescriptor222.declaresDefaultValue()) {
                    z2 = false;
                    arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
                    typeEnhancementInfo = null;
                }
            }
            z2 = true;
            arrayList.add(new ValueParameterEnhancementResult(enhance.getType(), hasDefaultValueInAnnotation, z2, enhance.getContainsFunctionN()));
            typeEnhancementInfo = null;
        }
        if (d2 instanceof PropertyDescriptor) {
        }
        propertyDescriptor = (PropertyDescriptor) (d2 instanceof PropertyDescriptor ? null : d2);
        if (propertyDescriptor == null) {
        }
        qualifierApplicabilityType = QualifierApplicabilityType.METHOD_RETURN_TYPE;
        if (predefinedFunctionEnhancementInfo == null) {
        }
        enhance2 = parts(d, annotated, true, copyWithNewDefaultTypeQualifiers, qualifierApplicabilityType, SignatureEnhancement$enhanceSignature$returnTypeEnhancement$1.INSTANCE).enhance(predefinedFunctionEnhancementInfo == null ? predefinedFunctionEnhancementInfo.getReturnTypeInfo() : null);
        if (arrayList.isEmpty()) {
            while (r1.hasNext()) {
                if (containsFunctionN.getContainsFunctionN()) {
                    obj2 = 1;
                    break;
                }
            }
        }
        obj2 = null;
        if (obj2 != null) {
            obj2 = null;
            if (!arrayList.isEmpty()) {
                while (r2.hasNext()) {
                    if (wereChanges.getWereChanges()) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                if (obj2 == null) {
                    return d2;
                }
            }
            if (obj2 == null) {
            }
            if (enhance$default == null) {
                type2 = enhance$default.getType();
            } else {
                type2 = null;
            }
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            for (ValueParameterEnhancementResult valueParameterEnhancementResult222222 : arrayList) {
                arrayList2.add(new ValueParameterData(valueParameterEnhancementResult222222.getType(), valueParameterEnhancementResult222222.getHasDefaultValue()));
            }
            enhance3 = javaCallableMemberDescriptor.enhance(type2, arrayList2, enhance2.getType(), to);
            if (enhance3 == null) {
                return enhance3;
            }
            throw new NullPointerException("null cannot be cast to non-null type D");
        }
        obj2 = 1;
        if (!arrayList.isEmpty()) {
            while (r2.hasNext()) {
                if (wereChanges.getWereChanges()) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            if (obj2 == null) {
                return d2;
            }
        }
        if (obj2 == null) {
        }
        if (enhance$default == null) {
            type2 = null;
        } else {
            type2 = enhance$default.getType();
        }
        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        for (ValueParameterEnhancementResult valueParameterEnhancementResult2222222 : arrayList) {
            arrayList2.add(new ValueParameterData(valueParameterEnhancementResult2222222.getType(), valueParameterEnhancementResult2222222.getHasDefaultValue()));
        }
        enhance3 = javaCallableMemberDescriptor.enhance(type2, arrayList2, enhance2.getType(), to);
        if (enhance3 == null) {
            return enhance3;
        }
        throw new NullPointerException("null cannot be cast to non-null type D");
    }

    private final boolean hasDefaultValueInAnnotation(ValueParameterDescriptor valueParameterDescriptor, KotlinType kotlinType) {
        Object defaultValueFromAnnotation = UtilKt.getDefaultValueFromAnnotation(valueParameterDescriptor);
        if (defaultValueFromAnnotation instanceof StringDefaultValue) {
            kotlinType = UtilsKt.lexicalCastFrom(kotlinType, ((StringDefaultValue) defaultValueFromAnnotation).getValue()) != null ? true : null;
        } else if (Intrinsics.areEqual(defaultValueFromAnnotation, NullDefaultValue.INSTANCE)) {
            kotlinType = TypeUtils.acceptsNullable(kotlinType);
        } else if (defaultValueFromAnnotation == null) {
            kotlinType = valueParameterDescriptor.declaresDefaultValue();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (kotlinType == null || valueParameterDescriptor.getOverriddenDescriptors().isEmpty() == null) {
            return false;
        }
        return true;
    }

    private final SignatureParts partsForValueParameter(CallableMemberDescriptor callableMemberDescriptor, ValueParameterDescriptor valueParameterDescriptor, LazyJavaResolverContext lazyJavaResolverContext, Function1<? super CallableMemberDescriptor, ? extends KotlinType> function1) {
        LazyJavaResolverContext lazyJavaResolverContext2;
        if (valueParameterDescriptor != null) {
            LazyJavaResolverContext copyWithNewDefaultTypeQualifiers = ContextKt.copyWithNewDefaultTypeQualifiers(lazyJavaResolverContext, valueParameterDescriptor.getAnnotations());
            if (copyWithNewDefaultTypeQualifiers != null) {
                lazyJavaResolverContext2 = copyWithNewDefaultTypeQualifiers;
                return parts(callableMemberDescriptor, valueParameterDescriptor, false, lazyJavaResolverContext2, QualifierApplicabilityType.VALUE_PARAMETER, function1);
            }
        }
        lazyJavaResolverContext2 = lazyJavaResolverContext;
        return parts(callableMemberDescriptor, valueParameterDescriptor, false, lazyJavaResolverContext2, QualifierApplicabilityType.VALUE_PARAMETER, function1);
    }

    private final SignatureParts parts(CallableMemberDescriptor callableMemberDescriptor, Annotated annotated, boolean z, LazyJavaResolverContext lazyJavaResolverContext, QualifierApplicabilityType qualifierApplicabilityType, Function1<? super CallableMemberDescriptor, ? extends KotlinType> function1) {
        KotlinType kotlinType = (KotlinType) function1.invoke(callableMemberDescriptor);
        Iterable<CallableMemberDescriptor> overriddenDescriptors = callableMemberDescriptor.getOverriddenDescriptors();
        Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "this.overriddenDescriptors");
        Collection arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(overriddenDescriptors, 10));
        for (CallableMemberDescriptor callableMemberDescriptor2 : overriddenDescriptors) {
            Intrinsics.checkNotNullExpressionValue(callableMemberDescriptor2, "it");
            arrayList.add((KotlinType) function1.invoke(callableMemberDescriptor2));
        }
        return new SignatureParts(this, annotated, kotlinType, arrayList, z, ContextKt.copyWithNewDefaultTypeQualifiers(lazyJavaResolverContext, ((KotlinType) function1.invoke(callableMemberDescriptor)).getAnnotations()), qualifierApplicabilityType);
    }

    @NotNull
    public final <D extends CallableMemberDescriptor> Collection<D> enhanceSignatures(@NotNull LazyJavaResolverContext lazyJavaResolverContext, @NotNull Collection<? extends D> collection) {
        Intrinsics.checkNotNullParameter(lazyJavaResolverContext, "c");
        Intrinsics.checkNotNullParameter(collection, "platformSignatures");
        Collection<D> arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
        collection = collection.iterator();
        while (collection.hasNext()) {
            arrayList.add(enhanceSignature((CallableMemberDescriptor) collection.next(), lazyJavaResolverContext));
        }
        return arrayList;
    }
}
