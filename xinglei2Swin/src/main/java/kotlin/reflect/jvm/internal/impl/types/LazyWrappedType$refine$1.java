package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

final class LazyWrappedType$refine$1 extends Lambda implements Function0<KotlinType> {
    final /* synthetic */ KotlinTypeRefiner $kotlinTypeRefiner;
    final /* synthetic */ LazyWrappedType this$0;

    LazyWrappedType$refine$1(LazyWrappedType lazyWrappedType, KotlinTypeRefiner kotlinTypeRefiner) {
        this.this$0 = lazyWrappedType;
        this.$kotlinTypeRefiner = kotlinTypeRefiner;
        super(0);
    }

    @NotNull
    public final KotlinType invoke() {
        return this.$kotlinTypeRefiner.refineType((KotlinType) this.this$0.computation.invoke());
    }
}
