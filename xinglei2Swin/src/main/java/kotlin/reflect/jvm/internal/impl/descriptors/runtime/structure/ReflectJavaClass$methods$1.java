package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import com.alipay.sdk.packet.e;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

final class ReflectJavaClass$methods$1 extends Lambda implements Function1<Method, Boolean> {
    final /* synthetic */ ReflectJavaClass this$0;

    ReflectJavaClass$methods$1(ReflectJavaClass reflectJavaClass) {
        this.this$0 = reflectJavaClass;
        super(1);
    }

    public final boolean invoke(Method method) {
        Intrinsics.checkNotNullExpressionValue(method, e.q);
        return !method.isSynthetic() && (!this.this$0.isEnum() || this.this$0.isEnumValuesOrValueOf(method) == null);
    }
}
