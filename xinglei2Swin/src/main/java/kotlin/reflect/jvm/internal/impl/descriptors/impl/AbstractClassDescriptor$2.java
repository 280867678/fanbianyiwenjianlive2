package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

class AbstractClassDescriptor$2 implements Function0<MemberScope> {
    final /* synthetic */ AbstractClassDescriptor this$0;

    AbstractClassDescriptor$2(AbstractClassDescriptor abstractClassDescriptor) {
        this.this$0 = abstractClassDescriptor;
    }

    public MemberScope invoke() {
        return new InnerClassesScopeWrapper(this.this$0.getUnsubstitutedMemberScope());
    }
}
