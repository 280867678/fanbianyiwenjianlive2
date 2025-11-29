package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;

final class NewCapturedTypeConstructor$initializeSupertypes$2 extends Lambda implements Function0<List<? extends UnwrappedType>> {
    final /* synthetic */ List $supertypes;

    NewCapturedTypeConstructor$initializeSupertypes$2(List list) {
        this.$supertypes = list;
        super(0);
    }

    @NotNull
    public final List<UnwrappedType> invoke() {
        return this.$supertypes;
    }
}
