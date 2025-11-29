package com.seven.movie.commonsdk.imgaEngine.Strategy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.jess.arms.HGlideUrl;
import com.jess.arms.http.imageloader.BaseImageLoaderStrategy;
import com.jess.arms.http.imageloader.glide.GlideApp;
import com.jess.arms.http.imageloader.glide.GlideAppliesOptions;
import com.jess.arms.http.imageloader.glide.GlideRequests;
import com.jess.arms.utils.Preconditions;
import com.seven.movie.commonsdk.imgaEngine.config.BlurTransformation;
import com.seven.movie.commonsdk.imgaEngine.config.CommonImageConfigImpl;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.annotations.NonNull;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class CommonGlideImageLoaderStrategy implements BaseImageLoaderStrategy<CommonImageConfigImpl>, GlideAppliesOptions {
    public void loadImage(Context context, CommonImageConfigImpl commonImageConfigImpl) {
        RequestBuilder<Drawable> requestBuilder;
        Preconditions.checkNotNull(context, "Context is required");
        Preconditions.checkNotNull(commonImageConfigImpl, "ImageConfigImpl is required");
        Preconditions.checkNotNull(commonImageConfigImpl.getImageView(), "ImageView is required");
        GlideRequests with = GlideApp.with(context);
        if (commonImageConfigImpl.asGif()) {
            with.asGif();
        }
        String url = commonImageConfigImpl.getUrl();
        if (TextUtils.isEmpty(url)) {
            requestBuilder = with.load(Integer.valueOf(commonImageConfigImpl.getResId()));
        } else if (url.toLowerCase().startsWith("content:")) {
            requestBuilder = with.load(Uri.parse(url));
        } else if (commonImageConfigImpl.getLoadFile() != null) {
            requestBuilder = with.load(commonImageConfigImpl.getLoadFile());
        } else if (url.startsWith("http") || url.startsWith("HTTP")) {
            requestBuilder = with.load((Object) new HGlideUrl(url));
        } else {
            requestBuilder = with.load(url);
        }
        int cacheStrategy = commonImageConfigImpl.getCacheStrategy();
        if (cacheStrategy == 0) {
            requestBuilder.diskCacheStrategy(DiskCacheStrategy.ALL);
        } else if (cacheStrategy == 1) {
            requestBuilder.diskCacheStrategy(DiskCacheStrategy.NONE);
        } else if (cacheStrategy == 2) {
            requestBuilder.diskCacheStrategy(DiskCacheStrategy.RESOURCE);
        } else if (cacheStrategy == 3) {
            requestBuilder.diskCacheStrategy(DiskCacheStrategy.DATA);
        } else if (cacheStrategy != 4) {
            requestBuilder.diskCacheStrategy(DiskCacheStrategy.ALL);
        } else {
            requestBuilder.diskCacheStrategy(DiskCacheStrategy.AUTOMATIC);
        }
        if (commonImageConfigImpl.isCrossFade()) {
            requestBuilder.transition((TransitionOptions<?, ? super Drawable>) DrawableTransitionOptions.withCrossFade());
        }
        if (commonImageConfigImpl.isImageRadius()) {
            requestBuilder.transforms(new CenterCrop(), new RoundedCorners(commonImageConfigImpl.getImageRadius()));
        }
        if (commonImageConfigImpl.isBlurImage()) {
            requestBuilder.transform((Transformation<Bitmap>) new BlurTransformation(commonImageConfigImpl.getBlurValue()));
        }
        if (commonImageConfigImpl.getTransformation() != null) {
            requestBuilder.transform((Transformation<Bitmap>) commonImageConfigImpl.getTransformation());
        }
        if (commonImageConfigImpl.getPlaceHolderDrawble() != null) {
            requestBuilder.placeholder(commonImageConfigImpl.getPlaceHolderDrawble());
        }
        if (commonImageConfigImpl.getPlaceholder() != 0) {
            requestBuilder.placeholder(commonImageConfigImpl.getPlaceholder());
        }
        if (commonImageConfigImpl.getErrorPic() != 0) {
            requestBuilder.error(commonImageConfigImpl.getErrorPic());
        }
        if (commonImageConfigImpl.getFallback() != 0) {
            requestBuilder.fallback(commonImageConfigImpl.getFallback());
        }
        if (!(commonImageConfigImpl.getResizeX() == 0 || commonImageConfigImpl.getResizeY() == 0)) {
            requestBuilder.override(commonImageConfigImpl.getResizeX(), commonImageConfigImpl.getResizeY());
        }
        if (commonImageConfigImpl.isSizeOriginal()) {
            requestBuilder.override(Integer.MIN_VALUE);
        }
        if (commonImageConfigImpl.isCropCenter()) {
            requestBuilder.centerCrop();
        }
        if (commonImageConfigImpl.isCropCircle()) {
            requestBuilder.circleCrop();
        }
        if (commonImageConfigImpl.decodeFormate() != null) {
            requestBuilder.format(commonImageConfigImpl.decodeFormate());
        }
        if (commonImageConfigImpl.isFitCenter()) {
            requestBuilder.fitCenter();
        }
        if (commonImageConfigImpl.getPlaceholder() != 0 && commonImageConfigImpl.isImageRadius()) {
            requestBuilder.thumbnail(loadTransform(context, commonImageConfigImpl.getPlaceholder(), commonImageConfigImpl.getImageRadius()));
        }
        if (commonImageConfigImpl.getErrorPic() != 0 && commonImageConfigImpl.isImageRadius()) {
            requestBuilder.thumbnail(loadTransform(context, commonImageConfigImpl.getErrorPic(), commonImageConfigImpl.getImageRadius()));
        }
        if (commonImageConfigImpl.isSkipMemoryCache()) {
            requestBuilder.skipMemoryCache(true);
        }
        requestBuilder.into(commonImageConfigImpl.getImageView());
    }

    private RequestBuilder<Drawable> loadTransform(Context context, @DrawableRes int i, int i2) {
        return Glide.with(context).load(Integer.valueOf(i)).apply((BaseRequestOptions<?>) new RequestOptions().transforms(new CenterCrop(), new RoundedCorners(i2)));
    }

    public void clear(final Context context, CommonImageConfigImpl commonImageConfigImpl) {
        Preconditions.checkNotNull(context, "Context is required");
        Preconditions.checkNotNull(commonImageConfigImpl, "ImageConfigImpl is required");
        if (commonImageConfigImpl.getImageViews() != null && commonImageConfigImpl.getImageViews().length > 0) {
            for (ImageView imageView : commonImageConfigImpl.getImageViews()) {
                GlideApp.get(context).getRequestManagerRetriever().get(context).clear(imageView);
            }
        }
        if (commonImageConfigImpl.isClearDiskCache()) {
            Observable.just(0).observeOn(Schedulers.m107io()).subscribe(new Consumer<Integer>() { // from class: com.seven.movie.commonsdk.imgaEngine.Strategy.CommonGlideImageLoaderStrategy.1
                public void accept(@NonNull Integer num) throws Exception {
                    Glide.get(context).clearDiskCache();
                }
            });
        }
        if (commonImageConfigImpl.isClearMemory()) {
            Observable.just(0).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Integer>() { // from class: com.seven.movie.commonsdk.imgaEngine.Strategy.CommonGlideImageLoaderStrategy.2
                public void accept(@NonNull Integer num) throws Exception {
                    Glide.get(context).clearMemory();
                }
            });
        }
    }

    @Override // com.jess.arms.http.imageloader.glide.GlideAppliesOptions
    public void applyGlideOptions(Context context, GlideBuilder glideBuilder) {
        Timber.m27w("applyGlideOptions", new Object[0]);
    }
}
