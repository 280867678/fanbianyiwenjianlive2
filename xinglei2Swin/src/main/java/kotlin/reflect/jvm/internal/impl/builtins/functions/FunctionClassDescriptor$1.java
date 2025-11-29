package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

final class FunctionClassDescriptor$1 extends Lambda implements Function2<Variance, String, Unit> {
    final /* synthetic */ ArrayList $result;
    final /* synthetic */ FunctionClassDescriptor this$0;

    FunctionClassDescriptor$1(FunctionClassDescriptor functionClassDescriptor, ArrayList arrayList) {
        this.this$0 = functionClassDescriptor;
        this.$result = arrayList;
        super(2);
    }

    public final void invoke(@NotNull Variance variance, @NotNull String str) {
        Intrinsics.checkNotNullParameter(variance, "variance");
        Intrinsics.checkNotNullParameter(str, "name");
        this.$result.add(TypeParameterDescriptorImpl.createWithDefaultBound(this.this$0, Annotations.Companion.getEMPTY(), false, variance, Name.identifier(str), this.$result.size(), FunctionClassDescriptor.access$getStorageManager$p(this.this$0)));
    }
}
