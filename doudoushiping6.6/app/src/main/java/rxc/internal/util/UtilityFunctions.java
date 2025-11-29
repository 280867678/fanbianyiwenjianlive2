package rxc.internal.util;

import rxc.functions.Func1;
import rxc.internal.operators.CryptoBox;

/* loaded from: classes6.dex */
public final class UtilityFunctions {
    private UtilityFunctions() {
        throw new IllegalStateException(CryptoBox.decrypt("A3A73290A15D41E4D1A7D354B36D34CA"));
    }

    public static <T> Func1<? super T, Boolean> alwaysTrue() {
        return AlwaysTrue.INSTANCE;
    }

    public static <T> Func1<? super T, Boolean> alwaysFalse() {
        return AlwaysFalse.INSTANCE;
    }

    public static <T> Func1<T, T> identity() {
        return new Func1<T, T>() { // from class: rxc.internal.util.UtilityFunctions.1
            @Override // rxc.functions.Func1
            public T call(T t) {
                return t;
            }
        };
    }

    /* loaded from: classes6.dex */
    enum AlwaysTrue implements Func1<Object, Boolean> {
        INSTANCE;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // rxc.functions.Func1
        public Boolean call(Object obj) {
            return true;
        }
    }

    /* loaded from: classes6.dex */
    enum AlwaysFalse implements Func1<Object, Boolean> {
        INSTANCE;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // rxc.functions.Func1
        public Boolean call(Object obj) {
            return false;
        }
    }
}
