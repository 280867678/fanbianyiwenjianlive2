package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface FunctionDescriptor$CopyBuilder<D extends FunctionDescriptor> {
    @Nullable
    D build();

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setAdditionalAnnotations(@NotNull Annotations annotations);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setCopyOverrides(boolean z);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setDispatchReceiverParameter(@Nullable ReceiverParameterDescriptor receiverParameterDescriptor);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setDropOriginalInContainingParts();

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setExtensionReceiverParameter(@Nullable ReceiverParameterDescriptor receiverParameterDescriptor);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setHiddenForResolutionEverywhereBesideSupercalls();

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setHiddenToOvercomeSignatureClash();

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setKind(@NotNull CallableMemberDescriptor$Kind callableMemberDescriptor$Kind);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setModality(@NotNull Modality modality);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setName(@NotNull Name name);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setOriginal(@Nullable CallableMemberDescriptor callableMemberDescriptor);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setOwner(@NotNull DeclarationDescriptor declarationDescriptor);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setPreserveSourceElement();

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setReturnType(@NotNull KotlinType kotlinType);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setSignatureChange();

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setSubstitution(@NotNull TypeSubstitution typeSubstitution);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setTypeParameters(@NotNull List<TypeParameterDescriptor> list);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setValueParameters(@NotNull List<ValueParameterDescriptor> list);

    @NotNull
    FunctionDescriptor$CopyBuilder<D> setVisibility(@NotNull Visibility visibility);
}
