package androidx.camera.core;

import android.media.ImageReader;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener;
import androidx.camera.core.internal.CameraCaptureResultImageInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

class MetadataImageReader implements ImageReaderProxy, OnImageCloseListener {
    private static final String TAG = "MetadataImageReader";
    @GuardedBy("mLock")
    private final List<ImageProxy> mAcquiredImageProxies;
    private CameraCaptureCallback mCameraCaptureCallback;
    @GuardedBy("mLock")
    private boolean mClosed;
    @GuardedBy("mLock")
    @Nullable
    private Executor mExecutor;
    @GuardedBy("mLock")
    private int mImageProxiesIndex;
    @GuardedBy("mLock")
    private final ImageReaderProxy mImageReaderProxy;
    @GuardedBy("mLock")
    @Nullable
    OnImageAvailableListener mListener;
    private final Object mLock;
    @GuardedBy("mLock")
    private final List<ImageProxy> mMatchedImageProxies;
    @GuardedBy("mLock")
    private final LongSparseArray<ImageInfo> mPendingImageInfos;
    @GuardedBy("mLock")
    private final LongSparseArray<ImageProxy> mPendingImages;
    private OnImageAvailableListener mTransformedListener;

    MetadataImageReader(int i, int i2, int i3, int i4) {
        this(createImageReaderProxy(i, i2, i3, i4));
    }

    private static ImageReaderProxy createImageReaderProxy(int i, int i2, int i3, int i4) {
        return new AndroidImageReaderProxy(ImageReader.newInstance(i, i2, i3, i4));
    }

    MetadataImageReader(@NonNull ImageReaderProxy imageReaderProxy) {
        this.mLock = new Object();
        this.mCameraCaptureCallback = new CameraCaptureCallback() {
            public void onCaptureCompleted(@NonNull CameraCaptureResult cameraCaptureResult) {
                super.onCaptureCompleted(cameraCaptureResult);
                MetadataImageReader.this.resultIncoming(cameraCaptureResult);
            }
        };
        this.mTransformedListener = new OnImageAvailableListener() {
            public void onImageAvailable(@NonNull ImageReaderProxy imageReaderProxy) {
                MetadataImageReader.this.imageIncoming(imageReaderProxy);
            }
        };
        this.mClosed = false;
        this.mPendingImageInfos = new LongSparseArray();
        this.mPendingImages = new LongSparseArray();
        this.mAcquiredImageProxies = new ArrayList();
        this.mImageReaderProxy = imageReaderProxy;
        this.mImageProxiesIndex = 0;
        this.mMatchedImageProxies = new ArrayList(getMaxImages());
    }

    @Nullable
    public ImageProxy acquireLatestImage() {
        synchronized (this.mLock) {
            if (this.mMatchedImageProxies.isEmpty()) {
                return null;
            } else if (this.mImageProxiesIndex < this.mMatchedImageProxies.size()) {
                int i;
                List<ImageProxy> arrayList = new ArrayList();
                for (i = 0; i < this.mMatchedImageProxies.size() - 1; i++) {
                    if (!this.mAcquiredImageProxies.contains(this.mMatchedImageProxies.get(i))) {
                        arrayList.add((ImageProxy) this.mMatchedImageProxies.get(i));
                    }
                }
                for (ImageProxy close : arrayList) {
                    close.close();
                }
                this.mImageProxiesIndex = this.mMatchedImageProxies.size() - 1;
                List list = this.mMatchedImageProxies;
                i = this.mImageProxiesIndex;
                this.mImageProxiesIndex = i + 1;
                ImageProxy imageProxy = (ImageProxy) list.get(i);
                this.mAcquiredImageProxies.add(imageProxy);
                return imageProxy;
            } else {
                throw new IllegalStateException("Maximum image number reached.");
            }
        }
    }

    @Nullable
    public ImageProxy acquireNextImage() {
        synchronized (this.mLock) {
            if (this.mMatchedImageProxies.isEmpty()) {
                return null;
            } else if (this.mImageProxiesIndex < this.mMatchedImageProxies.size()) {
                List list = this.mMatchedImageProxies;
                int i = this.mImageProxiesIndex;
                this.mImageProxiesIndex = i + 1;
                ImageProxy imageProxy = (ImageProxy) list.get(i);
                this.mAcquiredImageProxies.add(imageProxy);
                return imageProxy;
            } else {
                throw new IllegalStateException("Maximum image number reached.");
            }
        }
    }

    public void close() {
        synchronized (this.mLock) {
            if (this.mClosed) {
                return;
            }
            for (ImageProxy close : new ArrayList(this.mMatchedImageProxies)) {
                close.close();
            }
            this.mMatchedImageProxies.clear();
            this.mImageReaderProxy.close();
            this.mClosed = true;
        }
    }

    public int getHeight() {
        int height;
        synchronized (this.mLock) {
            height = this.mImageReaderProxy.getHeight();
        }
        return height;
    }

    public int getWidth() {
        int width;
        synchronized (this.mLock) {
            width = this.mImageReaderProxy.getWidth();
        }
        return width;
    }

