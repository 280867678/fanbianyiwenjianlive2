package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.LockBasedLazyValueWithPostCompute;
import org.jetbrains.annotations.NotNull;

abstract class LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute<T> extends LockBasedLazyValueWithPostCompute<T> implements NotNullLazyValue<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str = i != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i != 2 ? 3 : 2)];
        String str2 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        if (i == 1) {
            objArr[0] = "computable";
        } else if (i != 2) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = str2;
        }
        if (i != 2) {
            objArr[1] = str2;
        } else {
            objArr[1] = "invoke";
        }
        if (i != 2) {
            objArr[2] = "<init>";
        }
        str = String.format(str, objArr);
        throw (i != 2 ? new IllegalArgumentException(str) : new IllegalStateException(str));
    }

    public LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull Function0<? extends T> function0) {
        if (lockBasedStorageManager == null) {
            $$$reportNull$$$0(0);
        }
        if (function0 == null) {
            $$$reportNull$$$0(1);
        }
        super(lockBasedStorageManager, function0);
    }

    @NotNull
    public T invoke() {
        T invoke = super.invoke();
        if (invoke == null) {
            $$$reportNull$$$0(2);
        }
        return invoke;
    }
}
