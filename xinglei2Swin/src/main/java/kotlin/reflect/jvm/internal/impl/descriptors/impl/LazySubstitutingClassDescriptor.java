package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class LazySubstitutingClassDescriptor extends ModuleAwareClassDescriptor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private List<TypeParameterDescriptor> declaredTypeParameters;
    private TypeSubstitutor newSubstitutor;
    private final ModuleAwareClassDescriptor original;
    private final TypeSubstitutor originalSubstitutor;
    private TypeConstructor typeConstructor;
    private List<TypeParameterDescriptor> typeConstructorParameters;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str;
        String str2;
        String str3;
        IllegalStateException illegalArgumentException;
        String str4 = (i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10 || i == 13 || i == 22) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        int i2 = (i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10 || i == 13 || i == 22) ? 3 : 2;
        Object[] objArr = new Object[i2];
        String str5 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        if (i != 2) {
            if (i != 3) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 8) {
                            if (i != 10) {
                                if (i != 13) {
                                    if (i != 22) {
                                        objArr[0] = str5;
                                    } else {
                                        objArr[0] = "substitutor";
                                    }
                                    str = "substitute";
                                    str2 = "getUnsubstitutedMemberScope";
                                    str3 = "getMemberScope";
                                    switch (i) {
                                        case 2:
                                        case 3:
                                        case 5:
                                        case 6:
                                        case 8:
                                        case 10:
                                        case 13:
                                        case 22:
                                            objArr[1] = str5;
                                            break;
                                        case 4:
                                        case 7:
                                        case 9:
                                        case 11:
                                            objArr[1] = str3;
                                            break;
                                        case 12:
                                        case 14:
                                            objArr[1] = str2;
                                            break;
                                        case 15:
                                            objArr[1] = "getStaticScope";
                                            break;
                                        case 16:
                                            objArr[1] = "getDefaultType";
                                            break;
                                        case 17:
                                            objArr[1] = "getConstructors";
                                            break;
                                        case 18:
                                            objArr[1] = "getAnnotations";
                                            break;
                                        case 19:
                                            objArr[1] = "getName";
                                            break;
                                        case 20:
                                            objArr[1] = "getOriginal";
                                            break;
                                        case 21:
                                            objArr[1] = "getContainingDeclaration";
                                            break;
                                        case 23:
                                            objArr[1] = str;
                                            break;
                                        case 24:
                                            objArr[1] = "getKind";
                                            break;
                                        case 25:
                                            objArr[1] = "getModality";
                                            break;
                                        case 26:
                                            objArr[1] = "getVisibility";
                                            break;
                                        case 27:
                                            objArr[1] = "getUnsubstitutedInnerClassesScope";
                                            break;
                                        case 28:
                                            objArr[1] = "getSource";
                                            break;
                                        case 29:
                                            objArr[1] = "getDeclaredTypeParameters";
                                            break;
                                        case 30:
                                            objArr[1] = "getSealedSubclasses";
                                            break;
                                        default:
                                            objArr[1] = "getTypeConstructor";
                                            break;
                                    }
                                    if (i != 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10) {
                                        objArr[2] = str3;
                                    } else if (i == 13) {
                                        objArr[2] = str2;
                                    } else if (i == 22) {
                                        objArr[2] = str;
                                    }
                                    str4 = String.format(str4, objArr);
                                    illegalArgumentException = (i != 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10 || i == 13 || i == 22) ? new IllegalArgumentException(str4) : new IllegalStateException(str4);
                                    throw illegalArgumentException;
                                }
                            }
                        }
                    }
                }
                objArr[0] = "typeSubstitution";
                str = "substitute";
                str2 = "getUnsubstitutedMemberScope";
                str3 = "getMemberScope";
                switch (i) {
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 10:
                    case 13:
                    case 22:
                        objArr[1] = str5;
                        break;
                    case 4:
                    case 7:
                    case 9:
                    case 11:
                        objArr[1] = str3;
                        break;
                    case 12:
                    case 14:
                        objArr[1] = str2;
                        break;
                    case 15:
                        objArr[1] = "getStaticScope";
                        break;
                    case 16:
                        objArr[1] = "getDefaultType";
                        break;
                    case 17:
                        objArr[1] = "getConstructors";
                        break;
                    case 18:
                        objArr[1] = "getAnnotations";
                        break;
                    case 19:
                        objArr[1] = "getName";
                        break;
                    case 20:
                        objArr[1] = "getOriginal";
                        break;
                    case 21:
                        objArr[1] = "getContainingDeclaration";
                        break;
                    case 23:
                        objArr[1] = str;
                        break;
                    case 24:
                        objArr[1] = "getKind";
                        break;
                    case 25:
                        objArr[1] = "getModality";
                        break;
                    case 26:
                        objArr[1] = "getVisibility";
                        break;
                    case 27:
                        objArr[1] = "getUnsubstitutedInnerClassesScope";
                        break;
                    case 28:
                        objArr[1] = "getSource";
                        break;
                    case 29:
                        objArr[1] = "getDeclaredTypeParameters";
                        break;
                    case 30:
                        objArr[1] = "getSealedSubclasses";
                        break;
                    default:
                        objArr[1] = "getTypeConstructor";
                        break;
                }
                if (i != 2) {
                }
                objArr[2] = str3;
                str4 = String.format(str4, objArr);
                if (i != 2) {
                }
                throw illegalArgumentException;
            }
            objArr[0] = "kotlinTypeRefiner";
            str = "substitute";
            str2 = "getUnsubstitutedMemberScope";
            str3 = "getMemberScope";
            switch (i) {
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 10:
                case 13:
                case 22:
                    objArr[1] = str5;
                    break;
                case 4:
                case 7:
                case 9:
                case 11:
                    objArr[1] = str3;
                    break;
                case 12:
                case 14:
                    objArr[1] = str2;
                    break;
                case 15:
                    objArr[1] = "getStaticScope";
                    break;
                case 16:
                    objArr[1] = "getDefaultType";
                    break;
                case 17:
                    objArr[1] = "getConstructors";
                    break;
                case 18:
                    objArr[1] = "getAnnotations";
                    break;
                case 19:
                    objArr[1] = "getName";
                    break;
                case 20:
                    objArr[1] = "getOriginal";
                    break;
                case 21:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 23:
                    objArr[1] = str;
                    break;
                case 24:
                    objArr[1] = "getKind";
                    break;
                case 25:
                    objArr[1] = "getModality";
                    break;
                case 26:
                    objArr[1] = "getVisibility";
                    break;
                case 27:
                    objArr[1] = "getUnsubstitutedInnerClassesScope";
                    break;
                case 28:
                    objArr[1] = "getSource";
                    break;
                case 29:
                    objArr[1] = "getDeclaredTypeParameters";
                    break;
                case 30:
                    objArr[1] = "getSealedSubclasses";
                    break;
                default:
                    objArr[1] = "getTypeConstructor";
                    break;
            }
            if (i != 2) {
            }
            objArr[2] = str3;
            str4 = String.format(str4, objArr);
            if (i != 2) {
            }
            throw illegalArgumentException;
        }
        objArr[0] = "typeArguments";
        str = "substitute";
        str2 = "getUnsubstitutedMemberScope";
        str3 = "getMemberScope";
        switch (i) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 22:
                objArr[1] = str5;
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = str3;
                break;
            case 12:
            case 14:
                objArr[1] = str2;
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getConstructors";
                break;
            case 18:
                objArr[1] = "getAnnotations";
                break;
            case 19:
                objArr[1] = "getName";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getContainingDeclaration";
                break;
            case 23:
                objArr[1] = str;
                break;
            case 24:
                objArr[1] = "getKind";
                break;
            case 25:
                objArr[1] = "getModality";
                break;
            case 26:
                objArr[1] = "getVisibility";
                break;
            case 27:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 28:
                objArr[1] = "getSource";
                break;
            case 29:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 30:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i != 2) {
        }
        objArr[2] = str3;
        str4 = String.format(str4, objArr);
        if (i != 2) {
        }
        throw illegalArgumentException;
    }

    public LazySubstitutingClassDescriptor(ModuleAwareClassDescriptor moduleAwareClassDescriptor, TypeSubstitutor typeSubstitutor) {
        this.original = moduleAwareClassDescriptor;
        this.originalSubstitutor = typeSubstitutor;
    }

    private TypeSubstitutor getSubstitutor() {
        if (this.newSubstitutor == null) {
            if (this.originalSubstitutor.isEmpty()) {
                this.newSubstitutor = this.originalSubstitutor;
            } else {
                List parameters = this.original.getTypeConstructor().getParameters();
                this.typeConstructorParameters = new ArrayList(parameters.size());
                this.newSubstitutor = DescriptorSubstitutor.substituteTypeParameters(parameters, this.originalSubstitutor.getSubstitution(), this, this.typeConstructorParameters);
                this.declaredTypeParameters = CollectionsKt.filter(this.typeConstructorParameters, new LazySubstitutingClassDescriptor$1(this));
            }
        }
        return this.newSubstitutor;
    }

    @NotNull
    public TypeConstructor getTypeConstructor() {
        TypeConstructor typeConstructor = this.original.getTypeConstructor();
        if (this.originalSubstitutor.isEmpty()) {
            if (typeConstructor == null) {
                $$$reportNull$$$0(0);
            }
            return typeConstructor;
        }
        if (this.typeConstructor == null) {
            TypeSubstitutor substitutor = getSubstitutor();
            Collection<KotlinType> supertypes = typeConstructor.getSupertypes();
            Collection arrayList = new ArrayList(supertypes.size());
            for (KotlinType substitute : supertypes) {
                arrayList.add(substitutor.substitute(substitute, Variance.INVARIANT));
            }
            this.typeConstructor = new ClassTypeConstructorImpl(this, this.typeConstructorParameters, arrayList, LockBasedStorageManager.NO_LOCKS);
        }
        typeConstructor = this.typeConstructor;
        if (typeConstructor == null) {
            $$$reportNull$$$0(1);
        }
        return typeConstructor;
    }

    @NotNull
    public MemberScope getMemberScope(@NotNull TypeSubstitution typeSubstitution, @NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(5);
        }
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(6);
        }
        typeSubstitution = this.original.getMemberScope(typeSubstitution, kotlinTypeRefiner);
        if (this.originalSubstitutor.isEmpty() == null) {
            return new SubstitutingScope(typeSubstitution, getSubstitutor());
        }
        if (typeSubstitution == null) {
            $$$reportNull$$$0(7);
        }
        return typeSubstitution;
    }

    @NotNull
    public MemberScope getMemberScope(@NotNull TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(10);
        }
        typeSubstitution = getMemberScope(typeSubstitution, DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this)));
        if (typeSubstitution == null) {
            $$$reportNull$$$0(11);
        }
        return typeSubstitution;
    }

    @NotNull
    public MemberScope getUnsubstitutedMemberScope() {
        MemberScope unsubstitutedMemberScope = getUnsubstitutedMemberScope(DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this.original)));
        if (unsubstitutedMemberScope == null) {
            $$$reportNull$$$0(12);
        }
        return unsubstitutedMemberScope;
    }

    @NotNull
    public MemberScope getUnsubstitutedMemberScope(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(13);
        }
        kotlinTypeRefiner = this.original.getUnsubstitutedMemberScope(kotlinTypeRefiner);
        if (!this.originalSubstitutor.isEmpty()) {
            return new SubstitutingScope(kotlinTypeRefiner, getSubstitutor());
        }
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(14);
        }
        return kotlinTypeRefiner;
    }

    @NotNull
    public MemberScope getStaticScope() {
        MemberScope staticScope = this.original.getStaticScope();
        if (staticScope == null) {
            $$$reportNull$$$0(15);
        }
        return staticScope;
    }

    @NotNull
    public SimpleType getDefaultType() {
        SimpleType simpleTypeWithNonTrivialMemberScope = KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(getAnnotations(), getTypeConstructor(), TypeUtils.getDefaultTypeProjections(getTypeConstructor().getParameters()), false, getUnsubstitutedMemberScope());
        if (simpleTypeWithNonTrivialMemberScope == null) {
            $$$reportNull$$$0(16);
        }
        return simpleTypeWithNonTrivialMemberScope;
    }

    @NotNull
    public ReceiverParameterDescriptor getThisAsReceiverParameter() {
        throw new UnsupportedOperationException();
    }

    @NotNull
    public Collection<ClassConstructorDescriptor> getConstructors() {
        Collection<ClassConstructorDescriptor> constructors = this.original.getConstructors();
        Collection<ClassConstructorDescriptor> arrayList = new ArrayList(constructors.size());
        for (ClassConstructorDescriptor classConstructorDescriptor : constructors) {
            arrayList.add(((ClassConstructorDescriptor) classConstructorDescriptor.newCopyBuilder().setOriginal(classConstructorDescriptor.getOriginal()).setModality(classConstructorDescriptor.getModality()).setVisibility(classConstructorDescriptor.getVisibility()).setKind(classConstructorDescriptor.getKind()).setCopyOverrides(false).build()).substitute(getSubstitutor()));
        }
        return arrayList;
    }

    @NotNull
    public Annotations getAnnotations() {
        Annotations annotations = this.original.getAnnotations();
        if (annotations == null) {
            $$$reportNull$$$0(18);
        }
        return annotations;
    }

    @NotNull
    public Name getName() {
        Name name = this.original.getName();
        if (name == null) {
            $$$reportNull$$$0(19);
        }
        return name;
    }

    @NotNull
    public ClassDescriptor getOriginal() {
        ClassDescriptor original = this.original.getOriginal();
        if (original == null) {
            $$$reportNull$$$0(20);
        }
        return original;
    }

    @NotNull
    public DeclarationDescriptor getContainingDeclaration() {
        DeclarationDescriptor containingDeclaration = this.original.getContainingDeclaration();
        if (containingDeclaration == null) {
            $$$reportNull$$$0(21);
        }
        return containingDeclaration;
    }

    @NotNull
    public ClassDescriptor substitute(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            $$$reportNull$$$0(22);
        }
        if (typeSubstitutor.isEmpty()) {
            return this;
        }
        return new LazySubstitutingClassDescriptor(this, TypeSubstitutor.createChainedSubstitutor(typeSubstitutor.getSubstitution(), getSubstitutor().getSubstitution()));
    }

    public ClassDescriptor getCompanionObjectDescriptor() {
        return this.original.getCompanionObjectDescriptor();
    }

    @NotNull
    public ClassKind getKind() {
        ClassKind kind = this.original.getKind();
        if (kind == null) {
            $$$reportNull$$$0(24);
        }
        return kind;
    }

    @NotNull
    public Modality getModality() {
        Modality modality = this.original.getModality();
        if (modality == null) {
            $$$reportNull$$$0(25);
        }
        return modality;
    }

    @NotNull
    public Visibility getVisibility() {
        Visibility visibility = this.original.getVisibility();
        if (visibility == null) {
            $$$reportNull$$$0(26);
        }
        return visibility;
    }

    public boolean isInner() {
        return this.original.isInner();
    }

    public boolean isData() {
        return this.original.isData();
    }

    public boolean isInline() {
        return this.original.isInline();
    }

    public boolean isFun() {
        return this.original.isFun();
    }

    public boolean isExternal() {
        return this.original.isExternal();
    }

    public boolean isCompanionObject() {
        return this.original.isCompanionObject();
    }

    public boolean isExpect() {
        return this.original.isExpect();
    }

    public boolean isActual() {
        return this.original.isActual();
    }

    public <R, D> R accept(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d) {
        return declarationDescriptorVisitor.visitClassDescriptor(this, d);
    }

    @NotNull
    public MemberScope getUnsubstitutedInnerClassesScope() {
        MemberScope unsubstitutedInnerClassesScope = this.original.getUnsubstitutedInnerClassesScope();
        if (unsubstitutedInnerClassesScope == null) {
            $$$reportNull$$$0(27);
        }
        return unsubstitutedInnerClassesScope;
    }

    @Nullable
    public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
        return this.original.getUnsubstitutedPrimaryConstructor();
    }

    @NotNull
    public SourceElement getSource() {
        SourceElement sourceElement = SourceElement.NO_SOURCE;
        if (sourceElement == null) {
            $$$reportNull$$$0(28);
        }
        return sourceElement;
    }

    @NotNull
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        getSubstitutor();
        List<TypeParameterDescriptor> list = this.declaredTypeParameters;
        if (list == null) {
            $$$reportNull$$$0(29);
        }
        return list;
    }

    @NotNull
    public Collection<ClassDescriptor> getSealedSubclasses() {
        Collection<ClassDescriptor> sealedSubclasses = this.original.getSealedSubclasses();
        if (sealedSubclasses == null) {
            $$$reportNull$$$0(30);
        }
        return sealedSubclasses;
    }
}
