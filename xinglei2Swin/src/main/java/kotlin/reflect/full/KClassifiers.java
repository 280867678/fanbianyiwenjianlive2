package kotlin.reflect.full;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.KClassifierImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0000\u001a.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\u001a6\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0007\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"starProjectedType", "Lkotlin/reflect/KType;", "Lkotlin/reflect/KClassifier;", "getStarProjectedType$annotations", "(Lkotlin/reflect/KClassifier;)V", "getStarProjectedType", "(Lkotlin/reflect/KClassifier;)Lkotlin/reflect/KType;", "createKotlinType", "Lkotlin/reflect/jvm/internal/impl/types/SimpleType;", "typeAnnotations", "Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;", "typeConstructor", "Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;", "arguments", "", "Lkotlin/reflect/KTypeProjection;", "nullable", "", "createType", "annotations", "", "kotlin-reflection"}, k = 2, mv = {1, 4, 0})
@JvmName(name = "KClassifiers")
public final class KClassifiers {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[KVariance.values().length];

        static {
            $EnumSwitchMapping$0[KVariance.INVARIANT.ordinal()] = 1;
            $EnumSwitchMapping$0[KVariance.IN.ordinal()] = 2;
            $EnumSwitchMapping$0[KVariance.OUT.ordinal()] = 3;
        }
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void getStarProjectedType$annotations(KClassifier kClassifier) {
    }

    public static /* synthetic */ KType createType$default(KClassifier kClassifier, List list, boolean z, List list2, int i, Object obj) {
        if ((i & 1) != null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 2) != null) {
            z = false;
        }
        if ((i & 4) != 0) {
            list2 = CollectionsKt__CollectionsKt.emptyList();
        }
        return createType(kClassifier, list, z, list2);
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static final KType createType(@NotNull KClassifier kClassifier, @NotNull List<KTypeProjection> list, boolean z, @NotNull List<? extends Annotation> list2) {
        Intrinsics.checkNotNullParameter(kClassifier, "$this$createType");
        Intrinsics.checkNotNullParameter(list, "arguments");
        Intrinsics.checkNotNullParameter(list2, "annotations");
        KClassifierImpl kClassifierImpl = (KClassifierImpl) (!(kClassifier instanceof KClassifierImpl) ? null : kClassifier);
        if (kClassifierImpl != null) {
            ClassifierDescriptor descriptor = kClassifierImpl.getDescriptor();
            if (descriptor != null) {
                kClassifier = descriptor.getTypeConstructor();
                Intrinsics.checkNotNullExpressionValue(kClassifier, "descriptor.typeConstructor");
                List parameters = kClassifier.getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "typeConstructor.parameters");
                if (parameters.size() == list.size()) {
                    if (list2.isEmpty() != null) {
                        list2 = Annotations.Companion.getEMPTY();
                    } else {
                        list2 = Annotations.Companion.getEMPTY();
                    }
                    return new KTypeImpl(createKotlinType(list2, kClassifier, list, z), null, 2, null);
                }
                z = new StringBuilder();
                z.append("Class declares ");
                z.append(parameters.size());
                z.append(" type parameters, but ");
                z.append(list.size());
                z.append(" were provided.");
                throw new IllegalArgumentException(z.toString());
            }
        }
        z = new StringBuilder();
        z.append("Cannot create type for an unsupported classifier: ");
        z.append(kClassifier);
        z.append(" (");
        z.append(kClassifier.getClass());
        z.append(')');
        throw new KotlinReflectionInternalError(z.toString());
    }

    private static final SimpleType createKotlinType(Annotations annotations, TypeConstructor typeConstructor, List<KTypeProjection> list, boolean z) {
        List parameters = typeConstructor.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "typeConstructor.parameters");
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object next : list) {
            Object next2;
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            KTypeProjection kTypeProjection = (KTypeProjection) next2;
            KTypeImpl kTypeImpl = (KTypeImpl) kTypeProjection.getType();
            KotlinType type = kTypeImpl != null ? kTypeImpl.getType() : null;
            Enum variance = kTypeProjection.getVariance();
            if (variance == null) {
                Object obj = parameters.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "parameters[index]");
                next2 = new StarProjectionImpl((TypeParameterDescriptor) obj);
            } else {
                i = WhenMappings.$EnumSwitchMapping$0[variance.ordinal()];
                Variance variance2;
                if (i == 1) {
                    variance2 = Variance.INVARIANT;
                    Intrinsics.checkNotNull(type);
                    next2 = new TypeProjectionImpl(variance2, type);
                } else if (i == 2) {
                    variance2 = Variance.IN_VARIANCE;
                    Intrinsics.checkNotNull(type);
                    next2 = new TypeProjectionImpl(variance2, type);
                } else if (i == 3) {
                    variance2 = Variance.OUT_VARIANCE;
                    Intrinsics.checkNotNull(type);
                    next2 = new TypeProjectionImpl(variance2, type);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            arrayList.add(next2);
            i = i2;
        }
        return KotlinTypeFactory.simpleType$default(annotations, typeConstructor, arrayList, z, null, 16, null);
    }

    @NotNull
    public static final KType getStarProjectedType(@NotNull KClassifier kClassifier) {
        Intrinsics.checkNotNullParameter(kClassifier, "$this$starProjectedType");
        KClassifierImpl kClassifierImpl = (KClassifierImpl) (!(kClassifier instanceof KClassifierImpl) ? null : kClassifier);
        if (kClassifierImpl != null) {
            ClassifierDescriptor descriptor = kClassifierImpl.getDescriptor();
            if (descriptor != null) {
                TypeConstructor typeConstructor = descriptor.getTypeConstructor();
                Intrinsics.checkNotNullExpressionValue(typeConstructor, "descriptor.typeConstructor");
                Iterable<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "descriptor.typeConstructor.parameters");
                if (parameters.isEmpty()) {
                    return createType$default(kClassifier, null, false, null, 7, null);
                }
                Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10));
                for (TypeParameterDescriptor typeParameterDescriptor : parameters) {
                    arrayList.add(KTypeProjection.Companion.getSTAR());
                }
                return createType$default(kClassifier, arrayList, false, null, 6, null);
            }
        }
        return createType$default(kClassifier, null, false, null, 7, null);
    }
}
