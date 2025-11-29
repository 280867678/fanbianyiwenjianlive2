package co.tinode.tinodesdk;

import android.util.Log;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes3.dex */
public class PromisedReply<T> {
    private static final String TAG = "PromisedReply";
    private CountDownLatch mDoneSignal;
    private Exception mException;
    private FailureListener<T> mFailure;
    private PromisedReply<T> mNextPromise;
    private T mResult;
    private volatile State mState;
    private SuccessListener<T> mSuccess;

    /* loaded from: classes3.dex */
    public static abstract class FailureListener<U> {
        public abstract <E extends Exception> PromisedReply<U> onFailure(E e) throws Exception;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum State {
        WAITING,
        RESOLVED,
        REJECTED
    }

    /* loaded from: classes3.dex */
    public static abstract class SuccessListener<U> {
        public abstract PromisedReply<U> onSuccess(U u) throws Exception;
    }

    public PromisedReply() {
        this.mResult = null;
        this.mException = null;
        this.mState = State.WAITING;
        this.mSuccess = null;
        this.mFailure = null;
        this.mNextPromise = null;
        this.mDoneSignal = new CountDownLatch(1);
    }

    public PromisedReply(T t) {
        this.mResult = null;
        this.mException = null;
        this.mState = State.WAITING;
        this.mSuccess = null;
        this.mFailure = null;
        this.mNextPromise = null;
        this.mResult = t;
        this.mState = State.RESOLVED;
        this.mDoneSignal = new CountDownLatch(0);
    }

    public <E extends Exception> PromisedReply(E e) {
        this.mResult = null;
        this.mException = null;
        this.mState = State.WAITING;
        this.mSuccess = null;
        this.mFailure = null;
        this.mNextPromise = null;
        this.mException = e;
        this.mState = State.REJECTED;
        this.mDoneSignal = new CountDownLatch(0);
    }

    public PromisedReply<T> thenApply(SuccessListener<T> successListener, FailureListener<T> failureListener) {
        PromisedReply<T> promisedReply;
        synchronized (this) {
            if (this.mNextPromise == null) {
                this.mSuccess = successListener;
                this.mFailure = failureListener;
                this.mNextPromise = new PromisedReply<>();
                try {
                    int i = C19071.$SwitchMap$co$tinode$tinodesdk$PromisedReply$State[this.mState.ordinal()];
                    if (i == 1) {
                        callOnSuccess(this.mResult);
                    } else if (i == 2) {
                        callOnFailure(this.mException);
                    }
                } catch (Exception e) {
                    this.mNextPromise = new PromisedReply<>(e);
                }
                promisedReply = this.mNextPromise;
            } else {
                throw new IllegalStateException("Multiple calls to thenApply are not supported");
            }
        }
        return promisedReply;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: co.tinode.tinodesdk.PromisedReply$1 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C19071 {
        static final /* synthetic */ int[] $SwitchMap$co$tinode$tinodesdk$PromisedReply$State = new int[State.values().length];

        static {
            try {
                $SwitchMap$co$tinode$tinodesdk$PromisedReply$State[State.RESOLVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$co$tinode$tinodesdk$PromisedReply$State[State.REJECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$co$tinode$tinodesdk$PromisedReply$State[State.WAITING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public PromisedReply<T> thenApply(SuccessListener<T> successListener) {
        return thenApply(successListener, null);
    }

    public PromisedReply<T> thenCatch(FailureListener<T> failureListener) {
        return thenApply(null, failureListener);
    }

    private void callOnSuccess(T t) throws Exception {
        try {
            handleSuccess(this.mSuccess != null ? this.mSuccess.onSuccess(t) : null);
        } catch (Exception e) {
            handleFailure(e);
        }
    }

    private void callOnFailure(Exception exc) throws Exception {
        FailureListener<T> failureListener = this.mFailure;
        if (failureListener != null) {
            try {
                handleSuccess(failureListener.onFailure(exc));
            } catch (Exception e) {
                handleFailure(e);
            }
        } else {
            handleFailure(exc);
        }
    }

    private void handleSuccess(PromisedReply<T> promisedReply) throws Exception {
        PromisedReply<T> promisedReply2 = this.mNextPromise;
        if (promisedReply2 == null) {
            if (promisedReply != null && promisedReply.mState == State.REJECTED) {
                throw promisedReply.mException;
            }
        } else if (promisedReply == null) {
            promisedReply2.resolve(this.mResult);
        } else if (promisedReply.mState == State.RESOLVED) {
            this.mNextPromise.resolve(promisedReply.mResult);
        } else if (promisedReply.mState == State.REJECTED) {
            this.mNextPromise.reject(promisedReply.mException);
        } else {
            promisedReply.insertNextPromise(this.mNextPromise);
        }
    }

    private void handleFailure(Exception exc) throws Exception {
        PromisedReply<T> promisedReply = this.mNextPromise;
        if (promisedReply != null) {
            promisedReply.reject(exc);
            return;
        }
        throw exc;
    }

    public boolean isResolved() {
        return this.mState == State.RESOLVED;
    }

    public boolean isRejected() {
        return this.mState == State.REJECTED;
    }

    public boolean isDone() {
        return this.mState == State.RESOLVED || this.mState == State.REJECTED;
    }

    public void resolve(T t) throws Exception {
        synchronized (this) {
            if (this.mState == State.WAITING) {
                this.mState = State.RESOLVED;
                this.mResult = t;
                callOnSuccess(t);
                this.mDoneSignal.countDown();
            } else {
                this.mDoneSignal.countDown();
                throw new IllegalStateException("Promise is already completed");
            }
        }
    }

    public void reject(Exception exc) throws Exception {
        Log.d(TAG, "REJECTING promise " + this, exc);
        synchronized (this) {
            if (this.mState == State.WAITING) {
                this.mState = State.REJECTED;
                this.mException = exc;
                callOnFailure(exc);
                this.mDoneSignal.countDown();
            } else {
                this.mDoneSignal.countDown();
                throw new IllegalStateException("Promise is already completed");
            }
        }
    }

    public boolean waitResult() throws InterruptedException {
        this.mDoneSignal.await();
        return isResolved();
    }

    public T getResult() throws Exception {
        this.mDoneSignal.await();
        int i = C19071.$SwitchMap$co$tinode$tinodesdk$PromisedReply$State[this.mState.ordinal()];
        if (i == 1) {
            return this.mResult;
        }
        if (i != 2) {
            throw new IllegalStateException("Promise cannot be in WAITING state");
        }
        throw this.mException;
    }

    private void insertNextPromise(PromisedReply<T> promisedReply) {
        synchronized (this) {
            if (this.mNextPromise != null) {
                promisedReply.insertNextPromise(this.mNextPromise);
            }
            this.mNextPromise = promisedReply;
        }
    }
}
