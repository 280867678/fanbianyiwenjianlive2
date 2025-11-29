package com.facebook.common.internal;

public class Suppliers {
    /* renamed from: of */
    public static <T> Supplier<T> m1657of(final T t) {
        return new Supplier<T>() {
            /* class com.facebook.common.internal.Suppliers.C12901 */

            @Override // com.facebook.common.internal.Supplier
            public T get() {
                return (T) t;
            }
        };
    }

    static {
        new Supplier<Boolean>() {
            /* class com.facebook.common.internal.Suppliers.C12912 */

            @Override // com.facebook.common.internal.Supplier
            public Boolean get() {
                return true;
            }
        };
        new Supplier<Boolean>() {
            /* class com.facebook.common.internal.Suppliers.C12923 */

            @Override // com.facebook.common.internal.Supplier
            public Boolean get() {
                return false;
            }
        };
    }
}
