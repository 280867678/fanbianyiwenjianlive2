package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class AbstractTypeParameterDescriptor$TypeParameterTypeConstructor extends AbstractTypeConstructor {
    private final SupertypeLoopChecker supertypeLoopChecker;
    final /* synthetic */ AbstractTypeParameterDescriptor this$0;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        int i2 = (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) ? 2 : 3;
        Object[] objArr = new Object[i2];
        String str2 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                objArr[0] = str2;
                break;
            case 6:
                objArr[0] = "type";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 1) {
            objArr[1] = "computeSupertypes";
        } else if (i == 2) {
            objArr[1] = "getParameters";
        } else if (i == 3) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i == 4) {
            objArr[1] = "getBuiltIns";
        } else if (i != 5) {
            objArr[1] = str2;
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                break;
            case 6:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        str = String.format(str, objArr);
        IllegalArgumentException illegalStateException = (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) ? new IllegalStateException(str) : new IllegalArgumentException(str);
        throw illegalStateException;
    }

    public boolean isDenotable() {
        return true;
    }

    public AbstractTypeParameterDescriptor$TypeParameterTypeConstructor(@NotNull AbstractTypeParameterDescriptor abstractTypeParameterDescriptor, StorageManager storageManager, SupertypeLoopChecker supertypeLoopChecker) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        this.this$0 = abstractTypeParameterDescriptor;
        super(storageManager);
        this.supertypeLoopChecker = supertypeLoopChecker;
    }

    @NotNull
    protected Collection<KotlinType> computeSupertypes() {
        Collection resolveUpperBounds = this.this$0.resolveUpperBounds();
        if (resolveUpperBounds == null) {
            $$$reportNull$$$0(1);
        }
        return resolveUpperBounds;
    }

    @NotNull
    public List<TypeParameterDescriptor> getParameters() {
        List<TypeParameterDescriptor> emptyList = Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(2);
        }
        return emptyList;
    }

    @NotNull
    public ClassifierDescriptor getDeclarationDescriptor() {
        ClassifierDescriptor classifierDescriptor = this.this$0;
        if (classifierDescriptor == null) {
            $$$reportNull$$$0(3);
        }
        return classifierDescriptor;
    }

    @NotNull
    public KotlinBuiltIns getBuiltIns() {
        KotlinBuiltIns builtIns = DescriptorUtilsKt.getBuiltIns(this.this$0);
        if (builtIns == null) {
            $$$reportNull$$$0(4);
        }
        return builtIns;
    }

    public String toString() {
        return this.this$0.getName().toString();
    }

    @NotNull
    protected SupertypeLoopChecker getSupertypeLoopChecker() {
        SupertypeLoopChecker supertypeLoopChecker = this.supertypeLoopChecker;
        if (supertypeLoopChecker == null) {
            $$$reportNull$$$0(5);
        }
        return supertypeLoopChecker;
    }

    protected void reportSupertypeLoopError(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            $$$reportNull$$$0(6);
        }
        this.this$0.reportSupertypeLoopError(kotlinType);
    }

    @Nullable
    protected KotlinType defaultSupertypeIfEmpty() {
        return ErrorUtils.createErrorType("Cyclic upper bounds");
    }
}
