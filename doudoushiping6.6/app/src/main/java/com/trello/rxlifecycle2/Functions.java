package com.trello.rxlifecycle2;

import io.reactivex.AbstractC17725a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p468c.AbstractC17784r;
import java.util.concurrent.CancellationException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class Functions {
    static final AbstractC17774h<Throwable, Boolean> RESUME_FUNCTION = new AbstractC17774h<Throwable, Boolean>() { // from class: com.trello.rxlifecycle2.Functions.1
        public Boolean apply(Throwable th) throws Exception {
            if (th instanceof OutsideLifecycleException) {
                return true;
            }
            C17797a.m17025a(th);
            return false;
        }
    };
    static final AbstractC17784r<Boolean> SHOULD_COMPLETE = new AbstractC17784r<Boolean>() { // from class: com.trello.rxlifecycle2.Functions.2
        public boolean test(Boolean bool) throws Exception {
            return bool.booleanValue();
        }
    };
    static final AbstractC17774h<Object, AbstractC17725a> CANCEL_COMPLETABLE = new AbstractC17774h<Object, AbstractC17725a>() { // from class: com.trello.rxlifecycle2.Functions.3
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.reactivex.p468c.AbstractC17774h
        public AbstractC17725a apply(Object obj) throws Exception {
            return AbstractC17725a.m17394a((Throwable) new CancellationException());
        }
    };

    private Functions() {
        throw new AssertionError("No instances!");
    }
}
