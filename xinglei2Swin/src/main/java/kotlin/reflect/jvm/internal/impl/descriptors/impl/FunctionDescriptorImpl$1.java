package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

class FunctionDescriptorImpl$1 implements Function0<Collection<FunctionDescriptor>> {
    final /* synthetic */ FunctionDescriptorImpl this$0;
    final /* synthetic */ TypeSubstitutor val$substitutor;

    FunctionDescriptorImpl$1(FunctionDescriptorImpl functionDescriptorImpl, TypeSubstitutor typeSubstitutor) {
        this.this$0 = functionDescriptorImpl;
        this.val$substitutor = typeSubstitutor;
    }

    public Collection<FunctionDescriptor> invoke() {
        Collection<FunctionDescriptor> smartList = new SmartList();
        for (FunctionDescriptor substitute : this.this$0.getOverriddenDescriptors()) {
            smartList.add(substitute.substitute(this.val$substitutor));
        }
        return smartList;
    }
}
