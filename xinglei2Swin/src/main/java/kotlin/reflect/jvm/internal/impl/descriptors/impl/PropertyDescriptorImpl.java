package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.slzhibo.library.utils.LogConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor.UserDataKey;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PropertyDescriptorImpl extends VariableDescriptorWithInitializerImpl implements PropertyDescriptor {
    private FieldDescriptor backingField;
    private FieldDescriptor delegateField;
    private ReceiverParameterDescriptor dispatchReceiverParameter;
    private ReceiverParameterDescriptor extensionReceiverParameter;
    private PropertyGetterDescriptorImpl getter;
    private final boolean isActual;
    private final boolean isConst;
    private final boolean isDelegated;
    private final boolean isExpect;
    private final boolean isExternal;
    private final CallableMemberDescriptor$Kind kind;
    private final boolean lateInit;
    private final Modality modality;
    private final PropertyDescriptor original;
    private Collection<? extends PropertyDescriptor> overriddenProperties;
    private PropertySetterDescriptor setter;
    private boolean setterProjectedOut;
    private List<TypeParameterDescriptor> typeParameters;
    private Visibility visibility;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str;
        int i2;
        IllegalArgumentException illegalArgumentException;
        if (!(i == 23 || i == 33 || i == 34 || i == 36 || i == 37)) {
            switch (i) {
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        }
        str = "@NotNull method %s.%s must not return null";
        if (!(i == 23 || i == 33 || i == 34 || i == 36 || i == 37)) {
            switch (i) {
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                    break;
                default:
                    i2 = 3;
                    break;
            }
        }
        i2 = 2;
        Object[] objArr = new Object[i2];
        String str2 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
        switch (i) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 16:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 30:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 32:
                objArr[0] = LogConstants.ENTER_SOURCE;
                break;
            case 14:
                objArr[0] = "outType";
                break;
            case 15:
                objArr[0] = "typeParameters";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 33:
            case 34:
            case 36:
            case 37:
                objArr[0] = str2;
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
                objArr[0] = "copyConfiguration";
                break;
            case 25:
                objArr[0] = "substitutor";
                break;
            case 26:
                objArr[0] = "accessorDescriptor";
                break;
            case 27:
                objArr[0] = "newOwner";
                break;
            case 28:
                objArr[0] = "newModality";
                break;
            case 29:
                objArr[0] = "newVisibility";
                break;
            case 31:
                objArr[0] = "newName";
                break;
            case 35:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i == 23) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i == 33) {
            objArr[1] = "getOriginal";
        } else if (i == 34) {
            objArr[1] = "getKind";
        } else if (i == 36) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i != 37) {
            switch (i) {
                case 17:
                    objArr[1] = "getTypeParameters";
                    break;
                case 18:
                    objArr[1] = "getReturnType";
                    break;
                case 19:
                    objArr[1] = "getModality";
                    break;
                case 20:
                    objArr[1] = "getVisibility";
                    break;
                case 21:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = str2;
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
            case 15:
                objArr[2] = "setType";
                break;
            case 16:
                objArr[2] = "setVisibility";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 33:
            case 34:
            case 36:
            case 37:
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "doSubstitute";
                break;
            case 25:
            case 26:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 35:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        str = String.format(str, objArr);
        if (!(i == 23 || i == 33 || i == 34 || i == 36 || i == 37)) {
            switch (i) {
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                    break;
                default:
                    illegalArgumentException = new IllegalArgumentException(str);
                    break;
            }
        }
        illegalArgumentException = new IllegalStateException(str);
        throw illegalArgumentException;
    }

    @Nullable
    public <V> V getUserData(UserDataKey<V> userDataKey) {
        return null;
    }

    protected PropertyDescriptorImpl(@NotNull DeclarationDescriptor declarationDescriptor, @Nullable PropertyDescriptor propertyDescriptor, @NotNull Annotations annotations, @NotNull Modality modality, @NotNull Visibility visibility, boolean z, @NotNull Name name, @NotNull CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, @NotNull SourceElement sourceElement, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        PropertyDescriptorImpl propertyDescriptorImpl = this;
        Modality modality2 = modality;
        Visibility visibility2 = visibility;
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind2 = callableMemberDescriptor$Kind;
        if (declarationDescriptor == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (modality2 == null) {
            $$$reportNull$$$0(2);
        }
        if (visibility2 == null) {
            $$$reportNull$$$0(3);
        }
        if (name == null) {
            $$$reportNull$$$0(4);
        }
        if (callableMemberDescriptor$Kind2 == null) {
            $$$reportNull$$$0(5);
        }
        if (sourceElement == null) {
            $$$reportNull$$$0(6);
        }
        super(declarationDescriptor, annotations, name, null, z, sourceElement);
        propertyDescriptorImpl.overriddenProperties = null;
        propertyDescriptorImpl.modality = modality2;
        propertyDescriptorImpl.visibility = visibility2;
        propertyDescriptorImpl.original = propertyDescriptor == null ? propertyDescriptorImpl : propertyDescriptor;
        propertyDescriptorImpl.kind = callableMemberDescriptor$Kind2;
        propertyDescriptorImpl.lateInit = z2;
        propertyDescriptorImpl.isConst = z3;
        propertyDescriptorImpl.isExpect = z4;
        propertyDescriptorImpl.isActual = z5;
        propertyDescriptorImpl.isExternal = z6;
        propertyDescriptorImpl.isDelegated = z7;
    }

    @NotNull
    public static PropertyDescriptorImpl create(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Annotations annotations, @NotNull Modality modality, @NotNull Visibility visibility, boolean z, @NotNull Name name, @NotNull CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, @NotNull SourceElement sourceElement, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        if (declarationDescriptor == null) {
            $$$reportNull$$$0(7);
        }
        if (annotations == null) {
            $$$reportNull$$$0(8);
        }
        if (modality == null) {
            $$$reportNull$$$0(9);
        }
        if (visibility == null) {
            $$$reportNull$$$0(10);
        }
        if (name == null) {
            $$$reportNull$$$0(11);
        }
        if (callableMemberDescriptor$Kind == null) {
            $$$reportNull$$$0(12);
        }
        if (sourceElement == null) {
            $$$reportNull$$$0(13);
        }
        return new PropertyDescriptorImpl(declarationDescriptor, null, annotations, modality, visibility, z, name, callableMemberDescriptor$Kind, sourceElement, z2, z3, z4, z5, z6, z7);
    }

    public void setType(@NotNull KotlinType kotlinType, @NotNull List<? extends TypeParameterDescriptor> list, @Nullable ReceiverParameterDescriptor receiverParameterDescriptor, @Nullable ReceiverParameterDescriptor receiverParameterDescriptor2) {
        if (kotlinType == null) {
            $$$reportNull$$$0(14);
        }
        if (list == null) {
            $$$reportNull$$$0(15);
        }
        setOutType(kotlinType);
        this.typeParameters = new ArrayList(list);
        this.extensionReceiverParameter = receiverParameterDescriptor2;
        this.dispatchReceiverParameter = receiverParameterDescriptor;
    }

    public void initialize(@Nullable PropertyGetterDescriptorImpl propertyGetterDescriptorImpl, @Nullable PropertySetterDescriptor propertySetterDescriptor) {
        initialize(propertyGetterDescriptorImpl, propertySetterDescriptor, null, null);
    }

    public void initialize(@Nullable PropertyGetterDescriptorImpl propertyGetterDescriptorImpl, @Nullable PropertySetterDescriptor propertySetterDescriptor, @Nullable FieldDescriptor fieldDescriptor, @Nullable FieldDescriptor fieldDescriptor2) {
        this.getter = propertyGetterDescriptorImpl;
        this.setter = propertySetterDescriptor;
        this.backingField = fieldDescriptor;
        this.delegateField = fieldDescriptor2;
    }

    public void setSetterProjectedOut(boolean z) {
        this.setterProjectedOut = z;
    }

    public void setVisibility(@NotNull Visibility visibility) {
        if (visibility == null) {
            $$$reportNull$$$0(16);
        }
        this.visibility = visibility;
    }

    @NotNull
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> list = this.typeParameters;
        if (list != null) {
            if (list == null) {
                $$$reportNull$$$0(17);
            }
            return list;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("typeParameters == null for ");
        stringBuilder.append(toString());
        throw new IllegalStateException(stringBuilder.toString());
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
    public KotlinType getReturnType() {
        KotlinType type = getType();
        if (type == null) {
            $$$reportNull$$$0(18);
        }
        return type;
    }

    @NotNull
    public Modality getModality() {
        Modality modality = this.modality;
        if (modality == null) {
            $$$reportNull$$$0(19);
        }
        return modality;
    }

    @NotNull
    public Visibility getVisibility() {
        Visibility visibility = this.visibility;
        if (visibility == null) {
            $$$reportNull$$$0(20);
        }
        return visibility;
    }

    @Nullable
    public PropertyGetterDescriptorImpl getGetter() {
        return this.getter;
    }

    @Nullable
    public PropertySetterDescriptor getSetter() {
        return this.setter;
    }

    public boolean isSetterProjectedOut() {
        return this.setterProjectedOut;
    }

    public boolean isLateInit() {
        return this.lateInit;
    }

    public boolean isConst() {
        return this.isConst;
    }

    public boolean isExternal() {
        return this.isExternal;
    }

    public boolean isDelegated() {
        return this.isDelegated;
    }

    @NotNull
    public List<PropertyAccessorDescriptor> getAccessors() {
        List<PropertyAccessorDescriptor> arrayList = new ArrayList(2);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = this.getter;
        if (propertyGetterDescriptorImpl != null) {
            arrayList.add(propertyGetterDescriptorImpl);
        }
        PropertySetterDescriptor propertySetterDescriptor = this.setter;
        if (propertySetterDescriptor != null) {
            arrayList.add(propertySetterDescriptor);
        }
        return arrayList;
    }

    public PropertyDescriptor substitute(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            $$$reportNull$$$0(22);
        }
        if (typeSubstitutor.isEmpty()) {
            return this;
        }
        return newCopyBuilder().setSubstitution(typeSubstitutor.getSubstitution()).setOriginal(getOriginal()).build();
    }

    @NotNull
    public PropertyDescriptorImpl$CopyConfiguration newCopyBuilder() {
        return new PropertyDescriptorImpl$CopyConfiguration(this);
    }

    @NotNull
    private SourceElement getSourceToUseForCopy(boolean z, @Nullable PropertyDescriptor propertyDescriptor) {
        if (z) {
            if (propertyDescriptor == null) {
                propertyDescriptor = getOriginal();
            }
            z = propertyDescriptor.getSource();
        } else {
            z = SourceElement.NO_SOURCE;
        }
        if (!z) {
            $$$reportNull$$$0(23);
        }
        return z;
    }

    @Nullable
    protected PropertyDescriptor doSubstitute(@NotNull PropertyDescriptorImpl$CopyConfiguration propertyDescriptorImpl$CopyConfiguration) {
        VariableDescriptorWithInitializerImpl variableDescriptorWithInitializerImpl = this;
        if (propertyDescriptorImpl$CopyConfiguration == null) {
            $$$reportNull$$$0(24);
        }
        PropertyDescriptor createSubstitutedCopy = createSubstitutedCopy(PropertyDescriptorImpl$CopyConfiguration.access$100(propertyDescriptorImpl$CopyConfiguration), PropertyDescriptorImpl$CopyConfiguration.access$200(propertyDescriptorImpl$CopyConfiguration), PropertyDescriptorImpl$CopyConfiguration.access$300(propertyDescriptorImpl$CopyConfiguration), PropertyDescriptorImpl$CopyConfiguration.access$400(propertyDescriptorImpl$CopyConfiguration), PropertyDescriptorImpl$CopyConfiguration.access$500(propertyDescriptorImpl$CopyConfiguration), PropertyDescriptorImpl$CopyConfiguration.access$600(propertyDescriptorImpl$CopyConfiguration), getSourceToUseForCopy(PropertyDescriptorImpl$CopyConfiguration.access$700(propertyDescriptorImpl$CopyConfiguration), PropertyDescriptorImpl$CopyConfiguration.access$400(propertyDescriptorImpl$CopyConfiguration)));
        List typeParameters = PropertyDescriptorImpl$CopyConfiguration.access$800(propertyDescriptorImpl$CopyConfiguration) == null ? getTypeParameters() : PropertyDescriptorImpl$CopyConfiguration.access$800(propertyDescriptorImpl$CopyConfiguration);
        List arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor substituteTypeParameters = DescriptorSubstitutor.substituteTypeParameters(typeParameters, PropertyDescriptorImpl$CopyConfiguration.access$900(propertyDescriptorImpl$CopyConfiguration), createSubstitutedCopy, arrayList);
        KotlinType substitute = substituteTypeParameters.substitute(PropertyDescriptorImpl$CopyConfiguration.access$1000(propertyDescriptorImpl$CopyConfiguration), Variance.OUT_VARIANCE);
        FieldDescriptor fieldDescriptor = null;
        if (substitute == null) {
            return null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptorImpl;
        PropertyAccessorDescriptorImpl propertyAccessorDescriptorImpl;
        PropertySetterDescriptor propertySetterDescriptor;
        ReceiverParameterDescriptor access$1100 = PropertyDescriptorImpl$CopyConfiguration.access$1100(propertyDescriptorImpl$CopyConfiguration);
        if (access$1100 != null) {
            access$1100 = access$1100.substitute(substituteTypeParameters);
            if (access$1100 == null) {
                return null;
            }
        }
        access$1100 = null;
        ValueDescriptor valueDescriptor = variableDescriptorWithInitializerImpl.extensionReceiverParameter;
        if (valueDescriptor != null) {
            KotlinType substitute2 = substituteTypeParameters.substitute(valueDescriptor.getType(), Variance.IN_VARIANCE);
            if (substitute2 == null) {
                return null;
            }
            receiverParameterDescriptorImpl = new ReceiverParameterDescriptorImpl(createSubstitutedCopy, new ExtensionReceiver(createSubstitutedCopy, substitute2, variableDescriptorWithInitializerImpl.extensionReceiverParameter.getValue()), variableDescriptorWithInitializerImpl.extensionReceiverParameter.getAnnotations());
        } else {
            receiverParameterDescriptorImpl = null;
        }
        createSubstitutedCopy.setType(substitute, arrayList, access$1100, receiverParameterDescriptorImpl);
        AnnotatedImpl annotatedImpl = variableDescriptorWithInitializerImpl.getter;
        if (annotatedImpl == null) {
            propertyAccessorDescriptorImpl = null;
        } else {
            PropertyAccessorDescriptorImpl propertyGetterDescriptorImpl = new PropertyGetterDescriptorImpl(createSubstitutedCopy, annotatedImpl.getAnnotations(), PropertyDescriptorImpl$CopyConfiguration.access$200(propertyDescriptorImpl$CopyConfiguration), normalizeVisibility(variableDescriptorWithInitializerImpl.getter.getVisibility(), PropertyDescriptorImpl$CopyConfiguration.access$500(propertyDescriptorImpl$CopyConfiguration)), variableDescriptorWithInitializerImpl.getter.isDefault(), variableDescriptorWithInitializerImpl.getter.isExternal(), variableDescriptorWithInitializerImpl.getter.isInline(), PropertyDescriptorImpl$CopyConfiguration.access$500(propertyDescriptorImpl$CopyConfiguration), propertyDescriptorImpl$CopyConfiguration.getOriginalGetter(), SourceElement.NO_SOURCE);
        }
        if (propertyAccessorDescriptorImpl != null) {
            KotlinType returnType = variableDescriptorWithInitializerImpl.getter.getReturnType();
            propertyAccessorDescriptorImpl.setInitialSignatureDescriptor(getSubstitutedInitialSignatureDescriptor(substituteTypeParameters, variableDescriptorWithInitializerImpl.getter));
            propertyAccessorDescriptorImpl.initialize(returnType != null ? substituteTypeParameters.substitute(returnType, Variance.OUT_VARIANCE) : null);
        }
        Annotated annotated = variableDescriptorWithInitializerImpl.setter;
        if (annotated == null) {
            propertySetterDescriptor = null;
        } else {
            PropertySetterDescriptor propertySetterDescriptorImpl = new PropertySetterDescriptorImpl(createSubstitutedCopy, annotated.getAnnotations(), PropertyDescriptorImpl$CopyConfiguration.access$200(propertyDescriptorImpl$CopyConfiguration), normalizeVisibility(variableDescriptorWithInitializerImpl.setter.getVisibility(), PropertyDescriptorImpl$CopyConfiguration.access$500(propertyDescriptorImpl$CopyConfiguration)), variableDescriptorWithInitializerImpl.setter.isDefault(), variableDescriptorWithInitializerImpl.setter.isExternal(), variableDescriptorWithInitializerImpl.setter.isInline(), PropertyDescriptorImpl$CopyConfiguration.access$500(propertyDescriptorImpl$CopyConfiguration), propertyDescriptorImpl$CopyConfiguration.getOriginalSetter(), SourceElement.NO_SOURCE);
        }
        if (propertySetterDescriptor != null) {
            arrayList = FunctionDescriptorImpl.getSubstitutedValueParameters(propertySetterDescriptor, variableDescriptorWithInitializerImpl.setter.getValueParameters(), substituteTypeParameters, false, false, null);
            if (arrayList == null) {
                createSubstitutedCopy.setSetterProjectedOut(true);
                arrayList = Collections.singletonList(PropertySetterDescriptorImpl.createSetterParameter(propertySetterDescriptor, DescriptorUtilsKt.getBuiltIns(PropertyDescriptorImpl$CopyConfiguration.access$100(propertyDescriptorImpl$CopyConfiguration)).getNothingType(), ((ValueParameterDescriptor) variableDescriptorWithInitializerImpl.setter.getValueParameters().get(0)).getAnnotations()));
            }
            if (arrayList.size() == 1) {
                propertySetterDescriptor.setInitialSignatureDescriptor(getSubstitutedInitialSignatureDescriptor(substituteTypeParameters, variableDescriptorWithInitializerImpl.setter));
                propertySetterDescriptor.initialize((ValueParameterDescriptor) arrayList.get(0));
            } else {
                throw new IllegalStateException();
            }
        }
        annotated = variableDescriptorWithInitializerImpl.backingField;
        FieldDescriptor fieldDescriptorImpl = annotated == null ? null : new FieldDescriptorImpl(annotated.getAnnotations(), createSubstitutedCopy);
        annotated = variableDescriptorWithInitializerImpl.delegateField;
        if (annotated != null) {
            fieldDescriptor = new FieldDescriptorImpl(annotated.getAnnotations(), createSubstitutedCopy);
        }
        createSubstitutedCopy.initialize(propertyAccessorDescriptorImpl, propertySetterDescriptor, fieldDescriptorImpl, fieldDescriptor);
        if (PropertyDescriptorImpl$CopyConfiguration.access$1200(propertyDescriptorImpl$CopyConfiguration)) {
            Collection create = SmartSet.create();
            for (PropertyDescriptor substitute3 : getOverriddenDescriptors()) {
                create.add(substitute3.substitute(substituteTypeParameters));
            }
            createSubstitutedCopy.setOverriddenDescriptors(create);
        }
        if (isConst()) {
            NullableLazyValue nullableLazyValue = variableDescriptorWithInitializerImpl.compileTimeInitializer;
            if (nullableLazyValue != null) {
                createSubstitutedCopy.setCompileTimeInitializer(nullableLazyValue);
            }
        }
        return createSubstitutedCopy;
    }

    private static Visibility normalizeVisibility(Visibility visibility, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind) {
        return (callableMemberDescriptor$Kind != CallableMemberDescriptor$Kind.FAKE_OVERRIDE || Visibilities.isPrivate(visibility.normalize()) == null) ? visibility : Visibilities.INVISIBLE_FAKE;
    }

    private static FunctionDescriptor getSubstitutedInitialSignatureDescriptor(@NotNull TypeSubstitutor typeSubstitutor, @NotNull PropertyAccessorDescriptor propertyAccessorDescriptor) {
        if (typeSubstitutor == null) {
            $$$reportNull$$$0(25);
        }
        if (propertyAccessorDescriptor == null) {
            $$$reportNull$$$0(26);
        }
        return propertyAccessorDescriptor.getInitialSignatureDescriptor() != null ? propertyAccessorDescriptor.getInitialSignatureDescriptor().substitute(typeSubstitutor) : null;
    }

    @NotNull
    protected PropertyDescriptorImpl createSubstitutedCopy(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Modality modality, @NotNull Visibility visibility, @Nullable PropertyDescriptor propertyDescriptor, @NotNull CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, @NotNull Name name, @NotNull SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            $$$reportNull$$$0(27);
        }
        if (modality == null) {
            $$$reportNull$$$0(28);
        }
        if (visibility == null) {
            $$$reportNull$$$0(29);
        }
        if (callableMemberDescriptor$Kind == null) {
            $$$reportNull$$$0(30);
        }
        if (name == null) {
            $$$reportNull$$$0(31);
        }
        if (sourceElement == null) {
            $$$reportNull$$$0(32);
        }
        return new PropertyDescriptorImpl(declarationDescriptor, propertyDescriptor, getAnnotations(), modality, visibility, isVar(), name, callableMemberDescriptor$Kind, sourceElement, isLateInit(), isConst(), isExpect(), isActual(), isExternal(), isDelegated());
    }

    public <R, D> R accept(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d) {
        return declarationDescriptorVisitor.visitPropertyDescriptor(this, d);
    }

    @NotNull
    public PropertyDescriptor getOriginal() {
        PropertyDescriptorImpl propertyDescriptorImpl = this.original;
        PropertyDescriptor original = propertyDescriptorImpl == this ? this : propertyDescriptorImpl.getOriginal();
        if (original == null) {
            $$$reportNull$$$0(33);
        }
        return original;
    }

    @NotNull
    public CallableMemberDescriptor$Kind getKind() {
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind = this.kind;
        if (callableMemberDescriptor$Kind == null) {
            $$$reportNull$$$0(34);
        }
        return callableMemberDescriptor$Kind;
    }

    public boolean isExpect() {
        return this.isExpect;
    }

    public boolean isActual() {
        return this.isActual;
    }

    @Nullable
    public FieldDescriptor getBackingField() {
        return this.backingField;
    }

    @Nullable
    public FieldDescriptor getDelegateField() {
        return this.delegateField;
    }

    public void setOverriddenDescriptors(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == null) {
            $$$reportNull$$$0(35);
        }
        this.overriddenProperties = collection;
    }

    @NotNull
    public Collection<? extends PropertyDescriptor> getOverriddenDescriptors() {
        Collection<? extends PropertyDescriptor> collection = this.overriddenProperties;
        if (collection == null) {
            collection = Collections.emptyList();
        }
        if (collection == null) {
            $$$reportNull$$$0(36);
        }
        return collection;
    }

    @NotNull
    public PropertyDescriptor copy(DeclarationDescriptor declarationDescriptor, Modality modality, Visibility visibility, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, boolean z) {
        declarationDescriptor = newCopyBuilder().setOwner(declarationDescriptor).setOriginal(null).setModality(modality).setVisibility(visibility).setKind(callableMemberDescriptor$Kind).setCopyOverrides(z).build();
        if (declarationDescriptor == null) {
            $$$reportNull$$$0(37);
        }
        return declarationDescriptor;
    }
}
