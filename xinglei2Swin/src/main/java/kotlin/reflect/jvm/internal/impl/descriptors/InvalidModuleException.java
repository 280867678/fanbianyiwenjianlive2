package kotlin.reflect.jvm.internal.impl.descriptors;

import com.seven.movie.commonsdk.core.EventBusHub.RED;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class InvalidModuleException extends IllegalStateException {
    public InvalidModuleException(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, RED.MESSAGE);
        super(str);
    }
}
