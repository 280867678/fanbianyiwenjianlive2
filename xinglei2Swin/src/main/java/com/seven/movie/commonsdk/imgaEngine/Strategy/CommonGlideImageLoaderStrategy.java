package com.seven.movie.commonsdk.imgaEngine.Strategy;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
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

public class CommonGlideImageLoaderStrategy implements BaseImageLoaderStrategy<CommonImageConfigImpl>, GlideAppliesOptions {
    public void loadImage(Context context, CommonImageConfigImpl commonImageConfigImpl) {
        RequestBuilder load;
        Preconditions.checkNotNull(context, "Context is required");
        Preconditions.checkNotNull(commonImageConfigImpl, "ImageConfigImpl is required");
        Preconditions.checkNotNull(commonImageConfigImpl.getImageView(), "ImageView is required");
        GlideRequests with = GlideApp.with(context);
        if (commonImageConfigImpl.asGif()) {
            with.asGif();
        }
        String url = commonImageConfigImpl.getUrl();
        if (TextUtils.isEmpty(url)) {
            load = with.load(Integer.valueOf(commonImageConfigImpl.getResId()));
        } else if (url.toLowerCase().startsWith("content:")) {
            load = with.load(Uri.parse(url));
        } else if (commonImageConfigImpl.getLoadFile() != null) {
            load = with.load(commonImageConfigImpl.getLoadFile());
        } else {
            if (!url.startsWith("http")) {
                if (!url.startsWith("HTTP")) {
                    load = with.load(url);
                }
            }
            load = with.load(new HGlideUrl(url));
        }
        int cacheStrategy = commonImageConfigImpl.getCacheStrategy();
        if (cacheStrategy == 0) {
            load.diskCacheStrategy(DiskCacheStrategy.ALL);
        } else if (cacheStrategy == 1) {
            load.diskCacheStrategy(DiskCacheStrategy.NONE);
        } else if (cacheStrategy == 2) {
            load.diskCacheStrategy(DiskCacheStrategy.RESOURCE);
        } else if (cacheStrategy == 3) {
            load.diskCacheStrategy(DiskCacheStrategy.DATA);
        } else if (cacheStrategy != 4) {
            load.diskCacheStrategy(DiskCacheStrategy.ALL);
        } else {
            load.diskCacheStrategy(DiskCacheStrategy.AUTOMATIC);
        }
        if (commonImageConfigImpl.isCrossFade()) {
            load.transition(DrawableTransitionOptions.withCrossFade());
        }
        if (commonImageConfigImpl.isImageRadius()) {
            load.transforms(new Transformation[]{new CenterCrop(), new RoundedCorners(commonImageConfigImpl.getImageRadius())});
        }
        if (commonImageConfigImpl.isBlurImage()) {
            load.transform(new BlurTransformation(commonImageConfigImpl.getBlurValue()));
        }
        if (commonImageConfigImpl.getTransformation() != null) {
            load.transform(commonImageConfigImpl.getTransformation());
        }
        if (commonImageConfigImpl.getPlaceHolderDrawble() != null) {
            load.placeholder(commonImageConfigImpl.getPlaceHolderDrawble());
        }
        if (commonImageConfigImpl.getPlaceholder() != 0) {
            load.placeholder(commonImageConfigImpl.getPlaceholder());
        }
        if (commonImageConfigImpl.getErrorPic() != 0) {
            load.error(commonImageConfigImpl.getErrorPic());
        }
        if (commonImageConfigImpl.getFallback() != 0) {
            load.fallback(commonImageConfigImpl.getFallback());
        }
        if (!(commonImageConfigImpl.getResizeX() == 0 || commonImageConfigImpl.getResizeY() == 0)) {
            load.override(commonImageConfigImpl.getResizeX(), commonImageConfigImpl.getResizeY());
        }
        if (commonImageConfigImpl.isSizeOriginal()) {
            load.override(Integer.MIN_VALUE);
        }
        if (commonImageConfigImpl.isCropCenter()) {
            load.centerCrop();
        }
        if (commonImageConfigImpl.isCropCircle()) {
            load.circleCrop();
        }
        if (commonImageConfigImpl.decodeFormate() != null) {
            load.format(commonImageConfigImpl.decodeFormate());
        }
        if (commonImageConfigImpl.isFitCenter()) {
            load.fitCenter();
        }
        if (commonImageConfigImpl.getPlaceholder() != 0 && commonImageConfigImpl.isImageRadius()) {
            load.thumbnail(loadTransform(context, commonImageConfigImpl.getPlaceholder(), commonImageConfigImpl.getImageRadius()));
        }
        if (commonImageConfigImpl.getErrorPic() != 0 && commonImageConfigImpl.isImageRadius()) {
            load.thumbnail(loadTransform(context, commonImageConfigImpl.getErrorPic(), commonImageConfigImpl.getImageRadius()));
        }
        if (commonImageConfigImpl.isSkipMemoryCache() != null) {
            load.skipMemoryCache(true);
        }
        load.into(commonImageConfigImpl.getImageView());
    }

    private RequestBuilder<Drawable> loadTransform(Context context, @DrawableRes int i, int i2) {
        return Glide.with(context).load(Integer.valueOf(i)).apply(new RequestOptions().transforms(new Transformation[]{new CenterCrop(), new RoundedCorners(i2)}));
    }

    public void clear(final Context context, CommonImageConfigImpl commonImageConfigImpl) {
        Preconditions.checkNotNull(context, "Context is required");
        Preconditions.checkNotNull(commonImageConfigImpl, "ImageConfigImpl is required");
        ImageView[] imageViews = commonImageConfigImpl.getImageViews();
        int i = 0;
        Integer valueOf = Integer.valueOf(0);
        if (imageViews != null && commonImageConfigImpl.getImageViews().length > 0) {
            imageViews = commonImageConfigImpl.getImageViews();
            int length = imageViews.length;
            while (i < length) {
                GlideApp.get(context).getRequestManagerRetriever().get(context).clear(imageViews[i]);
                i++;
            }
        }
        if (commonImageConfigImpl.isClearDiskCache()) {
            Observable.just(valueOf).observeOn(Schedulers.io()).subscribe(new Consumer<Integer>() {
                public void accept(@NonNull Integer num) throws Exception {
                    Glide.get(context).clearDiskCache();
                }
            });
        }
        if (commonImageConfigImpl.isClearMemory() != null) {
            Observable.just(valueOf).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Integer>() {
                public void accept(@NonNull Integer num) throws Exception {
                    Glide.get(context).clearMemory();
                }
            });
        }
    }

    public void applyGlideOptions(Context context, GlideBuilder glideBuilder) {
        Timber.w("applyGlideOptions", new Object[null]);
    }
}
