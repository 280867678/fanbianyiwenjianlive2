package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;
import org.jetbrains.annotations.NotNull;

final class AbstractTypeConstructor$ModuleViewTypeConstructor$refinedSupertypes$2 extends Lambda implements Function0<List<? extends KotlinType>> {
    final /* synthetic */ ModuleViewTypeConstructor this$0;

    AbstractTypeConstructor$ModuleViewTypeConstructor$refinedSupertypes$2(ModuleViewTypeConstructor moduleViewTypeConstructor) {
        this.this$0 = moduleViewTypeConstructor;
        super(0);
    }

    @NotNull
    public final List<KotlinType> invoke() {
        return KotlinTypeRefinerKt.refineTypes(this.this$0.kotlinTypeRefiner, this.this$0.this$0.getSupertypes());
    }
}
