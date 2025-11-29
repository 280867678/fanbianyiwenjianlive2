package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Lazy.kt */
public final class UnsafeLazyImpl<T> implements Lazy<T>, Serializable {
    private Object _value = UNINITIALIZED_VALUE.INSTANCE;
    private Functions<? extends T> initializer;

    public UnsafeLazyImpl(Functions<? extends T> function0) {
        Intrinsics.checkParameterIsNotNull(function0, "initializer");
        this.initializer = function0;
    }

    public T getValue() {
        if (this._value == UNINITIALIZED_VALUE.INSTANCE) {
            Functions<? extends T> function0 = this.initializer;
            if (function0 != null) {
                this._value = function0.invoke();
                this.initializer = null;
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
        return (T) this._value;
    }

    public boolean isInitialized() {
        return this._value != UNINITIALIZED_VALUE.INSTANCE;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }
}
