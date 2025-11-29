package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class Constant extends JavaDefaultValue {
    @NotNull
    private final Object value;

    public Constant(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "value");
        super();
        this.value = obj;
    }
}
