package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.slzhibo.library.utils.LogConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor.UserDataKey;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor$CopyBuilder;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl.WithDestructuringDeclaration;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class FunctionDescriptorImpl extends DeclarationDescriptorNonRootImpl implements FunctionDescriptor {
    private ReceiverParameterDescriptor dispatchReceiverParameter;
    private ReceiverParameterDescriptor extensionReceiverParameter;
    private boolean hasStableParameterNames;
    private boolean hasSynthesizedParameterNames;
    @Nullable
    private FunctionDescriptor initialSignatureDescriptor;
    private boolean isActual;
    private boolean isExpect;
    private boolean isExternal;
    private boolean isHiddenForResolutionEverywhereBesideSupercalls;
    private boolean isHiddenToOvercomeSignatureClash;
    private boolean isInfix;
    private boolean isInline;
    private boolean isOperator;
    private boolean isSuspend;
    private boolean isTailrec;
    private final CallableMemberDescriptor$Kind kind;
    private volatile Function0<Collection<FunctionDescriptor>> lazyOverriddenFunctionsTask;
    private Modality modality;
    private final FunctionDescriptor original;
    private Collection<? extends FunctionDescriptor> overriddenFunctions;
    private List<TypeParameterDescriptor> typeParameters;
    private KotlinType unsubstitutedReturnType;
    private List<ValueParameterDescriptor> unsubstitutedValueParameters;
    protected Map<UserDataKey<?>, Object> userDataMap;
    private Visibility visibility;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str;
        int i2;
        IllegalArgumentException illegalStateException;
        switch (i) {
            case 8:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 25:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 8:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 25:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        String str2 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = LogConstants.ENTER_SOURCE;
                break;
            case 5:
                objArr[0] = "typeParameters";
                break;
            case 6:
            case 26:
            case 28:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 7:
            case 9:
                objArr[0] = "visibility";
                break;
            case 8:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 25:
                objArr[0] = str2;
                break;
            case 10:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 11:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 15:
                objArr[0] = "overriddenDescriptors";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
            case 27:
            case 29:
                objArr[0] = "substitutor";
                break;
            case 23:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        String str3 = "newCopyBuilder";
        String str4 = "initialize";
        switch (i) {
            case 8:
                objArr[1] = str4;
                break;
            case 12:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 13:
                objArr[1] = "getModality";
                break;
            case 14:
                objArr[1] = "getVisibility";
                break;
            case 16:
                objArr[1] = "getTypeParameters";
                break;
            case 17:
                objArr[1] = "getValueParameters";
                break;
            case 18:
                objArr[1] = "getOriginal";
                break;
            case 19:
                objArr[1] = "getKind";
                break;
            case 21:
                objArr[1] = str3;
                break;
            case 24:
                objArr[1] = "copy";
                break;
            case 25:
                objArr[1] = "getSourceToUseForCopy";
                break;
            default:
                objArr[1] = str2;
                break;
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
                objArr[2] = str4;
                break;
            case 8:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 25:
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setReturnType";
                break;
            case 11:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 15:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = str3;
                break;
            case 23:
                objArr[2] = "doSubstitute";
                break;
            case 26:
            case 27:
            case 28:
            case 29:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        str = String.format(str, objArr);
        switch (i) {
            case 8:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 25:
                illegalStateException = new IllegalStateException(str);
                break;
            default:
                illegalStateException = new IllegalArgumentException(str);
                break;
        }
        throw illegalStateException;
    }

    @NotNull
    protected abstract FunctionDescriptorImpl createSubstitutedCopy(@NotNull DeclarationDescriptor declarationDescriptor, @Nullable FunctionDescriptor functionDescriptor, @NotNull CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, @Nullable Name name, @NotNull Annotations annotations, @NotNull SourceElement sourceElement);

    protected FunctionDescriptorImpl(@NotNull DeclarationDescriptor declarationDescriptor, @Nullable FunctionDescriptor functionDescriptor, @NotNull Annotations annotations, @NotNull Name name, @NotNull CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, @NotNull SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (callableMemberDescriptor$Kind == null) {
            $$$reportNull$$$0(3);
        }
        if (sourceElement == null) {
            $$$reportNull$$$0(4);
        }
        super(declarationDescriptor, annotations, name, sourceElement);
        this.visibility = Visibilities.UNKNOWN;
        this.isOperator = false;
        this.isInfix = false;
        this.isExternal = false;
        this.isInline = false;
        this.isTailrec = false;
        this.isExpect = false;
        this.isActual = false;
        this.isHiddenToOvercomeSignatureClash = false;
        this.isHiddenForResolutionEverywhereBesideSupercalls = false;
        this.isSuspend = false;
        this.hasStableParameterNames = true;
        this.hasSynthesizedParameterNames = false;
        this.overriddenFunctions = null;
        this.lazyOverriddenFunctionsTask = null;
        this.initialSignatureDescriptor = null;
        this.userDataMap = null;
        if (functionDescriptor == null) {
            functionDescriptor = this;
        }
        this.original = functionDescriptor;
        this.kind = callableMemberDescriptor$Kind;
    }

    @NotNull
    public FunctionDescriptorImpl initialize(@Nullable ReceiverParameterDescriptor receiverParameterDescriptor, @Nullable ReceiverParameterDescriptor receiverParameterDescriptor2, @NotNull List<? extends TypeParameterDescriptor> list, @NotNull List<ValueParameterDescriptor> list2, @Nullable KotlinType kotlinType, @Nullable Modality modality, @NotNull Visibility visibility) {
        if (list == null) {
            $$$reportNull$$$0(5);
        }
        if (list2 == null) {
            $$$reportNull$$$0(6);
        }
        if (visibility == null) {
            $$$reportNull$$$0(7);
        }
        this.typeParameters = CollectionsKt.toList(list);
        this.unsubstitutedValueParameters = CollectionsKt.toList(list2);
        this.unsubstitutedReturnType = kotlinType;
        this.modality = modality;
        this.visibility = visibility;
        this.extensionReceiverParameter = receiverParameterDescriptor;
        this.dispatchReceiverParameter = receiverParameterDescriptor2;
        receiverParameterDescriptor = null;
        Visibility visibility2 = null;
        while (true) {
            modality = " but position is ";
            if (visibility2 >= list.size()) {
                break;
            }
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) list.get(visibility2);
            if (typeParameterDescriptor.getIndex() == visibility2) {
                visibility2++;
            } else {
                list = new StringBuilder();
                list.append(typeParameterDescriptor);
                list.append(" index is ");
                list.append(typeParameterDescriptor.getIndex());
                list.append(modality);
                list.append(visibility2);
                throw new IllegalStateException(list.toString());
            }
        }
        while (receiverParameterDescriptor < list2.size()) {
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) list2.get(receiverParameterDescriptor);
            if (valueParameterDescriptor.getIndex() == receiverParameterDescriptor + 0) {
                receiverParameterDescriptor++;
            } else {
                list2 = new StringBuilder();
                list2.append(valueParameterDescriptor);
                list2.append("index is ");
                list2.append(valueParameterDescriptor.getIndex());
                list2.append(modality);
                list2.append(receiverParameterDescriptor);
                throw new IllegalStateException(list2.toString());
            }
        }
        return this;
    }

    public void setVisibility(@NotNull Visibility visibility) {
        if (visibility == null) {
            $$$reportNull$$$0(9);
        }
        this.visibility = visibility;
    }

    public void setOperator(boolean z) {
        this.isOperator = z;
    }

    public void setInfix(boolean z) {
        this.isInfix = z;
    }

    public void setExternal(boolean z) {
        this.isExternal = z;
    }

    public void setInline(boolean z) {
        this.isInline = z;
    }

    public void setTailrec(boolean z) {
        this.isTailrec = z;
    }

    public void setExpect(boolean z) {
        this.isExpect = z;
    }

    public void setActual(boolean z) {
        this.isActual = z;
    }

    private void setHiddenToOvercomeSignatureClash(boolean z) {
        this.isHiddenToOvercomeSignatureClash = z;
    }

    private void setHiddenForResolutionEverywhereBesideSupercalls(boolean z) {
        this.isHiddenForResolutionEverywhereBesideSupercalls = z;
    }

    public void setSuspend(boolean z) {
        this.isSuspend = z;
    }

    public void setReturnType(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            $$$reportNull$$$0(10);
        }
        this.unsubstitutedReturnType = kotlinType;
    }

    public void setHasStableParameterNames(boolean z) {
        this.hasStableParameterNames = z;
    }

    public void setHasSynthesizedParameterNames(boolean z) {
        this.hasSynthesizedParameterNames = z;
    }

    @Nullable
    public ReceiverParameterDescriptor getExtensionReceiverParameter() {
        return this.extensionReceiverParameter;
    }

    @Nullable
    public ReceiverParameterDescriptor getDispatchReceiverParameter() {
        return this.dispatchReceiverParameter;
    }

    @NotNull
    public Collection<? extends FunctionDescriptor> getOverriddenDescriptors() {
        performOverriddenLazyCalculationIfNeeded();
        Collection<? extends FunctionDescriptor> collection = this.overriddenFunctions;
        if (collection == null) {
            collection = Collections.emptyList();
        }
        if (collection == null) {
            $$$reportNull$$$0(12);
        }
        return collection;
    }

    private void performOverriddenLazyCalculationIfNeeded() {
        Function0 function0 = this.lazyOverriddenFunctionsTask;
        if (function0 != null) {
            this.overriddenFunctions = (Collection) function0.invoke();
            this.lazyOverriddenFunctionsTask = null;
        }
    }

    @NotNull
    public Modality getModality() {
        Modality modality = this.modality;
        if (modality == null) {
            $$$reportNull$$$0(13);
        }
        return modality;
    }

    @NotNull
    public Visibility getVisibility() {
        Visibility visibility = this.visibility;
        if (visibility == null) {
            $$$reportNull$$$0(14);
        }
        return visibility;
    }

    public boolean isOperator() {
        if (this.isOperator) {
            return true;
        }
        for (FunctionDescriptor isOperator : getOriginal().getOverriddenDescriptors()) {
            if (isOperator.isOperator()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInfix() {
        if (this.isInfix) {
            return true;
        }
        for (FunctionDescriptor isInfix : getOriginal().getOverriddenDescriptors()) {
            if (isInfix.isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isExternal() {
        return this.isExternal;
    }

    public boolean isInline() {
        return this.isInline;
    }

    public boolean isTailrec() {
        return this.isTailrec;
    }

    public boolean isSuspend() {
        return this.isSuspend;
    }

    public boolean isExpect() {
        return this.isExpect;
    }

    public boolean isActual() {
        return this.isActual;
    }

    public <V> V getUserData(UserDataKey<V> userDataKey) {
        Map map = this.userDataMap;
        if (map == null) {
            return null;
        }
        return map.get(userDataKey);
    }

    public boolean isHiddenToOvercomeSignatureClash() {
        return this.isHiddenToOvercomeSignatureClash;
    }

    public void setOverriddenDescriptors(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == null) {
            $$$reportNull$$$0(15);
        }
        this.overriddenFunctions = collection;
        collection = this.overriddenFunctions.iterator();
        while (collection.hasNext()) {
            if (((FunctionDescriptor) collection.next()).isHiddenForResolutionEverywhereBesideSupercalls()) {
                this.isHiddenForResolutionEverywhereBesideSupercalls = true;
                return;
            }
        }
    }

    @NotNull
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> list = this.typeParameters;
        if (list != null) {
            if (list == null) {
                $$$reportNull$$$0(16);
            }
            return list;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("typeParameters == null for ");
        stringBuilder.append(this);
        throw new IllegalStateException(stringBuilder.toString());
    }

    @NotNull
    public List<ValueParameterDescriptor> getValueParameters() {
        List<ValueParameterDescriptor> list = this.unsubstitutedValueParameters;
        if (list == null) {
            $$$reportNull$$$0(17);
        }
        return list;
    }

    public boolean hasStableParameterNames() {
        return this.hasStableParameterNames;
    }

    public boolean hasSynthesizedParameterNames() {
        return this.hasSynthesizedParameterNames;
    }

    public KotlinType getReturnType() {
        return this.unsubstitutedReturnType;
    }

    @NotNull
    public FunctionDescriptor getOriginal() {
        FunctionDescriptorImpl functionDescriptorImpl = this.original;
        FunctionDescriptor original = functionDescriptorImpl == this ? this : functionDescriptorImpl.getOriginal();
        if (original == null) {
            $$$reportNull$$$0(18);
        }
        return original;
    }

    @NotNull
    public CallableMemberDescriptor$Kind getKind() {
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind = this.kind;
        if (callableMemberDescriptor$Kind == null) {
            $$$reportNull$$$0(19);
        }
        return callableMemberDescriptor$Kind;
    }

    public FunctionDescriptor substitute(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            $$$reportNull$$$0(20);
        }
        if (typeSubstitutor.isEmpty()) {
            return this;
        }
        return newCopyBuilder(typeSubstitutor).setOriginal(getOriginal()).setPreserveSourceElement().setJustForTypeSubstitution(true).build();
    }

    public boolean isHiddenForResolutionEverywhereBesideSupercalls() {
        return this.isHiddenForResolutionEverywhereBesideSupercalls;
    }

    @NotNull
    public FunctionDescriptor$CopyBuilder<? extends FunctionDescriptor> newCopyBuilder() {
        FunctionDescriptor$CopyBuilder newCopyBuilder = newCopyBuilder(TypeSubstitutor.EMPTY);
        if (newCopyBuilder == null) {
            $$$reportNull$$$0(21);
        }
        return newCopyBuilder;
    }

    @NotNull
    protected FunctionDescriptorImpl$CopyConfiguration newCopyBuilder(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            $$$reportNull$$$0(22);
        }
        return new FunctionDescriptorImpl$CopyConfiguration(this, typeSubstitutor.getSubstitution(), getContainingDeclaration(), getModality(), getVisibility(), getKind(), getValueParameters(), getExtensionReceiverParameter(), getReturnType(), null);
    }

    @Nullable
    protected FunctionDescriptor doSubstitute(@NotNull FunctionDescriptorImpl$CopyConfiguration functionDescriptorImpl$CopyConfiguration) {
        FunctionDescriptorImpl functionDescriptorImpl = this;
        FunctionDescriptorImpl$CopyConfiguration functionDescriptorImpl$CopyConfiguration2 = functionDescriptorImpl$CopyConfiguration;
        if (functionDescriptorImpl$CopyConfiguration2 == null) {
            $$$reportNull$$$0(23);
        }
        boolean[] zArr = new boolean[1];
        Annotations composeAnnotations = FunctionDescriptorImpl$CopyConfiguration.access$100(functionDescriptorImpl$CopyConfiguration) != null ? AnnotationsKt.composeAnnotations(getAnnotations(), FunctionDescriptorImpl$CopyConfiguration.access$100(functionDescriptorImpl$CopyConfiguration)) : getAnnotations();
        DeclarationDescriptor declarationDescriptor = functionDescriptorImpl$CopyConfiguration2.newOwner;
        FunctionDescriptor functionDescriptor = functionDescriptorImpl$CopyConfiguration2.original;
        FunctionDescriptor createSubstitutedCopy = createSubstitutedCopy(declarationDescriptor, functionDescriptor, functionDescriptorImpl$CopyConfiguration2.kind, functionDescriptorImpl$CopyConfiguration2.name, composeAnnotations, getSourceToUseForCopy(functionDescriptorImpl$CopyConfiguration2.preserveSourceElement, functionDescriptor));
        List typeParameters = FunctionDescriptorImpl$CopyConfiguration.access$200(functionDescriptorImpl$CopyConfiguration) == null ? getTypeParameters() : FunctionDescriptorImpl$CopyConfiguration.access$200(functionDescriptorImpl$CopyConfiguration);
        zArr[0] = zArr[0] | (typeParameters.isEmpty() ^ 1);
        List arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor substituteTypeParameters = DescriptorSubstitutor.substituteTypeParameters(typeParameters, functionDescriptorImpl$CopyConfiguration2.substitution, createSubstitutedCopy, arrayList, zArr);
        if (substituteTypeParameters == null) {
            return null;
        }
        ReceiverParameterDescriptorImpl receiverParameterDescriptorImpl;
        ReceiverParameterDescriptor receiverParameterDescriptor;
        ValueDescriptor valueDescriptor = functionDescriptorImpl$CopyConfiguration2.newExtensionReceiverParameter;
        if (valueDescriptor != null) {
            KotlinType substitute = substituteTypeParameters.substitute(valueDescriptor.getType(), Variance.IN_VARIANCE);
            if (substitute == null) {
                return null;
            }
            ReceiverParameterDescriptorImpl receiverParameterDescriptorImpl2 = new ReceiverParameterDescriptorImpl(createSubstitutedCopy, new ExtensionReceiver(createSubstitutedCopy, substitute, functionDescriptorImpl$CopyConfiguration2.newExtensionReceiverParameter.getValue()), functionDescriptorImpl$CopyConfiguration2.newExtensionReceiverParameter.getAnnotations());
            zArr[0] = (substitute != functionDescriptorImpl$CopyConfiguration2.newExtensionReceiverParameter.getType() ? 1 : 0) | zArr[0];
            receiverParameterDescriptorImpl = receiverParameterDescriptorImpl2;
        } else {
            receiverParameterDescriptorImpl = null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptor2 = functionDescriptorImpl$CopyConfiguration2.dispatchReceiverParameter;
        if (receiverParameterDescriptor2 != null) {
            receiverParameterDescriptor2 = receiverParameterDescriptor2.substitute(substituteTypeParameters);
            if (receiverParameterDescriptor2 == null) {
                return null;
            }
            zArr[0] = zArr[0] | (receiverParameterDescriptor2 != functionDescriptorImpl$CopyConfiguration2.dispatchReceiverParameter ? 1 : 0);
            receiverParameterDescriptor = receiverParameterDescriptor2;
        } else {
            receiverParameterDescriptor = null;
        }
        typeParameters = getSubstitutedValueParameters(createSubstitutedCopy, functionDescriptorImpl$CopyConfiguration2.newValueParameterDescriptors, substituteTypeParameters, functionDescriptorImpl$CopyConfiguration2.dropOriginalInContainingParts, functionDescriptorImpl$CopyConfiguration2.preserveSourceElement, zArr);
        if (typeParameters == null) {
            return null;
        }
        KotlinType substitute2 = substituteTypeParameters.substitute(functionDescriptorImpl$CopyConfiguration2.newReturnType, Variance.OUT_VARIANCE);
        if (substitute2 == null) {
            return null;
        }
        zArr[0] = zArr[0] | (substitute2 != functionDescriptorImpl$CopyConfiguration2.newReturnType ? 1 : 0);
        if (!zArr[0] && functionDescriptorImpl$CopyConfiguration2.justForTypeSubstitution) {
            return functionDescriptorImpl;
        }
        TypeSubstitutor typeSubstitutor = substituteTypeParameters;
        createSubstitutedCopy.initialize(receiverParameterDescriptorImpl, receiverParameterDescriptor, arrayList, typeParameters, substitute2, functionDescriptorImpl$CopyConfiguration2.newModality, functionDescriptorImpl$CopyConfiguration2.newVisibility);
        createSubstitutedCopy.setOperator(functionDescriptorImpl.isOperator);
        createSubstitutedCopy.setInfix(functionDescriptorImpl.isInfix);
        createSubstitutedCopy.setExternal(functionDescriptorImpl.isExternal);
        createSubstitutedCopy.setInline(functionDescriptorImpl.isInline);
        createSubstitutedCopy.setTailrec(functionDescriptorImpl.isTailrec);
        createSubstitutedCopy.setSuspend(functionDescriptorImpl.isSuspend);
        createSubstitutedCopy.setExpect(functionDescriptorImpl.isExpect);
        createSubstitutedCopy.setActual(functionDescriptorImpl.isActual);
        createSubstitutedCopy.setHasStableParameterNames(functionDescriptorImpl.hasStableParameterNames);
        createSubstitutedCopy.setHiddenToOvercomeSignatureClash(FunctionDescriptorImpl$CopyConfiguration.access$300(functionDescriptorImpl$CopyConfiguration));
        createSubstitutedCopy.setHiddenForResolutionEverywhereBesideSupercalls(FunctionDescriptorImpl$CopyConfiguration.access$400(functionDescriptorImpl$CopyConfiguration));
        createSubstitutedCopy.setHasSynthesizedParameterNames(FunctionDescriptorImpl$CopyConfiguration.access$500(functionDescriptorImpl$CopyConfiguration) != null ? FunctionDescriptorImpl$CopyConfiguration.access$500(functionDescriptorImpl$CopyConfiguration).booleanValue() : functionDescriptorImpl.hasSynthesizedParameterNames);
        if (!(FunctionDescriptorImpl$CopyConfiguration.access$600(functionDescriptorImpl$CopyConfiguration).isEmpty() && functionDescriptorImpl.userDataMap == null)) {
            Map access$600 = FunctionDescriptorImpl$CopyConfiguration.access$600(functionDescriptorImpl$CopyConfiguration);
            Map map = functionDescriptorImpl.userDataMap;
            if (map != null) {
                for (Entry entry : map.entrySet()) {
                    if (!access$600.containsKey(entry.getKey())) {
                        access$600.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (access$600.size() == 1) {
                createSubstitutedCopy.userDataMap = Collections.singletonMap(access$600.keySet().iterator().next(), access$600.values().iterator().next());
            } else {
                createSubstitutedCopy.userDataMap = access$600;
            }
        }
        if (functionDescriptorImpl$CopyConfiguration2.signatureChange || getInitialSignatureDescriptor() != null) {
            createSubstitutedCopy.setInitialSignatureDescriptor((getInitialSignatureDescriptor() != null ? getInitialSignatureDescriptor() : functionDescriptorImpl).substitute(typeSubstitutor));
        }
        if (functionDescriptorImpl$CopyConfiguration2.copyOverrides && !getOriginal().getOverriddenDescriptors().isEmpty()) {
            if (functionDescriptorImpl$CopyConfiguration2.substitution.isEmpty()) {
                Function0 function0 = functionDescriptorImpl.lazyOverriddenFunctionsTask;
                if (function0 != null) {
                    createSubstitutedCopy.lazyOverriddenFunctionsTask = function0;
                } else {
                    createSubstitutedCopy.setOverriddenDescriptors(getOverriddenDescriptors());
                }
            } else {
                createSubstitutedCopy.lazyOverriddenFunctionsTask = new FunctionDescriptorImpl$1(functionDescriptorImpl, typeSubstitutor);
            }
        }
        return createSubstitutedCopy;
    }

    @NotNull
    public FunctionDescriptor copy(DeclarationDescriptor declarationDescriptor, Modality modality, Visibility visibility, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, boolean z) {
        declarationDescriptor = newCopyBuilder().setOwner(declarationDescriptor).setModality(modality).setVisibility(visibility).setKind(callableMemberDescriptor$Kind).setCopyOverrides(z).build();
        if (declarationDescriptor == null) {
            $$$reportNull$$$0(24);
        }
        return declarationDescriptor;
    }

    @NotNull
    private SourceElement getSourceToUseForCopy(boolean z, @Nullable FunctionDescriptor functionDescriptor) {
        if (z) {
            if (functionDescriptor == null) {
                functionDescriptor = getOriginal();
            }
            z = functionDescriptor.getSource();
        } else {
            z = SourceElement.NO_SOURCE;
        }
        if (!z) {
            $$$reportNull$$$0(25);
        }
        return z;
    }

    public <R, D> R accept(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d) {
        return declarationDescriptorVisitor.visitFunctionDescriptor(this, d);
    }

    @Nullable
    public static List<ValueParameterDescriptor> getSubstitutedValueParameters(FunctionDescriptor functionDescriptor, @NotNull List<ValueParameterDescriptor> list, @NotNull TypeSubstitutor typeSubstitutor) {
        if (list == null) {
            $$$reportNull$$$0(26);
        }
        if (typeSubstitutor == null) {
            $$$reportNull$$$0(27);
        }
        return getSubstitutedValueParameters(functionDescriptor, list, typeSubstitutor, false, false, null);
    }

    @Nullable
    public static List<ValueParameterDescriptor> getSubstitutedValueParameters(FunctionDescriptor functionDescriptor, @NotNull List<ValueParameterDescriptor> list, @NotNull TypeSubstitutor typeSubstitutor, boolean z, boolean z2, @Nullable boolean[] zArr) {
        TypeSubstitutor typeSubstitutor2 = typeSubstitutor;
        if (list == null) {
            $$$reportNull$$$0(28);
        }
        if (typeSubstitutor2 == null) {
            $$$reportNull$$$0(29);
        }
        List<ValueParameterDescriptor> arrayList = new ArrayList(list.size());
        for (ValueParameterDescriptor valueParameterDescriptor : list) {
            KotlinType kotlinType;
            KotlinType substitute = typeSubstitutor2.substitute(valueParameterDescriptor.getType(), Variance.IN_VARIANCE);
            KotlinType varargElementType = valueParameterDescriptor.getVarargElementType();
            if (varargElementType == null) {
                kotlinType = null;
            } else {
                kotlinType = typeSubstitutor2.substitute(varargElementType, Variance.IN_VARIANCE);
            }
            if (substitute == null) {
                return null;
            }
            if (!((substitute == valueParameterDescriptor.getType() && varargElementType == kotlinType) || zArr == null)) {
                zArr[0] = true;
            }
            arrayList.add(ValueParameterDescriptorImpl.createWithDestructuringDeclarations(functionDescriptor, z ? null : valueParameterDescriptor, valueParameterDescriptor.getIndex(), valueParameterDescriptor.getAnnotations(), valueParameterDescriptor.getName(), substitute, valueParameterDescriptor.declaresDefaultValue(), valueParameterDescriptor.isCrossinline(), valueParameterDescriptor.isNoinline(), kotlinType, z2 ? valueParameterDescriptor.getSource() : SourceElement.NO_SOURCE, valueParameterDescriptor instanceof WithDestructuringDeclaration ? new FunctionDescriptorImpl$2(((WithDestructuringDeclaration) valueParameterDescriptor).getDestructuringVariables()) : null));
        }
        return arrayList;
    }

    @Nullable
    public FunctionDescriptor getInitialSignatureDescriptor() {
        return this.initialSignatureDescriptor;
    }

    private void setInitialSignatureDescriptor(@Nullable FunctionDescriptor functionDescriptor) {
        this.initialSignatureDescriptor = functionDescriptor;
    }

    public <V> void putInUserDataMap(UserDataKey<V> userDataKey, Object obj) {
        if (this.userDataMap == null) {
            this.userDataMap = new LinkedHashMap();
        }
        this.userDataMap.put(userDataKey, obj);
    }
}
