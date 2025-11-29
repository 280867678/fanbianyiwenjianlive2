package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ProtoTypeTableUtilKt {
    @NotNull
    public static final List<ProtoBuf$Type> supertypes(@NotNull ProtoBuf$Class protoBuf$Class, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$Class, "$this$supertypes");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<ProtoBuf$Type> supertypeList = protoBuf$Class.getSupertypeList();
        if ((supertypeList.isEmpty() ^ 1) == 0) {
            supertypeList = null;
        }
        if (supertypeList == null) {
            ProtoBuf$Class<Integer> supertypeIdList = protoBuf$Class.getSupertypeIdList();
            Intrinsics.checkNotNullExpressionValue(supertypeIdList, "supertypeIdList");
            supertypeList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(supertypeIdList, 10));
            for (Integer num : supertypeIdList) {
                Intrinsics.checkNotNullExpressionValue(num, "it");
                supertypeList.add(typeTable.get(num.intValue()));
            }
        }
        return supertypeList;
    }

    @Nullable
    public static final ProtoBuf$Type type(@NotNull ProtoBuf$Type$Argument protoBuf$Type$Argument, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$Type$Argument, "$this$type");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (protoBuf$Type$Argument.hasType()) {
            return protoBuf$Type$Argument.getType();
        }
        return protoBuf$Type$Argument.hasTypeId() ? typeTable.get(protoBuf$Type$Argument.getTypeId()) : null;
    }

    @Nullable
    public static final ProtoBuf$Type flexibleUpperBound(@NotNull ProtoBuf$Type protoBuf$Type, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$Type, "$this$flexibleUpperBound");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (protoBuf$Type.hasFlexibleUpperBound()) {
            return protoBuf$Type.getFlexibleUpperBound();
        }
        return protoBuf$Type.hasFlexibleUpperBoundId() ? typeTable.get(protoBuf$Type.getFlexibleUpperBoundId()) : null;
    }

    @NotNull
    public static final List<ProtoBuf$Type> upperBounds(@NotNull ProtoBuf$TypeParameter protoBuf$TypeParameter, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$TypeParameter, "$this$upperBounds");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<ProtoBuf$Type> upperBoundList = protoBuf$TypeParameter.getUpperBoundList();
        if ((upperBoundList.isEmpty() ^ 1) == 0) {
            upperBoundList = null;
        }
        if (upperBoundList == null) {
            ProtoBuf$TypeParameter<Integer> upperBoundIdList = protoBuf$TypeParameter.getUpperBoundIdList();
            Intrinsics.checkNotNullExpressionValue(upperBoundIdList, "upperBoundIdList");
            upperBoundList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(upperBoundIdList, 10));
            for (Integer num : upperBoundIdList) {
                Intrinsics.checkNotNullExpressionValue(num, "it");
                upperBoundList.add(typeTable.get(num.intValue()));
            }
        }
        return upperBoundList;
    }

    @NotNull
    public static final ProtoBuf$Type returnType(@NotNull ProtoBuf$Function protoBuf$Function, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$Function, "$this$returnType");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (protoBuf$Function.hasReturnType()) {
            protoBuf$Function = protoBuf$Function.getReturnType();
            Intrinsics.checkNotNullExpressionValue(protoBuf$Function, "returnType");
            return protoBuf$Function;
        } else if (protoBuf$Function.hasReturnTypeId()) {
            return typeTable.get(protoBuf$Function.getReturnTypeId());
        } else {
            throw new IllegalStateException("No returnType in ProtoBuf.Function".toString());
        }
    }

    public static final boolean hasReceiver(@NotNull ProtoBuf$Function protoBuf$Function) {
        Intrinsics.checkNotNullParameter(protoBuf$Function, "$this$hasReceiver");
        if (!protoBuf$Function.hasReceiverType()) {
            if (protoBuf$Function.hasReceiverTypeId() == null) {
                return null;
            }
        }
        return true;
    }

    @Nullable
    public static final ProtoBuf$Type receiverType(@NotNull ProtoBuf$Function protoBuf$Function, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$Function, "$this$receiverType");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (protoBuf$Function.hasReceiverType()) {
            return protoBuf$Function.getReceiverType();
        }
        return protoBuf$Function.hasReceiverTypeId() ? typeTable.get(protoBuf$Function.getReceiverTypeId()) : null;
    }

    @NotNull
    public static final ProtoBuf$Type returnType(@NotNull ProtoBuf$Property protoBuf$Property, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$Property, "$this$returnType");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (protoBuf$Property.hasReturnType()) {
            protoBuf$Property = protoBuf$Property.getReturnType();
            Intrinsics.checkNotNullExpressionValue(protoBuf$Property, "returnType");
            return protoBuf$Property;
        } else if (protoBuf$Property.hasReturnTypeId()) {
            return typeTable.get(protoBuf$Property.getReturnTypeId());
        } else {
            throw new IllegalStateException("No returnType in ProtoBuf.Property".toString());
        }
    }

    public static final boolean hasReceiver(@NotNull ProtoBuf$Property protoBuf$Property) {
        Intrinsics.checkNotNullParameter(protoBuf$Property, "$this$hasReceiver");
        if (!protoBuf$Property.hasReceiverType()) {
            if (protoBuf$Property.hasReceiverTypeId() == null) {
                return null;
            }
        }
        return true;
    }

    @Nullable
    public static final ProtoBuf$Type receiverType(@NotNull ProtoBuf$Property protoBuf$Property, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$Property, "$this$receiverType");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (protoBuf$Property.hasReceiverType()) {
            return protoBuf$Property.getReceiverType();
        }
        return protoBuf$Property.hasReceiverTypeId() ? typeTable.get(protoBuf$Property.getReceiverTypeId()) : null;
    }

    @NotNull
    public static final ProtoBuf$Type type(@NotNull ProtoBuf$ValueParameter protoBuf$ValueParameter, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$ValueParameter, "$this$type");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (protoBuf$ValueParameter.hasType()) {
            protoBuf$ValueParameter = protoBuf$ValueParameter.getType();
            Intrinsics.checkNotNullExpressionValue(protoBuf$ValueParameter, "type");
            return protoBuf$ValueParameter;
        } else if (protoBuf$ValueParameter.hasTypeId()) {
            return typeTable.get(protoBuf$ValueParameter.getTypeId());
        } else {
            throw new IllegalStateException("No type in ProtoBuf.ValueParameter".toString());
        }
    }

    @Nullable
    public static final ProtoBuf$Type varargElementType(@NotNull ProtoBuf$ValueParameter protoBuf$ValueParameter, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$ValueParameter, "$this$varargElementType");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (protoBuf$ValueParameter.hasVarargElementType()) {
            return protoBuf$ValueParameter.getVarargElementType();
        }
        return protoBuf$ValueParameter.hasVarargElementTypeId() ? typeTable.get(protoBuf$ValueParameter.getVarargElementTypeId()) : null;
    }

    @Nullable
    public static final ProtoBuf$Type outerType(@NotNull ProtoBuf$Type protoBuf$Type, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$Type, "$this$outerType");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (protoBuf$Type.hasOuterType()) {
            return protoBuf$Type.getOuterType();
        }
        return protoBuf$Type.hasOuterTypeId() ? typeTable.get(protoBuf$Type.getOuterTypeId()) : null;
    }

    @Nullable
    public static final ProtoBuf$Type abbreviatedType(@NotNull ProtoBuf$Type protoBuf$Type, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$Type, "$this$abbreviatedType");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (protoBuf$Type.hasAbbreviatedType()) {
            return protoBuf$Type.getAbbreviatedType();
        }
        return protoBuf$Type.hasAbbreviatedTypeId() ? typeTable.get(protoBuf$Type.getAbbreviatedTypeId()) : null;
    }

    @NotNull
    public static final ProtoBuf$Type underlyingType(@NotNull ProtoBuf$TypeAlias protoBuf$TypeAlias, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$TypeAlias, "$this$underlyingType");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (protoBuf$TypeAlias.hasUnderlyingType()) {
            protoBuf$TypeAlias = protoBuf$TypeAlias.getUnderlyingType();
            Intrinsics.checkNotNullExpressionValue(protoBuf$TypeAlias, "underlyingType");
            return protoBuf$TypeAlias;
        } else if (protoBuf$TypeAlias.hasUnderlyingTypeId()) {
            return typeTable.get(protoBuf$TypeAlias.getUnderlyingTypeId());
        } else {
            throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias".toString());
        }
    }

    @NotNull
    public static final ProtoBuf$Type expandedType(@NotNull ProtoBuf$TypeAlias protoBuf$TypeAlias, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$TypeAlias, "$this$expandedType");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (protoBuf$TypeAlias.hasExpandedType()) {
            protoBuf$TypeAlias = protoBuf$TypeAlias.getExpandedType();
            Intrinsics.checkNotNullExpressionValue(protoBuf$TypeAlias, "expandedType");
            return protoBuf$TypeAlias;
        } else if (protoBuf$TypeAlias.hasExpandedTypeId()) {
            return typeTable.get(protoBuf$TypeAlias.getExpandedTypeId());
        } else {
            throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias".toString());
        }
    }
}
