package kotlin.reflect.jvm.internal.impl.load.kotlin;

import com.seven.movie.common.utils.IOUtils;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap.PlatformMutabilityMapping;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Named;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TypeSignatureMappingKt {
    private static final <T> T boxTypeIfNeeded(JvmTypeFactory<T> jvmTypeFactory, T t, boolean z) {
        return z ? jvmTypeFactory.boxType(t) : t;
    }

    public static /* synthetic */ Object mapType$default(KotlinType kotlinType, JvmTypeFactory jvmTypeFactory, TypeMappingMode typeMappingMode, TypeMappingConfiguration typeMappingConfiguration, JvmDescriptorTypeWriter jvmDescriptorTypeWriter, Function3 function3, int i, Object obj) {
        if ((i & 32) != 0) {
            function3 = FunctionsKt.getDO_NOTHING_3();
        }
        return mapType(kotlinType, jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
    }

    @NotNull
    public static final <T> T mapType(@NotNull KotlinType kotlinType, @NotNull JvmTypeFactory<T> jvmTypeFactory, @NotNull TypeMappingMode typeMappingMode, @NotNull TypeMappingConfiguration<? extends T> typeMappingConfiguration, @Nullable JvmDescriptorTypeWriter<T> jvmDescriptorTypeWriter, @NotNull Function3<? super KotlinType, ? super T, ? super TypeMappingMode, Unit> function3) {
        Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
        Intrinsics.checkNotNullParameter(jvmTypeFactory, "factory");
        Intrinsics.checkNotNullParameter(typeMappingMode, "mode");
        Intrinsics.checkNotNullParameter(typeMappingConfiguration, "typeMappingConfiguration");
        Intrinsics.checkNotNullParameter(function3, "writeGenericType");
        KotlinType preprocessType = typeMappingConfiguration.preprocessType(kotlinType);
        if (preprocessType != null) {
            return mapType(preprocessType, jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
        }
        if (FunctionTypesKt.isSuspendFunctionType(kotlinType)) {
            return mapType(SuspendFunctionTypesKt.transformSuspendFunctionToRuntimeFunctionType(kotlinType, typeMappingConfiguration.releaseCoroutines()), jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
        }
        Object mapBuiltInType = mapBuiltInType(SimpleClassicTypeSystemContext.INSTANCE, kotlinType, jvmTypeFactory, typeMappingMode);
        if (mapBuiltInType != null) {
            jvmTypeFactory = boxTypeIfNeeded(jvmTypeFactory, mapBuiltInType, typeMappingMode.getNeedPrimitiveBoxing());
            function3.invoke(kotlinType, jvmTypeFactory, typeMappingMode);
            return jvmTypeFactory;
        }
        TypeConstructor constructor = kotlinType.getConstructor();
        if (constructor instanceof IntersectionTypeConstructor) {
            IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) constructor;
            kotlinType = intersectionTypeConstructor.getAlternativeType();
            if (kotlinType == null) {
                kotlinType = typeMappingConfiguration.commonSupertype(intersectionTypeConstructor.getSupertypes());
            }
            return mapType(TypeUtilsKt.replaceArgumentsWithStarProjections(kotlinType), jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
        }
        Named declarationDescriptor = constructor.getDeclarationDescriptor();
        if (declarationDescriptor != null) {
            Intrinsics.checkNotNullExpressionValue(declarationDescriptor, "constructor.declarationD…structor of $kotlinType\")");
            String str = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
            if (ErrorUtils.isError(declarationDescriptor)) {
                jvmTypeFactory = jvmTypeFactory.createObjectType("error/NonExistentClass");
                if (declarationDescriptor != null) {
                    typeMappingConfiguration.processErrorType(kotlinType, (ClassDescriptor) declarationDescriptor);
                    if (jvmDescriptorTypeWriter != null) {
                        jvmDescriptorTypeWriter.writeClass(jvmTypeFactory);
                    }
                    return jvmTypeFactory;
                }
                throw new NullPointerException(str);
            }
            boolean z = declarationDescriptor instanceof ClassDescriptor;
            if (z && KotlinBuiltIns.isArray(kotlinType)) {
                if (kotlinType.getArguments().size() == 1) {
                    TypeProjection typeProjection = (TypeProjection) kotlinType.getArguments().get(0);
                    KotlinType type = typeProjection.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "memberProjection.type");
                    if (typeProjection.getProjectionKind() == Variance.IN_VARIANCE) {
                        kotlinType = jvmTypeFactory.createObjectType("java/lang/Object");
                        if (jvmDescriptorTypeWriter != null) {
                            jvmDescriptorTypeWriter.writeArrayType();
                            jvmDescriptorTypeWriter.writeClass(kotlinType);
                            jvmDescriptorTypeWriter.writeArrayEnd();
                        }
                    } else {
                        if (jvmDescriptorTypeWriter != null) {
                            jvmDescriptorTypeWriter.writeArrayType();
                        }
                        kotlinType = typeProjection.getProjectionKind();
                        Intrinsics.checkNotNullExpressionValue(kotlinType, "memberProjection.projectionKind");
                        kotlinType = mapType(type, jvmTypeFactory, typeMappingMode.toGenericArgumentMode(kotlinType, true), typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
                        if (jvmDescriptorTypeWriter != null) {
                            jvmDescriptorTypeWriter.writeArrayEnd();
                        }
                    }
                    typeMappingMode = new StringBuilder();
                    typeMappingMode.append("[");
                    typeMappingMode.append(jvmTypeFactory.toString(kotlinType));
                    return jvmTypeFactory.createFromString(typeMappingMode.toString());
                }
                throw new UnsupportedOperationException("arrays must have one type argument");
            } else if (z) {
                ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
                if (classDescriptor.isInline() && !typeMappingMode.getNeedInlineClassWrapping()) {
                    KotlinType kotlinType2 = (KotlinType) InlineClassMappingKt.computeExpandedTypeForInlineClass(SimpleClassicTypeSystemContext.INSTANCE, kotlinType);
                    if (kotlinType2 != null) {
                        return mapType(kotlinType2, jvmTypeFactory, typeMappingMode.wrapInlineClassesMode(), typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
                    }
                }
                if (typeMappingMode.isForAnnotationParameter() == null || KotlinBuiltIns.isKClass(classDescriptor) == null) {
                    jvmDescriptorTypeWriter = classDescriptor.getOriginal();
                    Intrinsics.checkNotNullExpressionValue(jvmDescriptorTypeWriter, "descriptor.original");
                    jvmDescriptorTypeWriter = typeMappingConfiguration.getPredefinedTypeForClass(jvmDescriptorTypeWriter);
                    if (jvmDescriptorTypeWriter != null) {
                        jvmTypeFactory = jvmDescriptorTypeWriter;
                    } else {
                        if (classDescriptor.getKind() == ClassKind.ENUM_ENTRY) {
                            jvmDescriptorTypeWriter = classDescriptor.getContainingDeclaration();
                            if (jvmDescriptorTypeWriter != null) {
                                classDescriptor = (ClassDescriptor) jvmDescriptorTypeWriter;
                            } else {
                                throw new NullPointerException(str);
                            }
                        }
                        jvmDescriptorTypeWriter = classDescriptor.getOriginal();
                        Intrinsics.checkNotNullExpressionValue(jvmDescriptorTypeWriter, "enumClassIfEnumEntry.original");
                        jvmTypeFactory = jvmTypeFactory.createObjectType(computeInternalName(jvmDescriptorTypeWriter, typeMappingConfiguration));
                    }
                } else {
                    jvmTypeFactory = jvmTypeFactory.getJavaLangClassType();
                }
                function3.invoke(kotlinType, jvmTypeFactory, typeMappingMode);
                return jvmTypeFactory;
            } else if (declarationDescriptor instanceof TypeParameterDescriptor) {
                kotlinType = mapType(TypeUtilsKt.getRepresentativeUpperBound((TypeParameterDescriptor) declarationDescriptor), jvmTypeFactory, typeMappingMode, typeMappingConfiguration, null, FunctionsKt.getDO_NOTHING_3());
                if (jvmDescriptorTypeWriter != null) {
                    jvmTypeFactory = declarationDescriptor.getName();
                    Intrinsics.checkNotNullExpressionValue(jvmTypeFactory, "descriptor.getName()");
                    jvmDescriptorTypeWriter.writeTypeVariable(jvmTypeFactory, kotlinType);
                }
                return kotlinType;
            } else if ((declarationDescriptor instanceof TypeAliasDescriptor) && typeMappingMode.getMapTypeAliases()) {
                return mapType(((TypeAliasDescriptor) declarationDescriptor).getExpandedType(), jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
            } else {
                typeMappingMode = new StringBuilder();
                typeMappingMode.append("Unknown type ");
                typeMappingMode.append(kotlinType);
                throw new UnsupportedOperationException(typeMappingMode.toString());
            }
        }
        typeMappingMode = new StringBuilder();
        typeMappingMode.append("no descriptor for type constructor of ");
        typeMappingMode.append(kotlinType);
        throw new UnsupportedOperationException(typeMappingMode.toString());
    }

    public static final boolean hasVoidReturnType(@NotNull CallableDescriptor callableDescriptor) {
        Intrinsics.checkNotNullParameter(callableDescriptor, "descriptor");
        boolean z = true;
        if (callableDescriptor instanceof ConstructorDescriptor) {
            return true;
        }
        KotlinType returnType = callableDescriptor.getReturnType();
        Intrinsics.checkNotNull(returnType);
        if (KotlinBuiltIns.isUnit(returnType)) {
            returnType = callableDescriptor.getReturnType();
            Intrinsics.checkNotNull(returnType);
            if (!TypeUtils.isNullableType(returnType) && (callableDescriptor instanceof PropertyGetterDescriptor) == null) {
                return z;
            }
        }
        z = false;
        return z;
    }

    @Nullable
    public static final <T> T mapBuiltInType(@NotNull TypeSystemCommonBackendContext typeSystemCommonBackendContext, @NotNull KotlinTypeMarker kotlinTypeMarker, @NotNull JvmTypeFactory<T> jvmTypeFactory, @NotNull TypeMappingMode typeMappingMode) {
        Intrinsics.checkNotNullParameter(typeSystemCommonBackendContext, "$this$mapBuiltInType");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "type");
        Intrinsics.checkNotNullParameter(jvmTypeFactory, "typeFactory");
        Intrinsics.checkNotNullParameter(typeMappingMode, "mode");
        TypeConstructorMarker typeConstructor = typeSystemCommonBackendContext.typeConstructor(kotlinTypeMarker);
        if (!typeSystemCommonBackendContext.isClassTypeConstructor(typeConstructor)) {
            return null;
        }
        PrimitiveType primitiveType = typeSystemCommonBackendContext.getPrimitiveType(typeConstructor);
        boolean z = true;
        Object obj = null;
        if (primitiveType != null) {
            typeMappingMode = JvmPrimitiveType.get(primitiveType);
            Intrinsics.checkNotNullExpressionValue(typeMappingMode, "JvmPrimitiveType.get(primitiveType)");
            typeMappingMode = typeMappingMode.getDesc();
            Intrinsics.checkNotNullExpressionValue(typeMappingMode, "JvmPrimitiveType.get(primitiveType).desc");
            typeMappingMode = jvmTypeFactory.createFromString(typeMappingMode);
            if (!typeSystemCommonBackendContext.isNullableType(kotlinTypeMarker)) {
                if (TypeEnhancementKt.hasEnhancedNullability(typeSystemCommonBackendContext, kotlinTypeMarker) == null) {
                    z = false;
                }
            }
            return boxTypeIfNeeded(jvmTypeFactory, typeMappingMode, z);
        }
        PrimitiveType primitiveArrayType = typeSystemCommonBackendContext.getPrimitiveArrayType(typeConstructor);
        if (primitiveArrayType != null) {
            typeSystemCommonBackendContext = new StringBuilder();
            typeSystemCommonBackendContext.append("[");
            kotlinTypeMarker = JvmPrimitiveType.get(primitiveArrayType);
            Intrinsics.checkNotNullExpressionValue(kotlinTypeMarker, "JvmPrimitiveType.get(arrayElementType)");
            typeSystemCommonBackendContext.append(kotlinTypeMarker.getDesc());
            return jvmTypeFactory.createFromString(typeSystemCommonBackendContext.toString());
        }
        if (typeSystemCommonBackendContext.isUnderKotlinPackage(typeConstructor) != null) {
            typeSystemCommonBackendContext = typeSystemCommonBackendContext.getClassFqNameUnsafe(typeConstructor);
            Object mapKotlinToJava = typeSystemCommonBackendContext != null ? JavaToKotlinClassMap.INSTANCE.mapKotlinToJava(typeSystemCommonBackendContext) : null;
            if (mapKotlinToJava != null) {
                if (typeMappingMode.getKotlinCollectionsToJavaCollections() == null) {
                    KotlinTypeMarker<PlatformMutabilityMapping> mutabilityMappings = JavaToKotlinClassMap.INSTANCE.getMutabilityMappings();
                    if ((mutabilityMappings instanceof Collection) == null || mutabilityMappings.isEmpty() == null) {
                        for (PlatformMutabilityMapping javaClass : mutabilityMappings) {
                            if (Intrinsics.areEqual(javaClass.getJavaClass(), mapKotlinToJava) != null) {
                                obj = 1;
                                break;
                            }
                        }
                    }
                    if (obj != null) {
                        return null;
                    }
                }
                typeSystemCommonBackendContext = JvmClassName.byClassId(mapKotlinToJava);
                Intrinsics.checkNotNullExpressionValue(typeSystemCommonBackendContext, "JvmClassName.byClassId(classId)");
                typeSystemCommonBackendContext = typeSystemCommonBackendContext.getInternalName();
                Intrinsics.checkNotNullExpressionValue(typeSystemCommonBackendContext, "JvmClassName.byClassId(classId).internalName");
                return jvmTypeFactory.createObjectType(typeSystemCommonBackendContext);
            }
        }
        return null;
    }

    public static /* synthetic */ String computeInternalName$default(ClassDescriptor classDescriptor, TypeMappingConfiguration typeMappingConfiguration, int i, Object obj) {
        if ((i & 2) != 0) {
            typeMappingConfiguration = TypeMappingConfigurationImpl.INSTANCE;
        }
        return computeInternalName(classDescriptor, typeMappingConfiguration);
    }

    @NotNull
    public static final String computeInternalName(@NotNull ClassDescriptor classDescriptor, @NotNull TypeMappingConfiguration<?> typeMappingConfiguration) {
        Intrinsics.checkNotNullParameter(classDescriptor, "klass");
        Intrinsics.checkNotNullParameter(typeMappingConfiguration, "typeMappingConfiguration");
        String predefinedFullInternalNameForClass = typeMappingConfiguration.getPredefinedFullInternalNameForClass(classDescriptor);
        if (predefinedFullInternalNameForClass != null) {
            return predefinedFullInternalNameForClass;
        }
        DeclarationDescriptor containingDeclaration = classDescriptor.getContainingDeclaration();
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "klass.containingDeclaration");
        Name safeIdentifier = SpecialNames.safeIdentifier(classDescriptor.getName());
        Intrinsics.checkNotNullExpressionValue(safeIdentifier, "SpecialNames.safeIdentifier(klass.name)");
        String identifier = safeIdentifier.getIdentifier();
        Intrinsics.checkNotNullExpressionValue(identifier, "SpecialNames.safeIdentifier(klass.name).identifier");
        if (containingDeclaration instanceof PackageFragmentDescriptor) {
            classDescriptor = ((PackageFragmentDescriptor) containingDeclaration).getFqName();
            if (classDescriptor.isRoot() == null) {
                typeMappingConfiguration = new StringBuilder();
                String asString = classDescriptor.asString();
                Intrinsics.checkNotNullExpressionValue(asString, "fqName.asString()");
                typeMappingConfiguration.append(StringsKt__StringsJVMKt.replace$default(asString, '.', (char) IOUtils.DIR_SEPARATOR_UNIX, false, 4, null));
                typeMappingConfiguration.append(IOUtils.DIR_SEPARATOR_UNIX);
                typeMappingConfiguration.append(identifier);
                identifier = typeMappingConfiguration.toString();
            }
            return identifier;
        }
        ClassDescriptor classDescriptor2 = (ClassDescriptor) (!(containingDeclaration instanceof ClassDescriptor) ? null : containingDeclaration);
        if (classDescriptor2 != null) {
            classDescriptor = typeMappingConfiguration.getPredefinedInternalNameForClass(classDescriptor2);
            if (classDescriptor == null) {
                classDescriptor = computeInternalName(classDescriptor2, typeMappingConfiguration);
            }
            typeMappingConfiguration = new StringBuilder();
            typeMappingConfiguration.append(classDescriptor);
            typeMappingConfiguration.append(Typography.dollar);
            typeMappingConfiguration.append(identifier);
            return typeMappingConfiguration.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected container: ");
        stringBuilder.append(containingDeclaration);
        stringBuilder.append(" for ");
        stringBuilder.append(classDescriptor);
        throw new IllegalArgumentException(stringBuilder.toString());
    }
}
