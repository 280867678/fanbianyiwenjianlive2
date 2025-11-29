package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PropertyDescriptorImpl$CopyConfiguration {
    private boolean copyOverrides = true;
    private ReceiverParameterDescriptor dispatchReceiverParameter = PropertyDescriptorImpl.access$000(this.this$0);
    private CallableMemberDescriptor$Kind kind = this.this$0.getKind();
    private Modality modality = this.this$0.getModality();
    private Name name = this.this$0.getName();
    private List<TypeParameterDescriptor> newTypeParameters = null;
    private PropertyDescriptor original = null;
    private DeclarationDescriptor owner = this.this$0.getContainingDeclaration();
    private boolean preserveSourceElement = false;
    private KotlinType returnType = this.this$0.getType();
    private TypeSubstitution substitution = TypeSubstitution.EMPTY;
    final /* synthetic */ PropertyDescriptorImpl this$0;
    private Visibility visibility = this.this$0.getVisibility();

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        int i2 = i;
        String str = (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 5 || i2 == 7 || i2 == 9 || i2 == 11 || i2 == 19 || i2 == 13 || i2 == 14 || i2 == 16 || i2 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        int i3 = (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 5 || i2 == 7 || i2 == 9 || i2 == 11 || i2 == 19 || i2 == 13 || i2 == 14 || i2 == 16 || i2 == 17) ? 2 : 3;
        Object[] objArr = new Object[i3];
        String str2 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
        switch (i2) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                objArr[0] = str2;
                break;
            case 4:
                objArr[0] = "type";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 8:
                objArr[0] = "visibility";
                break;
            case 10:
                objArr[0] = "kind";
                break;
            case 12:
                objArr[0] = "typeParameters";
                break;
            case 15:
                objArr[0] = "substitution";
                break;
            case 18:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "owner";
                break;
        }
        String str3 = "setOwner";
        if (i2 == 1) {
            objArr[1] = str3;
        } else if (i2 == 2) {
            objArr[1] = "setOriginal";
        } else if (i2 == 3) {
            objArr[1] = "setPreserveSourceElement";
        } else if (i2 == 5) {
            objArr[1] = "setReturnType";
        } else if (i2 == 7) {
            objArr[1] = "setModality";
        } else if (i2 == 9) {
            objArr[1] = "setVisibility";
        } else if (i2 == 11) {
            objArr[1] = "setKind";
        } else if (i2 == 19) {
            objArr[1] = "setName";
        } else if (i2 == 13) {
            objArr[1] = "setTypeParameters";
        } else if (i2 == 14) {
            objArr[1] = "setDispatchReceiverParameter";
        } else if (i2 == 16) {
            objArr[1] = "setSubstitution";
        } else if (i2 != 17) {
            objArr[1] = str2;
        } else {
            objArr[1] = "setCopyOverrides";
        }
        switch (i2) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                break;
            case 4:
                objArr[2] = "setReturnType";
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 8:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setKind";
                break;
            case 12:
                objArr[2] = "setTypeParameters";
                break;
            case 15:
                objArr[2] = "setSubstitution";
                break;
            case 18:
                objArr[2] = "setName";
                break;
            default:
                objArr[2] = str3;
                break;
        }
        str = String.format(str, objArr);
        IllegalArgumentException illegalStateException = (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 5 || i2 == 7 || i2 == 9 || i2 == 11 || i2 == 19 || i2 == 13 || i2 == 14 || i2 == 16 || i2 == 17) ? new IllegalStateException(str) : new IllegalArgumentException(str);
        throw illegalStateException;
    }

    public PropertyDescriptorImpl$CopyConfiguration(PropertyDescriptorImpl propertyDescriptorImpl) {
        this.this$0 = propertyDescriptorImpl;
    }

    @NotNull
    public PropertyDescriptorImpl$CopyConfiguration setOwner(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            $$$reportNull$$$0(0);
        }
        this.owner = declarationDescriptor;
        return this;
    }

    @NotNull
    public PropertyDescriptorImpl$CopyConfiguration setOriginal(@Nullable CallableMemberDescriptor callableMemberDescriptor) {
        this.original = (PropertyDescriptor) callableMemberDescriptor;
        return this;
    }

    @NotNull
    public PropertyDescriptorImpl$CopyConfiguration setModality(@NotNull Modality modality) {
        if (modality == null) {
            $$$reportNull$$$0(6);
        }
        this.modality = modality;
        return this;
    }

    @NotNull
    public PropertyDescriptorImpl$CopyConfiguration setVisibility(@NotNull Visibility visibility) {
        if (visibility == null) {
            $$$reportNull$$$0(8);
        }
        this.visibility = visibility;
        return this;
    }

    @NotNull
    public PropertyDescriptorImpl$CopyConfiguration setKind(@NotNull CallableMemberDescriptor$Kind callableMemberDescriptor$Kind) {
        if (callableMemberDescriptor$Kind == null) {
            $$$reportNull$$$0(10);
        }
        this.kind = callableMemberDescriptor$Kind;
        return this;
    }

    @NotNull
    public PropertyDescriptorImpl$CopyConfiguration setSubstitution(@NotNull TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(15);
        }
        this.substitution = typeSubstitution;
        return this;
    }

    @NotNull
    public PropertyDescriptorImpl$CopyConfiguration setCopyOverrides(boolean z) {
        this.copyOverrides = z;
        return this;
    }

    @Nullable
    public PropertyDescriptor build() {
        return this.this$0.doSubstitute(this);
    }

    PropertyGetterDescriptor getOriginalGetter() {
        PropertyDescriptor propertyDescriptor = this.original;
        if (propertyDescriptor == null) {
            return null;
        }
        return propertyDescriptor.getGetter();
    }

    PropertySetterDescriptor getOriginalSetter() {
        PropertyDescriptor propertyDescriptor = this.original;
        if (propertyDescriptor == null) {
            return null;
        }
        return propertyDescriptor.getSetter();
    }
}
