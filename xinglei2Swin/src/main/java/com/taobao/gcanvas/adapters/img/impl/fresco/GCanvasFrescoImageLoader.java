package com.taobao.gcanvas.adapters.img.impl.fresco;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.DraweeConfig;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.taobao.gcanvas.adapters.img.IGImageLoader;
import com.taobao.gcanvas.adapters.img.IGImageLoader.ImageCallback;

public class GCanvasFrescoImageLoader implements IGImageLoader {
    private static final String TAG = "GCanvasFrescoImageLoader";
    private DraweeConfig draweeConfig;
    private ImagePipelineConfig imagePipelineConfig;
    private Handler mHandler;

    private static class ImageLoadRunnable implements Runnable {
        private final ImageCallback callback;
        private Context context;
        private String url;

        public ImageLoadRunnable(Context context, String str, ImageCallback imageCallback) {
            this.context = context;
            this.url = str;
            this.callback = imageCallback;
        }

        public void run() {
            DataSource fetchImageFromBitmapCache;
            Uri parse = Uri.parse(this.url);
            ImageRequestBuilder newBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(parse);
            newBuilderWithSource.setAutoRotateEnabled(false);
            newBuilderWithSource.setRotationOptions(RotationOptions.disableRotation());
            ImageRequest build = newBuilderWithSource.build();
            if (Fresco.getImagePipeline().isInBitmapMemoryCache(parse)) {
                fetchImageFromBitmapCache = Fresco.getImagePipeline().fetchImageFromBitmapCache(build, this);
            } else {
                fetchImageFromBitmapCache = Fresco.getImagePipeline().fetchDecodedImage(build, this);
            }
            fetchImageFromBitmapCache.subscribe(new DataSubscriber<CloseableReference<CloseableImage>>() {
                public void onProgressUpdate(DataSource<CloseableReference<CloseableImage>> dataSource) {
                }

                public void onNewResult(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    if (dataSource.isFinished()) {
                        CloseableReference closeableReference = (CloseableReference) dataSource.getResult();
                        if (closeableReference != null) {
                            try {
                                CloseableImage closeableImage = (CloseableImage) closeableReference.get();
                                if (closeableImage instanceof CloseableBitmap) {
                                    ImageLoadRunnable.this.callback.onSuccess(((CloseableBitmap) closeableImage).getUnderlyingBitmap());
                                } else {
                                    byte[] bArr = new byte[closeableImage.getSizeInBytes()];
                                    ImageLoadRunnable.this.callback.onSuccess(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
                                }
                            } catch (Throwable th) {
                                CloseableReference.closeSafely(closeableReference);
                            }
                            CloseableReference.closeSafely(closeableReference);
                        }
                    }
                }

                public void onFailure(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    ImageLoadRunnable.this.callback.onFail(dataSource.getFailureCause() != null ? dataSource.getFailureCause().getMessage() : null);
                }

                public void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    ImageLoadRunnable.this.callback.onCancel();
                }
            }, CallerThreadExecutor.getInstance());
        }
    }

    public GCanvasFrescoImageLoader() {
        this(null, null);
    }

    public GCanvasFrescoImageLoader(DraweeConfig draweeConfig) {
        this(null, draweeConfig);
    }

    public GCanvasFrescoImageLoader(ImagePipelineConfig imagePipelineConfig) {
        this(imagePipelineConfig, null);
    }

    public GCanvasFrescoImageLoader(ImagePipelineConfig imagePipelineConfig, DraweeConfig draweeConfig) {
        this.imagePipelineConfig = imagePipelineConfig;
        this.draweeConfig = draweeConfig;
    }

    public void load(Context context, String str, ImageCallback imageCallback) {
        if (TextUtils.isEmpty(str)) {
            Log.i(TAG, "url is null or empty");
            return;
        }
        if (!Fresco.hasBeenInitialized()) {
            Log.i(TAG, "fresco not init, do initialization");
            Fresco.initialize(context, this.imagePipelineConfig, this.draweeConfig);
        }
        Object imageLoadRunnable = new ImageLoadRunnable(context, str, imageCallback);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (this.mHandler == null) {
                this.mHandler = new Handler(Looper.getMainLooper());
            }
            this.mHandler.post(imageLoadRunnable);
        } else {
            imageLoadRunnable.run();
        }
    }
}
