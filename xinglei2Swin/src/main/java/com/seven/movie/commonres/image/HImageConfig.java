package com.seven.movie.commonres.image;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.common.use.util.FileUtils;
import com.common.use.util.ImageUtils;
import com.common.use.util.StringUtils;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.facebook.common.util.UriUtil;
import com.github.piasy.biv.view.BigImageView;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.http.imageloader.glide.GlideApp;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$drawable;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonsdk.imgaEngine.config.CommonImageConfigImpl;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class HImageConfig {
    public static final int PLACEHOLDER_AVATAR = R$mipmap.air_img_avatar;
    public static final int PLACEHOLDER_DEFAULT = R$drawable.iv_my_grey_bg;
    static int screenWidth;
    private Context mContext;
    private ImageLoader mImageLoader;
    private int placeholder = 0;
    private Drawable placeholderDrawable;

    interface LoadImageSize {
        void loadImgSize(String str);
    }

    public HImageConfig(Context context) {
        this.mContext = context;
        this.mImageLoader = ArmsUtils.obtainAppComponentFromContext(this.mContext).imageLoader();
        if (screenWidth == null) {
            screenWidth = ArmsUtils.getScreenWidth(this.mContext);
        }
    }

    public HImageConfig providerPlaceholderPosterHorizontal() {
        this.placeholder = R$drawable.iv_my_grey_bg;
        return this;
    }

    public HImageConfig providerPlaceholderPosterVertical() {
        this.placeholder = R$drawable.iv_my_grey_bg;
        return this;
    }

    public HImageConfig providerPlaceholderShort() {
        this.placeholder = R$drawable.iv_my_grey_bg;
        return this;
    }

    public HImageConfig providerPlaceholderAvatar() {
        this.placeholder = R$mipmap.air_img_avatar;
        return this;
    }

    public HImageConfig providerSmallAvatar() {
        this.placeholder = R$drawable.head_grey_bg;
        return this;
    }

    public HImageConfig providerMCNAvatar() {
        this.placeholder = R$mipmap.home_module_plh;
        return this;
    }

    public int providerBackgroudColor() {
        return this.mContext.getResources().getColor(R$color.color_ee);
    }

    public HImageConfig providerMyGreyColorBg() {
        this.placeholder = R$drawable.iv_my_grey_bg;
        return this;
    }

    public HImageConfig providerMyGreyColorRadiusBg() {
        this.placeholder = R$drawable.iv_my_grey_radius_bg;
        return this;
    }

    public HImageConfig providerBackColorBg() {
        this.placeholder = R$drawable.iv_back_bg;
        return this;
    }

    public HImageConfig providerGameAvatar() {
        this.placeholder = R$color.underline;
        return this;
    }

    public HImageConfig providerDeepBg() {
        this.placeholder = R$drawable.iv_bg_black_20;
        return this;
    }

    public HImageConfig providerGameCenterBg() {
        this.placeholder = R$color.game_center_cir_bg;
        return this;
    }

    public void useAvatarPlaceholder() {
        this.placeholder = PLACEHOLDER_AVATAR;
    }

    public void useDefaultPlaceholder() {
        this.placeholder = PLACEHOLDER_DEFAULT;
    }

    public String getImgUrl(String str) {
        return getImgUrlOutside(str);
    }

    public static String getImgUrlNoMBack(String str) {
        return getImgUrlOutside(str).replace("/mback/", "/");
    }

    public static String getImgUrlOutside(String str) {
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        if (!str.startsWith("/storage")) {
            if (!str.startsWith("/sdcard")) {
                if (str.toLowerCase().startsWith(UriUtil.LOCAL_CONTENT_SCHEME)) {
                    return str;
                }
                String imgHost = SessionManager.getDefault().getImgHost(str);
                Tree tag = Timber.tag("ResUrl");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("imgUrl:");
                stringBuilder.append(str);
                stringBuilder.append(" -> loadImg:");
                stringBuilder.append(imgHost);
                tag.i(stringBuilder.toString(), new Object[0]);
                return imgHost;
            }
        }
        return str;
    }

    private void convertPixelsImgUrl(String str, @NotNull final ImageView imageView, final LoadImageSize loadImageSize) {
        str = getImgUrl(str);
        if (loadImageSize != null) {
            if (str.contains("/mback/")) {
                if (!str.contains(".gif")) {
                    if (!str.contains(".GIF")) {
                        GlideApp.with(imageView.getContext()).load(this.placeholderDrawable).into(imageView).getSize(new SizeReadyCallback() {
                            public void onSizeReady(int i, int i2) {
                                String str = str;
                                int lastIndexOf = str.lastIndexOf(".");
                                String substring = str.substring(0, lastIndexOf);
                                String substring2 = str.substring(lastIndexOf);
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(i);
                                stringBuilder.append("x");
                                stringBuilder.append(i2);
                                i = stringBuilder.toString();
                                i2 = new StringBuffer();
                                i2.append(substring);
                                i2.append("_");
                                i2.append(i);
                                i2.append(substring2);
                                i = i2.toString();
                                if (imageView != 0) {
                                    i2 = Timber.tag("ResUrl");
                                    StringBuilder stringBuilder2 = new StringBuilder();
                                    stringBuilder2.append("imgUrl:");
                                    stringBuilder2.append(str);
                                    stringBuilder2.append(" -> load size img:");
                                    stringBuilder2.append(i);
                                    i2.i(stringBuilder2.toString(), new Object[0]);
                                    i2 = loadImageSize;
                                    if (i2 != 0) {
                                        i2.loadImgSize(i);
                                    }
                                }
                            }
                        });
                        return;
                    }
                }
                loadImageSize.loadImgSize(str);
                return;
            }
            loadImageSize.loadImgSize(str);
        }
    }

    public void providerDefaultPlaceholder() {
        if (this.placeholder == 0) {
            this.placeholder = R$drawable.iv_my_grey_bg;
        }
        int i = this.placeholder;
        if (i == 0) {
            this.placeholderDrawable = AppCompatResources.getDrawable(this.mContext, R$drawable.iv_my_grey_bg);
        } else {
            this.placeholderDrawable = AppCompatResources.getDrawable(this.mContext, i);
        }
    }

    public void providerDefaultPlaceholder(int i) {
        this.placeholder = i;
        if (this.placeholder == 0) {
            this.placeholder = R$drawable.iv_my_grey_bg;
        }
        i = this.placeholder;
        if (i == 0) {
            this.placeholderDrawable = AppCompatResources.getDrawable(this.mContext, R$drawable.iv_my_grey_bg);
        } else {
            this.placeholderDrawable = AppCompatResources.getDrawable(this.mContext, i);
        }
    }

    public void loadImg(@NotNull ImageView imageView, @NotNull String str, boolean z) {
        loadImg(imageView, str, z, false);
    }

    public void loadImg(@NotNull final ImageView imageView, @NotNull String str, final boolean z, boolean z2) {
        providerDefaultPlaceholder();
        convertPixelsImgUrl(str, imageView, new LoadImageSize() {
            public void loadImgSize(String str) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().url(str).isCropCircle(z).placeholderDrawble(HImageConfig.this.placeholderDrawable).imageView(imageView).build());
            }
        });
    }

    public void loadImg(@NotNull final ImageView imageView, @NotNull String str, int i, final boolean z) {
        providerDefaultPlaceholder(i);
        convertPixelsImgUrl(str, imageView, new LoadImageSize() {
            public void loadImgSize(String str) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().url(str).isCropCircle(z).placeholderDrawble(HImageConfig.this.placeholderDrawable).imageView(imageView).build());
            }
        });
    }

    public void loadSelfPlaceholderImg(@NotNull final ImageView imageView, @NotNull String str, final boolean z) {
        providerDefaultPlaceholder();
        convertPixelsImgUrl(str, imageView, new LoadImageSize() {
            public void loadImgSize(String str) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().url(str).isCropCircle(z).placeholderDrawble(HImageConfig.this.placeholderDrawable).imageView(imageView).build());
            }
        });
    }

    public void loadGifImg(@NotNull ImageView imageView, @NotNull String str) {
        providerDefaultPlaceholder();
        this.mImageLoader.loadImage(this.mContext, CommonImageConfigImpl.builder().url(getImgUrl(str)).asGif().placeholderDrawble(this.placeholderDrawable).imageView(imageView).build());
    }

    public void loadRounderImage(@NotNull final ImageView imageView, @NotNull String str, int i, final int i2) {
        providerDefaultPlaceholder(i);
        convertPixelsImgUrl(str, imageView, new LoadImageSize() {
            public void loadImgSize(String str) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(HImageConfig.this.placeholderDrawable).imageRadius(i2).url(str).imageView(imageView).build());
            }
        });
    }

    public void loadRounderImage(@NotNull final ImageView imageView, @NotNull String str, final int i) {
        providerDefaultPlaceholder();
        convertPixelsImgUrl(str, imageView, new LoadImageSize() {
            public void loadImgSize(String str) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(HImageConfig.this.placeholderDrawable).imageRadius(i).url(str).imageView(imageView).build());
            }
        });
    }

    public void loadImg(@NotNull final ImageView imageView, @NotNull String str) {
        providerDefaultPlaceholder();
        convertPixelsImgUrl(str, imageView, new LoadImageSize() {
            public void loadImgSize(String str) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(HImageConfig.this.placeholderDrawable).isCropCenter(true).url(str).imageView(imageView).build());
            }
        });
    }

    public void loadSizeOriginImg(@NotNull ImageView imageView, @NotNull String str) {
        providerDefaultPlaceholder();
        this.mImageLoader.loadImage(this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(this.placeholderDrawable).isSizeOriginal(true).url(getImgUrl(str)).imageView(imageView).build());
    }

    public void loadImgForSize(@NotNull ImageView imageView, @NotNull String str, int i, int i2) {
        providerDefaultPlaceholder();
        this.mImageLoader.loadImage(this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(this.placeholderDrawable).isCropCenter(true).resize(i, i2).url(getImgUrl(str)).imageView(imageView).build());
    }

    public void loadImg(@NotNull final ImageView imageView, @NotNull String str, int i) {
        providerDefaultPlaceholder(i);
        convertPixelsImgUrl(str, imageView, new LoadImageSize() {
            public void loadImgSize(String str) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(HImageConfig.this.placeholderDrawable).url(str).imageView(imageView).build());
            }
        });
    }

    public void loadLocalImg(@NotNull ImageView imageView, @NotNull String str, int i) {
        imageView.setBackgroundResource(this.placeholder);
        Tree tag = Timber.tag("ResUrl");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("loadLocalImg:");
        stringBuilder.append(str);
        tag.i(stringBuilder.toString(), new Object[0]);
        this.placeholder = R$drawable.iv_my_grey_bg;
        providerDefaultPlaceholder(i);
        this.mImageLoader.loadImage(this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(this.placeholderDrawable).url(str).imageView(imageView).build());
    }

    public void loadLocalImg(@NotNull ImageView imageView, @NotNull String str) {
        this.placeholder = R$drawable.iv_my_grey_bg;
        imageView.setBackgroundResource(this.placeholder);
        providerDefaultPlaceholder();
        Tree tag = Timber.tag("ResUrl");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("loadLocalImg:");
        stringBuilder.append(str);
        tag.i(stringBuilder.toString(), new Object[0]);
        this.mImageLoader.loadImage(this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(this.placeholderDrawable).isCropCenter(true).url(str).imageView(imageView).build());
    }

    public void loadImg(@NotNull final View view, @NotNull String str, final boolean z) {
        providerDefaultPlaceholder();
        convertPixelsImgUrl(str, (ImageView) view, new LoadImageSize() {
            public void loadImgSize(String str) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().url(str).isCropCircle(z).placeholderDrawble(HImageConfig.this.placeholderDrawable).imageView((ImageView) view).build());
            }
        });
    }

    public void loadSaveImg(@NotNull final ImageView imageView, @NotNull String str, String str2) {
        if (!StringUtils.isEmpty(str2)) {
            providerDefaultPlaceholder();
            str = getImgUrl(str);
            FileUtils.createOrExistsDir(str2);
            String glide4_SafeKey = getGlide4_SafeKey(str);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(File.separator);
            stringBuilder.append(glide4_SafeKey);
            str2 = stringBuilder.toString();
            if (FileUtils.isFileExists(str2)) {
                ((RequestBuilder) Glide.with(imageView.getContext()).load(new File(str2)).placeholder(this.placeholderDrawable)).into(imageView);
                return;
            }
            this.mImageLoader.loadImage(this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(this.placeholderDrawable).imageView(imageView).build());
            ArmsUtils.obtainAppComponentFromContext(this.mContext).executorService().execute(new Runnable() {
                public void run() {
                    try {
                        File file = (File) Glide.with(AppManager.getAppManager().getApp()).asFile().load(str).submit().get();
                        if (file != null) {
                            if (file.exists()) {
                                final File file2 = new File(str2);
                                FileUtils.copyFile(file, file2);
                                if (imageView != null) {
                                    imageView.post(new Runnable() {
                                        public void run() {
                                            ((RequestBuilder) Glide.with(imageView.getContext()).load(file2).placeholder(HImageConfig.this.placeholderDrawable)).into(imageView);
                                        }
                                    });
                                }
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    private java.lang.String getGlide4_SafeKey(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = "SHA-256";	 Catch:{ Exception -> 0x0030 }
        r0 = java.security.MessageDigest.getInstance(r0);	 Catch:{ Exception -> 0x0030 }
        r1 = com.bumptech.glide.signature.EmptySignature.obtain();	 Catch:{ Exception -> 0x0030 }
        r1.updateDiskCacheKey(r0);	 Catch:{ Exception -> 0x0030 }
        r1 = new com.jess.arms.HGlideUrl;	 Catch:{ Exception -> 0x0030 }
        r2 = 1;	 Catch:{ Exception -> 0x0030 }
        r1.<init>(r4, r2);	 Catch:{ Exception -> 0x0030 }
        r1.updateDiskCacheKey(r0);	 Catch:{ Exception -> 0x0030 }
        r4 = r0.digest();	 Catch:{ Exception -> 0x0030 }
        r4 = com.bumptech.glide.util.Util.sha256BytesToHex(r4);	 Catch:{ Exception -> 0x0030 }
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0030 }
        r0.<init>();	 Catch:{ Exception -> 0x0030 }
        r0.append(r4);	 Catch:{ Exception -> 0x0030 }
        r4 = ".0";	 Catch:{ Exception -> 0x0030 }
        r0.append(r4);	 Catch:{ Exception -> 0x0030 }
        r4 = r0.toString();	 Catch:{ Exception -> 0x0030 }
        return r4;
    L_0x0030:
        r4 = 0;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.image.HImageConfig.getGlide4_SafeKey(java.lang.String):java.lang.String");
    }

    public void loadAutoImgSize(@NotNull final ImageView imageView, @NotNull String str, final View... viewArr) {
        this.placeholder = R$drawable.iv_my_grey_bg;
        providerDefaultPlaceholder();
        GlideApp.with(this.mContext).load(getImgUrl(str)).placeholder(this.placeholderDrawable).listener(new RequestListener<Drawable>() {
            public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
                return false;
            }

            public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
                obj = imageView;
                if (obj == null) {
                    return false;
                }
                DataSource scaleType = obj.getScaleType();
                dataSource = ScaleType.FIT_XY;
                if (scaleType != dataSource) {
                    imageView.setScaleType(dataSource);
                }
                obj = imageView.getLayoutParams();
                drawable = Math.round(((float) drawable.getIntrinsicHeight()) * (((float) ((imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight())) / ((float) drawable.getIntrinsicWidth())));
                obj.height = (imageView.getPaddingTop() + drawable) + imageView.getPaddingBottom();
                dataSource = viewArr;
                if (dataSource != null) {
                    for (View view : dataSource) {
                        LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.height = (view.getPaddingTop() + drawable) + view.getPaddingBottom();
                        view.setLayoutParams(layoutParams);
                    }
                }
                imageView.setLayoutParams(obj);
                return false;
            }
        }).into(imageView);
    }

    public void loadFixedSize(@NotNull final ImageView imageView, @NotNull String str, final HImageInfo hImageInfo) {
        str = getImgUrl(str);
        this.placeholder = R$drawable.iv_my_grey_bg;
        providerDefaultPlaceholder();
        GlideApp.with(this.mContext).load(str).placeholder(this.placeholderDrawable).override(Integer.MIN_VALUE).listener(new RequestListener<Drawable>() {
            public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
                return false;
            }

            public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
                obj = imageView;
                if (obj == null) {
                    return false;
                }
                DataSource scaleType = obj.getScaleType();
                dataSource = ScaleType.CENTER_CROP;
                if (scaleType != dataSource) {
                    imageView.setScaleType(dataSource);
                }
                obj = imageView.getLayoutParams();
                hImageInfo.setOriginHeight(drawable.getIntrinsicHeight());
                hImageInfo.setOriginWidth(drawable.getIntrinsicWidth());
                obj.height = hImageInfo.getHeight();
                obj.width = hImageInfo.getWidth();
                imageView.setLayoutParams(obj);
                return false;
            }
        }).into(imageView);
    }

    public void loadLargeImg(@NotNull BigImageView bigImageView, @NotNull String str) {
        this.placeholder = R$drawable.iv_my_grey_bg;
        providerDefaultPlaceholder();
        bigImageView.showImage(Uri.parse(getImgUrl(str)));
    }

    public void loadLargeImg(@NotNull SubsamplingScaleImageView subsamplingScaleImageView, int i) {
        subsamplingScaleImageView.setImage(ImageSource.bitmap(ImageUtils.drawable2Bitmap(AppCompatResources.getDrawable(this.mContext, i))));
    }

    public void preLoadImg(String str) {
        if (str != null) {
            str = getImgUrl(str);
            providerDefaultPlaceholder();
            GlideApp.with(this.mContext).load(str).placeholder(this.placeholderDrawable).preload();
        }
    }
}
