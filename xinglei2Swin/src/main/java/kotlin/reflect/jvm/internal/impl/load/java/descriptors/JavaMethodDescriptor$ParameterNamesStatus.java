package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import org.jetbrains.annotations.NotNull;

enum JavaMethodDescriptor$ParameterNamesStatus {
    NON_STABLE_DECLARED(false, false),
    STABLE_DECLARED(true, false),
    NON_STABLE_SYNTHESIZED(false, true),
    STABLE_SYNTHESIZED(true, true);
    
    public final boolean isStable;
    public final boolean isSynthesized;

    private JavaMethodDescriptor$ParameterNamesStatus(boolean z, boolean z2) {
        this.isStable = z;
        this.isSynthesized = z2;
    }

    @NotNull
    public static JavaMethodDescriptor$ParameterNamesStatus get(boolean z, boolean z2) {
        z = z ? z2 ? STABLE_SYNTHESIZED : STABLE_DECLARED : z2 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
        if (!z) {
            $$$reportNull$$$0(false);
        }
        return z;
    }
}
