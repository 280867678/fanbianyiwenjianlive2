package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

public final class ModuleAwareClassDescriptor$Companion {
    private ModuleAwareClassDescriptor$Companion() {
    }

    @NotNull
    public final MemberScope getRefinedUnsubstitutedMemberScopeIfPossible$descriptors(@NotNull ClassDescriptor classDescriptor, @NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(classDescriptor, "$this$getRefinedUnsubstitutedMemberScopeIfPossible");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        ModuleAwareClassDescriptor moduleAwareClassDescriptor = (ModuleAwareClassDescriptor) (!(classDescriptor instanceof ModuleAwareClassDescriptor) ? null : classDescriptor);
        if (moduleAwareClassDescriptor != null) {
            kotlinTypeRefiner = moduleAwareClassDescriptor.getUnsubstitutedMemberScope(kotlinTypeRefiner);
            if (kotlinTypeRefiner != null) {
                return kotlinTypeRefiner;
            }
        }
        kotlinTypeRefiner = classDescriptor.getUnsubstitutedMemberScope();
        Intrinsics.checkNotNullExpressionValue(kotlinTypeRefiner, "this.unsubstitutedMemberScope");
        return kotlinTypeRefiner;
    }

    @NotNull
    public final MemberScope getRefinedMemberScopeIfPossible$descriptors(@NotNull ClassDescriptor classDescriptor, @NotNull TypeSubstitution typeSubstitution, @NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(classDescriptor, "$this$getRefinedMemberScopeIfPossible");
        Intrinsics.checkNotNullParameter(typeSubstitution, "typeSubstitution");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        ModuleAwareClassDescriptor moduleAwareClassDescriptor = (ModuleAwareClassDescriptor) (!(classDescriptor instanceof ModuleAwareClassDescriptor) ? null : classDescriptor);
        if (moduleAwareClassDescriptor != null) {
            kotlinTypeRefiner = moduleAwareClassDescriptor.getMemberScope(typeSubstitution, kotlinTypeRefiner);
            if (kotlinTypeRefiner != null) {
                return kotlinTypeRefiner;
            }
        }
        kotlinTypeRefiner = classDescriptor.getMemberScope(typeSubstitution);
        Intrinsics.checkNotNullExpressionValue(kotlinTypeRefiner, "this.getMemberScope(\n   …ubstitution\n            )");
        return kotlinTypeRefiner;
    }
}
