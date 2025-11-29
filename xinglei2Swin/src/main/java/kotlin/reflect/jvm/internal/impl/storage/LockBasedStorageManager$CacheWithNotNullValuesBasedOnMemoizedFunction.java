package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.CacheWithNullableValuesBasedOnMemoizedFunction;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.KeyWithComputation;
import org.jetbrains.annotations.NotNull;

class LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction<K, V> extends CacheWithNullableValuesBasedOnMemoizedFunction<K, V> implements CacheWithNotNullValues<K, V> {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str = i != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i != 3 ? 3 : 2)];
        String str2 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
        if (i == 1) {
            objArr[0] = "map";
        } else if (i == 2) {
            objArr[0] = "computation";
        } else if (i != 3) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = str2;
        }
        String str3 = "computeIfAbsent";
        if (i != 3) {
            objArr[1] = str2;
        } else {
            objArr[1] = str3;
        }
        if (i == 2) {
            objArr[2] = str3;
        } else if (i != 3) {
            objArr[2] = "<init>";
        }
        str = String.format(str, objArr);
        throw (i != 3 ? new IllegalArgumentException(str) : new IllegalStateException(str));
    }

    private LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<KeyWithComputation<K, V>, Object> concurrentMap) {
        if (lockBasedStorageManager == null) {
            $$$reportNull$$$0(0);
        }
        if (concurrentMap == null) {
            $$$reportNull$$$0(1);
        }
        super(lockBasedStorageManager, concurrentMap, null);
    }

    @NotNull
    public V computeIfAbsent(K k, @NotNull Function0<? extends V> function0) {
        if (function0 == null) {
            $$$reportNull$$$0(2);
        }
        k = super.computeIfAbsent(k, function0);
        if (k == null) {
            $$$reportNull$$$0(3);
        }
        return k;
    }
}
