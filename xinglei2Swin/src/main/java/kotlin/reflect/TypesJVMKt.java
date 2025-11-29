package kotlin.reflect;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.KTypeBase;
import kotlin.sequences.SequencesKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u001a\"\u0010\n\u001a\u00020\u00012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0003\u001a\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0001H\u0002\u001a\u0016\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0003\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00078BX\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\b\u001a\u0004\b\u0005\u0010\t¨\u0006\u0015"}, d2 = {"javaType", "Ljava/lang/reflect/Type;", "Lkotlin/reflect/KType;", "getJavaType$annotations", "(Lkotlin/reflect/KType;)V", "getJavaType", "(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;", "Lkotlin/reflect/KTypeProjection;", "(Lkotlin/reflect/KTypeProjection;)V", "(Lkotlin/reflect/KTypeProjection;)Ljava/lang/reflect/Type;", "createPossiblyInnerType", "jClass", "Ljava/lang/Class;", "arguments", "", "typeToString", "", "type", "computeJavaType", "forceWrapper", "", "kotlin-stdlib"}, k = 2, mv = {1, 4, 0})
public final class TypesJVMKt {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[KVariance.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = new int[KVariance.values().length];

        static {
            $EnumSwitchMapping$0[KVariance.IN.ordinal()] = 1;
            $EnumSwitchMapping$0[KVariance.INVARIANT.ordinal()] = 2;
            $EnumSwitchMapping$0[KVariance.OUT.ordinal()] = 3;
            $EnumSwitchMapping$1[KVariance.INVARIANT.ordinal()] = 1;
            $EnumSwitchMapping$1[KVariance.IN.ordinal()] = 2;
            $EnumSwitchMapping$1[KVariance.OUT.ordinal()] = 3;
        }
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalStdlibApi
    @LowPriorityInOverloadResolution
    public static /* synthetic */ void getJavaType$annotations(KType kType) {
    }

    @ExperimentalStdlibApi
    private static /* synthetic */ void getJavaType$annotations(KTypeProjection kTypeProjection) {
    }

    @NotNull
    public static final Type getJavaType(@NotNull KType kType) {
        Intrinsics.checkNotNullParameter(kType, "$this$javaType");
        if (kType instanceof KTypeBase) {
            Type javaType = ((KTypeBase) kType).getJavaType();
            if (javaType != null) {
                return javaType;
            }
        }
        return computeJavaType$default(kType, false, 1, null);
    }

    static /* synthetic */ Type computeJavaType$default(KType kType, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return computeJavaType(kType, z);
    }

    @ExperimentalStdlibApi
    private static final Type computeJavaType(KType kType, boolean z) {
        KClassifier classifier = kType.getClassifier();
        if (classifier instanceof KTypeParameter) {
            return new TypeVariableImpl((KTypeParameter) classifier);
        }
        if (classifier instanceof KClass) {
            KClass kClass = (KClass) classifier;
            z = z ? JvmClassMappingKt.getJavaObjectType(kClass) : JvmClassMappingKt.getJavaClass(kClass);
            List arguments = kType.getArguments();
            if (arguments.isEmpty()) {
                return z;
            }
            if (!z.isArray()) {
                return createPossiblyInnerType(z, arguments);
            }
            if (z.getComponentType().isPrimitive()) {
                return z;
            }
            KTypeProjection kTypeProjection = (KTypeProjection) CollectionsKt___CollectionsKt.singleOrNull(arguments);
            if (kTypeProjection != null) {
                kType = kTypeProjection.component1();
                KType component2 = kTypeProjection.component2();
                if (kType != null) {
                    kType = WhenMappings.$EnumSwitchMapping$0[kType.ordinal()];
                    if (kType != 1) {
                        if (kType != 2) {
                            if (kType != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        Intrinsics.checkNotNull(component2);
                        kType = computeJavaType$default(component2, null, 1, null);
                        if (!(kType instanceof Class)) {
                            z = new GenericArrayTypeImpl(kType);
                        }
                    }
                }
                return z;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("kotlin.Array must have exactly one type argument: ");
            stringBuilder.append(kType);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Unsupported type classifier: ");
        stringBuilder.append(kType);
        throw new UnsupportedOperationException(stringBuilder.toString());
    }

    @ExperimentalStdlibApi
    private static final Type createPossiblyInnerType(Class<?> cls, List<KTypeProjection> list) {
        Object declaringClass = cls.getDeclaringClass();
        Object arrayList;
        if (declaringClass == null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (KTypeProjection javaType : list) {
                arrayList.add(getJavaType(javaType));
            }
            return new ParameterizedTypeImpl(cls, null, arrayList);
        } else if (Modifier.isStatic(cls.getModifiers())) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (KTypeProjection javaType2 : list) {
                arrayList.add(getJavaType(javaType2));
            }
            return new ParameterizedTypeImpl(cls, declaringClass, arrayList);
        } else {
            int length = cls.getTypeParameters().length;
            Type createPossiblyInnerType = createPossiblyInnerType(declaringClass, list.subList(length, list.size()));
            list = list.subList(0, length);
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (KTypeProjection javaType22 : list) {
                arrayList.add(getJavaType(javaType22));
            }
            return new ParameterizedTypeImpl(cls, createPossiblyInnerType, arrayList);
        }
    }

    private static final Type getJavaType(KTypeProjection kTypeProjection) {
        Enum variance = kTypeProjection.getVariance();
        if (variance == null) {
            return WildcardTypeImpl.Companion.getSTAR();
        }
        Type computeJavaType;
        kTypeProjection = kTypeProjection.getType();
        Intrinsics.checkNotNull(kTypeProjection);
        int i = WhenMappings.$EnumSwitchMapping$1[variance.ordinal()];
        if (i == 1) {
            computeJavaType = computeJavaType(kTypeProjection, true);
        } else if (i == 2) {
            computeJavaType = new WildcardTypeImpl(null, computeJavaType(kTypeProjection, true));
        } else if (i == 3) {
            computeJavaType = new WildcardTypeImpl(computeJavaType(kTypeProjection, true), null);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return computeJavaType;
    }

    private static final String typeToString(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            type = SequencesKt.generateSequence(type, TypesJVMKt$typeToString$unwrap$1.INSTANCE);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(((Class) SequencesKt.last(type)).getName());
            stringBuilder.append(StringsKt__StringsJVMKt.repeat(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, SequencesKt.count(type)));
            type = stringBuilder.toString();
        } else {
            type = cls.getName();
        }
        Intrinsics.checkNotNullExpressionValue(type, "if (type.isArray) {\n    …\n        } else type.name");
        return type;
    }
}
