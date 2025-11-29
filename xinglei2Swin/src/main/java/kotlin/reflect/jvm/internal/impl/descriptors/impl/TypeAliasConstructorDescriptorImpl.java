package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.slzhibo.library.utils.LogConstants;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TypeAliasConstructorDescriptorImpl extends FunctionDescriptorImpl implements TypeAliasConstructorDescriptor {
    static final /* synthetic */ KProperty[] $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TypeAliasConstructorDescriptorImpl.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"))};
    public static final TypeAliasConstructorDescriptorImpl$Companion Companion = new TypeAliasConstructorDescriptorImpl$Companion(null);
    @NotNull
    private final StorageManager storageManager;
    @NotNull
    private final TypeAliasDescriptor typeAliasDescriptor;
    @NotNull
    private ClassConstructorDescriptor underlyingConstructorDescriptor;
    @Nullable
    private final NullableLazyValue withDispatchReceiver$delegate;

    @NotNull
    public final StorageManager getStorageManager() {
        return this.storageManager;
    }

    @NotNull
    public TypeAliasDescriptor getTypeAliasDescriptor() {
        return this.typeAliasDescriptor;
    }

    private TypeAliasConstructorDescriptorImpl(StorageManager storageManager, TypeAliasDescriptor typeAliasDescriptor, ClassConstructorDescriptor classConstructorDescriptor, TypeAliasConstructorDescriptor typeAliasConstructorDescriptor, Annotations annotations, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, SourceElement sourceElement) {
        super(typeAliasDescriptor, typeAliasConstructorDescriptor, annotations, Name.special("<init>"), callableMemberDescriptor$Kind, sourceElement);
        this.storageManager = storageManager;
        this.typeAliasDescriptor = typeAliasDescriptor;
        setActual(getTypeAliasDescriptor().isActual());
        this.withDispatchReceiver$delegate = this.storageManager.createNullableLazyValue(new TypeAliasConstructorDescriptorImpl$withDispatchReceiver$2(this, classConstructorDescriptor));
        this.underlyingConstructorDescriptor = classConstructorDescriptor;
    }

    @NotNull
    public ClassConstructorDescriptor getUnderlyingConstructorDescriptor() {
        return this.underlyingConstructorDescriptor;
    }

    public boolean isPrimary() {
        return getUnderlyingConstructorDescriptor().isPrimary();
    }

    @NotNull
    public TypeAliasDescriptor getContainingDeclaration() {
        return getTypeAliasDescriptor();
    }

    @NotNull
    public ClassDescriptor getConstructedClass() {
        ClassDescriptor constructedClass = getUnderlyingConstructorDescriptor().getConstructedClass();
        Intrinsics.checkNotNullExpressionValue(constructedClass, "underlyingConstructorDescriptor.constructedClass");
        return constructedClass;
    }

    @NotNull
    public KotlinType getReturnType() {
        KotlinType returnType = super.getReturnType();
        Intrinsics.checkNotNull(returnType);
        return returnType;
    }

    @NotNull
    public TypeAliasConstructorDescriptor getOriginal() {
        FunctionDescriptor original = super.getOriginal();
        if (original != null) {
            return (TypeAliasConstructorDescriptor) original;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
    }

    @Nullable
    public TypeAliasConstructorDescriptor substitute(@NotNull TypeSubstitutor typeSubstitutor) {
        Intrinsics.checkNotNullParameter(typeSubstitutor, "substitutor");
        typeSubstitutor = super.substitute(typeSubstitutor);
        if (typeSubstitutor != null) {
            TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl = (TypeAliasConstructorDescriptorImpl) typeSubstitutor;
            TypeSubstitutor create = TypeSubstitutor.create(typeAliasConstructorDescriptorImpl.getReturnType());
            Intrinsics.checkNotNullExpressionValue(create, "TypeSubstitutor.create(s…asConstructor.returnType)");
            ClassConstructorDescriptor substitute = getUnderlyingConstructorDescriptor().getOriginal().substitute(create);
            if (substitute == null) {
                return null;
            }
            typeAliasConstructorDescriptorImpl.underlyingConstructorDescriptor = substitute;
            return typeAliasConstructorDescriptorImpl;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
    }

    @NotNull
    public TypeAliasConstructorDescriptor copy(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Modality modality, @NotNull Visibility visibility, @NotNull CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, boolean z) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "newOwner");
        Intrinsics.checkNotNullParameter(modality, "modality");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(callableMemberDescriptor$Kind, "kind");
        declarationDescriptor = newCopyBuilder().setOwner(declarationDescriptor).setModality(modality).setVisibility(visibility).setKind(callableMemberDescriptor$Kind).setCopyOverrides(z).build();
        if (declarationDescriptor != null) {
            return (TypeAliasConstructorDescriptor) declarationDescriptor;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
    }

    @NotNull
    protected TypeAliasConstructorDescriptorImpl createSubstitutedCopy(@NotNull DeclarationDescriptor declarationDescriptor, @Nullable FunctionDescriptor functionDescriptor, @NotNull CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, @Nullable Name name, @NotNull Annotations annotations, @NotNull SourceElement sourceElement) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "newOwner");
        Intrinsics.checkNotNullParameter(callableMemberDescriptor$Kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(sourceElement, LogConstants.ENTER_SOURCE);
        Object obj = null;
        if (callableMemberDescriptor$Kind != CallableMemberDescriptor$Kind.DECLARATION) {
            if (callableMemberDescriptor$Kind != CallableMemberDescriptor$Kind.SYNTHESIZED) {
                functionDescriptor = null;
                if (_Assertions.ENABLED) {
                    if (functionDescriptor != null) {
                        functionDescriptor = new StringBuilder();
                        functionDescriptor.append("Creating a type alias constructor that is not a declaration: \ncopy from: ");
                        functionDescriptor.append(this);
                        functionDescriptor.append("\nnewOwner: ");
                        functionDescriptor.append(declarationDescriptor);
                        functionDescriptor.append("\nkind: ");
                        functionDescriptor.append(callableMemberDescriptor$Kind);
                        throw new AssertionError(functionDescriptor.toString());
                    }
                }
                if (name == null) {
                    obj = 1;
                }
                if (_Assertions.ENABLED != null) {
                    if (obj != null) {
                        declarationDescriptor = new StringBuilder();
                        declarationDescriptor.append("Renaming type alias constructor: ");
                        declarationDescriptor.append(this);
                        throw new AssertionError(declarationDescriptor.toString());
                    }
                }
                return new TypeAliasConstructorDescriptorImpl(this.storageManager, getTypeAliasDescriptor(), getUnderlyingConstructorDescriptor(), this, annotations, CallableMemberDescriptor$Kind.DECLARATION, sourceElement);
            }
        }
        functionDescriptor = true;
        if (_Assertions.ENABLED) {
            if (functionDescriptor != null) {
                functionDescriptor = new StringBuilder();
                functionDescriptor.append("Creating a type alias constructor that is not a declaration: \ncopy from: ");
                functionDescriptor.append(this);
                functionDescriptor.append("\nnewOwner: ");
                functionDescriptor.append(declarationDescriptor);
                functionDescriptor.append("\nkind: ");
                functionDescriptor.append(callableMemberDescriptor$Kind);
                throw new AssertionError(functionDescriptor.toString());
            }
        }
        if (name == null) {
            obj = 1;
        }
        if (_Assertions.ENABLED != null) {
            if (obj != null) {
                declarationDescriptor = new StringBuilder();
                declarationDescriptor.append("Renaming type alias constructor: ");
                declarationDescriptor.append(this);
                throw new AssertionError(declarationDescriptor.toString());
            }
        }
        return new TypeAliasConstructorDescriptorImpl(this.storageManager, getTypeAliasDescriptor(), getUnderlyingConstructorDescriptor(), this, annotations, CallableMemberDescriptor$Kind.DECLARATION, sourceElement);
    }
}
