package kotlin.reflect.jvm.internal.impl.resolve.constants;

import com.seven.movie.commonsdk.core.EventBusHub.RED;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;

public abstract class ErrorValue extends ConstantValue<Unit> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ErrorValue create(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, RED.MESSAGE);
            return new ErrorValueWithMessage(str);
        }
    }

    public static final class ErrorValueWithMessage extends ErrorValue {
        @NotNull
        private final String message;

        public ErrorValueWithMessage(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, RED.MESSAGE);
            this.message = str;
        }

        @NotNull
        public SimpleType getType(@NotNull ModuleDescriptor moduleDescriptor) {
            Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
            moduleDescriptor = ErrorUtils.createErrorType(this.message);
            Intrinsics.checkNotNullExpressionValue(moduleDescriptor, "ErrorUtils.createErrorType(message)");
            return moduleDescriptor;
        }

        @NotNull
        public String toString() {
            return this.message;
        }
    }

    public ErrorValue() {
        super(Unit.INSTANCE);
    }

    @NotNull
    public Unit getValue() {
        throw new UnsupportedOperationException();
    }
}
