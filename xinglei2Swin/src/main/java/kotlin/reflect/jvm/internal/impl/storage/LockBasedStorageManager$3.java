package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.LockBasedNotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.RecursionDetectedResult;
import org.jetbrains.annotations.NotNull;

class LockBasedStorageManager$3 extends LockBasedNotNullLazyValue<T> {
    final /* synthetic */ LockBasedStorageManager this$0;
    final /* synthetic */ Object val$onRecursiveCall;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", new Object[]{"kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$3", "recursionDetected"}));
    }

    LockBasedStorageManager$3(LockBasedStorageManager lockBasedStorageManager, LockBasedStorageManager lockBasedStorageManager2, Function0 function0, Object obj) {
        this.this$0 = lockBasedStorageManager;
        this.val$onRecursiveCall = obj;
        super(lockBasedStorageManager2, function0);
    }

    @NotNull
    protected RecursionDetectedResult<T> recursionDetected(boolean z) {
        z = RecursionDetectedResult.value(this.val$onRecursiveCall);
        if (!z) {
            $$$reportNull$$$0(0);
        }
        return z;
    }
}
