package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class$Kind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter$Variance;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.MemberKind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument.Projection;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Visibility;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ProtoEnumFlags {
    public static final ProtoEnumFlags INSTANCE = new ProtoEnumFlags();

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[MemberKind.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = new int[CallableMemberDescriptor$Kind.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$2 = new int[Modality.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$3 = new int[kotlin.reflect.jvm.internal.impl.descriptors.Modality.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$4 = new int[Visibility.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$5 = new int[ProtoBuf$Class$Kind.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$6 = new int[ClassKind.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$7 = new int[ProtoBuf$TypeParameter$Variance.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$8 = new int[Projection.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$9 = new int[Variance.values().length];

        static {
            $EnumSwitchMapping$0[MemberKind.DECLARATION.ordinal()] = 1;
            $EnumSwitchMapping$0[MemberKind.FAKE_OVERRIDE.ordinal()] = 2;
            $EnumSwitchMapping$0[MemberKind.DELEGATION.ordinal()] = 3;
            $EnumSwitchMapping$0[MemberKind.SYNTHESIZED.ordinal()] = 4;
            $EnumSwitchMapping$1[CallableMemberDescriptor$Kind.DECLARATION.ordinal()] = 1;
            $EnumSwitchMapping$1[CallableMemberDescriptor$Kind.FAKE_OVERRIDE.ordinal()] = 2;
            $EnumSwitchMapping$1[CallableMemberDescriptor$Kind.DELEGATION.ordinal()] = 3;
            $EnumSwitchMapping$1[CallableMemberDescriptor$Kind.SYNTHESIZED.ordinal()] = 4;
            $EnumSwitchMapping$2[Modality.FINAL.ordinal()] = 1;
            $EnumSwitchMapping$2[Modality.OPEN.ordinal()] = 2;
            $EnumSwitchMapping$2[Modality.ABSTRACT.ordinal()] = 3;
            $EnumSwitchMapping$2[Modality.SEALED.ordinal()] = 4;
            $EnumSwitchMapping$3[kotlin.reflect.jvm.internal.impl.descriptors.Modality.FINAL.ordinal()] = 1;
            $EnumSwitchMapping$3[kotlin.reflect.jvm.internal.impl.descriptors.Modality.OPEN.ordinal()] = 2;
            $EnumSwitchMapping$3[kotlin.reflect.jvm.internal.impl.descriptors.Modality.ABSTRACT.ordinal()] = 3;
            $EnumSwitchMapping$3[kotlin.reflect.jvm.internal.impl.descriptors.Modality.SEALED.ordinal()] = 4;
            $EnumSwitchMapping$4[Visibility.INTERNAL.ordinal()] = 1;
            $EnumSwitchMapping$4[Visibility.PRIVATE.ordinal()] = 2;
            $EnumSwitchMapping$4[Visibility.PRIVATE_TO_THIS.ordinal()] = 3;
            $EnumSwitchMapping$4[Visibility.PROTECTED.ordinal()] = 4;
            $EnumSwitchMapping$4[Visibility.PUBLIC.ordinal()] = 5;
            $EnumSwitchMapping$4[Visibility.LOCAL.ordinal()] = 6;
            $EnumSwitchMapping$5[ProtoBuf$Class$Kind.CLASS.ordinal()] = 1;
            $EnumSwitchMapping$5[ProtoBuf$Class$Kind.INTERFACE.ordinal()] = 2;
            $EnumSwitchMapping$5[ProtoBuf$Class$Kind.ENUM_CLASS.ordinal()] = 3;
            $EnumSwitchMapping$5[ProtoBuf$Class$Kind.ENUM_ENTRY.ordinal()] = 4;
            $EnumSwitchMapping$5[ProtoBuf$Class$Kind.ANNOTATION_CLASS.ordinal()] = 5;
            $EnumSwitchMapping$5[ProtoBuf$Class$Kind.OBJECT.ordinal()] = 6;
            $EnumSwitchMapping$5[ProtoBuf$Class$Kind.COMPANION_OBJECT.ordinal()] = 7;
            $EnumSwitchMapping$6[ClassKind.CLASS.ordinal()] = 1;
            $EnumSwitchMapping$6[ClassKind.INTERFACE.ordinal()] = 2;
            $EnumSwitchMapping$6[ClassKind.ENUM_CLASS.ordinal()] = 3;
            $EnumSwitchMapping$6[ClassKind.ENUM_ENTRY.ordinal()] = 4;
            $EnumSwitchMapping$6[ClassKind.ANNOTATION_CLASS.ordinal()] = 5;
            $EnumSwitchMapping$6[ClassKind.OBJECT.ordinal()] = 6;
            $EnumSwitchMapping$7[ProtoBuf$TypeParameter$Variance.IN.ordinal()] = 1;
            $EnumSwitchMapping$7[ProtoBuf$TypeParameter$Variance.OUT.ordinal()] = 2;
            $EnumSwitchMapping$7[ProtoBuf$TypeParameter$Variance.INV.ordinal()] = 3;
            $EnumSwitchMapping$8[Projection.IN.ordinal()] = 1;
            $EnumSwitchMapping$8[Projection.OUT.ordinal()] = 2;
            $EnumSwitchMapping$8[Projection.INV.ordinal()] = 3;
            $EnumSwitchMapping$8[Projection.STAR.ordinal()] = 4;
            $EnumSwitchMapping$9[Variance.IN_VARIANCE.ordinal()] = 1;
            $EnumSwitchMapping$9[Variance.OUT_VARIANCE.ordinal()] = 2;
            $EnumSwitchMapping$9[Variance.INVARIANT.ordinal()] = 3;
        }
    }

    private ProtoEnumFlags() {
    }

    @NotNull
    public final CallableMemberDescriptor$Kind memberKind(@Nullable MemberKind memberKind) {
        if (memberKind != null) {
            memberKind = WhenMappings.$EnumSwitchMapping$0[memberKind.ordinal()];
            if (memberKind == 1) {
                return CallableMemberDescriptor$Kind.DECLARATION;
            }
            if (memberKind == 2) {
                return CallableMemberDescriptor$Kind.FAKE_OVERRIDE;
            }
            if (memberKind == 3) {
                return CallableMemberDescriptor$Kind.DELEGATION;
            }
            if (memberKind == 4) {
                return CallableMemberDescriptor$Kind.SYNTHESIZED;
            }
        }
        return CallableMemberDescriptor$Kind.DECLARATION;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.Modality modality(@Nullable Modality modality) {
        if (modality != null) {
            modality = WhenMappings.$EnumSwitchMapping$2[modality.ordinal()];
            if (modality == 1) {
                return kotlin.reflect.jvm.internal.impl.descriptors.Modality.FINAL;
            }
            if (modality == 2) {
                return kotlin.reflect.jvm.internal.impl.descriptors.Modality.OPEN;
            }
            if (modality == 3) {
                return kotlin.reflect.jvm.internal.impl.descriptors.Modality.ABSTRACT;
            }
            if (modality == 4) {
                return kotlin.reflect.jvm.internal.impl.descriptors.Modality.SEALED;
            }
        }
        return kotlin.reflect.jvm.internal.impl.descriptors.Modality.FINAL;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.Visibility visibility(@Nullable Visibility visibility) {
        if (visibility != null) {
            switch (WhenMappings.$EnumSwitchMapping$4[visibility.ordinal()]) {
                case 1:
                    visibility = Visibilities.INTERNAL;
                    break;
                case 2:
                    visibility = Visibilities.PRIVATE;
                    break;
                case 3:
                    visibility = Visibilities.PRIVATE_TO_THIS;
                    break;
                case 4:
                    visibility = Visibilities.PROTECTED;
                    break;
                case 5:
                    visibility = Visibilities.PUBLIC;
                    break;
                case 6:
                    visibility = Visibilities.LOCAL;
                    break;
                default:
                    break;
            }
        }
        visibility = Visibilities.PRIVATE;
        Intrinsics.checkNotNullExpressionValue(visibility, "when (visibility) {\n    …isibilities.PRIVATE\n    }");
        return visibility;
    }

    @NotNull
    public final ClassKind classKind(@Nullable ProtoBuf$Class$Kind protoBuf$Class$Kind) {
        if (protoBuf$Class$Kind != null) {
            switch (WhenMappings.$EnumSwitchMapping$5[protoBuf$Class$Kind.ordinal()]) {
                case 1:
                    return ClassKind.CLASS;
                case 2:
                    return ClassKind.INTERFACE;
                case 3:
                    return ClassKind.ENUM_CLASS;
                case 4:
                    return ClassKind.ENUM_ENTRY;
                case 5:
                    return ClassKind.ANNOTATION_CLASS;
                case 6:
                case 7:
                    return ClassKind.OBJECT;
                default:
                    break;
            }
        }
        return ClassKind.CLASS;
    }

    @NotNull
    public final Variance variance(@NotNull ProtoBuf$TypeParameter$Variance protoBuf$TypeParameter$Variance) {
        Intrinsics.checkNotNullParameter(protoBuf$TypeParameter$Variance, "variance");
        protoBuf$TypeParameter$Variance = WhenMappings.$EnumSwitchMapping$7[protoBuf$TypeParameter$Variance.ordinal()];
        if (protoBuf$TypeParameter$Variance == 1) {
            return Variance.IN_VARIANCE;
        }
        if (protoBuf$TypeParameter$Variance == 2) {
            return Variance.OUT_VARIANCE;
        }
        if (protoBuf$TypeParameter$Variance == 3) {
            return Variance.INVARIANT;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final Variance variance(@NotNull Projection projection) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        int i = WhenMappings.$EnumSwitchMapping$8[projection.ordinal()];
        if (i == 1) {
            return Variance.IN_VARIANCE;
        }
        if (i == 2) {
            return Variance.OUT_VARIANCE;
        }
        if (i == 3) {
            return Variance.INVARIANT;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Only IN, OUT and INV are supported. Actual argument: ");
        stringBuilder.append(projection);
        throw new IllegalArgumentException(stringBuilder.toString());
    }
}
