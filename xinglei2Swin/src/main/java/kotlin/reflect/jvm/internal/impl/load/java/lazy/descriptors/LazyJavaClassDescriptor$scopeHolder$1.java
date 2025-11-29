package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

final class LazyJavaClassDescriptor$scopeHolder$1 extends Lambda implements Function1<KotlinTypeRefiner, LazyJavaClassMemberScope> {
    final /* synthetic */ LazyJavaClassDescriptor this$0;

    LazyJavaClassDescriptor$scopeHolder$1(LazyJavaClassDescriptor lazyJavaClassDescriptor) {
        this.this$0 = lazyJavaClassDescriptor;
        super(1);
    }

    @NotNull
    public final LazyJavaClassMemberScope invoke(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        LazyJavaResolverContext access$getC$p = LazyJavaClassDescriptor.access$getC$p(this.this$0);
        ClassDescriptor classDescriptor = this.this$0;
        return new LazyJavaClassMemberScope(access$getC$p, classDescriptor, classDescriptor.getJClass(), LazyJavaClassDescriptor.access$getAdditionalSupertypeClassDescriptor$p(this.this$0) != null, LazyJavaClassDescriptor.access$getUnsubstitutedMemberScope$p(this.this$0));
    }
}
