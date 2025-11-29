package cd;

import android.os.Handler;
import rxc.Subscription;
import rxc.exceptions.OnErrorNotImplementedException;
import rxc.functions.Action0;
import rxc.internal.operators.CryptoBox;
import rxc.plugins.RxJavaPlugins;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̙̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class RunnableC22517 implements Runnable, Subscription {
    private final Action0 action;
    private final Handler handler;
    private volatile boolean unsubscribed;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC22517(Action0 action0, Handler handler) {
        this.action = action0;
        this.handler = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        IllegalStateException illegalStateException;
        try {
            this.action.call();
        } catch (Throwable th) {
            if (th instanceof OnErrorNotImplementedException) {
                illegalStateException = new IllegalStateException(CryptoBox.decrypt("09C834454C4204D516BA487FAE44867BAE55B8F0BB9ECD0C8D3BB2E1587431A74C4413F10776174122D6EE4BEEFEFDD6EE9D116466951D5686F81E4EA11AFBE0312EFC0C4122EAB6"), th);
            } else {
                illegalStateException = new IllegalStateException(CryptoBox.decrypt("50624D749A4361358D51EEF0D63D8049C5E5454046137A4D1A4991C80E3FE4803B2931220285D13CD3F6B8B234CC5C508B21842FFD0F4B74"), th);
            }
            RxJavaPlugins.getInstance().getErrorHandler().handleError(illegalStateException);
            Thread currentThread = Thread.currentThread();
            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, illegalStateException);
        }
    }

    @Override // rxc.Subscription
    public void unsubscribe() {
        this.unsubscribed = true;
        this.handler.removeCallbacks(this);
    }

    @Override // rxc.Subscription
    public boolean isUnsubscribed() {
        return this.unsubscribed;
    }
}
