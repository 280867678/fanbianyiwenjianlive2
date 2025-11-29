package androidx.camera.core.impl;

import android.util.Log;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import com.alipay.sdk.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class DeferrableSurface {
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);
    private static final String TAG = "DeferrableSurface";
    private static AtomicInteger sTotalCount = new AtomicInteger(0);
    private static AtomicInteger sUsedCount = new AtomicInteger(0);
    @GuardedBy("mLock")
    private boolean mClosed = false;
    private final Object mLock = new Object();
    @GuardedBy("mLock")
    private Completer<Void> mTerminationCompleter;
    private final ListenableFuture<Void> mTerminationFuture = CallbackToFutureAdapter.getFuture(new -$$Lambda$DeferrableSurface$4AwivYkWbX9ifTwpoNEQg994K4I());
    @GuardedBy("mLock")
    private int mUseCount = 0;

    @RestrictTo({Scope.LIBRARY_GROUP})
    public static final class SurfaceClosedException extends Exception {
        DeferrableSurface mDeferrableSurface;

        public SurfaceClosedException(@NonNull String str, @NonNull DeferrableSurface deferrableSurface) {
            super(str);
            this.mDeferrableSurface = deferrableSurface;
        }

        @NonNull
        public DeferrableSurface getDeferrableSurface() {
            return this.mDeferrableSurface;
        }
    }

    public static final class SurfaceUnavailableException extends Exception {
        public SurfaceUnavailableException(@NonNull String str) {
            super(str);
        }
    }

    @NonNull
    protected abstract ListenableFuture<Surface> provideSurface();

    public DeferrableSurface() {
        if (DEBUG) {
            printGlobalDebugCounts("Surface created", sTotalCount.incrementAndGet(), sUsedCount.get());
            this.mTerminationFuture.addListener(new -$$Lambda$DeferrableSurface$XxjDv83UzOW4COPv7lY3gXa8cFA(this, Log.getStackTraceString(new Exception())), CameraXExecutors.directExecutor());
        }
    }

    public /* synthetic */ Object lambda$new$0$DeferrableSurface(Completer completer) throws Exception {
        synchronized (this.mLock) {
            this.mTerminationCompleter = completer;
        }
        completer = new StringBuilder();
        completer.append("DeferrableSurface-termination(");
        completer.append(this);
        completer.append(")");
        return completer.toString();
    }

    public /* synthetic */ void lambda$new$1$DeferrableSurface(String str) {
        try {
            this.mTerminationFuture.get();
            printGlobalDebugCounts("Surface terminated", sTotalCount.decrementAndGet(), sUsedCount.get());
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unexpected surface termination for ");
            stringBuilder.append(this);
            stringBuilder.append("\nStack Trace:\n");
            stringBuilder.append(str);
            Log.e(TAG, stringBuilder.toString());
            throw new IllegalArgumentException("DeferrableSurface terminated with unexpected exception.", e);
        }
    }

    private void printGlobalDebugCounts(@NonNull String str, int i, int i2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("[total_surfaces=");
        stringBuilder.append(i);
        stringBuilder.append(", used_surfaces=");
        stringBuilder.append(i2);
        stringBuilder.append("](");
        stringBuilder.append(this);
        stringBuilder.append(i.d);
        Log.d(TAG, stringBuilder.toString());
    }

    @NonNull
    public final ListenableFuture<Surface> getSurface() {
        synchronized (this.mLock) {
            if (this.mClosed) {
                ListenableFuture<Surface> immediateFailedFuture = Futures.immediateFailedFuture(new SurfaceClosedException("DeferrableSurface already closed.", this));
                return immediateFailedFuture;
            }
            immediateFailedFuture = provideSurface();
            return immediateFailedFuture;
        }
    }

    @NonNull
    public ListenableFuture<Void> getTerminationFuture() {
        return Futures.nonCancellationPropagating(this.mTerminationFuture);
    }

    public void incrementUseCount() throws SurfaceClosedException {
        synchronized (this.mLock) {
            if (this.mUseCount == 0) {
                if (this.mClosed) {
                    throw new SurfaceClosedException("Cannot begin use on a closed surface.", this);
                }
            }
            this.mUseCount++;
            if (DEBUG) {
                if (this.mUseCount == 1) {
                    printGlobalDebugCounts("New surface in use", sTotalCount.get(), sUsedCount.incrementAndGet());
                }
                String str = TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("use count+1, useCount=");
                stringBuilder.append(this.mUseCount);
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                stringBuilder.append(this);
                Log.d(str, stringBuilder.toString());
            }
        }
    }

    public final void close() {
        Completer completer;
        synchronized (this.mLock) {
            if (this.mClosed) {
                completer = null;
            } else {
                this.mClosed = true;
                if (this.mUseCount == 0) {
                    completer = this.mTerminationCompleter;
                    this.mTerminationCompleter = null;
                } else {
                    completer = null;
                }
                if (DEBUG) {
                    String str = TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("surface closed,  useCount=");
                    stringBuilder.append(this.mUseCount);
                    stringBuilder.append(" closed=true ");
                    stringBuilder.append(this);
                    Log.d(str, stringBuilder.toString());
                }
            }
        }
        if (completer != null) {
            completer.set(null);
        }
    }

    public void decrementUseCount() {
        Completer completer;
        synchronized (this.mLock) {
            if (this.mUseCount != 0) {
                this.mUseCount--;
                if (this.mUseCount == 0 && this.mClosed) {
                    completer = this.mTerminationCompleter;
                    this.mTerminationCompleter = null;
                } else {
                    completer = null;
                }
                if (DEBUG) {
                    String str = TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("use count-1,  useCount=");
                    stringBuilder.append(this.mUseCount);
                    stringBuilder.append(" closed=");
                    stringBuilder.append(this.mClosed);
                    stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    stringBuilder.append(this);
                    Log.d(str, stringBuilder.toString());
                    if (this.mUseCount == 0 && DEBUG) {
                        printGlobalDebugCounts("Surface no longer in use", sTotalCount.get(), sUsedCount.decrementAndGet());
                    }
                }
            } else {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
        }
        if (completer != null) {
            completer.set(null);
        }
    }

    @RestrictTo({Scope.TESTS})
    public int getUseCount() {
        int i;
        synchronized (this.mLock) {
            i = this.mUseCount;
        }
        return i;
    }
}
