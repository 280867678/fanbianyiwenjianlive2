package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;

public final class JavaFlexibleTypeDeserializer implements FlexibleTypeDeserializer {
    public static final JavaFlexibleTypeDeserializer INSTANCE = new JavaFlexibleTypeDeserializer();

    private JavaFlexibleTypeDeserializer() {
    }

    @NotNull
    public KotlinType create(@NotNull ProtoBuf$Type protoBuf$Type, @NotNull String str, @NotNull SimpleType simpleType, @NotNull SimpleType simpleType2) {
        Intrinsics.checkNotNullParameter(protoBuf$Type, "proto");
        Intrinsics.checkNotNullParameter(str, "flexibleId");
        Intrinsics.checkNotNullParameter(simpleType, "lowerBound");
        Intrinsics.checkNotNullParameter(simpleType2, "upperBound");
        if ((Intrinsics.areEqual((Object) str, (Object) "kotlin.jvm.PlatformType") ^ 1) != 0) {
            protoBuf$Type = new StringBuilder();
            protoBuf$Type.append("Error java flexible type with id: ");
            protoBuf$Type.append(str);
            protoBuf$Type.append(". (");
            protoBuf$Type.append(simpleType);
            protoBuf$Type.append("..");
            protoBuf$Type.append(simpleType2);
            protoBuf$Type.append(')');
            protoBuf$Type = ErrorUtils.createErrorType(protoBuf$Type.toString());
            Intrinsics.checkNotNullExpressionValue(protoBuf$Type, "ErrorUtils.createErrorTy…owerBound..$upperBound)\")");
            return protoBuf$Type;
        } else if (protoBuf$Type.hasExtension(JvmProtoBuf.isRaw) != null) {
            return new RawTypeImpl(simpleType, simpleType2);
        } else {
            return KotlinTypeFactory.flexibleType(simpleType, simpleType2);
        }
    }
}
