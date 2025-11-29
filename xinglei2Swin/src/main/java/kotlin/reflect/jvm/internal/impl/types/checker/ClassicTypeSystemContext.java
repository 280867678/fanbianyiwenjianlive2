package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedType;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractStubType;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.DynamicType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ClassicTypeSystemContext extends TypeSystemCommonBackendContext, TypeSystemInferenceExtensionContext {

    public static final class DefaultImpls {
        @Nullable
        public static List<SimpleTypeMarker> fastCorrespondingSupertypes(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$fastCorrespondingSupertypes");
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "constructor");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.fastCorrespondingSupertypes(classicTypeSystemContext, simpleTypeMarker, typeConstructorMarker);
        }

        @NotNull
        public static TypeArgumentMarker get(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeArgumentListMarker typeArgumentListMarker, int i) {
            Intrinsics.checkNotNullParameter(typeArgumentListMarker, "$this$get");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.get(classicTypeSystemContext, typeArgumentListMarker, i);
        }

        @Nullable
        public static TypeArgumentMarker getArgumentOrNull(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker, int i) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$getArgumentOrNull");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.getArgumentOrNull(classicTypeSystemContext, simpleTypeMarker, i);
        }

        public static boolean hasFlexibleNullability(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$hasFlexibleNullability");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.hasFlexibleNullability(classicTypeSystemContext, kotlinTypeMarker);
        }

        public static boolean isClassType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$isClassType");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.isClassType(classicTypeSystemContext, simpleTypeMarker);
        }

        public static boolean isDefinitelyNotNullType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$isDefinitelyNotNullType");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.isDefinitelyNotNullType(classicTypeSystemContext, kotlinTypeMarker);
        }

        public static boolean isDynamic(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$isDynamic");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.isDynamic(classicTypeSystemContext, kotlinTypeMarker);
        }

        public static boolean isIntegerLiteralType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$isIntegerLiteralType");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.isIntegerLiteralType(classicTypeSystemContext, simpleTypeMarker);
        }

        public static boolean isMarkedNullable(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$isMarkedNullable");
            return kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext.DefaultImpls.isMarkedNullable(classicTypeSystemContext, kotlinTypeMarker);
        }

        public static boolean isNothing(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$isNothing");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.isNothing(classicTypeSystemContext, kotlinTypeMarker);
        }

        @NotNull
        public static SimpleTypeMarker lowerBoundIfFlexible(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$lowerBoundIfFlexible");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.lowerBoundIfFlexible(classicTypeSystemContext, kotlinTypeMarker);
        }

        @NotNull
        public static KotlinTypeMarker makeNullable(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$makeNullable");
            return kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext.DefaultImpls.makeNullable(classicTypeSystemContext, kotlinTypeMarker);
        }

        public static int size(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeArgumentListMarker typeArgumentListMarker) {
            Intrinsics.checkNotNullParameter(typeArgumentListMarker, "$this$size");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.size(classicTypeSystemContext, typeArgumentListMarker);
        }

        @NotNull
        public static TypeConstructorMarker typeConstructor(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$typeConstructor");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.typeConstructor(classicTypeSystemContext, kotlinTypeMarker);
        }

        @NotNull
        public static SimpleTypeMarker upperBoundIfFlexible(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$upperBoundIfFlexible");
            return kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext.DefaultImpls.upperBoundIfFlexible(classicTypeSystemContext, kotlinTypeMarker);
        }

        public static boolean isDenotable(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$isDenotable");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                return ((TypeConstructor) typeConstructorMarker).isDenotable();
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isIntegerLiteralTypeConstructor(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$isIntegerLiteralTypeConstructor");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                return typeConstructorMarker instanceof IntegerLiteralTypeConstructor;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static Collection<KotlinTypeMarker> possibleIntegerTypes(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$possibleIntegerTypes");
            classicTypeSystemContext = classicTypeSystemContext.typeConstructor(simpleTypeMarker);
            if (classicTypeSystemContext instanceof IntegerLiteralTypeConstructor) {
                return ((IntegerLiteralTypeConstructor) classicTypeSystemContext).getPossibleTypes();
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(simpleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static SimpleTypeMarker withNullability(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker, boolean z) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$withNullability");
            if ((simpleTypeMarker instanceof SimpleType) != null) {
                return ((SimpleType) simpleTypeMarker).makeNullableAsSpecified(z);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(simpleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isError(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$isError");
            if ((kotlinTypeMarker instanceof KotlinType) != null) {
                return KotlinTypeKt.isError((KotlinType) kotlinTypeMarker);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(kotlinTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(kotlinTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isStubType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$isStubType");
            if ((simpleTypeMarker instanceof SimpleType) != null) {
                return simpleTypeMarker instanceof AbstractStubType;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(simpleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @Nullable
        public static KotlinTypeMarker lowerType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull CapturedTypeMarker capturedTypeMarker) {
            Intrinsics.checkNotNullParameter(capturedTypeMarker, "$this$lowerType");
            if ((capturedTypeMarker instanceof NewCapturedType) != null) {
                return ((NewCapturedType) capturedTypeMarker).getLowerType();
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(capturedTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(capturedTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isIntersection(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$isIntersection");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                return typeConstructorMarker instanceof IntersectionTypeConstructor;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean identicalArguments(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker, @NotNull SimpleTypeMarker simpleTypeMarker2) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "a");
            Intrinsics.checkNotNullParameter(simpleTypeMarker2, "b");
            String str = ", ";
            String str2 = "ClassicTypeSystemContext couldn't handle: ";
            if ((simpleTypeMarker instanceof SimpleType) == null) {
                classicTypeSystemContext = new StringBuilder();
                classicTypeSystemContext.append(str2);
                classicTypeSystemContext.append(simpleTypeMarker);
                classicTypeSystemContext.append(str);
                classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker.getClass()));
                throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
            } else if ((simpleTypeMarker2 instanceof SimpleType) != null) {
                return ((SimpleType) simpleTypeMarker).getArguments() == ((SimpleType) simpleTypeMarker2).getArguments() ? true : null;
            } else {
                classicTypeSystemContext = new StringBuilder();
                classicTypeSystemContext.append(str2);
                classicTypeSystemContext.append(simpleTypeMarker2);
                classicTypeSystemContext.append(str);
                classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker2.getClass()));
                throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
            }
        }

        @Nullable
        public static SimpleTypeMarker asSimpleType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$asSimpleType");
            if ((kotlinTypeMarker instanceof KotlinType) != null) {
                classicTypeSystemContext = ((KotlinType) kotlinTypeMarker).unwrap();
                if ((classicTypeSystemContext instanceof SimpleType) == null) {
                    classicTypeSystemContext = null;
                }
                return (SimpleType) classicTypeSystemContext;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(kotlinTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(kotlinTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @Nullable
        public static FlexibleTypeMarker asFlexibleType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$asFlexibleType");
            if ((kotlinTypeMarker instanceof KotlinType) != null) {
                classicTypeSystemContext = ((KotlinType) kotlinTypeMarker).unwrap();
                if ((classicTypeSystemContext instanceof FlexibleType) == null) {
                    classicTypeSystemContext = null;
                }
                return (FlexibleType) classicTypeSystemContext;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(kotlinTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(kotlinTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @Nullable
        public static DynamicTypeMarker asDynamicType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull FlexibleTypeMarker flexibleTypeMarker) {
            Intrinsics.checkNotNullParameter(flexibleTypeMarker, "$this$asDynamicType");
            if ((flexibleTypeMarker instanceof FlexibleType) != null) {
                if ((flexibleTypeMarker instanceof DynamicType) == null) {
                    flexibleTypeMarker = null;
                }
                return (DynamicType) flexibleTypeMarker;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(flexibleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(flexibleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static SimpleTypeMarker upperBound(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull FlexibleTypeMarker flexibleTypeMarker) {
            Intrinsics.checkNotNullParameter(flexibleTypeMarker, "$this$upperBound");
            if ((flexibleTypeMarker instanceof FlexibleType) != null) {
                return ((FlexibleType) flexibleTypeMarker).getUpperBound();
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(flexibleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(flexibleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static SimpleTypeMarker lowerBound(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull FlexibleTypeMarker flexibleTypeMarker) {
            Intrinsics.checkNotNullParameter(flexibleTypeMarker, "$this$lowerBound");
            if ((flexibleTypeMarker instanceof FlexibleType) != null) {
                return ((FlexibleType) flexibleTypeMarker).getLowerBound();
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(flexibleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(flexibleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @Nullable
        public static CapturedTypeMarker asCapturedType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$asCapturedType");
            if ((simpleTypeMarker instanceof SimpleType) != null) {
                if ((simpleTypeMarker instanceof NewCapturedType) == null) {
                    simpleTypeMarker = null;
                }
                return (NewCapturedType) simpleTypeMarker;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(simpleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @Nullable
        public static DefinitelyNotNullTypeMarker asDefinitelyNotNullType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$asDefinitelyNotNullType");
            if ((simpleTypeMarker instanceof SimpleType) != null) {
                if ((simpleTypeMarker instanceof DefinitelyNotNullType) == null) {
                    simpleTypeMarker = null;
                }
                return (DefinitelyNotNullType) simpleTypeMarker;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(simpleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isMarkedNullable(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$isMarkedNullable");
            if ((simpleTypeMarker instanceof SimpleType) != null) {
                return ((SimpleType) simpleTypeMarker).isMarkedNullable();
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(simpleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static TypeConstructorMarker typeConstructor(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$typeConstructor");
            if ((simpleTypeMarker instanceof SimpleType) != null) {
                return ((SimpleType) simpleTypeMarker).getConstructor();
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(simpleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static int argumentsCount(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$argumentsCount");
            if ((kotlinTypeMarker instanceof KotlinType) != null) {
                return ((KotlinType) kotlinTypeMarker).getArguments().size();
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(kotlinTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(kotlinTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static TypeArgumentMarker getArgument(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker, int i) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$getArgument");
            if ((kotlinTypeMarker instanceof KotlinType) != null) {
                return (TypeArgumentMarker) ((KotlinType) kotlinTypeMarker).getArguments().get(i);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(kotlinTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(kotlinTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isStarProjection(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeArgumentMarker typeArgumentMarker) {
            Intrinsics.checkNotNullParameter(typeArgumentMarker, "$this$isStarProjection");
            if ((typeArgumentMarker instanceof TypeProjection) != null) {
                return ((TypeProjection) typeArgumentMarker).isStarProjection();
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeArgumentMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeArgumentMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static TypeVariance getVariance(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeArgumentMarker typeArgumentMarker) {
            Intrinsics.checkNotNullParameter(typeArgumentMarker, "$this$getVariance");
            if ((typeArgumentMarker instanceof TypeProjection) != null) {
                classicTypeSystemContext = ((TypeProjection) typeArgumentMarker).getProjectionKind();
                Intrinsics.checkNotNullExpressionValue(classicTypeSystemContext, "this.projectionKind");
                return ClassicTypeSystemContextKt.convertVariance(classicTypeSystemContext);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeArgumentMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeArgumentMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static KotlinTypeMarker getType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeArgumentMarker typeArgumentMarker) {
            Intrinsics.checkNotNullParameter(typeArgumentMarker, "$this$getType");
            if ((typeArgumentMarker instanceof TypeProjection) != null) {
                return ((TypeProjection) typeArgumentMarker).getType().unwrap();
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeArgumentMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeArgumentMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static int parametersCount(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$parametersCount");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                return ((TypeConstructor) typeConstructorMarker).getParameters().size();
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static TypeParameterMarker getParameter(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker, int i) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$getParameter");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                classicTypeSystemContext = ((TypeConstructor) typeConstructorMarker).getParameters().get(i);
                Intrinsics.checkNotNullExpressionValue(classicTypeSystemContext, "this.parameters[index]");
                return (TypeParameterMarker) classicTypeSystemContext;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static Collection<KotlinTypeMarker> supertypes(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$supertypes");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                classicTypeSystemContext = ((TypeConstructor) typeConstructorMarker).getSupertypes();
                Intrinsics.checkNotNullExpressionValue(classicTypeSystemContext, "this.supertypes");
                return classicTypeSystemContext;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static TypeVariance getVariance(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeParameterMarker typeParameterMarker) {
            Intrinsics.checkNotNullParameter(typeParameterMarker, "$this$getVariance");
            if ((typeParameterMarker instanceof TypeParameterDescriptor) != null) {
                classicTypeSystemContext = ((TypeParameterDescriptor) typeParameterMarker).getVariance();
                Intrinsics.checkNotNullExpressionValue(classicTypeSystemContext, "this.variance");
                return ClassicTypeSystemContextKt.convertVariance(classicTypeSystemContext);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeParameterMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeParameterMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isEqualTypeConstructors(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker, @NotNull TypeConstructorMarker typeConstructorMarker2) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "c1");
            Intrinsics.checkNotNullParameter(typeConstructorMarker2, "c2");
            String str = ", ";
            String str2 = "ClassicTypeSystemContext couldn't handle: ";
            if ((typeConstructorMarker instanceof TypeConstructor) == null) {
                classicTypeSystemContext = new StringBuilder();
                classicTypeSystemContext.append(str2);
                classicTypeSystemContext.append(typeConstructorMarker);
                classicTypeSystemContext.append(str);
                classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
                throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
            } else if ((typeConstructorMarker2 instanceof TypeConstructor) != null) {
                return Intrinsics.areEqual((Object) typeConstructorMarker, (Object) typeConstructorMarker2);
            } else {
                classicTypeSystemContext = new StringBuilder();
                classicTypeSystemContext.append(str2);
                classicTypeSystemContext.append(typeConstructorMarker2);
                classicTypeSystemContext.append(str);
                classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker2.getClass()));
                throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
            }
        }

        public static boolean isClassTypeConstructor(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$isClassTypeConstructor");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                return ((TypeConstructor) typeConstructorMarker).getDeclarationDescriptor() instanceof ClassDescriptor;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isCommonFinalClassConstructor(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$isCommonFinalClassConstructor");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                classicTypeSystemContext = ((TypeConstructor) typeConstructorMarker).getDeclarationDescriptor();
                if ((classicTypeSystemContext instanceof ClassDescriptor) == null) {
                    classicTypeSystemContext = null;
                }
                ClassDescriptor classDescriptor = (ClassDescriptor) classicTypeSystemContext;
                if (classDescriptor == null || !ModalityKt.isFinalClass(classDescriptor) || classDescriptor.getKind() == ClassKind.ENUM_ENTRY || classDescriptor.getKind() == ClassKind.ANNOTATION_CLASS) {
                    return false;
                }
                return true;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static TypeArgumentListMarker asArgumentList(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$asArgumentList");
            if ((simpleTypeMarker instanceof SimpleType) != null) {
                return (TypeArgumentListMarker) simpleTypeMarker;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(simpleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @Nullable
        public static SimpleTypeMarker captureFromArguments(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker, @NotNull CaptureStatus captureStatus) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "type");
            Intrinsics.checkNotNullParameter(captureStatus, "status");
            if ((simpleTypeMarker instanceof SimpleType) != null) {
                return NewCapturedTypeKt.captureFromArguments((SimpleType) simpleTypeMarker, captureStatus);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(simpleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isAnyConstructor(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$isAnyConstructor");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                return KotlinBuiltIns.isTypeConstructorForGivenClass((TypeConstructor) typeConstructorMarker, KotlinBuiltIns.FQ_NAMES.any);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isNothingConstructor(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$isNothingConstructor");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                return KotlinBuiltIns.isTypeConstructorForGivenClass((TypeConstructor) typeConstructorMarker, KotlinBuiltIns.FQ_NAMES.nothing);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static TypeArgumentMarker asTypeArgument(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$asTypeArgument");
            if ((kotlinTypeMarker instanceof KotlinType) != null) {
                return TypeUtilsKt.asTypeProjection((KotlinType) kotlinTypeMarker);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(kotlinTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(kotlinTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isSingleClassifierType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$isSingleClassifierType");
            if ((simpleTypeMarker instanceof SimpleType) != null) {
                if (KotlinTypeKt.isError((KotlinType) simpleTypeMarker) == null) {
                    SimpleType simpleType = (SimpleType) simpleTypeMarker;
                    if (!((simpleType.getConstructor().getDeclarationDescriptor() instanceof TypeAliasDescriptor) || (simpleType.getConstructor().getDeclarationDescriptor() == null && !(simpleTypeMarker instanceof CapturedType) && !(simpleTypeMarker instanceof NewCapturedType) && (simpleTypeMarker instanceof DefinitelyNotNullType) == null && (simpleType.getConstructor() instanceof IntegerLiteralTypeConstructor) == null))) {
                        return true;
                    }
                }
                return null;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(simpleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @NotNull
        public static KotlinTypeMarker intersectTypes(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull List<? extends KotlinTypeMarker> list) {
            Intrinsics.checkNotNullParameter(list, "types");
            return IntersectionTypeKt.intersectTypes(list);
        }

        @NotNull
        public static AbstractTypeCheckerContext newBaseTypeCheckerContext(@NotNull ClassicTypeSystemContext classicTypeSystemContext, boolean z, boolean z2) {
            return new ClassicTypeCheckerContext(z, z2, false, null, 12, null);
        }

        public static boolean isProjectionNotNull(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull CapturedTypeMarker capturedTypeMarker) {
            Intrinsics.checkNotNullParameter(capturedTypeMarker, "$this$isProjectionNotNull");
            if ((capturedTypeMarker instanceof NewCapturedType) != null) {
                return ((NewCapturedType) capturedTypeMarker).isProjectionNotNull();
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(capturedTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(capturedTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isNullableType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$isNullableType");
            if ((kotlinTypeMarker instanceof KotlinType) != null) {
                return TypeUtils.isNullableType((KotlinType) kotlinTypeMarker);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(kotlinTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(kotlinTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isPrimitiveType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker) {
            Intrinsics.checkNotNullParameter(simpleTypeMarker, "$this$isPrimitiveType");
            if ((simpleTypeMarker instanceof KotlinType) != null) {
                return KotlinBuiltIns.isPrimitiveType((KotlinType) simpleTypeMarker);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(simpleTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(simpleTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean hasAnnotation(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker, @NotNull FqName fqName) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$hasAnnotation");
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            if ((kotlinTypeMarker instanceof KotlinType) != null) {
                return ((KotlinType) kotlinTypeMarker).getAnnotations().hasAnnotation(fqName);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(kotlinTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(kotlinTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @Nullable
        public static TypeParameterMarker getTypeParameterClassifier(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$getTypeParameterClassifier");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                classicTypeSystemContext = ((TypeConstructor) typeConstructorMarker).getDeclarationDescriptor();
                if ((classicTypeSystemContext instanceof TypeParameterDescriptor) == null) {
                    classicTypeSystemContext = null;
                }
                return (TypeParameterDescriptor) classicTypeSystemContext;
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isInlineClass(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$isInlineClass");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                classicTypeSystemContext = ((TypeConstructor) typeConstructorMarker).getDeclarationDescriptor();
                if ((classicTypeSystemContext instanceof ClassDescriptor) == null) {
                    classicTypeSystemContext = null;
                }
                ClassDescriptor classDescriptor = (ClassDescriptor) classicTypeSystemContext;
                return (classDescriptor == null || classDescriptor.isInline() != 1) ? null : true;
            } else {
                classicTypeSystemContext = new StringBuilder();
                classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
                classicTypeSystemContext.append(typeConstructorMarker);
                classicTypeSystemContext.append(", ");
                classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
                throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
            }
        }

        @NotNull
        public static KotlinTypeMarker getRepresentativeUpperBound(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeParameterMarker typeParameterMarker) {
            Intrinsics.checkNotNullParameter(typeParameterMarker, "$this$getRepresentativeUpperBound");
            if ((typeParameterMarker instanceof TypeParameterDescriptor) != null) {
                return TypeUtilsKt.getRepresentativeUpperBound((TypeParameterDescriptor) typeParameterMarker);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeParameterMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeParameterMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @Nullable
        public static KotlinTypeMarker getSubstitutedUnderlyingType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
            Intrinsics.checkNotNullParameter(kotlinTypeMarker, "$this$getSubstitutedUnderlyingType");
            if ((kotlinTypeMarker instanceof KotlinType) != null) {
                return InlineClassesUtilsKt.substitutedUnderlyingType((KotlinType) kotlinTypeMarker);
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(kotlinTypeMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(kotlinTypeMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @Nullable
        public static PrimitiveType getPrimitiveType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$getPrimitiveType");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                classicTypeSystemContext = ((TypeConstructor) typeConstructorMarker).getDeclarationDescriptor();
                if (classicTypeSystemContext != null) {
                    return KotlinBuiltIns.getPrimitiveType((ClassDescriptor) classicTypeSystemContext);
                }
                throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        @Nullable
        public static PrimitiveType getPrimitiveArrayType(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$getPrimitiveArrayType");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                classicTypeSystemContext = ((TypeConstructor) typeConstructorMarker).getDeclarationDescriptor();
                if (classicTypeSystemContext != null) {
                    return KotlinBuiltIns.getPrimitiveArrayType((ClassDescriptor) classicTypeSystemContext);
                }
                throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }

        public static boolean isUnderKotlinPackage(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$isUnderKotlinPackage");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                classicTypeSystemContext = ((TypeConstructor) typeConstructorMarker).getDeclarationDescriptor();
                return (classicTypeSystemContext == null || KotlinBuiltIns.isUnderKotlinPackage(classicTypeSystemContext) != 1) ? null : true;
            } else {
                classicTypeSystemContext = new StringBuilder();
                classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
                classicTypeSystemContext.append(typeConstructorMarker);
                classicTypeSystemContext.append(", ");
                classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
                throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
            }
        }

        @NotNull
        public static FqNameUnsafe getClassFqNameUnsafe(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
            Intrinsics.checkNotNullParameter(typeConstructorMarker, "$this$getClassFqNameUnsafe");
            if ((typeConstructorMarker instanceof TypeConstructor) != null) {
                classicTypeSystemContext = ((TypeConstructor) typeConstructorMarker).getDeclarationDescriptor();
                if (classicTypeSystemContext != null) {
                    return DescriptorUtilsKt.getFqNameUnsafe((ClassDescriptor) classicTypeSystemContext);
                }
                throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            }
            classicTypeSystemContext = new StringBuilder();
            classicTypeSystemContext.append("ClassicTypeSystemContext couldn't handle: ");
            classicTypeSystemContext.append(typeConstructorMarker);
            classicTypeSystemContext.append(", ");
            classicTypeSystemContext.append(Reflection.getOrCreateKotlinClass(typeConstructorMarker.getClass()));
            throw new IllegalArgumentException(classicTypeSystemContext.toString().toString());
        }
    }

    @Nullable
    SimpleTypeMarker asSimpleType(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    TypeConstructorMarker typeConstructor(@NotNull SimpleTypeMarker simpleTypeMarker);
}
