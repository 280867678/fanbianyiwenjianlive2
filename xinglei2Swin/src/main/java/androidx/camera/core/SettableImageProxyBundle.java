package androidx.camera.core;

import android.util.SparseArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.ImageProxyBundle;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class SettableImageProxyBundle implements ImageProxyBundle {
    private final List<Integer> mCaptureIdList;
    @GuardedBy("mLock")
    private boolean mClosed = false;
    @GuardedBy("mLock")
    final SparseArray<Completer<ImageProxy>> mCompleters = new SparseArray();
    @GuardedBy("mLock")
    private final SparseArray<ListenableFuture<ImageProxy>> mFutureResults = new SparseArray();
    final Object mLock = new Object();
    @GuardedBy("mLock")
    private final List<ImageProxy> mOwnedImageProxies = new ArrayList();

    SettableImageProxyBundle(List<Integer> list) {
        this.mCaptureIdList = list;
        setup();
    }

    @NonNull
    public ListenableFuture<ImageProxy> getImageProxy(int i) {
        ListenableFuture<ImageProxy> listenableFuture;
        synchronized (this.mLock) {
            if (this.mClosed) {
                throw new IllegalStateException("ImageProxyBundle already closed.");
            }
            listenableFuture = (ListenableFuture) this.mFutureResults.get(i);
            if (listenableFuture != null) {
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ImageProxyBundle does not contain this id: ");
                stringBuilder.append(i);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return listenableFuture;
    }

    @NonNull
    public List<Integer> getCaptureIds() {
        return Collections.unmodifiableList(this.mCaptureIdList);
    }

    void addImageProxy(ImageProxy imageProxy) {
        synchronized (this.mLock) {
            if (this.mClosed) {
                return;
            }
            Integer num = (Integer) imageProxy.getImageInfo().getTag();
            if (num != null) {
                Completer completer = (Completer) this.mCompleters.get(num.intValue());
                if (completer != null) {
                    this.mOwnedImageProxies.add(imageProxy);
                    completer.set(imageProxy);
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ImageProxyBundle does not contain this id: ");
                stringBuilder.append(num);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            throw new IllegalArgumentException("CaptureId is null.");
        }
    }

    void close() {
        synchronized (this.mLock) {
            if (this.mClosed) {
                return;
            }
            for (ImageProxy close : this.mOwnedImageProxies) {
                close.close();
            }
            this.mOwnedImageProxies.clear();
            this.mFutureResults.clear();
            this.mCompleters.clear();
            this.mClosed = true;
        }
    }

    void reset() {
        synchronized (this.mLock) {
            if (this.mClosed) {
                return;
            }
            for (ImageProxy close : this.mOwnedImageProxies) {
                close.close();
            }
            this.mOwnedImageProxies.clear();
            this.mFutureResults.clear();
            this.mCompleters.clear();
            setup();
        }
    }

    private void setup() {
        synchronized (this.mLock) {
            for (Integer intValue : this.mCaptureIdList) {
                final int intValue2 = intValue.intValue();
                this.mFutureResults.put(intValue2, CallbackToFutureAdapter.getFuture(new Resolver<ImageProxy>() {
                    public Object attachCompleter(@NonNull Completer<ImageProxy> completer) {
                        synchronized (SettableImageProxyBundle.this.mLock) {
                            SettableImageProxyBundle.this.mCompleters.put(intValue2, completer);
                        }
                        completer = new StringBuilder();
                        completer.append("getImageProxy(id: ");
                        completer.append(intValue2);
                        completer.append(")");
                        return completer.toString();
                    }
                }));
            }
        }
    }
}
