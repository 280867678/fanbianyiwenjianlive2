package com.github.piasy.biv.loader.glide;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.github.piasy.biv.loader.ImageLoader;
import com.github.piasy.biv.loader.ImageLoader.Callback;
import com.github.piasy.biv.metadata.ImageInfoExtractor;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import okhttp3.OkHttpClient;

public class GlideImageLoader implements ImageLoader {
    private final Map<Integer, ImageDownloadTarget> mFlyingRequestTargets = new HashMap(3);
    protected final RequestManager mRequestManager;

    protected GlideImageLoader(Context context, OkHttpClient okHttpClient) {
        GlideProgressSupport.init(Glide.get(context), okHttpClient);
        this.mRequestManager = Glide.with(context);
    }

    public static GlideImageLoader with(Context context) {
        return with(context, null);
    }

    public static GlideImageLoader with(Context context, OkHttpClient okHttpClient) {
        return new GlideImageLoader(context, okHttpClient);
    }

    public void loadImage(int i, Uri uri, final Callback callback) {
        final boolean[] zArr = new boolean[1];
        Target anonymousClass1 = new ImageDownloadTarget(uri.toString()) {
            public void onResourceReady(@NonNull File file, Transition<? super File> transition) {
                super.onResourceReady(file, (Transition) transition);
                if (zArr[0] != null) {
                    callback.onCacheMiss(ImageInfoExtractor.getImageType(file), file);
                } else {
                    callback.onCacheHit(ImageInfoExtractor.getImageType(file), file);
                }
                callback.onSuccess(file);
            }

            public void onLoadFailed(Drawable drawable) {
                super.onLoadFailed(drawable);
                callback.onFail(new GlideLoaderException(drawable));
            }

            public void onDownloadStart() {
                zArr[0] = true;
                callback.onStart(true);
            }

            public void onProgress(int i) {
                callback.onProgress(i);
            }

            public void onDownloadFinish() {
                callback.onFinish();
            }
        };
        cancel(i);
        rememberTarget(i, anonymousClass1);
        downloadImageInto(uri, anonymousClass1);
    }

    public void prefetch(Uri uri) {
        downloadImageInto(uri, new PrefetchTarget());
    }

    public synchronized void cancel(int i) {
        clearTarget((ImageDownloadTarget) this.mFlyingRequestTargets.remove(Integer.valueOf(i)));
    }

    public synchronized void cancelAll() {
        for (ImageDownloadTarget clearTarget : new ArrayList(this.mFlyingRequestTargets.values())) {
            clearTarget(clearTarget);
        }
    }

    protected void downloadImageInto(Uri uri, Target<File> target) {
        this.mRequestManager.downloadOnly().load(uri).into(target);
    }

    private synchronized void rememberTarget(int i, ImageDownloadTarget imageDownloadTarget) {
        this.mFlyingRequestTargets.put(Integer.valueOf(i), imageDownloadTarget);
    }

    private void clearTarget(ImageDownloadTarget imageDownloadTarget) {
        if (imageDownloadTarget != null) {
            this.mRequestManager.clear(imageDownloadTarget);
        }
    }
}
