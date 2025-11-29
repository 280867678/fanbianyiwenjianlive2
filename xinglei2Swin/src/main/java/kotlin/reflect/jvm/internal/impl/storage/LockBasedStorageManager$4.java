package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.RecursionDetectedResult;
import org.jetbrains.annotations.NotNull;

class LockBasedStorageManager$4 extends LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute<T> {
    final /* synthetic */ LockBasedStorageManager this$0;
    final /* synthetic */ Function1 val$onRecursiveCall;
    final /* synthetic */ Function1 val$postCompute;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str = i != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i != 2 ? 2 : 3)];
        String str2 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4";
        if (i != 2) {
            objArr[0] = str2;
        } else {
            objArr[0] = "value";
        }
        if (i != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = str2;
        }
        if (i == 2) {
            objArr[2] = "doPostCompute";
        }
        str = String.format(str, objArr);
        throw (i != 2 ? new IllegalStateException(str) : new IllegalArgumentException(str));
    }

    LockBasedStorageManager$4(LockBasedStorageManager lockBasedStorageManager, LockBasedStorageManager lockBasedStorageManager2, Function0 function0, Function1 function1, Function1 function12) {
        this.this$0 = lockBasedStorageManager;
        this.val$onRecursiveCall = function1;
        this.val$postCompute = function12;
        super(lockBasedStorageManager2, function0);
    }

    @NotNull
    protected RecursionDetectedResult<T> recursionDetected(boolean z) {
        Function1 function1 = this.val$onRecursiveCall;
        if (function1 == null) {
            z = super.recursionDetected(z);
            if (!z) {
                $$$reportNull$$$0(0);
            }
            return z;
        }
        z = RecursionDetectedResult.value(function1.invoke(Boolean.valueOf(z)));
        if (!z) {
            $$$reportNull$$$0(1);
        }
        return z;
    }

    protected void doPostCompute(@NotNull T t) {
        if (t == null) {
            $$$reportNull$$$0(2);
        }
        this.val$postCompute.invoke(t);
    }
}