    public int getImageFormat() {
        int imageFormat;
        synchronized (this.mLock) {
            imageFormat = this.mImageReaderProxy.getImageFormat();
        }
        return imageFormat;
    }

    public int getMaxImages() {
        int maxImages;
        synchronized (this.mLock) {
            maxImages = this.mImageReaderProxy.getMaxImages();
        }
        return maxImages;
    }

    @NonNull
    public Surface getSurface() {
        Surface surface;
        synchronized (this.mLock) {
            surface = this.mImageReaderProxy.getSurface();
        }
        return surface;
    }

    public void setOnImageAvailableListener(@NonNull OnImageAvailableListener onImageAvailableListener, @NonNull Executor executor) {
        synchronized (this.mLock) {
            this.mListener = onImageAvailableListener;
            this.mExecutor = executor;
            this.mImageReaderProxy.setOnImageAvailableListener(this.mTransformedListener, executor);
        }
    }

    public void onImageClose(ImageProxy imageProxy) {
        synchronized (this.mLock) {
            dequeImageProxy(imageProxy);
        }
    }

    private void enqueueImageProxy(SettableImageProxy settableImageProxy) {
        synchronized (this.mLock) {
            if (this.mMatchedImageProxies.size() < getMaxImages()) {
                settableImageProxy.addOnImageCloseListener(this);
                this.mMatchedImageProxies.add(settableImageProxy);
                if (this.mListener != null) {
                    if (this.mExecutor != null) {
                        this.mExecutor.execute(new Runnable() {
                            public void run() {
                                ImageReaderProxy imageReaderProxy = MetadataImageReader.this;
                                imageReaderProxy.mListener.onImageAvailable(imageReaderProxy);
                            }
                        });
                    } else {
                        this.mListener.onImageAvailable(this);
                    }
                }
            } else {
                Log.d("TAG", "Maximum image number reached.");
                settableImageProxy.close();
            }
        }
    }

    private void dequeImageProxy(ImageProxy imageProxy) {
        synchronized (this.mLock) {
            int indexOf = this.mMatchedImageProxies.indexOf(imageProxy);
            if (indexOf >= 0) {
                this.mMatchedImageProxies.remove(indexOf);
                if (indexOf <= this.mImageProxiesIndex) {
                    this.mImageProxiesIndex--;
                }
            }
            this.mAcquiredImageProxies.remove(imageProxy);
        }
    }

