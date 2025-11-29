package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

class AbstractClassDescriptor$1 implements Function0<SimpleType> {
    final /* synthetic */ AbstractClassDescriptor this$0;

    AbstractClassDescriptor$1(AbstractClassDescriptor abstractClassDescriptor) {
        this.this$0 = abstractClassDescriptor;
    }

    public SimpleType invoke() {
        ClassifierDescriptor classifierDescriptor = this.this$0;
        return TypeUtils.makeUnsubstitutedType(classifierDescriptor, classifierDescriptor.getUnsubstitutedMemberScope(), new Function1<KotlinTypeRefiner, SimpleType>() {
            public SimpleType invoke(KotlinTypeRefiner kotlinTypeRefiner) {
                ClassifierDescriptor refineDescriptor = kotlinTypeRefiner.refineDescriptor(AbstractClassDescriptor$1.this.this$0);
                if (refineDescriptor == null) {
                    return (SimpleType) AbstractClassDescriptor$1.this.this$0.defaultType.invoke();
                }
                if (refineDescriptor instanceof TypeAliasDescriptor) {
                    return KotlinTypeFactory.computeExpandedType((TypeAliasDescriptor) refineDescriptor, TypeUtils.getDefaultTypeProjections(refineDescriptor.getTypeConstructor().getParameters()));
                }
                if (refineDescriptor instanceof ModuleAwareClassDescriptor) {
                    return TypeUtils.makeUnsubstitutedType(refineDescriptor.getTypeConstructor().refine(kotlinTypeRefiner), ((ModuleAwareClassDescriptor) refineDescriptor).getUnsubstitutedMemberScope(kotlinTypeRefiner), (Function1) this);
                }
                return refineDescriptor.getDefaultType();
            }
        });
    }
}
