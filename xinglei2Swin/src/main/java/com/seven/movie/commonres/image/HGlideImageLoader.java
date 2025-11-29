package com.seven.movie.commonres.image;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.github.piasy.biv.loader.ImageLoader;
import com.github.piasy.biv.loader.ImageLoader.Callback;
import com.github.piasy.biv.loader.glide.GlideLoaderException;
import com.github.piasy.biv.loader.glide.PrefetchTarget;
import com.github.piasy.biv.metadata.ImageInfoExtractor;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import okhttp3.OkHttpClient;

public class HGlideImageLoader implements ImageLoader {
    private final Map<Integer, HImageDownloadTarget> mFlyingRequestTargets = new HashMap(3);
    protected final RequestManager mRequestManager;

    protected HGlideImageLoader(Context context, OkHttpClient okHttpClient) {
        HGlideProgressSupport.init(Glide.get(context), okHttpClient);
        this.mRequestManager = Glide.with(context);
    }

    public static HGlideImageLoader with(Context context) {
        return with(context, null);
    }

    public static HGlideImageLoader with(Context context, OkHttpClient okHttpClient) {
        return new HGlideImageLoader(context, okHttpClient);
    }

    public void loadImage(int i, Uri uri, final Callback callback) {
        Target anonymousClass1 = new HImageDownloadTarget(uri.toString()) {
            final boolean[] cacheMissed = new boolean[1];
            private boolean hasContentLength;

            public void onResourceReady(@NonNull File file, Transition<? super File> transition) {
                super.onResourceReady(file, (Transition) transition);
                Log.i("BigImage", "target onResourceReady");
                if (this.hasContentLength == null) {
                    callback.onFinish();
                }
                if (this.cacheMissed[0] != null) {
                    callback.onCacheMiss(ImageInfoExtractor.getImageType(file), file);
                } else {
                    callback.onCacheHit(ImageInfoExtractor.getImageType(file), file);
                }
                callback.onSuccess(file);
            }

            public void onLoadFailed(Drawable drawable) {
                super.onLoadFailed(drawable);
                callback.onFail(new GlideLoaderException(drawable));
                Log.i("BigImage", "target onLoadFailed");
            }

            public void onDownloadStart(boolean z) {
                this.cacheMissed[0] = true;
                this.hasContentLength = z;
                callback.onStart(z);
                Log.i("BigImage", "target onDownloadStart");
            }

            public void onProgress(int i) {
                callback.onProgress(i);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("target progress:");
                stringBuilder.append(i);
                Log.i("BigImage", stringBuilder.toString());
            }

            public void onDownloadFinish() {
                callback.onFinish();
                Log.i("BigImage", "target onDownloadFinish");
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
        clearTarget((HImageDownloadTarget) this.mFlyingRequestTargets.remove(Integer.valueOf(i)));
    }

    public synchronized void cancelAll() {
        for (HImageDownloadTarget clearTarget : new ArrayList(this.mFlyingRequestTargets.values())) {
            clearTarget(clearTarget);
        }
    }

    protected void downloadImageInto(Uri uri, Target<File> target) {
        this.mRequestManager.downloadOnly().load(uri).into(target);
    }

    private synchronized void rememberTarget(int i, HImageDownloadTarget hImageDownloadTarget) {
        this.mFlyingRequestTargets.put(Integer.valueOf(i), hImageDownloadTarget);
    }

    private void clearTarget(HImageDownloadTarget hImageDownloadTarget) {
        if (hImageDownloadTarget != null) {
            this.mRequestManager.clear(hImageDownloadTarget);
        }
    }
}
