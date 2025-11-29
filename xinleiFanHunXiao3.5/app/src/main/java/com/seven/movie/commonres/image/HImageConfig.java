package com.seven.movie.commonres.image;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.signature.EmptySignature;
import com.bumptech.glide.util.Util;
import com.common.use.util.FileUtils;
import com.common.use.util.ImageUtils;
import com.common.use.util.StringUtils;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.facebook.common.util.UriUtil;
import com.github.piasy.biv.view.BigImageView;
import com.jess.arms.HGlideUrl;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.http.imageloader.glide.GlideApp;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonsdk.imgaEngine.config.CommonImageConfigImpl;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.io.File;
import java.security.MessageDigest;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class HImageConfig {
    public static final int PLACEHOLDER_AVATAR = C4053R.mipmap.air_img_avatar;
    public static final int PLACEHOLDER_DEFAULT = C4053R.C4057drawable.iv_my_grey_bg;
    private Context mContext;
    private ImageLoader mImageLoader;
    private int placeholder = 0;
    private Drawable placeholderDrawable;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes10.dex */
    public interface LoadImageSize {
        void loadImgSize(String str);
    }

    public HImageConfig(Context context) {
        this.mContext = context;
        this.mImageLoader = ArmsUtils.obtainAppComponentFromContext(this.mContext).imageLoader();
    }

    public HImageConfig providerPlaceholderPosterHorizontal() {
        this.placeholder = C4053R.C4057drawable.iv_my_grey_bg;
        return this;
    }

    public HImageConfig providerPlaceholderPosterVertical() {
        this.placeholder = C4053R.C4057drawable.iv_my_grey_bg;
        return this;
    }

    public HImageConfig providerPlaceholderShort() {
        this.placeholder = C4053R.C4057drawable.iv_my_grey_bg;
        return this;
    }

    public HImageConfig providerPlaceholderAvatar() {
        this.placeholder = C4053R.mipmap.air_img_avatar;
        return this;
    }

    public HImageConfig providerSmallAvatar() {
        this.placeholder = C4053R.C4057drawable.head_grey_bg;
        return this;
    }

    public HImageConfig providerMCNAvatar() {
        this.placeholder = C4053R.mipmap.home_module_plh;
        return this;
    }

    public int providerBackgroudColor() {
        return this.mContext.getResources().getColor(C4053R.C4056color.color_ee);
    }

    public HImageConfig providerMyGreyColorBg() {
        this.placeholder = C4053R.C4057drawable.iv_my_grey_bg;
        return this;
    }

    public HImageConfig providerMyGreyColorRadiusBg() {
        this.placeholder = C4053R.C4057drawable.iv_my_grey_radius_bg;
        return this;
    }

    public HImageConfig providerBackColorBg() {
        this.placeholder = C4053R.C4057drawable.iv_back_bg;
        return this;
    }

    public HImageConfig providerGameAvatar() {
        this.placeholder = C4053R.C4056color.underline;
        return this;
    }

    public HImageConfig providerDeepBg() {
        this.placeholder = C4053R.C4057drawable.iv_bg_black_20;
        return this;
    }

    public HImageConfig providerGameCenterBg() {
        this.placeholder = C4053R.C4056color.game_center_cir_bg;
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
        if (str.startsWith("/storage") || str.startsWith("/sdcard") || str.toLowerCase().startsWith(UriUtil.LOCAL_CONTENT_SCHEME)) {
            return str;
        }
        String imgHost = SessionManager.getDefault().getImgHost(str);
        Timber.Tree tag = Timber.tag("ResUrl");
        tag.mo18i("imgUrl:" + str + " -> loadImg:" + imgHost, new Object[0]);
        return imgHost;
    }

    private void convertPixelsImgUrl(String str, @NotNull final ImageView imageView, final LoadImageSize loadImageSize) {
        final String imgUrl = getImgUrl(str);
        if (loadImageSize != null) {
            if (!imgUrl.contains("/mback/")) {
                loadImageSize.loadImgSize(imgUrl);
            } else if (imgUrl.contains(".gif") || imgUrl.contains(".GIF")) {
                loadImageSize.loadImgSize(imgUrl);
            } else {
                GlideApp.with(imageView.getContext()).load(this.placeholderDrawable).into(imageView).getSize(new SizeReadyCallback() { // from class: com.seven.movie.commonres.image.HImageConfig.1
                    @Override // com.bumptech.glide.request.target.SizeReadyCallback
                    public void onSizeReady(int i, int i2) {
                        String str2 = imgUrl;
                        int lastIndexOf = str2.lastIndexOf(".");
                        String substring = str2.substring(0, lastIndexOf);
                        String substring2 = str2.substring(lastIndexOf);
                        String str3 = i + "x" + i2;
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append(substring);
                        stringBuffer.append("_");
                        stringBuffer.append(str3);
                        stringBuffer.append(substring2);
                        String stringBuffer2 = stringBuffer.toString();
                        if (imageView != null) {
                            Timber.tag("ResUrl").mo18i("imgUrl:" + str2 + " -> load size img:" + stringBuffer2, new Object[0]);
                            LoadImageSize loadImageSize2 = loadImageSize;
                            if (loadImageSize2 != null) {
                                loadImageSize2.loadImgSize(stringBuffer2);
                            }
                        }
                    }
                });
            }
        }
    }

    public void providerDefaultPlaceholder() {
        if (this.placeholder == 0) {
            this.placeholder = C4053R.C4057drawable.iv_my_grey_bg;
        }
        int i = this.placeholder;
        if (i == 0) {
            this.placeholderDrawable = AppCompatResources.getDrawable(this.mContext, C4053R.C4057drawable.iv_my_grey_bg);
        } else {
            this.placeholderDrawable = AppCompatResources.getDrawable(this.mContext, i);
        }
    }

    public void providerDefaultPlaceholder(int i) {
        this.placeholder = i;
        if (this.placeholder == 0) {
            this.placeholder = C4053R.C4057drawable.iv_my_grey_bg;
        }
        int i2 = this.placeholder;
        if (i2 == 0) {
            this.placeholderDrawable = AppCompatResources.getDrawable(this.mContext, C4053R.C4057drawable.iv_my_grey_bg);
        } else {
            this.placeholderDrawable = AppCompatResources.getDrawable(this.mContext, i2);
        }
    }

    public void loadImg(@NotNull ImageView imageView, @NotNull String str, boolean z) {
        loadImg(imageView, str, z, false);
    }

    public void loadImg(@NotNull final ImageView imageView, @NotNull String str, final boolean z, boolean z2) {
        providerDefaultPlaceholder();
        convertPixelsImgUrl(str, imageView, new LoadImageSize() { // from class: com.seven.movie.commonres.image.HImageConfig.2
            @Override // com.seven.movie.commonres.image.HImageConfig.LoadImageSize
            public void loadImgSize(String str2) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().url(str2).isCropCircle(z).placeholderDrawble(HImageConfig.this.placeholderDrawable).imageView(imageView).build());
            }
        });
    }

    public void loadImg(@NotNull final ImageView imageView, @NotNull String str, int i, final boolean z) {
        providerDefaultPlaceholder(i);
        convertPixelsImgUrl(str, imageView, new LoadImageSize() { // from class: com.seven.movie.commonres.image.HImageConfig.3
            @Override // com.seven.movie.commonres.image.HImageConfig.LoadImageSize
            public void loadImgSize(String str2) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().url(str2).isCropCircle(z).placeholderDrawble(HImageConfig.this.placeholderDrawable).imageView(imageView).build());
            }
        });
    }

    public void loadSelfPlaceholderImg(@NotNull final ImageView imageView, @NotNull String str, final boolean z) {
        providerDefaultPlaceholder();
        convertPixelsImgUrl(str, imageView, new LoadImageSize() { // from class: com.seven.movie.commonres.image.HImageConfig.4
            @Override // com.seven.movie.commonres.image.HImageConfig.LoadImageSize
            public void loadImgSize(String str2) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().url(str2).isCropCircle(z).placeholderDrawble(HImageConfig.this.placeholderDrawable).imageView(imageView).build());
            }
        });
    }

    public void loadGifImg(@NotNull ImageView imageView, @NotNull String str) {
        providerDefaultPlaceholder();
        this.mImageLoader.loadImage(this.mContext, CommonImageConfigImpl.builder().url(getImgUrl(str)).asGif().placeholderDrawble(this.placeholderDrawable).imageView(imageView).build());
    }

    public void loadRounderImage(@NotNull final ImageView imageView, @NotNull String str, int i, final int i2) {
        providerDefaultPlaceholder(i);
        convertPixelsImgUrl(str, imageView, new LoadImageSize() { // from class: com.seven.movie.commonres.image.HImageConfig.5
            @Override // com.seven.movie.commonres.image.HImageConfig.LoadImageSize
            public void loadImgSize(String str2) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(HImageConfig.this.placeholderDrawable).imageRadius(i2).url(str2).imageView(imageView).build());
            }
        });
    }

    public void loadRounderImage(@NotNull final ImageView imageView, @NotNull String str, final int i) {
        providerDefaultPlaceholder();
        convertPixelsImgUrl(str, imageView, new LoadImageSize() { // from class: com.seven.movie.commonres.image.HImageConfig.6
            @Override // com.seven.movie.commonres.image.HImageConfig.LoadImageSize
            public void loadImgSize(String str2) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(HImageConfig.this.placeholderDrawable).imageRadius(i).url(str2).imageView(imageView).build());
            }
        });
    }

    public void loadImg(@NotNull final ImageView imageView, @NotNull String str) {
        providerDefaultPlaceholder();
        convertPixelsImgUrl(str, imageView, new LoadImageSize() { // from class: com.seven.movie.commonres.image.HImageConfig.7
            @Override // com.seven.movie.commonres.image.HImageConfig.LoadImageSize
            public void loadImgSize(String str2) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(HImageConfig.this.placeholderDrawable).isCropCenter(true).url(str2).imageView(imageView).build());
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
        convertPixelsImgUrl(str, imageView, new LoadImageSize() { // from class: com.seven.movie.commonres.image.HImageConfig.8
            @Override // com.seven.movie.commonres.image.HImageConfig.LoadImageSize
            public void loadImgSize(String str2) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(HImageConfig.this.placeholderDrawable).url(str2).imageView(imageView).build());
            }
        });
    }

    public void loadLocalImg(@NotNull ImageView imageView, @NotNull String str, int i) {
        imageView.setBackgroundResource(this.placeholder);
        Timber.Tree tag = Timber.tag("ResUrl");
        tag.mo18i("loadLocalImg:" + str, new Object[0]);
        this.placeholder = C4053R.C4057drawable.iv_my_grey_bg;
        providerDefaultPlaceholder(i);
        this.mImageLoader.loadImage(this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(this.placeholderDrawable).url(str).imageView(imageView).build());
    }

    public void loadLocalImg(@NotNull ImageView imageView, @NotNull String str) {
        this.placeholder = C4053R.C4057drawable.iv_my_grey_bg;
        imageView.setBackgroundResource(this.placeholder);
        providerDefaultPlaceholder();
        Timber.Tree tag = Timber.tag("ResUrl");
        tag.mo18i("loadLocalImg:" + str, new Object[0]);
        this.mImageLoader.loadImage(this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(this.placeholderDrawable).isCropCenter(true).url(str).imageView(imageView).build());
    }

    public void loadImg(@NotNull final View view, @NotNull String str, final boolean z) {
        providerDefaultPlaceholder();
        convertPixelsImgUrl(str, (ImageView) view, new LoadImageSize() { // from class: com.seven.movie.commonres.image.HImageConfig.9
            @Override // com.seven.movie.commonres.image.HImageConfig.LoadImageSize
            public void loadImgSize(String str2) {
                HImageConfig.this.mImageLoader.loadImage(HImageConfig.this.mContext, CommonImageConfigImpl.builder().url(str2).isCropCircle(z).placeholderDrawble(HImageConfig.this.placeholderDrawable).imageView((ImageView) view).build());
            }
        });
    }

    public void loadSaveImg(@NotNull final ImageView imageView, @NotNull String str, String str2) {
        if (!StringUtils.isEmpty(str2)) {
            providerDefaultPlaceholder();
            final String imgUrl = getImgUrl(str);
            FileUtils.createOrExistsDir(str2);
            final String str3 = str2 + File.separator + getGlide4_SafeKey(imgUrl);
            if (FileUtils.isFileExists(str3)) {
                Glide.with(imageView.getContext()).load(new File(str3)).placeholder(this.placeholderDrawable).into(imageView);
                return;
            }
            this.mImageLoader.loadImage(this.mContext, CommonImageConfigImpl.builder().placeholderDrawble(this.placeholderDrawable).imageView(imageView).build());
            ArmsUtils.obtainAppComponentFromContext(this.mContext).executorService().execute(new Runnable() { // from class: com.seven.movie.commonres.image.HImageConfig.10
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        File file = Glide.with(AppManager.getAppManager().getApp()).asFile().load(imgUrl).submit().get();
                        if (file != null && file.exists()) {
                            final File file2 = new File(str3);
                            FileUtils.copyFile(file, file2);
                            if (imageView != null) {
                                imageView.post(new Runnable() { // from class: com.seven.movie.commonres.image.HImageConfig.10.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Glide.with(imageView.getContext()).load(file2).placeholder(HImageConfig.this.placeholderDrawable).into(imageView);
                                    }
                                });
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    private String getGlide4_SafeKey(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-256");
            EmptySignature.obtain().updateDiskCacheKey(instance);
            new HGlideUrl(str, true).updateDiskCacheKey(instance);
            String sha256BytesToHex = Util.sha256BytesToHex(instance.digest());
            return sha256BytesToHex + ".0";
        } catch (Exception unused) {
            return null;
        }
    }

    public void loadAutoImgSize(@NotNull final ImageView imageView, @NotNull String str, final View... viewArr) {
        this.placeholder = C4053R.C4057drawable.iv_my_grey_bg;
        providerDefaultPlaceholder();
        GlideApp.with(this.mContext).load(getImgUrl(str)).placeholder(this.placeholderDrawable).listener(new RequestListener<Drawable>() { // from class: com.seven.movie.commonres.image.HImageConfig.11
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
                return false;
            }

            public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
                ImageView imageView2 = imageView;
                if (imageView2 == null) {
                    return false;
                }
                ImageView.ScaleType scaleType = imageView2.getScaleType();
                ImageView.ScaleType scaleType2 = ImageView.ScaleType.FIT_XY;
                if (scaleType != scaleType2) {
                    imageView.setScaleType(scaleType2);
                }
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int round = Math.round(drawable.getIntrinsicHeight() * (((imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight()) / drawable.getIntrinsicWidth()));
                layoutParams.height = imageView.getPaddingTop() + round + imageView.getPaddingBottom();
                View[] viewArr2 = viewArr;
                if (viewArr2 != null) {
                    for (View view : viewArr2) {
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        layoutParams2.height = view.getPaddingTop() + round + view.getPaddingBottom();
                        view.setLayoutParams(layoutParams2);
                    }
                }
                imageView.setLayoutParams(layoutParams);
                return false;
            }
        }).into(imageView);
    }

    public void loadFixedSize(@NotNull final ImageView imageView, @NotNull String str, final HImageInfo hImageInfo) {
        String imgUrl = getImgUrl(str);
        this.placeholder = C4053R.C4057drawable.iv_my_grey_bg;
        providerDefaultPlaceholder();
        GlideApp.with(this.mContext).load(imgUrl).placeholder(this.placeholderDrawable).override(Integer.MIN_VALUE).listener(new RequestListener<Drawable>() { // from class: com.seven.movie.commonres.image.HImageConfig.12
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
                return false;
            }

            public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
                ImageView imageView2 = imageView;
                if (imageView2 == null) {
                    return false;
                }
                ImageView.ScaleType scaleType = imageView2.getScaleType();
                ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER_CROP;
                if (scaleType != scaleType2) {
                    imageView.setScaleType(scaleType2);
                }
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                hImageInfo.setOriginHeight(drawable.getIntrinsicHeight());
                hImageInfo.setOriginWidth(drawable.getIntrinsicWidth());
                layoutParams.height = hImageInfo.getHeight();
                layoutParams.width = hImageInfo.getWidth();
                imageView.setLayoutParams(layoutParams);
                return false;
            }
        }).into(imageView);
    }

    public void loadLargeImg(@NotNull BigImageView bigImageView, @NotNull String str) {
        this.placeholder = C4053R.C4057drawable.iv_my_grey_bg;
        providerDefaultPlaceholder();
        bigImageView.showImage(Uri.parse(getImgUrl(str)));
    }

    public void loadLargeImg(@NotNull SubsamplingScaleImageView subsamplingScaleImageView, int i) {
        subsamplingScaleImageView.setImage(ImageSource.bitmap(ImageUtils.drawable2Bitmap(AppCompatResources.getDrawable(this.mContext, i))));
    }

    public void preLoadImg(String str) {
        if (str != null) {
            String imgUrl = getImgUrl(str);
            providerDefaultPlaceholder();
            GlideApp.with(this.mContext).load(imgUrl).placeholder(this.placeholderDrawable).preload();
        }
    }
}
