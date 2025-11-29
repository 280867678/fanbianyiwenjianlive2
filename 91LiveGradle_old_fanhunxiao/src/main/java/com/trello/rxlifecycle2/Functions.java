package com.trello.rxlifecycle2;

import java.util.concurrent.CancellationException;
import p114io.reactivex.Completable;
import p114io.reactivex.exceptions.Exceptions;
import p114io.reactivex.functions.Function;
import p114io.reactivex.functions.Predicate;

final class Functions {
    static final Function<Throwable, Boolean> RESUME_FUNCTION = new Function<Throwable, Boolean>() {
        /* class com.trello.rxlifecycle2.Functions.C48031 */

        public Boolean apply(Throwable th) throws Exception {
            if (th instanceof OutsideLifecycleException) {
                return true;
            }
            Exceptions.propagate(th);
            throw null;
        }
    };
    static final Predicate<Boolean> SHOULD_COMPLETE = new Predicate<Boolean>() {
        /* class com.trello.rxlifecycle2.Functions.C48042 */

        public boolean test(Boolean bool) throws Exception {
            return bool.booleanValue();
        }
    };

    static {
        new Function<Object, Completable>() {
            /* class com.trello.rxlifecycle2.Functions.C48053 */

            @Override // p114io.reactivex.functions.Function
            public Completable apply(Object obj) throws Exception {
                return Completable.error(new CancellationException());
            }
        };
    }
}
