package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.functions.BuiltInFictitiousFunctionClassFactory;
import kotlin.reflect.jvm.internal.impl.builtins.functions.BuiltInFictitiousFunctionClassFactory.Companion;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunctionTypesKt {
    public static final boolean isFunctionType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$isFunctionType");
        DeclarationDescriptor declarationDescriptor = kotlinType.getConstructor().getDeclarationDescriptor();
        return (declarationDescriptor != null ? getFunctionalClassKind(declarationDescriptor) : null) == FunctionClassDescriptor$Kind.Function ? true : null;
    }

    public static final boolean isSuspendFunctionType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$isSuspendFunctionType");
        DeclarationDescriptor declarationDescriptor = kotlinType.getConstructor().getDeclarationDescriptor();
        return (declarationDescriptor != null ? getFunctionalClassKind(declarationDescriptor) : null) == FunctionClassDescriptor$Kind.SuspendFunction ? true : null;
    }

    public static final boolean isBuiltinFunctionalType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$isBuiltinFunctionalType");
        kotlinType = kotlinType.getConstructor().getDeclarationDescriptor();
        return kotlinType != null && isBuiltinFunctionalClassDescriptor(kotlinType) == 1;
    }

    public static final boolean isBuiltinFunctionalClassDescriptor(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "$this$isBuiltinFunctionalClassDescriptor");
        declarationDescriptor = getFunctionalClassKind(declarationDescriptor);
        if (declarationDescriptor != FunctionClassDescriptor$Kind.Function) {
            if (declarationDescriptor != FunctionClassDescriptor$Kind.SuspendFunction) {
                return null;
            }
        }
        return true;
    }

    public static final boolean isBuiltinExtensionFunctionalType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$isBuiltinExtensionFunctionalType");
        return (!isBuiltinFunctionalType(kotlinType) || isTypeAnnotatedWithExtensionFunctionType(kotlinType) == null) ? null : true;
    }

    private static final boolean isTypeAnnotatedWithExtensionFunctionType(KotlinType kotlinType) {
        kotlinType = kotlinType.getAnnotations();
        FqName fqName = KotlinBuiltIns.FQ_NAMES.extensionFunctionType;
        Intrinsics.checkNotNullExpressionValue(fqName, "KotlinBuiltIns.FQ_NAMES.extensionFunctionType");
        return kotlinType.findAnnotation(fqName) != null ? true : null;
    }

    @Nullable
    public static final FunctionClassDescriptor$Kind getFunctionalClassKind(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "$this$getFunctionalClassKind");
        if ((declarationDescriptor instanceof ClassDescriptor) && KotlinBuiltIns.isUnderKotlinPackage(declarationDescriptor)) {
            return getFunctionalClassKind(DescriptorUtilsKt.getFqNameUnsafe(declarationDescriptor));
        }
        return null;
    }

    private static final FunctionClassDescriptor$Kind getFunctionalClassKind(FqNameUnsafe fqNameUnsafe) {
        if (fqNameUnsafe.isSafe()) {
            if (!fqNameUnsafe.isRoot()) {
                Companion companion = BuiltInFictitiousFunctionClassFactory.Companion;
                String asString = fqNameUnsafe.shortName().asString();
                Intrinsics.checkNotNullExpressionValue(asString, "shortName().asString()");
                fqNameUnsafe = fqNameUnsafe.toSafe().parent();
                Intrinsics.checkNotNullExpressionValue(fqNameUnsafe, "toSafe().parent()");
                return companion.getFunctionalClassKind(asString, fqNameUnsafe);
            }
        }
        return null;
    }

    @Nullable
    public static final KotlinType getReceiverTypeFromFunctionType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$getReceiverTypeFromFunctionType");
        boolean isBuiltinFunctionalType = isBuiltinFunctionalType(kotlinType);
        if (_Assertions.ENABLED) {
            if (!isBuiltinFunctionalType) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Not a function type: ");
                stringBuilder.append(kotlinType);
                throw new AssertionError(stringBuilder.toString());
            }
        }
        return isTypeAnnotatedWithExtensionFunctionType(kotlinType) ? ((TypeProjection) CollectionsKt___CollectionsKt.first(kotlinType.getArguments())).getType() : null;
    }

    @NotNull
    public static final KotlinType getReturnTypeFromFunctionType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$getReturnTypeFromFunctionType");
        boolean isBuiltinFunctionalType = isBuiltinFunctionalType(kotlinType);
        if (_Assertions.ENABLED) {
            if (!isBuiltinFunctionalType) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Not a function type: ");
                stringBuilder.append(kotlinType);
                throw new AssertionError(stringBuilder.toString());
            }
        }
        kotlinType = ((TypeProjection) CollectionsKt___CollectionsKt.last(kotlinType.getArguments())).getType();
        Intrinsics.checkNotNullExpressionValue(kotlinType, "arguments.last().type");
        return kotlinType;
    }

    @NotNull
    public static final List<TypeProjection> getValueParameterTypesFromFunctionType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$getValueParameterTypesFromFunctionType");
        boolean isBuiltinFunctionalType = isBuiltinFunctionalType(kotlinType);
        if (_Assertions.ENABLED) {
            if (!isBuiltinFunctionalType) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Not a function type: ");
                stringBuilder.append(kotlinType);
                throw new AssertionError(stringBuilder.toString());
            }
        }
        List arguments = kotlinType.getArguments();
        boolean isBuiltinExtensionFunctionalType = isBuiltinExtensionFunctionalType(kotlinType);
        int i = 1;
        boolean size = arguments.size() - 1;
        if (isBuiltinExtensionFunctionalType > size) {
            i = 0;
        }
        if (_Assertions.ENABLED) {
            if (i == 0) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Not an exact function type: ");
                stringBuilder.append(kotlinType);
                throw new AssertionError(stringBuilder.toString());
            }
        }
        return arguments.subList(isBuiltinExtensionFunctionalType, size);
    }

    @Nullable
    public static final Name extractParameterNameFromFunctionTypeArgument(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$extractParameterNameFromFunctionTypeArgument");
        kotlinType = kotlinType.getAnnotations();
        FqName fqName = KotlinBuiltIns.FQ_NAMES.parameterName;
        Intrinsics.checkNotNullExpressionValue(fqName, "KotlinBuiltIns.FQ_NAMES.parameterName");
        kotlinType = kotlinType.findAnnotation(fqName);
        if (kotlinType != null) {
            kotlinType = CollectionsKt___CollectionsKt.singleOrNull(kotlinType.getAllValueArguments().values());
            if (!(kotlinType instanceof StringValue)) {
                kotlinType = null;
            }
            StringValue stringValue = (StringValue) kotlinType;
            if (stringValue != null) {
                kotlinType = (String) stringValue.getValue();
                if (kotlinType != null) {
                    if (!Name.isValidIdentifier(kotlinType)) {
                        kotlinType = null;
                    }
                    if (kotlinType != null) {
                        return Name.identifier(kotlinType);
                    }
                }
            }
        }
        return null;
    }

    @NotNull
    public static final List<TypeProjection> getFunctionTypeArgumentProjections(@Nullable KotlinType kotlinType, @NotNull List<? extends KotlinType> list, @Nullable List<Name> list2, @NotNull KotlinType kotlinType2, @NotNull KotlinBuiltIns kotlinBuiltIns) {
        Intrinsics.checkNotNullParameter(list, "parameterTypes");
        Intrinsics.checkNotNullParameter(kotlinType2, "returnType");
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "builtIns");
        int i = 0;
        List<TypeProjection> arrayList = new ArrayList((list.size() + (kotlinType != null ? 1 : 0)) + 1);
        if (kotlinType != null) {
            kotlinType = TypeUtilsKt.asTypeProjection(kotlinType);
        } else {
            kotlinType = null;
        }
        CollectionsKt.addIfNotNull(arrayList, kotlinType);
        for (List<? extends KotlinType> list3 : list3) {
            Name name;
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            list3 = (KotlinType) list3;
            if (list2 != null) {
                name = (Name) list2.get(i);
                if (!(name == null || name.isSpecial())) {
                    if (name != null) {
                        FqName fqName = KotlinBuiltIns.FQ_NAMES.parameterName;
                        Intrinsics.checkNotNullExpressionValue(fqName, "KotlinBuiltIns.FQ_NAMES.parameterName");
                        Name identifier = Name.identifier("name");
                        String asString = name.asString();
                        Intrinsics.checkNotNullExpressionValue(asString, "name.asString()");
                        list3 = TypeUtilsKt.replaceAnnotations(list3, Annotations.Companion.create(CollectionsKt___CollectionsKt.plus(list3.getAnnotations(), new BuiltInAnnotationDescriptor(kotlinBuiltIns, fqName, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(identifier, new StringValue(asString)))))));
                    }
                    arrayList.add(TypeUtilsKt.asTypeProjection(list3));
                    i = i2;
                }
            }
            name = null;
            if (name != null) {
                FqName fqName2 = KotlinBuiltIns.FQ_NAMES.parameterName;
                Intrinsics.checkNotNullExpressionValue(fqName2, "KotlinBuiltIns.FQ_NAMES.parameterName");
                Name identifier2 = Name.identifier("name");
                String asString2 = name.asString();
                Intrinsics.checkNotNullExpressionValue(asString2, "name.asString()");
                list3 = TypeUtilsKt.replaceAnnotations(list3, Annotations.Companion.create(CollectionsKt___CollectionsKt.plus(list3.getAnnotations(), new BuiltInAnnotationDescriptor(kotlinBuiltIns, fqName2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(identifier2, new StringValue(asString2)))))));
            }
            arrayList.add(TypeUtilsKt.asTypeProjection(list3));
            i = i2;
        }
        arrayList.add(TypeUtilsKt.asTypeProjection(kotlinType2));
        return arrayList;
    }

    public static /* synthetic */ SimpleType createFunctionType$default(KotlinBuiltIns kotlinBuiltIns, Annotations annotations, KotlinType kotlinType, List list, List list2, KotlinType kotlinType2, boolean z, int i, Object obj) {
        return createFunctionType(kotlinBuiltIns, annotations, kotlinType, list, list2, kotlinType2, (i & 64) != 0 ? false : z);
    }

    @NotNull
    @JvmOverloads
    public static final SimpleType createFunctionType(@NotNull KotlinBuiltIns kotlinBuiltIns, @NotNull Annotations annotations, @Nullable KotlinType kotlinType, @NotNull List<? extends KotlinType> list, @Nullable List<Name> list2, @NotNull KotlinType kotlinType2, boolean z) {
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "builtIns");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(list, "parameterTypes");
        Intrinsics.checkNotNullParameter(kotlinType2, "returnType");
        list2 = getFunctionTypeArgumentProjections(kotlinType, list, list2, kotlinType2, kotlinBuiltIns);
        list = list.size();
        if (kotlinType != null) {
            list++;
        }
        list = getFunctionDescriptor(kotlinBuiltIns, list, z);
        if (kotlinType != null) {
            annotations = withExtensionFunctionAnnotation(annotations, kotlinBuiltIns);
        }
        return KotlinTypeFactory.simpleNotNullType(annotations, list, list2);
    }

    @NotNull
    public static final Annotations withExtensionFunctionAnnotation(@NotNull Annotations annotations, @NotNull KotlinBuiltIns kotlinBuiltIns) {
        Intrinsics.checkNotNullParameter(annotations, "$this$withExtensionFunctionAnnotation");
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "builtIns");
        FqName fqName = KotlinBuiltIns.FQ_NAMES.extensionFunctionType;
        String str = "KotlinBuiltIns.FQ_NAMES.extensionFunctionType";
        Intrinsics.checkNotNullExpressionValue(fqName, str);
        if (annotations.hasAnnotation(fqName)) {
            return annotations;
        }
        Annotations.Companion companion = Annotations.Companion;
        FqName fqName2 = KotlinBuiltIns.FQ_NAMES.extensionFunctionType;
        Intrinsics.checkNotNullExpressionValue(fqName2, str);
        return companion.create(CollectionsKt___CollectionsKt.plus((Iterable) annotations, new BuiltInAnnotationDescriptor(kotlinBuiltIns, fqName2, MapsKt__MapsKt.emptyMap())));
    }

    @NotNull
    public static final ClassDescriptor getFunctionDescriptor(@NotNull KotlinBuiltIns kotlinBuiltIns, int i, boolean z) {
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "builtIns");
        kotlinBuiltIns = z ? kotlinBuiltIns.getSuspendFunction(i) : kotlinBuiltIns.getFunction(i);
        Intrinsics.checkNotNullExpressionValue(kotlinBuiltIns, "if (isSuspendFunction) b…tFunction(parameterCount)");
        return kotlinBuiltIns;
    }
}
