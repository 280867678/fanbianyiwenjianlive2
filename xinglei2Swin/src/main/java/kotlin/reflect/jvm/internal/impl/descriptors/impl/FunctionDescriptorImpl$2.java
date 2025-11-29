package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;

class FunctionDescriptorImpl$2 implements Function0<List<VariableDescriptor>> {
    final /* synthetic */ List val$destructuringVariables;

    FunctionDescriptorImpl$2(List list) {
        this.val$destructuringVariables = list;
    }

    public List<VariableDescriptor> invoke() {
        return this.val$destructuringVariables;
    }
}
