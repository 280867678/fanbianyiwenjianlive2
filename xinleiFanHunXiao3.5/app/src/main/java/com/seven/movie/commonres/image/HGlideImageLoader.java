package com.seven.movie.commonres.image;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.github.piasy.biv.loader.ImageLoader;
import com.github.piasy.biv.loader.glide.GlideLoaderException;
import com.github.piasy.biv.loader.glide.PrefetchTarget;
import com.github.piasy.biv.metadata.ImageInfoExtractor;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import okhttp3.OkHttpClient;

/* loaded from: classes10.dex */
public class HGlideImageLoader implements ImageLoader {
    private final Map<Integer, HImageDownloadTarget> mFlyingRequestTargets = new HashMap(3);
    protected final RequestManager mRequestManager;

    protected HGlideImageLoader(Context context, OkHttpClient okHttpClient) {
        try {
            HGlideProgressSupport.init(Glide.get(context), okHttpClient);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.mRequestManager = Glide.with(context);
    }

    public static HGlideImageLoader with(Context context) {
        return with(context, null);
    }

    public static HGlideImageLoader with(Context context, OkHttpClient okHttpClient) {
        return new HGlideImageLoader(context, okHttpClient);
    }

    @Override // com.github.piasy.biv.loader.ImageLoader
    public void loadImage(int i, Uri uri, final ImageLoader.Callback callback) {
        HImageDownloadTarget hImageDownloadTarget = new HImageDownloadTarget(uri.toString()) { // from class: com.seven.movie.commonres.image.HGlideImageLoader.1
            final boolean[] cacheMissed = new boolean[1];
            private boolean hasContentLength;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.seven.movie.commonres.image.HImageDownloadTarget
            public void onResourceReady(@NonNull File file, Transition<? super File> transition) {
                super.onResourceReady(file, transition);
                Log.i("BigImage", "target onResourceReady");
                if (!this.hasContentLength) {
                    callback.onFinish();
                }
                if (this.cacheMissed[0]) {
                    callback.onCacheMiss(ImageInfoExtractor.getImageType(file), file);
                } else {
                    callback.onCacheHit(ImageInfoExtractor.getImageType(file), file);
                }
                callback.onSuccess(file);
            }

            @Override // com.seven.movie.commonres.image.HImageDownloadTarget, com.bumptech.glide.request.target.Target
            public void onLoadFailed(Drawable drawable) {
                super.onLoadFailed(drawable);
                callback.onFail(new GlideLoaderException(drawable));
                Log.i("BigImage", "target onLoadFailed");
            }

            @Override // com.seven.movie.commonres.image.HGlideProgressSupport.ProgressListener
            public void onDownloadStart(boolean z) {
                this.cacheMissed[0] = true;
                this.hasContentLength = z;
                callback.onStart(z);
                Log.i("BigImage", "target onDownloadStart");
            }

            @Override // com.seven.movie.commonres.image.HGlideProgressSupport.ProgressListener
            public void onProgress(int i2) {
                callback.onProgress(i2);
                Log.i("BigImage", "target progress:" + i2);
            }

            @Override // com.seven.movie.commonres.image.HGlideProgressSupport.ProgressListener
            public void onDownloadFinish() {
                callback.onFinish();
                Log.i("BigImage", "target onDownloadFinish");
            }
        };
        cancel(i);
        rememberTarget(i, hImageDownloadTarget);
        downloadImageInto(uri, hImageDownloadTarget);
    }

    @Override // com.github.piasy.biv.loader.ImageLoader
    public void prefetch(Uri uri) {
        downloadImageInto(uri, new PrefetchTarget());
    }

    @Override // com.github.piasy.biv.loader.ImageLoader
    public synchronized void cancel(int i) {
        clearTarget(this.mFlyingRequestTargets.remove(Integer.valueOf(i)));
    }

    @Override // com.github.piasy.biv.loader.ImageLoader
    public synchronized void cancelAll() {
        for (HImageDownloadTarget hImageDownloadTarget : new ArrayList(this.mFlyingRequestTargets.values())) {
            clearTarget(hImageDownloadTarget);
        }
    }

    protected void downloadImageInto(Uri uri, Target<File> target) {
        this.mRequestManager.downloadOnly().load(uri).into((RequestBuilder<File>) target);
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
