package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

public final class DefaultBuiltIns extends KotlinBuiltIns {
    public static final Companion Companion = new Companion();
    @NotNull
    private static final DefaultBuiltIns Instance = new DefaultBuiltIns(false, 1, null);

    public static final class Companion {
        private Companion() {
        }
    }

    public DefaultBuiltIns() {
        this(false, 1, null);
    }

    @NotNull
    public static final DefaultBuiltIns getInstance() {
        return Instance;
    }

    public DefaultBuiltIns(boolean z) {
        super(new LockBasedStorageManager("DefaultBuiltIns"));
        if (z) {
            createBuiltInsModule(false);
        }
    }

    public /* synthetic */ DefaultBuiltIns(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            z = true;
        }
        this(z);
    }
}
