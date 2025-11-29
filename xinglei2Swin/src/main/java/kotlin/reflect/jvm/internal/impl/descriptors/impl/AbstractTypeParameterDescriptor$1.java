package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

class AbstractTypeParameterDescriptor$1 implements Function0<TypeConstructor> {
    final /* synthetic */ AbstractTypeParameterDescriptor this$0;
    final /* synthetic */ StorageManager val$storageManager;
    final /* synthetic */ SupertypeLoopChecker val$supertypeLoopChecker;

    AbstractTypeParameterDescriptor$1(AbstractTypeParameterDescriptor abstractTypeParameterDescriptor, StorageManager storageManager, SupertypeLoopChecker supertypeLoopChecker) {
        this.this$0 = abstractTypeParameterDescriptor;
        this.val$storageManager = storageManager;
        this.val$supertypeLoopChecker = supertypeLoopChecker;
    }

    public TypeConstructor invoke() {
        return new AbstractTypeParameterDescriptor$TypeParameterTypeConstructor(this.this$0, this.val$storageManager, this.val$supertypeLoopChecker);
    }
}
