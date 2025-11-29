package com.slzhibo.library.utils.rxlifecycle2;

import java.util.concurrent.CancellationException;
import io1.reactivex.Completable;
import io1.reactivex.functions.AbstractC6140j;
import io1.reactivex.functions.Function;
import io1.reactivex.p508z.Exceptions;

/* loaded from: classes2.dex */
public final class Functions {
    public static final Function<Throwable, Boolean> RESUME_FUNCTION = new Function<Throwable, Boolean>() { // from class: com.slzhibo.library.utils.rxlifecycle2.Functions.1
        public Boolean apply(Throwable th) throws Exception {
            if (th instanceof OutsideLifecycleException) {
                return true;
            }
            Exceptions.m441a(th);
            throw null;
        }
    };
    public static final AbstractC6140j<Boolean> SHOULD_COMPLETE = new AbstractC6140j<Boolean>() { // from class: com.slzhibo.library.utils.rxlifecycle2.Functions.2
        public boolean test(Boolean bool) throws Exception {
            return bool.booleanValue();
        }
    };
    public static final Function<Object, Completable> CANCEL_COMPLETABLE = new Function<Object, Completable>() { // from class: com.slzhibo.library.utils.rxlifecycle2.Functions.3
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p481f.p482a.p483a0.Function
        public Completable apply(Object obj) throws Exception {
            return Completable.m718a(new CancellationException());
        }
    };

    public Functions() {
        throw new AssertionError("No instances!");
    }
}
