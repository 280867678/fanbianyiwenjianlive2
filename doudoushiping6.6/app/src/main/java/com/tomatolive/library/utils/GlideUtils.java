package com.tomatolive.library.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.content.ContextCompat;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.ImageView;
import com.blankj.utilcode.util.C3608aa;
import com.blankj.utilcode.util.C3629aj;
import com.blankj.utilcode.util.C3632am;
import com.blankj.utilcode.util.C3697q;
import com.blankj.utilcode.util.C3706w;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.integration.webp.decoder.WebpDrawable;
import com.bumptech.glide.integration.webp.decoder.WebpDrawableTransformation;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.opensource.svgaplayer.C11175f;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.p400ui.interfaces.OnGlideDownloadCallback;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import jp.wasabeef.glide.transformations.C19105b;
import jp.wasabeef.glide.transformations.C19113g;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

/* loaded from: classes5.dex */
public class GlideUtils {
    private static final int BLUR_RADIUS = 25;
    private static final int BLUR_SAMPLING = 6;
    private static Map<String, String> cacheMap = new HashMap();

    private GlideUtils() {
    }

    public static void loadAvatar(Context context, ImageView imageView, @AbstractC0242p int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(Integer.valueOf(i)).transforms(new CenterCrop(), new CircleCrop()).into(imageView);
        }
    }

    public static void loadAvatar(Fragment fragment, ImageView imageView, String str) {
        loadAvatar(fragment, imageView, str, C14375R.C14377drawable.fq_ic_placeholder_avatar);
    }

    public static void loadAvatar(Context context, ImageView imageView, String str) {
        loadAvatar(context, imageView, str, C14375R.C14377drawable.fq_ic_placeholder_avatar);
    }

    public static void loadAvatar(Fragment fragment, ImageView imageView, String str, @AbstractC0242p int i) {
        loadAvatar(fragment.getContext(), imageView, str, i);
    }

    public static void loadAvatar(final Context context, final ImageView imageView, String str, @AbstractC0242p final int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            imageView.setImageResource(i);
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByCircle(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByCircle(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).skipMemoryCache(false).dontAnimate().placeholder(i).into((RequestBuilder) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.1
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i);
                        }

                        public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                            GlideUtils.loadAvatarByObservable(context, imageView, file, i, formatDownUrl);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadAvatar(final Context context, final ImageView imageView, final String str, final int i, final int i2) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(C14375R.C14377drawable.fq_ic_placeholder_avatar_white);
            } else if (isLocalCachePath(str)) {
                loadTargetToImageByCircle(context, imageView, cacheMapGet(str), i, i2, C14375R.C14377drawable.fq_ic_placeholder_avatar_white);
            } else if (!isEncryptionAvatarUrl(str)) {
                loadTargetToImageByCircleWithCache(context, imageView, str, i, i2, C14375R.C14377drawable.fq_ic_placeholder_avatar_white);
            } else {
                try {
                    Glide.with(context).asFile().load(str).skipMemoryCache(false).dontAnimate().into((RequestBuilder) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.2
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(C14375R.C14377drawable.fq_ic_placeholder_avatar_white);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(C14375R.C14377drawable.fq_ic_placeholder_avatar_white);
                        }

                        public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                            GlideUtils.loadAvatarByObservable(context, imageView, file, C14375R.C14377drawable.fq_ic_placeholder_avatar_white, i, i2, str);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(C14375R.C14377drawable.fq_ic_placeholder_avatar_white);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(C14375R.C14377drawable.fq_ic_placeholder_avatar_white);
                }
            }
        }
    }

    private static void loadTargetToImageByCircleWithCache(final Context context, final ImageView imageView, final String str, final int i, final int i2, @AbstractC0242p int i3) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i3);
            } else {
                Glide.with(context).asFile().load(str).transforms(new CenterCrop(), new GlideCircleBorderTransform(i, i2)).placeholder(i3).into((RequestBuilder) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.3
                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                        onResourceReady((File) obj, (Transition<? super File>) transition);
                    }

                    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                    public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                        super.onLoadStarted(drawable);
                        imageView.setImageResource(C14375R.C14377drawable.fq_ic_placeholder_avatar_white);
                    }

                    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                    public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                        super.onLoadFailed(drawable);
                        imageView.setImageResource(C14375R.C14377drawable.fq_ic_placeholder_avatar_white);
                    }

                    public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                        GlideUtils.loadAvatarByObservable(context, imageView, file, C14375R.C14377drawable.fq_ic_placeholder_avatar_white, i, i2, str);
                    }
                });
            }
        }
    }

    public static void loadLivingGif(Context context, ImageView imageView) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asGif().load(Integer.valueOf(C14375R.C14377drawable.fq_ic_living_icon_circle_gif_2)).placeholder(C14375R.C14377drawable.fq_ic_living_icon_circle).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, @AbstractC0242p int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(Integer.valueOf(i)).centerCrop().into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, File file, @AbstractC0242p int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(file).centerCrop().placeholder(i).into(imageView);
        }
    }

    public static void loadImage(Fragment fragment, ImageView imageView, File file, @AbstractC0242p int i) {
        if (isValidContextForGlide(fragment)) {
            Glide.with(fragment).asBitmap().load(file).centerCrop().placeholder(i).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, Object obj, @AbstractC0242p int i) {
        if (isValidContextForGlide(context)) {
            String formatDownUrl = obj instanceof String ? formatDownUrl((String) obj) : "";
            if (TextUtils.isEmpty(formatDownUrl)) {
                imageView.setImageResource(i);
            } else {
                Glide.with(context).asBitmap().load(formatDownUrl).centerCrop().placeholder(i).into(imageView);
            }
        }
    }

    public static void loadImage(final Context context, final ImageView imageView, String str, @AbstractC0242p final int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImage(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImage(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.4
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i);
                        }

                        public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                            GlideUtils.loadImgByObservable(context, imageView, file, i, formatDownUrl);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadImage(final Fragment fragment, final ImageView imageView, String str, @AbstractC0242p final int i) {
        if (isValidContextForGlide(fragment)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImage(fragment, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImage(fragment, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(fragment).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.5
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i);
                        }

                        public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                            GlideUtils.loadImageByObservable(fragment, imageView, file, i, formatDownUrl);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadImageByGray(final Context context, final ImageView imageView, String str, @AbstractC0242p final int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByGray(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByGray(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.6
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i);
                        }

                        public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                            GlideUtils.loadGrayImgByObservable(context, imageView, file, i, formatDownUrl);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadImageNormal(Context context, ImageView imageView, String str) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).centerCrop().into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str, int i, int i2) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).centerCrop().override(i, i2).into(imageView);
        }
    }

    public static void loadImageBlur(final Context context, final ImageView imageView, String str, @AbstractC0242p final int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                Glide.with(context).asBitmap().load(formatDownUrl).transforms(new CenterCrop(), new C19105b(25, 6)).placeholder(i).into(imageView);
                return;
            }
            try {
                Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.7
                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                        onResourceReady((File) obj, (Transition<? super File>) transition);
                    }

                    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                    public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                        super.onLoadStarted(drawable);
                        imageView.setImageResource(i);
                    }

                    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                    public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                        super.onLoadFailed(drawable);
                        imageView.setImageResource(i);
                    }

                    public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                        GlideUtils.loadImageBlurByObservable(context, imageView, file, i, formatDownUrl);
                    }
                });
            } catch (Exception unused) {
                imageView.setImageResource(i);
            } catch (OutOfMemoryError unused2) {
                imageView.setImageResource(i);
            }
        }
    }

    public static void loadImageBlur(Context context, ImageView imageView, @AbstractC0242p int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(Integer.valueOf(i)).transforms(new CenterCrop(), new C19105b(25, 6)).into(imageView);
        }
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, String str, int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).skipMemoryCache(false).dontAnimate().transforms(new CenterCrop(), new RoundedCornersTransformation(C3697q.m58303a(i), 0)).into(imageView);
        }
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, File file, int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(file).transforms(new CenterCrop(), new RoundedCornersTransformation(C3697q.m58303a(i), 0)).into(imageView);
        }
    }

    public static void loadRoundCornersImage(final Fragment fragment, final ImageView imageView, String str, final int i, @AbstractC0242p final int i2) {
        if (isValidContextForGlide(fragment.getContext())) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
                return;
            }
            imageView.setImageResource(i2);
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByRoundCorners(fragment, imageView, formatDownUrl, i, i2);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByRoundCorners(fragment, imageView, cacheMapGet(formatDownUrl), i, i2);
            } else {
                try {
                    Glide.with(fragment).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.8
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i2);
                        }

                        public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                            GlideUtils.loadRoundCornersImgByObservable(fragment, imageView, file, i, i2, formatDownUrl);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i2);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i2);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i2);
                }
            }
        }
    }

    public static void loadRoundCornersImage(final Context context, final ImageView imageView, String str, final int i, @AbstractC0242p final int i2) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
                return;
            }
            imageView.setImageResource(i2);
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByRoundCorners(context, imageView, formatDownUrl, i, i2);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByRoundCorners(context, imageView, cacheMapGet(formatDownUrl), i, i2);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.9
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i2);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i2);
                        }

                        public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                            GlideUtils.loadRoundCornersImgByObservable(context, imageView, file, i, i2, formatDownUrl);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i2);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i2);
                }
            }
        }
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, @AbstractC0242p int i, int i2, RoundedCornersTransformation.CornerType cornerType) {
        Glide.with(context).asBitmap().load(Integer.valueOf(i)).transforms(new CenterCrop(), new RoundedCornersTransformation(C3697q.m58303a(i2), 0, cornerType)).into(imageView);
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, String str, int i, RoundedCornersTransformation.CornerType cornerType, @AbstractC0242p int i2) {
        Glide.with(context).asBitmap().load(formatDownUrl(str)).placeholder(i2).transforms(new CenterCrop(), new RoundedCornersTransformation(C3697q.m58303a(i), 0, cornerType)).into(imageView);
    }

    public static void loadGifImage(final Context context, final ImageView imageView, String str, @AbstractC0242p final int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToGifImage(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToGifImage(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.10
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i);
                        }

                        public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                            GlideUtils.loadGifImgByObservable(context, imageView, file, i, formatDownUrl);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadGifImage(Fragment fragment, ImageView imageView, String str, @AbstractC0242p int i) {
        loadGifImage(fragment.getContext(), imageView, str, i);
    }

    public static void loadWebpImage(Context context, ImageView imageView, String str, @AbstractC0242p int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            String formatDownUrl = formatDownUrl(str);
            CenterCrop centerCrop = new CenterCrop();
            Glide.with(context).load(formatDownUrl).optionalTransform(centerCrop).optionalTransform(WebpDrawable.class, new WebpDrawableTransformation(centerCrop)).placeholder(i).into(imageView);
        }
    }

    public static void loadWebpImage(Fragment fragment, ImageView imageView, String str, @AbstractC0242p int i) {
        if (isValidContextForGlide(fragment)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            String formatDownUrl = formatDownUrl(str);
            CenterCrop centerCrop = new CenterCrop();
            Glide.with(fragment).load(formatDownUrl).optionalTransform(centerCrop).optionalTransform(WebpDrawable.class, new WebpDrawableTransformation(centerCrop)).placeholder(i).into(imageView);
        }
    }

    public static File decodeImage(String str, File file, File file2) {
        if (str.contains("_s1")) {
            return decodeImageS1File(file, file2);
        }
        if (str.contains("_s3") || str.contains("mback")) {
            return decodeImageS3File(file, file2);
        }
        return decodeImageFile(file, file2);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File decodeImageFile(java.io.File r5, java.io.File r6) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L3a
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L3a
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            r2 = 5000(0x1388, float:7.006E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L55
        Lf:
            int r3 = r1.read(r2)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L55
            r4 = -1
            if (r3 == r4) goto L1a
            r5.write(r2)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L55
            goto Lf
        L1a:
            r5.flush()     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L55
            r1.close()     // Catch: java.lang.Exception -> L21
            goto L25
        L21:
            r0 = move-exception
            r0.printStackTrace()
        L25:
            r5.close()     // Catch: java.lang.Exception -> L29
            goto L2d
        L29:
            r5 = move-exception
            r5.printStackTrace()
        L2d:
            return r6
        L2e:
            r6 = move-exception
            goto L3d
        L30:
            r6 = move-exception
            r5 = r0
            goto L56
        L33:
            r6 = move-exception
            r5 = r0
            goto L3d
        L36:
            r6 = move-exception
            r5 = r0
            r1 = r5
            goto L56
        L3a:
            r6 = move-exception
            r5 = r0
            r1 = r5
        L3d:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L4a
            r1.close()     // Catch: java.lang.Exception -> L46
            goto L4a
        L46:
            r6 = move-exception
            r6.printStackTrace()
        L4a:
            if (r5 == 0) goto L54
            r5.close()     // Catch: java.lang.Exception -> L50
            goto L54
        L50:
            r5 = move-exception
            r5.printStackTrace()
        L54:
            return r0
        L55:
            r6 = move-exception
        L56:
            if (r1 == 0) goto L60
            r1.close()     // Catch: java.lang.Exception -> L5c
            goto L60
        L5c:
            r0 = move-exception
            r0.printStackTrace()
        L60:
            if (r5 == 0) goto L6a
            r5.close()     // Catch: java.lang.Exception -> L66
            goto L6a
        L66:
            r5 = move-exception
            r5.printStackTrace()
        L6a:
            goto L6c
        L6b:
            throw r6
        L6c:
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tomatolive.library.utils.GlideUtils.decodeImageFile(java.io.File, java.io.File):java.io.File");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File decodeImageS1File(java.io.File r7, java.io.File r8) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L44
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L44
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r2 = 5000(0x1388, float:7.006E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L5f
        Lf:
            int r3 = r1.read(r2)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L5f
            r4 = -1
            if (r3 == r4) goto L24
            r3 = 0
            r4 = r2[r3]     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L5f
            r5 = 1
            r6 = r2[r5]     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L5f
            r2[r3] = r6     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L5f
            r2[r5] = r4     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L5f
            r7.write(r2)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L5f
            goto Lf
        L24:
            r7.flush()     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L5f
            r1.close()     // Catch: java.lang.Exception -> L2b
            goto L2f
        L2b:
            r0 = move-exception
            r0.printStackTrace()
        L2f:
            r7.close()     // Catch: java.lang.Exception -> L33
            goto L37
        L33:
            r7 = move-exception
            r7.printStackTrace()
        L37:
            return r8
        L38:
            r8 = move-exception
            goto L47
        L3a:
            r8 = move-exception
            r7 = r0
            goto L60
        L3d:
            r8 = move-exception
            r7 = r0
            goto L47
        L40:
            r8 = move-exception
            r7 = r0
            r1 = r7
            goto L60
        L44:
            r8 = move-exception
            r7 = r0
            r1 = r7
        L47:
            r8.printStackTrace()     // Catch: java.lang.Throwable -> L5f
            if (r1 == 0) goto L54
            r1.close()     // Catch: java.lang.Exception -> L50
            goto L54
        L50:
            r8 = move-exception
            r8.printStackTrace()
        L54:
            if (r7 == 0) goto L5e
            r7.close()     // Catch: java.lang.Exception -> L5a
            goto L5e
        L5a:
            r7 = move-exception
            r7.printStackTrace()
        L5e:
            return r0
        L5f:
            r8 = move-exception
        L60:
            if (r1 == 0) goto L6a
            r1.close()     // Catch: java.lang.Exception -> L66
            goto L6a
        L66:
            r0 = move-exception
            r0.printStackTrace()
        L6a:
            if (r7 == 0) goto L74
            r7.close()     // Catch: java.lang.Exception -> L70
            goto L74
        L70:
            r7 = move-exception
            r7.printStackTrace()
        L74:
            goto L76
        L75:
            throw r8
        L76:
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tomatolive.library.utils.GlideUtils.decodeImageS1File(java.io.File, java.io.File):java.io.File");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File decodeImageS3File(java.io.File r9, java.io.File r10) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L51
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L51
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4a
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4a
            r2 = 1
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L6c
            r3 = -1
            r4 = -1
        L10:
            int r5 = r1.read(r2)     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L6c
            if (r5 == r3) goto L31
            r6 = 0
            if (r4 != r3) goto L20
            r4 = r2[r6]     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L6c
            r2 = 4096(0x1000, float:5.74E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L6c
            goto L10
        L20:
            byte[] r7 = new byte[r5]     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L6c
        L22:
            if (r6 >= r5) goto L2d
            r8 = r2[r6]     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L6c
            r8 = r8 ^ r4
            byte r8 = (byte) r8     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L6c
            r7[r6] = r8     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L6c
            int r6 = r6 + 1
            goto L22
        L2d:
            r9.write(r7)     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L6c
            goto L10
        L31:
            r9.flush()     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L6c
            r1.close()     // Catch: java.lang.Exception -> L38
            goto L3c
        L38:
            r0 = move-exception
            r0.printStackTrace()
        L3c:
            r9.close()     // Catch: java.lang.Exception -> L40
            goto L44
        L40:
            r9 = move-exception
            r9.printStackTrace()
        L44:
            return r10
        L45:
            r10 = move-exception
            goto L54
        L47:
            r10 = move-exception
            r9 = r0
            goto L6d
        L4a:
            r10 = move-exception
            r9 = r0
            goto L54
        L4d:
            r10 = move-exception
            r9 = r0
            r1 = r9
            goto L6d
        L51:
            r10 = move-exception
            r9 = r0
            r1 = r9
        L54:
            r10.printStackTrace()     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L61
            r1.close()     // Catch: java.lang.Exception -> L5d
            goto L61
        L5d:
            r10 = move-exception
            r10.printStackTrace()
        L61:
            if (r9 == 0) goto L6b
            r9.close()     // Catch: java.lang.Exception -> L67
            goto L6b
        L67:
            r9 = move-exception
            r9.printStackTrace()
        L6b:
            return r0
        L6c:
            r10 = move-exception
        L6d:
            if (r1 == 0) goto L77
            r1.close()     // Catch: java.lang.Exception -> L73
            goto L77
        L73:
            r0 = move-exception
            r0.printStackTrace()
        L77:
            if (r9 == 0) goto L81
            r9.close()     // Catch: java.lang.Exception -> L7d
            goto L81
        L7d:
            r9 = move-exception
            r9.printStackTrace()
        L81:
            goto L83
        L82:
            throw r10
        L83:
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tomatolive.library.utils.GlideUtils.decodeImageS3File(java.io.File, java.io.File):java.io.File");
    }

    public static boolean isEncryptionAvatarUrl(String str) {
        return !TextUtils.isEmpty(str) && (str.contains("_s1") || str.contains("_s3") || str.contains("mback"));
    }

    public static boolean isValidContextForGlide(Context context) {
        if (context == null) {
            return false;
        }
        if (context instanceof Activity) {
            return !((Activity) context).isFinishing();
        }
        return true;
    }

    public static boolean isValidContextForGlide(Fragment fragment) {
        return (fragment == null || fragment.getActivity() == null || fragment.getActivity().isFinishing()) ? false : true;
    }

    public static void loadImageByObservable(final Fragment fragment, final ImageView imageView, final File file, @AbstractC0242p final int i, final String str) {
        if (isValidContextForGlide(fragment)) {
            AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, File>() { // from class: com.tomatolive.library.utils.GlideUtils.12
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<File>() { // from class: com.tomatolive.library.utils.GlideUtils.11
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImage(fragment, imageView, file2.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadImgByObservable(final Context context, final ImageView imageView, final File file, @AbstractC0242p final int i, final String str) {
        if (isValidContextForGlide(context)) {
            AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, File>() { // from class: com.tomatolive.library.utils.GlideUtils.14
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<File>() { // from class: com.tomatolive.library.utils.GlideUtils.13
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImage(context, imageView, file2.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadGrayImgByObservable(final Context context, final ImageView imageView, final File file, @AbstractC0242p final int i, final String str) {
        if (isValidContextForGlide(context)) {
            AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, File>() { // from class: com.tomatolive.library.utils.GlideUtils.16
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<File>() { // from class: com.tomatolive.library.utils.GlideUtils.15
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImageByGray(context, imageView, file2.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadGifImgByObservable(final Context context, final ImageView imageView, final File file, @AbstractC0242p final int i, final String str) {
        if (isValidContextForGlide(context)) {
            AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, File>() { // from class: com.tomatolive.library.utils.GlideUtils.18
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<File>() { // from class: com.tomatolive.library.utils.GlideUtils.17
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToGifImage(context, imageView, file2.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadAvatarByObservable(final Fragment fragment, final ImageView imageView, final File file, @AbstractC0242p final int i, final String str) {
        if (isValidContextForGlide(fragment)) {
            AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, File>() { // from class: com.tomatolive.library.utils.GlideUtils.20
                public File apply(Boolean bool) throws Exception {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<File>() { // from class: com.tomatolive.library.utils.GlideUtils.19
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImageByCircle(fragment, imageView, file2.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadAvatarByObservable(final Context context, final ImageView imageView, final File file, @AbstractC0242p final int i, final String str) {
        if (isValidContextForGlide(context)) {
            AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, File>() { // from class: com.tomatolive.library.utils.GlideUtils.22
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<File>() { // from class: com.tomatolive.library.utils.GlideUtils.21
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImageByCircle(context, imageView, file2.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadAvatarByObservable(final Context context, final ImageView imageView, final File file, @AbstractC0242p final int i, final int i2, final int i3, final String str) {
        if (!isValidContextForGlide(context)) {
            imageView.setImageResource(i);
        } else {
            AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.utils.-$$Lambda$GlideUtils$sPJyI0A4xUpM34SrdI1ICexEtJc
                @Override // io.reactivex.p468c.AbstractC17774h
                public final Object apply(Object obj) {
                    File formatDecodeImage2File;
                    Boolean bool = (Boolean) obj;
                    formatDecodeImage2File = GlideUtils.formatDecodeImage2File(file, str);
                    return formatDecodeImage2File;
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<File>() { // from class: com.tomatolive.library.utils.GlideUtils.23
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImageByCircle(context, imageView, file2.getAbsolutePath(), i2, i3, C14375R.C14377drawable.fq_ic_placeholder_avatar_white);
                }
            });
        }
    }

    public static void loadRoundCornersImgByObservable(final Fragment fragment, final ImageView imageView, final File file, final int i, @AbstractC0242p final int i2, final String str) {
        if (!isValidContextForGlide(fragment)) {
            imageView.setImageResource(i2);
        } else {
            AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, File>() { // from class: com.tomatolive.library.utils.GlideUtils.25
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<File>() { // from class: com.tomatolive.library.utils.GlideUtils.24
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i2);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImageByRoundCorners(fragment, imageView, file2.getAbsolutePath(), i, i2);
                }
            });
        }
    }

    public static void loadRoundCornersImgByObservable(final Context context, final ImageView imageView, final File file, final int i, @AbstractC0242p final int i2, final String str) {
        if (!isValidContextForGlide(context)) {
            imageView.setImageResource(i2);
        } else {
            AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, File>() { // from class: com.tomatolive.library.utils.GlideUtils.27
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<File>() { // from class: com.tomatolive.library.utils.GlideUtils.26
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i2);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImageByRoundCorners(context, imageView, file2.getAbsolutePath(), i, i2);
                }
            });
        }
    }

    public static void loadImageBlurByObservable(final Context context, final ImageView imageView, final File file, @AbstractC0242p final int i, final String str) {
        if (!isValidContextForGlide(context)) {
            imageView.setImageResource(i);
        } else {
            AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, File>() { // from class: com.tomatolive.library.utils.GlideUtils.29
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<File>() { // from class: com.tomatolive.library.utils.GlideUtils.28
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                    } else {
                        Glide.with(context).asBitmap().load(file2).skipMemoryCache(false).dontAnimate().transforms(new CenterCrop(), new C19105b(25, 6)).placeholder(i).into(imageView);
                    }
                }
            });
        }
    }

    public static File formatDecodeImage2File(File file, String str) {
        String str2 = C3629aj.m59272w() + File.separator + "imgCache";
        C3706w.m58050e(str2);
        File file2 = new File(str2, formatImageName(str));
        return !file2.exists() ? decodeImage(str, file, file2) : file2;
    }

    public static String formatImageName(String str) {
        String str2 = System.currentTimeMillis() + "";
        if (!TextUtils.isEmpty(str)) {
            str2 = MD5Utils.getMd5(str);
        }
        return str2 + ".webp";
    }

    public static String formatDownUrl(String str) {
        if (C3632am.m59231h(str)) {
            return str;
        }
        return AppUtils.getImgDownloadURl() + str;
    }

    public static boolean isLocalCachePath(String str) {
        Map<String, String> map = cacheMap;
        if (map == null) {
            return false;
        }
        String str2 = map.get(formatImgUrlMD5(str));
        return !TextUtils.isEmpty(str2) && str2.contains(formatImageName(str));
    }

    public static void cacheMapPut(String str, File file) {
        cacheMap.put(formatImgUrlMD5(str), file.getAbsolutePath());
    }

    public static String cacheMapGet(String str) {
        return cacheMap.get(formatImgUrlMD5(str));
    }

    private static String formatImgUrlMD5(String str) {
        return MD5Utils.getMd5(str);
    }

    public static void loadTargetToGifImage(Context context, ImageView imageView, String str, @AbstractC0242p int i) {
        try {
            Glide.with(context).asGif().load(str).placeholder(i).centerCrop().into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImage(Context context, ImageView imageView, @AbstractC0242p int i) {
        try {
            Glide.with(context).asBitmap().load(Integer.valueOf(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImage(Context context, ImageView imageView, String str, @AbstractC0242p int i) {
        try {
            Glide.with(context).asBitmap().load(str).centerCrop().placeholder(i).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImage(Fragment fragment, ImageView imageView, String str, @AbstractC0242p int i) {
        try {
            Glide.with(fragment).asBitmap().load(str).centerCrop().placeholder(i).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loadTargetToImageByRoundCorners(Fragment fragment, final ImageView imageView, String str, int i, @AbstractC0242p final int i2) {
        try {
            Glide.with(fragment).asBitmap().load(str).transforms(new CenterCrop(), new RoundedCornersTransformation(C3697q.m58303a(i), 0)).skipMemoryCache(false).dontAnimate().placeholder(i2).listener(new RequestListener<Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.30
                public boolean onResourceReady(Bitmap bitmap, Object obj, Target<Bitmap> target, DataSource dataSource, boolean z) {
                    return false;
                }

                @Override // com.bumptech.glide.request.RequestListener
                public boolean onLoadFailed(@AbstractC0209ag GlideException glideException, Object obj, Target<Bitmap> target, boolean z) {
                    imageView.setImageResource(i2);
                    return true;
                }
            }).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loadTargetToImageByRoundCorners(Context context, final ImageView imageView, String str, int i, @AbstractC0242p final int i2) {
        try {
            Glide.with(context).asBitmap().load(str).transforms(new CenterCrop(), new RoundedCornersTransformation(C3697q.m58303a(i), 0)).skipMemoryCache(false).dontAnimate().placeholder(i2).listener(new RequestListener<Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.31
                public boolean onResourceReady(Bitmap bitmap, Object obj, Target<Bitmap> target, DataSource dataSource, boolean z) {
                    return false;
                }

                @Override // com.bumptech.glide.request.RequestListener
                public boolean onLoadFailed(@AbstractC0209ag GlideException glideException, Object obj, Target<Bitmap> target, boolean z) {
                    imageView.setImageResource(i2);
                    return true;
                }
            }).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i2);
        }
    }

    public static void loadTargetToImageByCircle(Fragment fragment, ImageView imageView, String str, @AbstractC0242p int i) {
        if (isValidContextForGlide(fragment)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
            } else {
                Glide.with(fragment).asBitmap().load(str).skipMemoryCache(false).dontAnimate().transforms(new CenterCrop(), new CircleCrop()).placeholder(i).into(imageView);
            }
        }
    }

    public static void loadTargetToImageByCircle(Context context, ImageView imageView, String str, @AbstractC0242p int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
            } else {
                Glide.with(context).asBitmap().load(str).skipMemoryCache(false).dontAnimate().transforms(new CenterCrop(), new CircleCrop()).placeholder(i).into(imageView);
            }
        }
    }

    public static void loadTargetToImageByGray(Context context, ImageView imageView, String str, @AbstractC0242p int i) {
        try {
            Glide.with(context).asBitmap().load(str).transform(new C19113g()).placeholder(i).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImageByCircle(Context context, ImageView imageView, String str, int i, int i2, @AbstractC0242p int i3) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i3);
            } else {
                Glide.with(context).asBitmap().load(str).transforms(new CenterCrop(), new GlideCircleBorderTransform(i, i2)).placeholder(i3).into(imageView);
            }
        }
    }

    public static void loadAdBannerImageForRoundView(Context context, ImageView imageView, String str, @AbstractC0242p int i) {
        if (!TextUtils.isEmpty(str)) {
            String fileExtension = FileUtils.getFileExtension(str);
            if (fileExtension.contains("gif")) {
                loadGifImage(context, imageView, str, i);
            } else if (fileExtension.contains("webp")) {
                loadWebpImage(context, imageView, str, i);
            } else {
                loadImage(context, imageView, str, i);
            }
        } else {
            imageView.setImageResource(i);
        }
    }

    public static void loadAdBannerImageForRoundView(Fragment fragment, ImageView imageView, String str, @AbstractC0242p int i) {
        if (!TextUtils.isEmpty(str)) {
            String fileExtension = FileUtils.getFileExtension(str);
            if (fileExtension.contains("gif")) {
                loadGifImage(fragment, imageView, str, i);
            } else if (fileExtension.contains("webp")) {
                loadWebpImage(fragment, imageView, str, i);
            } else {
                loadImage(fragment, imageView, str, i);
            }
        } else {
            imageView.setImageResource(i);
        }
    }

    public static C11175f getGuardSVGADynamicEntity(final Context context, final String str, String str2, String str3, String str4) {
        String str5 = TextUtils.equals(str4, "3") ? "#FFD171" : "#8AEEFF";
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(30.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(Color.parseColor(str5));
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setTextSize(30.0f);
        textPaint2.setColor(-1);
        textPaint2.setFakeBoldText(true);
        final C11175f fVar = new C11175f();
        Bitmap a = C3608aa.m59614a(ContextCompat.getDrawable(context, AppUtils.getUserGradeBgDrawableRes(str3)));
        Bitmap a2 = C3608aa.m59614a(ContextCompat.getDrawable(context, AppUtils.getUserGradeIconResource(true, NumberUtils.string2int(str3))));
        Bitmap a3 = C3608aa.m59614a(ContextCompat.getDrawable(context, TextUtils.equals(str4, "3") ? C14375R.C14377drawable.fq_ic_live_msg_year_guard : C14375R.C14377drawable.fq_ic_live_msg_mouth_guard));
        fVar.m34401a(StringUtils.formatStrLen(str2, 5), textPaint, "img_1410");
        fVar.m34401a(context.getString(C14375R.string.fq_go_to_index), textPaint2, "img_1409");
        fVar.m34401a(str3, textPaint2, "img_1088");
        fVar.m34405a(a, "img_1076");
        if (TextUtils.equals(str4, "3")) {
            fVar.m34405a(a2, "img_1607");
        } else {
            fVar.m34405a(a2, "img_1474");
        }
        fVar.m34405a(a3, "img_1077");
        if (!isValidContextForGlide(context)) {
            fVar.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), "img_68");
            return fVar;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.32
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                    super.onLoadStarted(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                    Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap);
                    if (formatAnimAvatarImg == null) {
                        C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                    } else {
                        C11175f.this.m34405a(formatAnimAvatarImg, r3);
                    }
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                    super.onLoadFailed(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return fVar;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.33
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                    onResourceReady((File) obj, (Transition<? super File>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                    super.onLoadStarted(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@AbstractC0208af final File file, @AbstractC0209ag Transition<? super File> transition) {
                    AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.33.2
                        public Bitmap apply(Boolean bool) {
                            File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(file, str);
                            if (formatDecodeImage2File == null) {
                                return null;
                            }
                            return GlideUtils.formatAnimAvatarImg(C3608aa.m59611a(formatDecodeImage2File));
                        }
                    }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.33.1
                        @Override // io.reactivex.AbstractC17742ag
                        public void onComplete() {
                        }

                        @Override // io.reactivex.AbstractC17742ag
                        public void onError(Throwable th) {
                        }

                        @Override // io.reactivex.AbstractC17742ag
                        public void onSubscribe(AbstractC17789b bVar) {
                        }

                        public void onNext(Bitmap bitmap) {
                            if (bitmap == null) {
                                C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                            } else {
                                C11175f.this.m34405a(bitmap, r3);
                            }
                        }
                    });
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                    super.onLoadFailed(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return fVar;
        }
    }

    public static C11175f getCarSVGADynamicEntity(final Context context, final String str, String str2, String str3, String str4) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(30.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setTextSize(30.0f);
        textPaint2.setColor(-1);
        textPaint2.setFakeBoldText(true);
        final C11175f fVar = new C11175f();
        Bitmap a = C3608aa.m59614a(ContextCompat.getDrawable(context, AppUtils.getUserGradeBgDrawableRes(str3)));
        Bitmap a2 = C3608aa.m59614a(ContextCompat.getDrawable(context, AppUtils.getUserGradeIconResource(true, NumberUtils.string2int(str3))));
        fVar.m34401a(context.getString(C14375R.string.fq_car_anim_enter_tips, AppUtils.formatUserNickName(str2), str4), textPaint, "img_19");
        fVar.m34401a(str3, textPaint2, "img_146");
        fVar.m34405a(a, "img_144");
        fVar.m34405a(a2, "img_159");
        if (!isValidContextForGlide(context)) {
            fVar.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), "img_21");
            return fVar;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.34
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                    super.onLoadStarted(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                    Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap);
                    if (formatAnimAvatarImg == null) {
                        C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                    } else {
                        C11175f.this.m34405a(formatAnimAvatarImg, r3);
                    }
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                    super.onLoadFailed(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return fVar;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.35
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                    onResourceReady((File) obj, (Transition<? super File>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                    super.onLoadStarted(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@AbstractC0208af final File file, @AbstractC0209ag Transition<? super File> transition) {
                    AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.35.2
                        public Bitmap apply(Boolean bool) {
                            File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(file, str);
                            if (formatDecodeImage2File == null) {
                                return null;
                            }
                            return GlideUtils.formatAnimAvatarImg(C3608aa.m59611a(formatDecodeImage2File));
                        }
                    }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.35.1
                        @Override // io.reactivex.AbstractC17742ag
                        public void onComplete() {
                        }

                        @Override // io.reactivex.AbstractC17742ag
                        public void onSubscribe(AbstractC17789b bVar) {
                        }

                        public void onNext(Bitmap bitmap) {
                            if (bitmap == null) {
                                C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                            } else {
                                C11175f.this.m34405a(bitmap, r3);
                            }
                        }

                        @Override // io.reactivex.AbstractC17742ag
                        public void onError(Throwable th) {
                            C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                        }
                    });
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                    super.onLoadFailed(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return fVar;
        }
    }

    public static C11175f getNobilitySVGADynamicEntity(final Context context, final String str, String str2, int i) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(23.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(-1);
        final C11175f fVar = new C11175f();
        fVar.m34401a(AppUtils.formatUserNickName(str2), textPaint, "name");
        if (!isValidContextForGlide(context)) {
            fVar.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), "border2");
            return fVar;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.36
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                    super.onLoadStarted(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                    Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap, 104, 104);
                    if (formatAnimAvatarImg == null) {
                        C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                    } else {
                        C11175f.this.m34405a(formatAnimAvatarImg, r3);
                    }
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                    super.onLoadFailed(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return fVar;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.37
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                    onResourceReady((File) obj, (Transition<? super File>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                    super.onLoadStarted(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@AbstractC0208af final File file, @AbstractC0209ag Transition<? super File> transition) {
                    AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.37.2
                        public Bitmap apply(Boolean bool) {
                            File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(file, str);
                            if (formatDecodeImage2File == null) {
                                return null;
                            }
                            return GlideUtils.formatAnimAvatarImg(C3608aa.m59611a(formatDecodeImage2File), 104, 104);
                        }
                    }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.37.1
                        @Override // io.reactivex.AbstractC17742ag
                        public void onComplete() {
                        }

                        @Override // io.reactivex.AbstractC17742ag
                        public void onError(Throwable th) {
                        }

                        @Override // io.reactivex.AbstractC17742ag
                        public void onSubscribe(AbstractC17789b bVar) {
                        }

                        public void onNext(Bitmap bitmap) {
                            if (bitmap == null) {
                                C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                            } else {
                                C11175f.this.m34405a(bitmap, r3);
                            }
                        }
                    });
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                    super.onLoadFailed(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return fVar;
        }
    }

    public static C11175f getFirstKillSVGADynamicEntity(final Context context, final String str, final boolean z) {
        final C11175f fVar = new C11175f();
        if (!isValidContextForGlide(context)) {
            fVar.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), "img_14");
            return fVar;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.38
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                    super.onLoadStarted(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                    Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap, Color.parseColor(z ? "#FF5252" : "#527DFF"));
                    if (formatAnimAvatarImg == null) {
                        C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                    } else {
                        C11175f.this.m34405a(formatAnimAvatarImg, r3);
                    }
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                    super.onLoadFailed(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return fVar;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.39
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                    onResourceReady((File) obj, (Transition<? super File>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                    super.onLoadStarted(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@AbstractC0208af final File file, @AbstractC0209ag Transition<? super File> transition) {
                    AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h<Boolean, Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.39.2
                        public Bitmap apply(Boolean bool) {
                            File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(file, str);
                            if (formatDecodeImage2File == null) {
                                return null;
                            }
                            return GlideUtils.formatAnimAvatarImg(C3608aa.m59611a(formatDecodeImage2File), Color.parseColor(z ? "#FF5252" : "#527DFF"));
                        }
                    }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new AbstractC17742ag<Bitmap>() { // from class: com.tomatolive.library.utils.GlideUtils.39.1
                        @Override // io.reactivex.AbstractC17742ag
                        public void onComplete() {
                        }

                        @Override // io.reactivex.AbstractC17742ag
                        public void onError(Throwable th) {
                        }

                        @Override // io.reactivex.AbstractC17742ag
                        public void onSubscribe(AbstractC17789b bVar) {
                        }

                        public void onNext(Bitmap bitmap) {
                            if (bitmap == null) {
                                C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                            } else {
                                C11175f.this.m34405a(bitmap, r3);
                            }
                        }
                    });
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                    super.onLoadFailed(drawable);
                    C11175f.this.m34405a(C3608aa.m59614a(ContextCompat.getDrawable(context, C14375R.C14377drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return fVar;
        }
    }

    public static Bitmap scaleImage(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public static Bitmap getBorderBitmap(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        float f = min;
        RectF rectF = new RectF(0.0f, 0.0f, f, f);
        float f2 = i;
        float f3 = min - i;
        RectF rectF2 = new RectF(f2, f2, f3, f3);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF2, rectF2.centerX(), rectF2.centerY(), paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (Rect) null, rectF2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
        paint.setColor(i2);
        canvas.drawRoundRect(rectF, f, f, paint);
        return createBitmap;
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Rect rect = new Rect(0, 0, min, min);
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        float f = i;
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    public static void downloadFile2Drawable(Context context, final String str, final OnGlideDownloadCallback<Drawable> onGlideDownloadCallback) {
        if (context != null) {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.tomatolive.library.utils.GlideUtils.40
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                    onResourceReady((File) obj, (Transition<? super File>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                    super.onLoadStarted(drawable);
                    OnGlideDownloadCallback onGlideDownloadCallback2 = OnGlideDownloadCallback.this;
                    if (onGlideDownloadCallback2 != null) {
                        onGlideDownloadCallback2.onLoadStarted(drawable);
                    }
                }

                public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                    GlideUtils.saveFileByLocalCache(str, file, OnGlideDownloadCallback.this);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                    super.onLoadFailed(drawable);
                    OnGlideDownloadCallback onGlideDownloadCallback2 = OnGlideDownloadCallback.this;
                    if (onGlideDownloadCallback2 != null) {
                        onGlideDownloadCallback2.onLoadFailed(drawable);
                    }
                }
            });
        }
    }

    public static Drawable getLocalCacheFile2Drawable(String str) {
        if (TextUtils.isEmpty(str) || !isLocalCachePath(str)) {
            return null;
        }
        String cacheMapGet = cacheMapGet(str);
        if (!FileUtils.isExist(cacheMapGet)) {
            return null;
        }
        return new BitmapDrawable(Utils.m59791a().getResources(), cacheMapGet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveFileByLocalCache(final String str, File file, final OnGlideDownloadCallback<Drawable> onGlideDownloadCallback) {
        AbstractC18590z.m15369a(formatDecodeImage2File(file, str)).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<File>() { // from class: com.tomatolive.library.utils.GlideUtils.41
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
            }

            public void accept(File file2) {
                if (file2 == null) {
                    OnGlideDownloadCallback onGlideDownloadCallback2 = OnGlideDownloadCallback.this;
                    if (onGlideDownloadCallback2 != null) {
                        onGlideDownloadCallback2.onLoadFailed(null);
                        return;
                    }
                    return;
                }
                GlideUtils.cacheMapPut(str, file2);
                if (OnGlideDownloadCallback.this != null) {
                    OnGlideDownloadCallback.this.onLoadSuccess(new BitmapDrawable(Utils.m59791a().getResources(), file2.getAbsolutePath()));
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
                OnGlideDownloadCallback onGlideDownloadCallback2 = OnGlideDownloadCallback.this;
                if (onGlideDownloadCallback2 != null) {
                    onGlideDownloadCallback2.onLoadFailed(null);
                }
            }
        });
    }

    public static Drawable getDrawableByGlide(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Glide.with(context).asDrawable().load(formatDownUrl(str)).submit(80, 80).get();
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        } catch (ExecutionException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Bitmap getBitmapByGlide(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Glide.with(context).asBitmap().load(formatDownUrl(str)).submit(80, 80).get();
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        } catch (ExecutionException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap formatAnimAvatarImg(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return getRoundedCornerBitmap(scaleImage(bitmap, 426, 426), 360);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap formatAnimAvatarImg(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        return getBorderBitmap(scaleImage(bitmap, 426, 426), C3697q.m58303a(12.0f), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap formatAnimAvatarImg(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        return getRoundedCornerBitmap(scaleImage(bitmap, i, i2), 360);
    }
}
