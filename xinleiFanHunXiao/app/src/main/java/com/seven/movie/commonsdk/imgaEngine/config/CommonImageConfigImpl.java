package com.seven.movie.commonsdk.imgaEngine.config;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.jess.arms.http.imageloader.ImageConfig;
import java.io.File;

/* loaded from: classes10.dex */
public class CommonImageConfigImpl extends ImageConfig {
    private boolean asGif;
    private int blurValue;
    private int cacheStrategy;
    private int fallback;
    private DecodeFormat formate;
    private int imageRadius;
    private ImageView[] imageViews;
    private boolean isClearDiskCache;
    private boolean isClearMemory;
    private boolean isCropCenter;
    private boolean isCropCircle;
    private boolean isCrossFade;
    private boolean isFitCenter;
    private boolean isSizeOriginal;
    private File loadFile;
    private Drawable placeholderDrawble;
    private int resId;
    private int resizeX;
    private int resizeY;
    private boolean skipMemoryCache;
    private BitmapTransformation transformation;

    private CommonImageConfigImpl(Builder builder) {
        this.url = builder.url;
        this.loadFile = builder.loadFile;
        this.imageView = builder.imageView;
        this.placeholder = builder.placeholder;
        this.placeholderDrawble = builder.placeholderDrawble;
        this.errorPic = builder.errorPic;
        this.fallback = builder.fallback;
        this.cacheStrategy = builder.cacheStrategy;
        this.transformation = builder.transformation;
        this.imageViews = builder.imageViews;
        this.isClearMemory = builder.isClearMemory;
        this.isClearDiskCache = builder.isClearDiskCache;
        this.isSizeOriginal = builder.isSizeOriginal;
        this.resizeX = builder.resizeX;
        this.resizeY = builder.resizeY;
        this.isCropCenter = builder.isCropCenter;
        this.isCropCircle = builder.isCropCircle;
        this.formate = builder.formate;
        this.isFitCenter = builder.isFitCenter;
        this.isCrossFade = builder.isCrossFade;
        this.imageRadius = builder.imageRadius;
        this.blurValue = builder.blurValue;
        this.asGif = builder.asGif;
        this.resId = builder.resId;
        this.skipMemoryCache = builder.skipMemoryCache;
    }

    public int getCacheStrategy() {
        return this.cacheStrategy;
    }

    public BitmapTransformation getTransformation() {
        return this.transformation;
    }

    public ImageView[] getImageViews() {
        return this.imageViews;
    }

    public boolean isClearMemory() {
        return this.isClearMemory;
    }

    public boolean isClearDiskCache() {
        return this.isClearDiskCache;
    }

    public int getFallback() {
        return this.fallback;
    }

    public Drawable getPlaceHolderDrawble() {
        return this.placeholderDrawble;
    }

    public int getResizeX() {
        return this.resizeX;
    }

    public int getResizeY() {
        return this.resizeY;
    }

    public boolean isCropCenter() {
        return this.isCropCenter;
    }

    public boolean isCropCircle() {
        return this.isCropCircle;
    }

    public DecodeFormat decodeFormate() {
        return this.formate;
    }

    public boolean isFitCenter() {
        return this.isFitCenter;
    }

    public boolean isCrossFade() {
        return this.isCrossFade;
    }

    public boolean isSizeOriginal() {
        return this.isSizeOriginal;
    }

    public int getBlurValue() {
        return this.blurValue;
    }

    public boolean isBlurImage() {
        return this.blurValue > 0;
    }

    public int getImageRadius() {
        return this.imageRadius;
    }

    public boolean isImageRadius() {
        return this.imageRadius > 0;
    }

    public boolean asGif() {
        return this.asGif;
    }

    public int getResId() {
        return this.resId;
    }

    public File getLoadFile() {
        return this.loadFile;
    }

    public boolean isSkipMemoryCache() {
        return this.skipMemoryCache;
    }

    public static Builder builder() {
        return new Builder();
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private boolean asGif;
        private int blurValue;
        private int cacheStrategy;
        private int errorPic;
        private int fallback;
        public DecodeFormat formate;
        private int imageRadius;
        private ImageView imageView;
        private ImageView[] imageViews;
        private boolean isClearDiskCache;
        private boolean isClearMemory;
        private boolean isCropCenter;
        private boolean isCropCircle;
        private boolean isCrossFade;
        public boolean isFitCenter;
        private boolean isSizeOriginal;
        private File loadFile;
        private int placeholder;
        private Drawable placeholderDrawble;
        private int resId;
        private int resizeX;
        private int resizeY;
        private boolean skipMemoryCache;
        private BitmapTransformation transformation;
        private String url;

        private Builder() {
        }

        public Builder url(String str) {
            this.url = str;
            return this;
        }

        public Builder url(File file) {
            this.loadFile = file;
            return this;
        }

        public Builder placeholder(int i) {
            this.placeholder = i;
            return this;
        }

        public Builder errorPic(int i) {
            this.errorPic = i;
            return this;
        }

        public Builder fallback(int i) {
            this.fallback = i;
            return this;
        }

        public Builder imageView(ImageView imageView) {
            this.imageView = imageView;
            return this;
        }

        public Builder cacheStrategy(int i) {
            this.cacheStrategy = i;
            return this;
        }

        public Builder imageRadius(int i) {
            this.imageRadius = i;
            return this;
        }

        public Builder blurValue(int i) {
            this.blurValue = i;
            return this;
        }

        public Builder isCrossFade(boolean z) {
            this.isCrossFade = z;
            return this;
        }

        public Builder transformation(BitmapTransformation bitmapTransformation) {
            this.transformation = bitmapTransformation;
            return this;
        }

        public Builder imageViews(ImageView... imageViewArr) {
            this.imageViews = imageViewArr;
            return this;
        }

        public Builder isClearMemory(boolean z) {
            this.isClearMemory = z;
            return this;
        }

        public Builder isClearDiskCache(boolean z) {
            this.isClearDiskCache = z;
            return this;
        }

        public Builder placeholderDrawble(Drawable drawable) {
            this.placeholderDrawble = drawable;
            return this;
        }

        public Builder resize(int i, int i2) {
            this.resizeX = i;
            this.resizeY = i2;
            return this;
        }

        public Builder isCropCenter(boolean z) {
            this.isCropCenter = z;
            return this;
        }

        public Builder isCropCircle(boolean z) {
            this.isCropCircle = z;
            return this;
        }

        public Builder isSizeOriginal(boolean z) {
            this.isSizeOriginal = z;
            return this;
        }

        public Builder setDecodeFormate(DecodeFormat decodeFormat) {
            this.formate = decodeFormat;
            return this;
        }

        public Builder isFitCenter(boolean z) {
            this.isFitCenter = z;
            return this;
        }

        public Builder asGif() {
            this.asGif = true;
            return this;
        }

        public Builder resId(int i) {
            this.resId = i;
            return this;
        }

        public Builder skipMemoryCache(boolean z) {
            this.skipMemoryCache = z;
            return this;
        }

        public CommonImageConfigImpl build() {
            return new CommonImageConfigImpl(this);
        }
    }
}
