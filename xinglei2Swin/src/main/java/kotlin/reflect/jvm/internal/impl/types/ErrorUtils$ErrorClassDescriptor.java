package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

class ErrorUtils$ErrorClassDescriptor extends ClassDescriptorImpl {
    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str = (i == 2 || i == 5 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        int i2 = (i == 2 || i == 5 || i == 8) ? 2 : 3;
        Object[] objArr = new Object[i2];
        String str2 = "kotlin/reflect/jvm/internal/impl/types/ErrorUtils$ErrorClassDescriptor";
        switch (i) {
            case 1:
                objArr[0] = "substitutor";
                break;
            case 2:
            case 5:
            case 8:
                objArr[0] = str2;
                break;
            case 3:
                objArr[0] = "typeArguments";
                break;
            case 4:
            case 7:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 6:
                objArr[0] = "typeSubstitution";
                break;
            default:
                objArr[0] = "name";
                break;
        }
        String str3 = "getMemberScope";
        String str4 = "substitute";
        if (i == 2) {
            objArr[1] = str4;
        } else if (i == 5 || i == 8) {
            objArr[1] = str3;
        } else {
            objArr[1] = str2;
        }
        switch (i) {
            case 1:
                objArr[2] = str4;
                break;
            case 2:
            case 5:
            case 8:
                break;
            case 3:
            case 4:
            case 6:
            case 7:
                objArr[2] = str3;
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        str = String.format(str, objArr);
        IllegalArgumentException illegalStateException = (i == 2 || i == 5 || i == 8) ? new IllegalStateException(str) : new IllegalArgumentException(str);
        throw illegalStateException;
    }

    @NotNull
    public ClassDescriptor substitute(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            $$$reportNull$$$0(1);
        }
        return this;
    }

    public ErrorUtils$ErrorClassDescriptor(@NotNull Name name) {
        if (name == null) {
            $$$reportNull$$$0(0);
        }
        super(ErrorUtils.getErrorModule(), name, Modality.OPEN, ClassKind.CLASS, Collections.emptyList(), SourceElement.NO_SOURCE, false, LockBasedStorageManager.NO_LOCKS);
        name = ClassConstructorDescriptorImpl.create(this, Annotations.Companion.getEMPTY(), true, SourceElement.NO_SOURCE);
        name.initialize(Collections.emptyList(), Visibilities.INTERNAL);
        MemberScope createErrorScope = ErrorUtils.createErrorScope(getName().asString());
        name.setReturnType(new ErrorType(ErrorUtils.access$200("<ERROR>", this), createErrorScope));
        initialize(createErrorScope, Collections.singleton(name), name);
    }

    public String toString() {
        return getName().asString();
    }

    @NotNull
    public MemberScope getMemberScope(@NotNull TypeSubstitution typeSubstitution, @NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(6);
        }
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(7);
        }
        kotlinTypeRefiner = new StringBuilder();
        kotlinTypeRefiner.append("Error scope for class ");
        kotlinTypeRefiner.append(getName());
        kotlinTypeRefiner.append(" with arguments: ");
        kotlinTypeRefiner.append(typeSubstitution);
        typeSubstitution = ErrorUtils.createErrorScope(kotlinTypeRefiner.toString());
        if (typeSubstitution == null) {
            $$$reportNull$$$0(8);
        }
        return typeSubstitution;
    }
}
