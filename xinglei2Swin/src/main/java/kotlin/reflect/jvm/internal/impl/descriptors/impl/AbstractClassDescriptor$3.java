package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;

class AbstractClassDescriptor$3 implements Function0<ReceiverParameterDescriptor> {
    final /* synthetic */ AbstractClassDescriptor this$0;

    AbstractClassDescriptor$3(AbstractClassDescriptor abstractClassDescriptor) {
        this.this$0 = abstractClassDescriptor;
    }

    public ReceiverParameterDescriptor invoke() {
        return new LazyClassReceiverParameterDescriptor(this.this$0);
    }
}
