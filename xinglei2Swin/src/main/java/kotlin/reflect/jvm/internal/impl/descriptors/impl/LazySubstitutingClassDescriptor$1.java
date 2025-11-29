package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

class LazySubstitutingClassDescriptor$1 implements Function1<TypeParameterDescriptor, Boolean> {
    final /* synthetic */ LazySubstitutingClassDescriptor this$0;

    LazySubstitutingClassDescriptor$1(LazySubstitutingClassDescriptor lazySubstitutingClassDescriptor) {
        this.this$0 = lazySubstitutingClassDescriptor;
    }

    public Boolean invoke(TypeParameterDescriptor typeParameterDescriptor) {
        return Boolean.valueOf(typeParameterDescriptor.isCapturedFromOuterDeclaration() ^ 1);
    }
}
