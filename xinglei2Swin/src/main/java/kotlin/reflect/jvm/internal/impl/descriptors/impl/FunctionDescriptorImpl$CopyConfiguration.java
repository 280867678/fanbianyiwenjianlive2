package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor.UserDataKey;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor$CopyBuilder;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class FunctionDescriptorImpl$CopyConfiguration implements FunctionDescriptor$CopyBuilder<FunctionDescriptor> {
    private Annotations additionalAnnotations;
    protected boolean copyOverrides;
    @Nullable
    protected ReceiverParameterDescriptor dispatchReceiverParameter;
    protected boolean dropOriginalInContainingParts;
    private boolean isHiddenForResolutionEverywhereBesideSupercalls;
    private boolean isHiddenToOvercomeSignatureClash;
    protected boolean justForTypeSubstitution;
    @NotNull
    protected CallableMemberDescriptor$Kind kind;
    @Nullable
    protected Name name;
    @Nullable
    protected ReceiverParameterDescriptor newExtensionReceiverParameter;
    private Boolean newHasSynthesizedParameterNames;
    @NotNull
    protected Modality newModality;
    @NotNull
    protected DeclarationDescriptor newOwner;
    @NotNull
    protected KotlinType newReturnType;
    private List<TypeParameterDescriptor> newTypeParameters;
    @NotNull
    protected List<ValueParameterDescriptor> newValueParameterDescriptors;
    @NotNull
    protected Visibility newVisibility;
    @Nullable
    protected FunctionDescriptor original;
    protected boolean preserveSourceElement;
    protected boolean signatureChange;
    @NotNull
    protected TypeSubstitution substitution;
    final /* synthetic */ FunctionDescriptorImpl this$0;
    private Map<UserDataKey<?>, Object> userDataMap;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str;
        int i2;
        IllegalArgumentException illegalStateException;
        switch (i) {
            case 8:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
            case 19:
            case 21:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 33:
            case 35:
            case 37:
            case 38:
            case 39:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 8:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
            case 19:
            case 21:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 33:
            case 35:
            case 37:
            case 38:
            case 39:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        String str2 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
        switch (i) {
            case 1:
                objArr[0] = "newOwner";
                break;
            case 2:
                objArr[0] = "newModality";
                break;
            case 3:
                objArr[0] = "newVisibility";
                break;
            case 4:
            case 13:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "newValueParameterDescriptors";
                break;
            case 6:
                objArr[0] = "newReturnType";
                break;
            case 7:
                objArr[0] = "owner";
                break;
            case 8:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
            case 19:
            case 21:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 33:
            case 35:
            case 37:
            case 38:
            case 39:
                objArr[0] = str2;
                break;
            case 9:
                objArr[0] = "modality";
                break;
            case 11:
                objArr[0] = "visibility";
                break;
            case 16:
                objArr[0] = "name";
                break;
            case 18:
            case 20:
                objArr[0] = "parameters";
                break;
            case 22:
                objArr[0] = "type";
                break;
            case 32:
                objArr[0] = "additionalAnnotations";
                break;
            case 36:
                objArr[0] = "userDataKey";
                break;
            default:
                objArr[0] = "substitution";
                break;
        }
        String str3 = "putUserData";
        String str4 = "setSubstitution";
        String str5 = "setAdditionalAnnotations";
        String str6 = "setReturnType";
        String str7 = "setTypeParameters";
        String str8 = "setValueParameters";
        String str9 = "setName";
        String str10 = "setKind";
        String str11 = "setVisibility";
        String str12 = "setModality";
        String str13 = "setOwner";
        switch (i) {
            case 8:
                objArr[1] = str13;
                break;
            case 10:
                objArr[1] = str12;
                break;
            case 12:
                objArr[1] = str11;
                break;
            case 14:
                objArr[1] = str10;
                break;
            case 15:
                objArr[1] = "setCopyOverrides";
                break;
            case 17:
                objArr[1] = str9;
                break;
            case 19:
                objArr[1] = str8;
                break;
            case 21:
                objArr[1] = str7;
                break;
            case 23:
                objArr[1] = str6;
                break;
            case 24:
                objArr[1] = "setExtensionReceiverParameter";
                break;
            case 25:
                objArr[1] = "setDispatchReceiverParameter";
                break;
            case 26:
                objArr[1] = "setOriginal";
                break;
            case 27:
                objArr[1] = "setSignatureChange";
                break;
            case 28:
                objArr[1] = "setPreserveSourceElement";
                break;
            case 29:
                objArr[1] = "setDropOriginalInContainingParts";
                break;
            case 30:
                objArr[1] = "setHiddenToOvercomeSignatureClash";
                break;
            case 31:
                objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            case 33:
                objArr[1] = str5;
                break;
            case 35:
                objArr[1] = str4;
                break;
            case 37:
                objArr[1] = str3;
                break;
            case 38:
                objArr[1] = "getSubstitution";
                break;
            case 39:
                objArr[1] = "setJustForTypeSubstitution";
                break;
            default:
                objArr[1] = str2;
                break;
        }
        switch (i) {
            case 7:
                objArr[2] = str13;
                break;
            case 8:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
            case 19:
            case 21:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 33:
            case 35:
            case 37:
            case 38:
            case 39:
                break;
            case 9:
                objArr[2] = str12;
                break;
            case 11:
                objArr[2] = str11;
                break;
            case 13:
                objArr[2] = str10;
                break;
            case 16:
                objArr[2] = str9;
                break;
            case 18:
                objArr[2] = str8;
                break;
            case 20:
                objArr[2] = str7;
                break;
            case 22:
                objArr[2] = str6;
                break;
            case 32:
                objArr[2] = str5;
                break;
            case 34:
                objArr[2] = str4;
                break;
            case 36:
                objArr[2] = str3;
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        str = String.format(str, objArr);
        switch (i) {
            case 8:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
            case 19:
            case 21:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 33:
            case 35:
            case 37:
            case 38:
            case 39:
                illegalStateException = new IllegalStateException(str);
                break;
            default:
                illegalStateException = new IllegalArgumentException(str);
                break;
        }
        throw illegalStateException;
    }

    public FunctionDescriptorImpl$CopyConfiguration(@NotNull FunctionDescriptorImpl functionDescriptorImpl, @NotNull TypeSubstitution typeSubstitution, @NotNull DeclarationDescriptor declarationDescriptor, @NotNull Modality modality, @NotNull Visibility visibility, @NotNull CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, @Nullable List<ValueParameterDescriptor> list, @NotNull ReceiverParameterDescriptor receiverParameterDescriptor, @Nullable KotlinType kotlinType, Name name) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(0);
        }
        if (declarationDescriptor == null) {
            $$$reportNull$$$0(1);
        }
        if (modality == null) {
            $$$reportNull$$$0(2);
        }
        if (visibility == null) {
            $$$reportNull$$$0(3);
        }
        if (callableMemberDescriptor$Kind == null) {
            $$$reportNull$$$0(4);
        }
        if (list == null) {
            $$$reportNull$$$0(5);
        }
        if (kotlinType == null) {
            $$$reportNull$$$0(6);
        }
        this.this$0 = functionDescriptorImpl;
        this.original = null;
        this.dispatchReceiverParameter = FunctionDescriptorImpl.access$000(this.this$0);
        this.copyOverrides = true;
        this.signatureChange = false;
        this.preserveSourceElement = false;
        this.dropOriginalInContainingParts = false;
        this.isHiddenToOvercomeSignatureClash = this.this$0.isHiddenToOvercomeSignatureClash();
        this.newTypeParameters = null;
        this.additionalAnnotations = null;
        this.isHiddenForResolutionEverywhereBesideSupercalls = this.this$0.isHiddenForResolutionEverywhereBesideSupercalls();
        this.userDataMap = new LinkedHashMap();
        this.newHasSynthesizedParameterNames = null;
        this.justForTypeSubstitution = false;
        this.substitution = typeSubstitution;
        this.newOwner = declarationDescriptor;
        this.newModality = modality;
        this.newVisibility = visibility;
        this.kind = callableMemberDescriptor$Kind;
        this.newValueParameterDescriptors = list;
        this.newExtensionReceiverParameter = receiverParameterDescriptor;
        this.newReturnType = kotlinType;
        this.name = name;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setOwner(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            $$$reportNull$$$0(7);
        }
        this.newOwner = declarationDescriptor;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setModality(@NotNull Modality modality) {
        if (modality == null) {
            $$$reportNull$$$0(9);
        }
        this.newModality = modality;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setVisibility(@NotNull Visibility visibility) {
        if (visibility == null) {
            $$$reportNull$$$0(11);
        }
        this.newVisibility = visibility;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setKind(@NotNull CallableMemberDescriptor$Kind callableMemberDescriptor$Kind) {
        if (callableMemberDescriptor$Kind == null) {
            $$$reportNull$$$0(13);
        }
        this.kind = callableMemberDescriptor$Kind;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setCopyOverrides(boolean z) {
        this.copyOverrides = z;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setName(@NotNull Name name) {
        if (name == null) {
            $$$reportNull$$$0(16);
        }
        this.name = name;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setValueParameters(@NotNull List<ValueParameterDescriptor> list) {
        if (list == null) {
            $$$reportNull$$$0(18);
        }
        this.newValueParameterDescriptors = list;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setTypeParameters(@NotNull List<TypeParameterDescriptor> list) {
        if (list == null) {
            $$$reportNull$$$0(20);
        }
        this.newTypeParameters = list;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setReturnType(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            $$$reportNull$$$0(22);
        }
        this.newReturnType = kotlinType;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setExtensionReceiverParameter(@Nullable ReceiverParameterDescriptor receiverParameterDescriptor) {
        this.newExtensionReceiverParameter = receiverParameterDescriptor;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setDispatchReceiverParameter(@Nullable ReceiverParameterDescriptor receiverParameterDescriptor) {
        this.dispatchReceiverParameter = receiverParameterDescriptor;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setOriginal(@Nullable CallableMemberDescriptor callableMemberDescriptor) {
        this.original = (FunctionDescriptor) callableMemberDescriptor;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setSignatureChange() {
        this.signatureChange = true;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setPreserveSourceElement() {
        this.preserveSourceElement = true;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setDropOriginalInContainingParts() {
        this.dropOriginalInContainingParts = true;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setHiddenToOvercomeSignatureClash() {
        this.isHiddenToOvercomeSignatureClash = true;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setHiddenForResolutionEverywhereBesideSupercalls() {
        this.isHiddenForResolutionEverywhereBesideSupercalls = true;
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setAdditionalAnnotations(@NotNull Annotations annotations) {
        if (annotations == null) {
            $$$reportNull$$$0(32);
        }
        this.additionalAnnotations = annotations;
        return this;
    }

    public FunctionDescriptorImpl$CopyConfiguration setHasSynthesizedParameterNames(boolean z) {
        this.newHasSynthesizedParameterNames = Boolean.valueOf(z);
        return this;
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setSubstitution(@NotNull TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(34);
        }
        this.substitution = typeSubstitution;
        return this;
    }

    @Nullable
    public FunctionDescriptor build() {
        return this.this$0.doSubstitute(this);
    }

    @NotNull
    public FunctionDescriptorImpl$CopyConfiguration setJustForTypeSubstitution(boolean z) {
        this.justForTypeSubstitution = z;
        return this;
    }
}
