package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.Nullable;

final class NewCapturedTypeConstructor$_supertypes$2 extends Lambda implements Function0<List<? extends UnwrappedType>> {
    final /* synthetic */ NewCapturedTypeConstructor this$0;

    NewCapturedTypeConstructor$_supertypes$2(NewCapturedTypeConstructor newCapturedTypeConstructor) {
        this.this$0 = newCapturedTypeConstructor;
        super(0);
    }

    @Nullable
    public final List<UnwrappedType> invoke() {
        Function0 access$getSupertypesComputation$p = this.this$0.supertypesComputation;
        return access$getSupertypesComputation$p != null ? (List) access$getSupertypesComputation$p.invoke() : null;
    }
}
