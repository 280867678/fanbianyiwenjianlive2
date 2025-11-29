package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

public class TypeUtils$SpecialType extends DelegatingSimpleType {
    private final String name;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str;
        IllegalArgumentException illegalStateException;
        String str2 = (i == 1 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        int i2 = (i == 1 || i == 4) ? 2 : 3;
        Object[] objArr = new Object[i2];
        String str3 = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
        if (i != 1) {
            if (i == 2) {
                objArr[0] = "delegate";
            } else if (i == 3) {
                objArr[0] = "kotlinTypeRefiner";
            } else if (i != 4) {
                objArr[0] = "newAnnotations";
            }
            str = "refine";
            if (i != 1) {
                objArr[1] = "toString";
            } else if (i == 4) {
                objArr[1] = str3;
            } else {
                objArr[1] = str;
            }
            if (i != 1) {
                if (i != 2) {
                    objArr[2] = "replaceDelegate";
                } else if (i != 3) {
                    objArr[2] = str;
                } else if (i != 4) {
                    objArr[2] = "replaceAnnotations";
                }
            }
            str2 = String.format(str2, objArr);
            illegalStateException = (i != 1 || i == 4) ? new IllegalStateException(str2) : new IllegalArgumentException(str2);
            throw illegalStateException;
        }
        objArr[0] = str3;
        str = "refine";
        if (i != 1) {
            objArr[1] = "toString";
        } else if (i == 4) {
            objArr[1] = str;
        } else {
            objArr[1] = str3;
        }
        if (i != 1) {
            if (i != 2) {
                objArr[2] = "replaceDelegate";
            } else if (i != 3) {
                objArr[2] = str;
            } else if (i != 4) {
                objArr[2] = "replaceAnnotations";
            }
        }
        str2 = String.format(str2, objArr);
        if (i != 1) {
        }
        throw illegalStateException;
    }

    @NotNull
    public TypeUtils$SpecialType refine(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(3);
        }
        return this;
    }

    public TypeUtils$SpecialType(String str) {
        this.name = str;
    }

    @NotNull
    protected SimpleType getDelegate() {
        throw new IllegalStateException(this.name);
    }

    @NotNull
    public SimpleType replaceAnnotations(@NotNull Annotations annotations) {
        if (annotations == null) {
            $$$reportNull$$$0(null);
        }
        throw new IllegalStateException(this.name);
    }

    @NotNull
    public SimpleType makeNullableAsSpecified(boolean z) {
        throw new IllegalStateException(this.name);
    }

    @NotNull
    public String toString() {
        String str = this.name;
        if (str == null) {
            $$$reportNull$$$0(1);
        }
        return str;
    }

    @NotNull
    public DelegatingSimpleType replaceDelegate(@NotNull SimpleType simpleType) {
        if (simpleType == null) {
            $$$reportNull$$$0(2);
        }
        throw new IllegalStateException(this.name);
    }
}