    CameraCaptureCallback getCameraCaptureCallback() {
        return this.mCameraCaptureCallback;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    void imageIncoming(androidx.camera.core.impl.ImageReaderProxy r7) {
        /*
        r6 = this;
        r0 = r6.mLock;
        monitor-enter(r0);
        r1 = r6.mClosed;	 Catch:{ all -> 0x0039 }
        if (r1 == 0) goto L_0x0009;
    L_0x0007:
        monitor-exit(r0);	 Catch:{ all -> 0x0039 }
        return;
    L_0x0009:
        r1 = 0;
    L_0x000a:
        r2 = 0;
        r2 = r7.acquireNextImage();	 Catch:{ IllegalStateException -> 0x0026 }
        if (r2 == 0) goto L_0x002e;
    L_0x0011:
        r1 = r1 + 1;
        r3 = r6.mPendingImages;	 Catch:{ all -> 0x0039 }
        r4 = r2.getImageInfo();	 Catch:{ all -> 0x0039 }
        r4 = r4.getTimestamp();	 Catch:{ all -> 0x0039 }
        r3.put(r4, r2);	 Catch:{ all -> 0x0039 }
        r6.matchImages();	 Catch:{ all -> 0x0039 }
        goto L_0x002e;
    L_0x0024:
        r7 = move-exception;
        goto L_0x0038;
    L_0x0026:
        r3 = move-exception;
        r4 = "MetadataImageReader";
        r5 = "Failed to acquire next image.";
        android.util.Log.d(r4, r5, r3);	 Catch:{ all -> 0x0024 }
    L_0x002e:
        if (r2 == 0) goto L_0x0036;
    L_0x0030:
        r2 = r7.getMaxImages();	 Catch:{ all -> 0x0039 }
        if (r1 < r2) goto L_0x000a;
    L_0x0036:
        monitor-exit(r0);	 Catch:{ all -> 0x0039 }
        return;
    L_0x0038:
        throw r7;	 Catch:{ all -> 0x0039 }
    L_0x0039:
        r7 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0039 }
        goto L_0x003d;
    L_0x003c:
        throw r7;
    L_0x003d:
        goto L_0x003c;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.MetadataImageReader.imageIncoming(androidx.camera.core.impl.ImageReaderProxy):void");
    }

    void resultIncoming(CameraCaptureResult cameraCaptureResult) {
        synchronized (this.mLock) {
            if (this.mClosed) {
                return;
            }
            this.mPendingImageInfos.put(cameraCaptureResult.getTimestamp(), new CameraCaptureResultImageInfo(cameraCaptureResult));
            matchImages();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void removeStaleData() {
        /*
        r10 = this;
        r0 = r10.mLock;
        monitor-enter(r0);
        r1 = r10.mPendingImages;	 Catch:{ all -> 0x008e }
        r1 = r1.size();	 Catch:{ all -> 0x008e }
        if (r1 == 0) goto L_0x008c;
    L_0x000b:
        r1 = r10.mPendingImageInfos;	 Catch:{ all -> 0x008e }
        r1 = r1.size();	 Catch:{ all -> 0x008e }
        if (r1 != 0) goto L_0x0015;
    L_0x0013:
        goto L_0x008c;
    L_0x0015:
        r1 = r10.mPendingImages;	 Catch:{ all -> 0x008e }
        r2 = 0;
        r3 = r1.keyAt(r2);	 Catch:{ all -> 0x008e }
        r1 = java.lang.Long.valueOf(r3);	 Catch:{ all -> 0x008e }
        r3 = r10.mPendingImageInfos;	 Catch:{ all -> 0x008e }
        r3 = r3.keyAt(r2);	 Catch:{ all -> 0x008e }
        r3 = java.lang.Long.valueOf(r3);	 Catch:{ all -> 0x008e }
        r4 = r3.equals(r1);	 Catch:{ all -> 0x008e }
        r5 = 1;
        if (r4 != 0) goto L_0x0032;
    L_0x0031:
        r2 = 1;
    L_0x0032:
        androidx.core.util.Preconditions.checkArgument(r2);	 Catch:{ all -> 0x008e }
        r6 = r3.longValue();	 Catch:{ all -> 0x008e }
        r8 = r1.longValue();	 Catch:{ all -> 0x008e }
        r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1));
        if (r2 <= 0) goto L_0x006b;
    L_0x0041:
        r1 = r10.mPendingImages;	 Catch:{ all -> 0x008e }
        r1 = r1.size();	 Catch:{ all -> 0x008e }
        r1 = r1 - r5;
    L_0x0048:
        if (r1 < 0) goto L_0x008a;
    L_0x004a:
        r2 = r10.mPendingImages;	 Catch:{ all -> 0x008e }
        r4 = r2.keyAt(r1);	 Catch:{ all -> 0x008e }
        r6 = r3.longValue();	 Catch:{ all -> 0x008e }
        r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1));
        if (r2 >= 0) goto L_0x0068;
    L_0x0058:
        r2 = r10.mPendingImages;	 Catch:{ all -> 0x008e }
        r2 = r2.valueAt(r1);	 Catch:{ all -> 0x008e }
        r2 = (androidx.camera.core.ImageProxy) r2;	 Catch:{ all -> 0x008e }
        r2.close();	 Catch:{ all -> 0x008e }
        r2 = r10.mPendingImages;	 Catch:{ all -> 0x008e }
        r2.removeAt(r1);	 Catch:{ all -> 0x008e }
    L_0x0068:
        r1 = r1 + -1;
        goto L_0x0048;
    L_0x006b:
        r2 = r10.mPendingImageInfos;	 Catch:{ all -> 0x008e }
        r2 = r2.size();	 Catch:{ all -> 0x008e }
        r2 = r2 - r5;
    L_0x0072:
        if (r2 < 0) goto L_0x008a;
    L_0x0074:
        r3 = r10.mPendingImageInfos;	 Catch:{ all -> 0x008e }
        r3 = r3.keyAt(r2);	 Catch:{ all -> 0x008e }
        r5 = r1.longValue();	 Catch:{ all -> 0x008e }
        r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1));
        if (r7 >= 0) goto L_0x0087;
    L_0x0082:
        r3 = r10.mPendingImageInfos;	 Catch:{ all -> 0x008e }
        r3.removeAt(r2);	 Catch:{ all -> 0x008e }
    L_0x0087:
        r2 = r2 + -1;
        goto L_0x0072;
    L_0x008a:
        monitor-exit(r0);	 Catch:{ all -> 0x008e }
        return;
    L_0x008c:
        monitor-exit(r0);	 Catch:{ all -> 0x008e }
        return;
    L_0x008e:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x008e }
        goto L_0x0092;
    L_0x0091:
        throw r1;
    L_0x0092:
        goto L_0x0091;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.MetadataImageReader.removeStaleData():void");
    }

    private void matchImages() {
        synchronized (this.mLock) {
            for (int size = this.mPendingImageInfos.size() - 1; size >= 0; size--) {
                ImageInfo imageInfo = (ImageInfo) this.mPendingImageInfos.valueAt(size);
                long timestamp = imageInfo.getTimestamp();
                ImageProxy imageProxy = (ImageProxy) this.mPendingImages.get(timestamp);
                if (imageProxy != null) {
                    this.mPendingImages.remove(timestamp);
                    this.mPendingImageInfos.removeAt(size);
                    enqueueImageProxy(new SettableImageProxy(imageProxy, imageInfo));
                }
            }
            removeStaleData();
        }
    }
}
