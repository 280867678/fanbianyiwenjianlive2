package com.slzhibo.library.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.PathUtils;
import com.blankj.utilcode.util.RegexUtils;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.integration.webp.decoder.WebpDrawable;
import com.bumptech.glide.integration.webp.decoder.WebpDrawableTransformation;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.jess.arms.http.OkHttpStreamFetcher;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.interfaces.OnGlideDownloadCallback;
import com.slzhibo.library.ui.view.widget.svga.SVGADynamicEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.BlurTransformation;
import com.slzhibo.library.utils.transformations.GrayscaleTransformation;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;

public class GlideUtils {
    private static final int BLUR_RADIUS = 25;
    private static final int BLUR_SAMPLING = 6;
    private static Map<String, String> cacheMap = new HashMap();

    private GlideUtils() {
    }

    public static void loadAvatar(Context context, ImageView imageView, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(formatDrawableByResId(context, i)).apply(getCircleImageOptions()).into(imageView);
        }
    }

    public static void loadAvatar(Fragment fragment, ImageView imageView, String str) {
        loadAvatar(fragment, imageView, str, R.drawable.fq_ic_placeholder_avatar);
    }

    public static void loadAvatar(Context context, ImageView imageView, String str) {
        loadAvatar(context, imageView, str, R.drawable.fq_ic_placeholder_avatar);
    }

    public static void loadAvatar(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        loadAvatar(fragment.getContext(), imageView, str, i);
    }

    public static void loadAvatar(final android.content.Context r2, final android.widget.ImageView r3, java.lang.String r4, @androidx.annotation.DrawableRes final int r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = isValidContextForGlide(r2);
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = android.text.TextUtils.isEmpty(r4);
        if (r0 == 0) goto L_0x0011;
    L_0x000d:
        r3.setImageResource(r5);
        return;
    L_0x0011:
        r3.setImageResource(r5);
        r4 = formatDownUrl(r4);
        r0 = isEncryptionAvatarUrl(r4);
        if (r0 != 0) goto L_0x0022;
    L_0x001e:
        loadTargetToImageByCircle(r2, r3, r4, r5);
        return;
    L_0x0022:
        r0 = isLocalCachePath(r4);
        if (r0 == 0) goto L_0x0030;
    L_0x0028:
        r4 = cacheMapGet(r4);
        loadTargetToImageByCircle(r2, r3, r4, r5);
        return;
    L_0x0030:
        r0 = com.bumptech.glide.Glide.with(r2);	 Catch:{ Exception -> 0x0049, OutOfMemoryError -> 0x0045 }
        r0 = r0.asFile();	 Catch:{ Exception -> 0x0049, OutOfMemoryError -> 0x0045 }
        r0 = r0.load(r4);	 Catch:{ Exception -> 0x0049, OutOfMemoryError -> 0x0045 }
        r1 = new com.slzhibo.library.utils.GlideUtils$1;	 Catch:{ Exception -> 0x0049, OutOfMemoryError -> 0x0045 }
        r1.<init>(r3, r5, r2, r4);	 Catch:{ Exception -> 0x0049, OutOfMemoryError -> 0x0045 }
        r0.into(r1);	 Catch:{ Exception -> 0x0049, OutOfMemoryError -> 0x0045 }
        goto L_0x004c;
    L_0x0045:
        r3.setImageResource(r5);
        goto L_0x004c;
    L_0x0049:
        r3.setImageResource(r5);
    L_0x004c:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.loadAvatar(android.content.Context, android.widget.ImageView, java.lang.String, int):void");
    }

    public static void loadAvatar(android.content.Context r8, android.widget.ImageView r9, java.lang.String r10, int r11, int r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = isValidContextForGlide(r8);
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = android.text.TextUtils.isEmpty(r10);
        if (r0 == 0) goto L_0x0013;
    L_0x000d:
        r0 = com.slzhibo.library.R.drawable.fq_ic_placeholder_avatar_white;
        r9.setImageResource(r0);
        return;
    L_0x0013:
        r5 = formatDownUrl(r10);
        r0 = isEncryptionAvatarUrl(r5);
        if (r0 != 0) goto L_0x0029;
    L_0x001d:
        r6 = com.slzhibo.library.R.drawable.fq_ic_placeholder_avatar_white;
        r0 = r8;
        r1 = r9;
        r2 = r5;
        r3 = r11;
        r4 = r12;
        r5 = r6;
        loadTargetToImageByCircle(r0, r1, r2, r3, r4, r5);
        return;
    L_0x0029:
        r0 = isLocalCachePath(r5);
        if (r0 == 0) goto L_0x003d;
    L_0x002f:
        r2 = cacheMapGet(r5);
        r5 = com.slzhibo.library.R.drawable.fq_ic_placeholder_avatar_white;
        r0 = r8;
        r1 = r9;
        r3 = r11;
        r4 = r12;
        loadTargetToImageByCircle(r0, r1, r2, r3, r4, r5);
        return;
    L_0x003d:
        r0 = com.bumptech.glide.Glide.with(r8);	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0057 }
        r0 = r0.asFile();	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0057 }
        r6 = r0.load(r5);	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0057 }
        r7 = new com.slzhibo.library.utils.GlideUtils$2;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0057 }
        r0 = r7;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0057 }
        r1 = r9;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0057 }
        r2 = r8;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0057 }
        r3 = r11;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0057 }
        r4 = r12;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0057 }
        r0.<init>(r1, r2, r3, r4, r5);	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0057 }
        r6.into(r7);	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0057 }
        goto L_0x0062;
    L_0x0057:
        r0 = com.slzhibo.library.R.drawable.fq_ic_placeholder_avatar_white;
        r9.setImageResource(r0);
        goto L_0x0062;
    L_0x005d:
        r0 = com.slzhibo.library.R.drawable.fq_ic_placeholder_avatar_white;
        r9.setImageResource(r0);
    L_0x0062:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.loadAvatar(android.content.Context, android.widget.ImageView, java.lang.String, int, int):void");
    }

    public static void loadLivingGif(Context context, ImageView imageView) {
        if (isValidContextForGlide(context)) {
            ((RequestBuilder) Glide.with(context).asGif().load(formatDrawableByResId(context, R.drawable.fq_ic_living_icon_circle_gif_2)).placeholder(R.drawable.fq_ic_living_icon_circle)).into(imageView);
        }
    }

    public static void loadGifForRes(Context context, ImageView imageView, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asGif().load(formatDrawableByResId(context, i)).into(imageView);
        }
    }

    public static void loadLocalImage(Context context, ImageView imageView, Object obj, int i, @DrawableRes int i2) {
        Glide.with(context).load(obj).apply((RequestOptions) ((RequestOptions) ((RequestOptions) ((RequestOptions) getBaseRequestOptions().format(DecodeFormat.PREFER_RGB_565)).override(imageView.getWidth())).transform(new Transformation[]{new CenterCrop(), new RoundedCornersTransformation(ConvertUtils.dp2px((float) i), 0)})).placeholder(i2)).into(imageView);
    }

    public static void loadLocalImage(Context context, ImageView imageView, Object obj) {
        Glide.with(context).load(obj).apply((RequestOptions) ((RequestOptions) ((RequestOptions) getBaseRequestOptions().format(DecodeFormat.PREFER_RGB_565)).override(imageView.getWidth())).transform(new CenterCrop())).into(imageView);
    }

    public static void loadImage(Context context, ImageView imageView, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            ((RequestBuilder) Glide.with(context).load(formatDrawableByResId(context, i)).centerCrop()).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        loadImage(context, imageView, str, i, false);
    }

    public static void loadImage(final androidx.fragment.app.Fragment r2, final android.widget.ImageView r3, java.lang.String r4, @androidx.annotation.DrawableRes final int r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = isValidContextForGlide(r2);
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = android.text.TextUtils.isEmpty(r4);
        if (r0 == 0) goto L_0x0011;
    L_0x000d:
        r3.setImageResource(r5);
        return;
    L_0x0011:
        r4 = formatDownUrl(r4);
        r0 = isEncryptionAvatarUrl(r4);
        if (r0 != 0) goto L_0x001f;
    L_0x001b:
        loadTargetToImage(r2, r3, r4, r5);
        return;
    L_0x001f:
        r0 = isLocalCachePath(r4);
        if (r0 == 0) goto L_0x002d;
    L_0x0025:
        r4 = cacheMapGet(r4);
        loadTargetToImage(r2, r3, r4, r5);
        return;
    L_0x002d:
        r0 = com.bumptech.glide.Glide.with(r2);	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r0 = r0.asFile();	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r0 = r0.load(r4);	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r1 = new com.slzhibo.library.utils.GlideUtils$3;	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r1.<init>(r3, r5, r2, r4);	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r0.into(r1);	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        goto L_0x0049;
    L_0x0042:
        r3.setImageResource(r5);
        goto L_0x0049;
    L_0x0046:
        r3.setImageResource(r5);
    L_0x0049:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.loadImage(androidx.fragment.app.Fragment, android.widget.ImageView, java.lang.String, int):void");
    }

    public static void loadImage(android.content.Context r7, android.widget.ImageView r8, java.lang.String r9, @androidx.annotation.DrawableRes int r10, boolean r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = isValidContextForGlide(r7);
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = android.text.TextUtils.isEmpty(r9);
        if (r0 == 0) goto L_0x0011;
    L_0x000d:
        r8.setImageResource(r10);
        return;
    L_0x0011:
        r5 = formatDownUrl(r9);
        if (r11 != 0) goto L_0x0021;
    L_0x0017:
        r9 = isEncryptionAvatarUrl(r5);
        if (r9 != 0) goto L_0x0021;
    L_0x001d:
        loadTargetToImage(r7, r8, r5, r10);
        return;
    L_0x0021:
        r9 = isLocalCachePath(r5);
        if (r9 == 0) goto L_0x002f;
    L_0x0027:
        r9 = cacheMapGet(r5);
        loadTargetToImage(r7, r8, r9, r10);
        return;
    L_0x002f:
        r9 = com.bumptech.glide.Glide.with(r7);	 Catch:{ Exception -> 0x004d, OutOfMemoryError -> 0x0049 }
        r9 = r9.asFile();	 Catch:{ Exception -> 0x004d, OutOfMemoryError -> 0x0049 }
        r9 = r9.load(r5);	 Catch:{ Exception -> 0x004d, OutOfMemoryError -> 0x0049 }
        r0 = new com.slzhibo.library.utils.GlideUtils$4;	 Catch:{ Exception -> 0x004d, OutOfMemoryError -> 0x0049 }
        r1 = r0;	 Catch:{ Exception -> 0x004d, OutOfMemoryError -> 0x0049 }
        r2 = r8;	 Catch:{ Exception -> 0x004d, OutOfMemoryError -> 0x0049 }
        r3 = r10;	 Catch:{ Exception -> 0x004d, OutOfMemoryError -> 0x0049 }
        r4 = r7;	 Catch:{ Exception -> 0x004d, OutOfMemoryError -> 0x0049 }
        r6 = r11;	 Catch:{ Exception -> 0x004d, OutOfMemoryError -> 0x0049 }
        r1.<init>(r2, r3, r4, r5, r6);	 Catch:{ Exception -> 0x004d, OutOfMemoryError -> 0x0049 }
        r9.into(r0);	 Catch:{ Exception -> 0x004d, OutOfMemoryError -> 0x0049 }
        goto L_0x0050;
    L_0x0049:
        r8.setImageResource(r10);
        goto L_0x0050;
    L_0x004d:
        r8.setImageResource(r10);
    L_0x0050:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.loadImage(android.content.Context, android.widget.ImageView, java.lang.String, int, boolean):void");
    }

    public static void loadImageByGray(final android.content.Context r2, final android.widget.ImageView r3, java.lang.String r4, @androidx.annotation.DrawableRes final int r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = isValidContextForGlide(r2);
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = android.text.TextUtils.isEmpty(r4);
        if (r0 == 0) goto L_0x0011;
    L_0x000d:
        r3.setImageResource(r5);
        return;
    L_0x0011:
        r4 = formatDownUrl(r4);
        r0 = isEncryptionAvatarUrl(r4);
        if (r0 != 0) goto L_0x001f;
    L_0x001b:
        loadTargetToImageByGray(r2, r3, r4, r5);
        return;
    L_0x001f:
        r0 = isLocalCachePath(r4);
        if (r0 == 0) goto L_0x002d;
    L_0x0025:
        r4 = cacheMapGet(r4);
        loadTargetToImageByGray(r2, r3, r4, r5);
        return;
    L_0x002d:
        r0 = com.bumptech.glide.Glide.with(r2);	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r0 = r0.asFile();	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r0 = r0.load(r4);	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r1 = new com.slzhibo.library.utils.GlideUtils$5;	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r1.<init>(r3, r5, r2, r4);	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r0.into(r1);	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        goto L_0x0049;
    L_0x0042:
        r3.setImageResource(r5);
        goto L_0x0049;
    L_0x0046:
        r3.setImageResource(r5);
    L_0x0049:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.loadImageByGray(android.content.Context, android.widget.ImageView, java.lang.String, int):void");
    }

    public static void loadImageNormal(Context context, ImageView imageView, String str) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply(getBaseRequestOptions()).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply(getLoadImageOptions()).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str, int i, int i2) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply(getLoadImageOptions(i, i2)).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, Uri uri, Drawable drawable, int i, int i2) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(uri).apply(getLoadImageOptions(i, i2, drawable)).into(imageView);
        }
    }

    public static void loadImageBlur(Context context, ImageView imageView, String str, @DrawableRes int i) {
        loadImageBlur(context, imageView, str, i, 25, 6);
    }

    public static void loadImageBlur(android.content.Context r11, android.widget.ImageView r12, java.lang.String r13, @androidx.annotation.DrawableRes int r14, int r15, int r16) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = r12;
        r8 = r14;
        r0 = isValidContextForGlide(r11);
        if (r0 != 0) goto L_0x0009;
    L_0x0008:
        return;
    L_0x0009:
        r0 = android.text.TextUtils.isEmpty(r13);
        if (r0 == 0) goto L_0x0013;
    L_0x000f:
        r12.setImageResource(r14);
        return;
    L_0x0013:
        r4 = formatDownUrl(r13);
        r0 = isEncryptionAvatarUrl(r4);
        if (r0 != 0) goto L_0x0028;
    L_0x001d:
        r0 = r11;
        r1 = r12;
        r2 = r4;
        r3 = r14;
        r4 = r15;
        r5 = r16;
        loadTargetToImageByBlur(r0, r1, r2, r3, r4, r5);
        return;
    L_0x0028:
        r0 = isLocalCachePath(r4);
        if (r0 == 0) goto L_0x003c;
    L_0x002e:
        r2 = cacheMapGet(r4);
        r0 = r11;
        r1 = r12;
        r3 = r14;
        r4 = r15;
        r5 = r16;
        loadTargetToImageByBlur(r0, r1, r2, r3, r4, r5);
        return;
    L_0x003c:
        r0 = com.bumptech.glide.Glide.with(r11);	 Catch:{ Exception -> 0x005c, OutOfMemoryError -> 0x0058 }
        r0 = r0.asFile();	 Catch:{ Exception -> 0x005c, OutOfMemoryError -> 0x0058 }
        r9 = r0.load(r4);	 Catch:{ Exception -> 0x005c, OutOfMemoryError -> 0x0058 }
        r10 = new com.slzhibo.library.utils.GlideUtils$6;	 Catch:{ Exception -> 0x005c, OutOfMemoryError -> 0x0058 }
        r0 = r10;	 Catch:{ Exception -> 0x005c, OutOfMemoryError -> 0x0058 }
        r1 = r12;	 Catch:{ Exception -> 0x005c, OutOfMemoryError -> 0x0058 }
        r2 = r14;	 Catch:{ Exception -> 0x005c, OutOfMemoryError -> 0x0058 }
        r3 = r11;	 Catch:{ Exception -> 0x005c, OutOfMemoryError -> 0x0058 }
        r5 = r15;	 Catch:{ Exception -> 0x005c, OutOfMemoryError -> 0x0058 }
        r6 = r16;	 Catch:{ Exception -> 0x005c, OutOfMemoryError -> 0x0058 }
        r0.<init>(r1, r2, r3, r4, r5, r6);	 Catch:{ Exception -> 0x005c, OutOfMemoryError -> 0x0058 }
        r9.into(r10);	 Catch:{ Exception -> 0x005c, OutOfMemoryError -> 0x0058 }
        goto L_0x005f;
    L_0x0058:
        r12.setImageResource(r14);
        goto L_0x005f;
    L_0x005c:
        r12.setImageResource(r14);
    L_0x005f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.loadImageBlur(android.content.Context, android.widget.ImageView, java.lang.String, int, int, int):void");
    }

    public static void loadImageBlur(Context context, ImageView imageView, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(formatDrawableByResId(context, i)).apply(getLoadImageBlurOptions()).into(imageView);
        }
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, String str, int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply(getLoadImageRoundedCornersOptions(CornerType.ALL, i)).into(imageView);
        }
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, File file, int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(file).apply(getLoadImageRoundedCornersOptions(CornerType.ALL, i)).into(imageView);
        }
    }

    public static void loadRoundCornersImage(Fragment fragment, ImageView imageView, String str, int i, @DrawableRes int i2) {
        loadRoundCornersImage(fragment.getContext(), imageView, str, i, i2);
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, String str, int i, @DrawableRes int i2) {
        loadRoundCornersImage(context, imageView, str, i, i2, CornerType.ALL, false);
    }

    public static void loadRoundCornersImage(android.content.Context r9, android.widget.ImageView r10, java.lang.String r11, int r12, @androidx.annotation.DrawableRes int r13, com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType r14, boolean r15) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = isValidContextForGlide(r9);
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = android.text.TextUtils.isEmpty(r11);
        if (r0 == 0) goto L_0x0011;
    L_0x000d:
        r10.setImageResource(r13);
        return;
    L_0x0011:
        r10.setImageResource(r13);
        r6 = formatDownUrl(r11);
        if (r15 != 0) goto L_0x002a;
    L_0x001a:
        r11 = isEncryptionAvatarUrl(r6);
        if (r11 != 0) goto L_0x002a;
    L_0x0020:
        r1 = r9;
        r2 = r10;
        r3 = r6;
        r4 = r12;
        r5 = r13;
        r6 = r14;
        loadTargetToImageByRoundCorners(r1, r2, r3, r4, r5, r6);
        return;
    L_0x002a:
        r11 = isLocalCachePath(r6);
        if (r11 == 0) goto L_0x003d;
    L_0x0030:
        r2 = cacheMapGet(r6);
        r0 = r9;
        r1 = r10;
        r3 = r12;
        r4 = r13;
        r5 = r14;
        loadTargetToImageByRoundCorners(r0, r1, r2, r3, r4, r5);
        return;
    L_0x003d:
        r11 = com.bumptech.glide.Glide.with(r9);	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        r11 = r11.asFile();	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        r11 = r11.load(r6);	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        r0 = new com.slzhibo.library.utils.GlideUtils$7;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        r1 = r0;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        r2 = r10;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        r3 = r13;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        r4 = r9;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        r5 = r12;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        r7 = r14;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        r8 = r15;	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        r1.<init>(r2, r3, r4, r5, r6, r7, r8);	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        r11.into(r0);	 Catch:{ Exception -> 0x005d, OutOfMemoryError -> 0x0059 }
        goto L_0x0060;
    L_0x0059:
        r10.setImageResource(r13);
        goto L_0x0060;
    L_0x005d:
        r10.setImageResource(r13);
    L_0x0060:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.loadRoundCornersImage(android.content.Context, android.widget.ImageView, java.lang.String, int, int, com.slzhibo.library.utils.transformations.RoundedCornersTransformation$CornerType, boolean):void");
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, @DrawableRes int i, int i2, CornerType cornerType) {
        Glide.with(context).asBitmap().load(formatDrawableByResId(context, i)).apply(getLoadImageRoundedCornersOptions(cornerType, i2)).into(imageView);
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, @DrawableRes int i, int i2, int i3, int i4, CornerType cornerType) {
        Glide.with(context).asBitmap().load(formatDrawableByResId(context, i)).apply(getLoadImageRoundedCornersOptions(cornerType, i2)).into(imageView);
    }

    public static void loadGifImage(final android.content.Context r2, final android.widget.ImageView r3, java.lang.String r4, @androidx.annotation.DrawableRes final int r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = isValidContextForGlide(r2);
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = android.text.TextUtils.isEmpty(r4);
        if (r0 == 0) goto L_0x0011;
    L_0x000d:
        r3.setImageResource(r5);
        return;
    L_0x0011:
        r4 = formatDownUrl(r4);
        r0 = isEncryptionAvatarUrl(r4);
        if (r0 != 0) goto L_0x001f;
    L_0x001b:
        loadTargetToGifImage(r2, r3, r4, r5);
        return;
    L_0x001f:
        r0 = isLocalCachePath(r4);
        if (r0 == 0) goto L_0x002d;
    L_0x0025:
        r4 = cacheMapGet(r4);
        loadTargetToGifImage(r2, r3, r4, r5);
        return;
    L_0x002d:
        r0 = com.bumptech.glide.Glide.with(r2);	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r0 = r0.asFile();	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r0 = r0.load(r4);	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r1 = new com.slzhibo.library.utils.GlideUtils$8;	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r1.<init>(r3, r5, r2, r4);	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        r0.into(r1);	 Catch:{ Exception -> 0x0046, OutOfMemoryError -> 0x0042 }
        goto L_0x0049;
    L_0x0042:
        r3.setImageResource(r5);
        goto L_0x0049;
    L_0x0046:
        r3.setImageResource(r5);
    L_0x0049:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.loadGifImage(android.content.Context, android.widget.ImageView, java.lang.String, int):void");
    }

    public static void loadGifImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        loadGifImage(fragment.getContext(), imageView, str, i);
    }

    public static void loadWebpImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (!isValidContextForGlide(context)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(i);
            return;
        }
        Glide.with(context).load(formatDownUrl(str)).apply(geLoadWebpImageOptions(i)).into(imageView);
    }

    public static void loadWebpImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        if (!isValidContextForGlide(fragment)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(i);
            return;
        }
        Glide.with(fragment).load(formatDownUrl(str)).apply(geLoadWebpImageOptions(i)).into(imageView);
    }

    public static File decodeImage(String str, File file, File file2) {
        if (str.contains("_s1")) {
            return decodeImageS1File(file, file2);
        }
        if (!str.contains("_s3")) {
            if (str.contains(OkHttpStreamFetcher.IS_NEED_ENCODE) == null) {
                return decodeImageFile(file, file2);
            }
        }
        return decodeImageS3File(file, file2);
    }

    public static File decodeImageFile(File file, File file2) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                file = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[5000];
                    while (fileInputStream.read(bArr) != -1) {
                        file.write(bArr);
                    }
                    file.flush();
                    try {
                        fileInputStream.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    try {
                        file.close();
                    } catch (File file3) {
                        file3.printStackTrace();
                    }
                    return file2;
                } catch (Exception e2) {
                    file2 = e2;
                    try {
                        file2.printStackTrace();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (File file22) {
                                file22.printStackTrace();
                            }
                        }
                        if (file3 != null) {
                            try {
                                file3.close();
                            } catch (File file32) {
                                file32.printStackTrace();
                            }
                        }
                        return null;
                    } catch (Throwable th) {
                        file22 = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        if (file32 != null) {
                            try {
                                file32.close();
                            } catch (File file322) {
                                file322.printStackTrace();
                            }
                        }
                        throw file22;
                    }
                }
            } catch (Exception e4) {
                file22 = e4;
                file322 = null;
                file22.printStackTrace();
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (file322 != null) {
                    file322.close();
                }
                return null;
            } catch (Throwable th2) {
                file22 = th2;
                file322 = null;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (file322 != null) {
                    file322.close();
                }
                throw file22;
            }
        } catch (Exception e5) {
            file22 = e5;
            file322 = null;
            fileInputStream = file322;
            file22.printStackTrace();
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            if (file322 != null) {
                file322.close();
            }
            return null;
        } catch (Throwable th3) {
            file22 = th3;
            file322 = null;
            fileInputStream = file322;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            if (file322 != null) {
                file322.close();
            }
            throw file22;
        }
    }

    public static File decodeImageS1File(File file, File file2) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                file = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[5000];
                    while (fileInputStream.read(bArr) != -1) {
                        byte b = bArr[0];
                        bArr[0] = bArr[1];
                        bArr[1] = b;
                        file.write(bArr);
                    }
                    file.flush();
                    try {
                        fileInputStream.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    try {
                        file.close();
                    } catch (File file3) {
                        file3.printStackTrace();
                    }
                    return file2;
                } catch (Exception e2) {
                    file2 = e2;
                    try {
                        file2.printStackTrace();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (File file22) {
                                file22.printStackTrace();
                            }
                        }
                        if (file3 != null) {
                            try {
                                file3.close();
                            } catch (File file32) {
                                file32.printStackTrace();
                            }
                        }
                        return null;
                    } catch (Throwable th) {
                        file22 = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        if (file32 != null) {
                            try {
                                file32.close();
                            } catch (File file322) {
                                file322.printStackTrace();
                            }
                        }
                        throw file22;
                    }
                }
            } catch (Exception e4) {
                file22 = e4;
                file322 = null;
                file22.printStackTrace();
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (file322 != null) {
                    file322.close();
                }
                return null;
            } catch (Throwable th2) {
                file22 = th2;
                file322 = null;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (file322 != null) {
                    file322.close();
                }
                throw file22;
            }
        } catch (Exception e5) {
            file22 = e5;
            file322 = null;
            fileInputStream = file322;
            file22.printStackTrace();
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            if (file322 != null) {
                file322.close();
            }
            return null;
        } catch (Throwable th3) {
            file22 = th3;
            file322 = null;
            fileInputStream = file322;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            if (file322 != null) {
                file322.close();
            }
            throw file22;
        }
    }

    public static File decodeImageS3File(File file, File file2) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                file = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1];
                    int i = -1;
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        int i2 = 0;
                        if (i == -1) {
                            i = bArr[0];
                            bArr = new byte[4096];
                        } else {
                            byte[] bArr2 = new byte[read];
                            while (i2 < read) {
                                bArr2[i2] = (byte) (bArr[i2] ^ i);
                                i2++;
                            }
                            file.write(bArr2);
                        }
                    }
                    file.flush();
                    try {
                        fileInputStream.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    try {
                        file.close();
                    } catch (File file3) {
                        file3.printStackTrace();
                    }
                    return file2;
                } catch (Exception e2) {
                    file2 = e2;
                    try {
                        file2.printStackTrace();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (File file22) {
                                file22.printStackTrace();
                            }
                        }
                        if (file3 != null) {
                            try {
                                file3.close();
                            } catch (File file32) {
                                file32.printStackTrace();
                            }
                        }
                        return null;
                    } catch (Throwable th) {
                        file22 = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        if (file32 != null) {
                            try {
                                file32.close();
                            } catch (File file322) {
                                file322.printStackTrace();
                            }
                        }
                        throw file22;
                    }
                }
            } catch (Exception e4) {
                file22 = e4;
                file322 = null;
                file22.printStackTrace();
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (file322 != null) {
                    file322.close();
                }
                return null;
            } catch (Throwable th2) {
                file22 = th2;
                file322 = null;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (file322 != null) {
                    file322.close();
                }
                throw file22;
            }
        } catch (Exception e5) {
            file22 = e5;
            file322 = null;
            fileInputStream = file322;
            file22.printStackTrace();
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            if (file322 != null) {
                file322.close();
            }
            return null;
        } catch (Throwable th3) {
            file22 = th3;
            file322 = null;
            fileInputStream = file322;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            if (file322 != null) {
                file322.close();
            }
            throw file22;
        }
    }

    public static File decodeVideoFile(File file, File file2) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                file = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[fileInputStream.available()];
                    int i = -1;
                    while (true) {
                        int read = fileInputStream.read(bArr, 0, bArr.length);
                        if (read == -1) {
                            break;
                        } else if (i == -1) {
                            read = 1;
                            i = bArr.length - 1;
                            r7 = new byte[i];
                            byte b = bArr[0];
                            while (read < i) {
                                r7[read - 1] = (byte) (bArr[read] ^ b);
                                read++;
                            }
                            file.write(r7, 0, i);
                            i = b;
                        } else {
                            r7 = new byte[bArr.length];
                            for (int i2 = 0; i2 < bArr.length; i2++) {
                                r7[i2] = (byte) (bArr[i2] ^ i);
                            }
                            file.write(r7, 0, read);
                        }
                    }
                    file.flush();
                    try {
                        fileInputStream.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    try {
                        file.close();
                    } catch (File file3) {
                        file3.printStackTrace();
                    }
                    return file2;
                } catch (Exception e2) {
                    file2 = e2;
                    try {
                        file2.printStackTrace();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (File file22) {
                                file22.printStackTrace();
                            }
                        }
                        if (file3 != null) {
                            try {
                                file3.close();
                            } catch (File file32) {
                                file32.printStackTrace();
                            }
                        }
                        return null;
                    } catch (Throwable th) {
                        file22 = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        if (file32 != null) {
                            try {
                                file32.close();
                            } catch (File file322) {
                                file322.printStackTrace();
                            }
                        }
                        throw file22;
                    }
                }
            } catch (Exception e4) {
                file22 = e4;
                file322 = null;
                file22.printStackTrace();
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (file322 != null) {
                    file322.close();
                }
                return null;
            } catch (Throwable th2) {
                file22 = th2;
                file322 = null;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (file322 != null) {
                    file322.close();
                }
                throw file22;
            }
        } catch (Exception e5) {
            file22 = e5;
            file322 = null;
            fileInputStream = file322;
            file22.printStackTrace();
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            if (file322 != null) {
                file322.close();
            }
            return null;
        } catch (Throwable th3) {
            file22 = th3;
            file322 = null;
            fileInputStream = file322;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            if (file322 != null) {
                file322.close();
            }
            throw file22;
        }
    }

    public static boolean isEncryptionAvatarUrl(String str) {
        CharSequence charSequence = "_s3";
        boolean z = true;
        CharSequence charSequence2 = "_s1";
        if (TextUtils.equals(UserInfoManager.getInstance().getAppId(), "7")) {
            if (!TextUtils.isEmpty(str)) {
                if (!str.contains(charSequence2)) {
                    if (str.contains(charSequence) != null) {
                    }
                }
                return z;
            }
            z = false;
            return z;
        }
        if (!TextUtils.isEmpty(str)) {
            if (!(str.contains(charSequence2) || str.contains(charSequence))) {
                if (str.contains(OkHttpStreamFetcher.IS_NEED_ENCODE) != null) {
                }
            }
            return z;
        }
        z = false;
        return z;
    }

    public static boolean isValidContextForGlide(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return ((Activity) context).isFinishing() ^ 1;
        }
        return true;
    }

    public static boolean isValidContextForGlide(Fragment fragment) {
        return (fragment == null || fragment.getActivity() == null || fragment.getActivity().isFinishing() != null) ? null : true;
    }

    public static void loadImageByObservable(final Fragment fragment, final ImageView imageView, final File file, @DrawableRes final int i, final String str) {
        if (isValidContextForGlide(fragment)) {
            Observable.just(Boolean.valueOf(true)).map(new Function<Boolean, File>() {
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() {
                public void onComplete() {
                }

                public void onError(Throwable th) {
                }

                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file) {
                    if (file == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file);
                    GlideUtils.loadTargetToImage(fragment, imageView, file.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadImgByObservable(Context context, ImageView imageView, File file, @DrawableRes int i, String str) {
        loadImgByObservable(context, imageView, file, i, str, false);
    }

    public static void loadImgByObservable(final Context context, final ImageView imageView, final File file, @DrawableRes final int i, final String str, final boolean z) {
        if (isValidContextForGlide(context)) {
            Observable.just(Boolean.valueOf(true)).map(new Function<Boolean, File>() {
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str, z);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() {
                public void onComplete() {
                }

                public void onError(Throwable th) {
                }

                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file) {
                    if (file == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file);
                    GlideUtils.loadTargetToImage(context, imageView, file.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadGrayImgByObservable(final Context context, final ImageView imageView, final File file, @DrawableRes final int i, final String str) {
        if (isValidContextForGlide(context)) {
            Observable.just(Boolean.valueOf(true)).map(new Function<Boolean, File>() {
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() {
                public void onComplete() {
                }

                public void onError(Throwable th) {
                }

                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file) {
                    if (file == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file);
                    GlideUtils.loadTargetToImageByGray(context, imageView, file.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadGifImgByObservable(final Context context, final ImageView imageView, final File file, @DrawableRes final int i, final String str) {
        if (isValidContextForGlide(context)) {
            Observable.just(Boolean.valueOf(true)).map(new Function<Boolean, File>() {
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() {
                public void onComplete() {
                }

                public void onError(Throwable th) {
                }

                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file) {
                    if (file == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file);
                    GlideUtils.loadTargetToGifImage(context, imageView, file.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadAvatarByObservable(final Context context, final ImageView imageView, final File file, @DrawableRes final int i, final String str) {
        if (isValidContextForGlide(context)) {
            Observable.just(Boolean.valueOf(true)).map(new Function<Boolean, File>() {
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() {
                public void onComplete() {
                }

                public void onError(Throwable th) {
                }

                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file) {
                    if (file == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file);
                    GlideUtils.loadTargetToImageByCircle(context, imageView, file.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadAvatarByObservable(Context context, ImageView imageView, File file, @DrawableRes int i, int i2, int i3, String str) {
        if (isValidContextForGlide(context)) {
            final ImageView imageView2 = imageView;
            final int i4 = i;
            final String str2 = str;
            final Context context2 = context;
            final int i5 = i2;
            final int i6 = i3;
            Observable.just(Boolean.valueOf(true)).map(new -$$Lambda$GlideUtils$0DaIp3fKEATGS26VyjPk9xKCf7Q(file, str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() {
                public void onComplete() {
                }

                public void onError(Throwable th) {
                }

                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file) {
                    if (file == null) {
                        imageView2.setImageResource(i4);
                        return;
                    }
                    GlideUtils.cacheMapPut(str2, file);
                    GlideUtils.loadTargetToImageByCircle(context2, imageView2, file.getAbsolutePath(), i5, i6, R.drawable.fq_ic_placeholder_avatar_white);
                }
            });
            return;
        }
        imageView.setImageResource(i);
    }

    public static void loadRoundCornersImgByObservable(Context context, ImageView imageView, File file, int i, @DrawableRes int i2, String str) {
        loadRoundCornersImgByObservable(context, imageView, file, i, i2, str, CornerType.ALL, false);
    }

    public static void loadRoundCornersImgByObservable(Context context, ImageView imageView, final File file, int i, @DrawableRes int i2, final String str, CornerType cornerType, final boolean z) {
        if (isValidContextForGlide(context)) {
            final ImageView imageView2 = imageView;
            final int i3 = i2;
            final String str2 = str;
            final Context context2 = context;
            final int i4 = i;
            final CornerType cornerType2 = cornerType;
            Observable.just(Boolean.valueOf(true)).map(new Function<Boolean, File>() {
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str, z);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() {
                public void onComplete() {
                }

                public void onError(Throwable th) {
                }

                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file) {
                    if (file == null) {
                        imageView2.setImageResource(i3);
                        return;
                    }
                    GlideUtils.cacheMapPut(str2, file);
                    GlideUtils.loadTargetToImageByRoundCorners(context2, imageView2, file.getAbsolutePath(), i4, i3, cornerType2);
                }
            });
            return;
        }
        imageView.setImageResource(i2);
    }

    public static void loadImageBlurByObservable(Context context, ImageView imageView, File file, @DrawableRes int i, String str) {
        loadImageBlurByObservable(context, imageView, file, i, str, 25, 6);
    }

    public static void loadImageBlurByObservable(Context context, ImageView imageView, final File file, @DrawableRes int i, final String str, int i2, int i3) {
        if (isValidContextForGlide(context)) {
            final ImageView imageView2 = imageView;
            final int i4 = i;
            final String str2 = str;
            final Context context2 = context;
            final int i5 = i2;
            final int i6 = i3;
            Observable.just(Boolean.valueOf(true)).map(new Function<Boolean, File>() {
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() {
                public void onComplete() {
                }

                public void onError(Throwable th) {
                }

                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file) {
                    if (file == null) {
                        imageView2.setImageResource(i4);
                        return;
                    }
                    GlideUtils.cacheMapPut(str2, file);
                    GlideUtils.loadTargetToImageByBlur(context2, imageView2, file.getAbsolutePath(), i4, i5, i6);
                }
            });
            return;
        }
        imageView.setImageResource(i);
    }

    public static File formatDecodeImage2File(File file, String str) {
        return formatDecodeImage2File(file, str, false);
    }

    public static File formatDecodeImage2File(File file, String str, boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PathUtils.getExternalAppCachePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("imgCache");
        String stringBuilder2 = stringBuilder.toString();
        FileUtils.createOrExistsDir(stringBuilder2);
        File file2 = new File(stringBuilder2, formatImageName(str));
        if (file2.exists()) {
            return file2;
        }
        if (z) {
            return decodeVideoFile(file, file2);
        }
        return decodeImage(str, file, file2);
    }

    public static String formatImageName(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(System.currentTimeMillis());
        stringBuilder.append("");
        String stringBuilder2 = stringBuilder.toString();
        if (!TextUtils.isEmpty(str)) {
            stringBuilder2 = MD5Utils.getMd5(str);
        }
        str = new StringBuilder();
        str.append(stringBuilder2);
        str.append(".webp");
        return str.toString();
    }

    public static String formatDownUrl(String str) {
        if (RegexUtils.isURL(str)) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(AppUtils.getImgDownloadURl());
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    public static boolean isLocalCachePath(String str) {
        Map map = cacheMap;
        boolean z = false;
        if (map == null) {
            return false;
        }
        String str2 = (String) map.get(formatImgUrlMD5(str));
        if (!(TextUtils.isEmpty(str2) || str2.contains(formatImageName(str)) == null)) {
            z = true;
        }
        return z;
    }

    public static void cacheMapPut(String str, File file) {
        cacheMap.put(formatImgUrlMD5(str), file.getAbsolutePath());
    }

    public static String cacheMapGet(String str) {
        return (String) cacheMap.get(formatImgUrlMD5(str));
    }

    private static String formatImgUrlMD5(String str) {
        return MD5Utils.getMd5(str);
    }

    public static void loadTargetToImage(Context context, ImageView imageView, @DrawableRes int i) {
        try {
            Glide.with(context).asBitmap().load(Integer.valueOf(i)).into(imageView);
        } catch (Context context2) {
            context2.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(context).asBitmap().load(str).apply(getLoadImageOptions(i)).into(imageView);
        } catch (Context context2) {
            context2.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(fragment).asBitmap().load(str).apply(getLoadImageOptions(i)).into(imageView);
        } catch (Fragment fragment2) {
            fragment2.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToGifImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(context).asGif().load(str).apply(((RequestOptions) getBaseRequestOptions().centerCrop()).placeholder(i)).into(imageView);
        } catch (Context context2) {
            context2.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    private static void loadTargetToImageByRoundCorners(Context context, final ImageView imageView, String str, int i, @DrawableRes final int i2, CornerType cornerType) {
        try {
            Glide.with(context).asBitmap().load(str).apply(getLoadImageRoundedCornersOptions(cornerType, i, i2)).listener(new RequestListener<Bitmap>() {
                public boolean onResourceReady(Bitmap bitmap, Object obj, Target<Bitmap> target, DataSource dataSource, boolean z) {
                    return false;
                }

                public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Bitmap> target, boolean z) {
                    imageView.setImageResource(i2);
                    return true;
                }
            }).into(imageView);
        } catch (Context context2) {
            context2.printStackTrace();
            imageView.setImageResource(i2);
        }
    }

    public static void loadTargetToImageByCircle(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (!isValidContextForGlide(context)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(i);
        } else {
            Glide.with(context).asBitmap().load(str).apply(getCircleImageOptions(i)).into(imageView);
        }
    }

    public static void loadTargetToImageByCircle(Context context, ImageView imageView, String str, int i, int i2, @DrawableRes int i3) {
        if (!isValidContextForGlide(context)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(i3);
        } else {
            Glide.with(context).asBitmap().load(str).apply(getCircleImageOptions((float) i, i2, i3)).into(imageView);
        }
    }

    public static void loadTargetToImageByGray(Context context, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(context).asBitmap().load(str).apply(getGrayImageOptions(i)).into(imageView);
        } catch (Context context2) {
            context2.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImageByBlur(Context context, ImageView imageView, String str, @DrawableRes int i) {
        loadTargetToImageByBlur(context, imageView, str, i, 25, 6);
    }

    public static void loadTargetToImageByBlur(Context context, ImageView imageView, String str, @DrawableRes int i, int i2, int i3) {
        try {
            Glide.with(context).asBitmap().load(str).apply(getLoadImageBlurOptions(i2, i3, i)).into(imageView);
        } catch (Context context2) {
            context2.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadImageForAllFormat(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(i);
            return;
        }
        String fileExtension = FileUtils.getFileExtension(str);
        if (fileExtension.contains("gif")) {
            loadGifImage(context, imageView, str, i);
        } else if (fileExtension.contains("webp")) {
            loadWebpImage(context, imageView, str, i);
        } else {
            loadImage(context, imageView, str, i);
        }
    }

    public static SVGADynamicEntity getGuardSVGADynamicEntity(final Context context, final String str, String str2, String str3, String str4) {
        CharSequence charSequence = "3";
        String str5 = TextUtils.equals(str4, charSequence) ? "#FFD171" : "#8AEEFF";
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(30.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(Color.parseColor(str5));
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setTextSize(30.0f);
        textPaint2.setColor(-1);
        textPaint2.setFakeBoldText(true);
        final SVGADynamicEntity sVGADynamicEntity = new SVGADynamicEntity();
        Bitmap drawable2Bitmap = ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, AppUtils.getUserGradeBgDrawableRes(str3)));
        Bitmap drawable2Bitmap2 = ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, AppUtils.getUserGradeIconResource(true, NumberUtils.string2int(str3))));
        Bitmap drawable2Bitmap3 = ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, TextUtils.equals(str4, charSequence) ? R.drawable.fq_ic_live_msg_year_guard : R.drawable.fq_ic_live_msg_mouth_guard));
        sVGADynamicEntity.setDynamicText(StringUtils.formatStrLen(str2, 5), textPaint, "img_1410");
        sVGADynamicEntity.setDynamicText(context.getString(R.string.fq_go_to_index), textPaint2, "img_1409");
        sVGADynamicEntity.setDynamicText(str3, textPaint2, "img_1088");
        sVGADynamicEntity.setDynamicImage(drawable2Bitmap, "img_1076");
        if (TextUtils.equals(str4, charSequence) != null) {
            sVGADynamicEntity.setDynamicImage(drawable2Bitmap2, "img_1607");
        } else {
            sVGADynamicEntity.setDynamicImage(drawable2Bitmap2, "img_1474");
        }
        sVGADynamicEntity.setDynamicImage(drawable2Bitmap3, "img_1077");
        str2 = "img_68";
        if (isValidContextForGlide(context) == null) {
            sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str2);
            return sVGADynamicEntity;
        } else if (isEncryptionAvatarUrl(str) == null) {
            Glide.with(context).asBitmap().load(str).into(new SimpleTarget<Bitmap>() {
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str2);
                }

                public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
                    bitmap = GlideUtils.formatAnimAvatarImg(bitmap);
                    if (bitmap == null) {
                        sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str2);
                    } else {
                        sVGADynamicEntity.setDynamicImage(bitmap, str2);
                    }
                }

                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str2);
                }
            });
            return sVGADynamicEntity;
        } else {
            Glide.with(context).asFile().load(str).into(new SimpleTarget<File>() {
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str2);
                }

                public void onResourceReady(@NonNull final File file, @Nullable Transition<? super File> transition) {
                    Observable.just(Boolean.valueOf(true)).map(new Function<Boolean, Bitmap>() {
                        public Bitmap apply(Boolean bool) {
                            bool = GlideUtils.formatDecodeImage2File(file, str);
                            if (bool == null) {
                                return null;
                            }
                            return GlideUtils.formatAnimAvatarImg(ImageUtils.getBitmap(bool));
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Bitmap>() {
                        public void onComplete() {
                        }

                        public void onError(Throwable th) {
                        }

                        public void onSubscribe(Disposable disposable) {
                        }

                        public void onNext(Bitmap bitmap) {
                            if (bitmap == null) {
                                bitmap = AnonymousClass26.this;
                                sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str2);
                                return;
                            }
                            AnonymousClass26 anonymousClass26 = AnonymousClass26.this;
                            sVGADynamicEntity.setDynamicImage(bitmap, str2);
                        }
                    });
                }

                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str2);
                }
            });
            return sVGADynamicEntity;
        }
    }

    public static SVGADynamicEntity getCarSVGADynamicEntity(final Context context, final String str, String str2, String str3, String str4) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(30.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setTextSize(30.0f);
        textPaint2.setColor(-1);
        textPaint2.setFakeBoldText(true);
        final SVGADynamicEntity sVGADynamicEntity = new SVGADynamicEntity();
        Bitmap drawable2Bitmap = ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, AppUtils.getUserGradeBgDrawableRes(str3)));
        Bitmap drawable2Bitmap2 = ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, AppUtils.getUserGradeIconResource(true, NumberUtils.string2int(str3))));
        str2 = AppUtils.formatUserNickName(str2);
        sVGADynamicEntity.setDynamicText(context.getString(R.string.fq_car_anim_enter_tips, new Object[]{str2, str4}), textPaint, "img_19");
        sVGADynamicEntity.setDynamicText(str3, textPaint2, "img_146");
        sVGADynamicEntity.setDynamicImage(drawable2Bitmap, "img_144");
        sVGADynamicEntity.setDynamicImage(drawable2Bitmap2, "img_159");
        str3 = "img_21";
        if (isValidContextForGlide(context) == null) {
            sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str3);
            return sVGADynamicEntity;
        } else if (isEncryptionAvatarUrl(str) == null) {
            Glide.with(context).asBitmap().load(str).into(new SimpleTarget<Bitmap>() {
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str3);
                }

                public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
                    bitmap = GlideUtils.formatAnimAvatarImg(bitmap);
                    if (bitmap == null) {
                        sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str3);
                    } else {
                        sVGADynamicEntity.setDynamicImage(bitmap, str3);
                    }
                }

                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str3);
                }
            });
            return sVGADynamicEntity;
        } else {
            Glide.with(context).asFile().load(str).into(new SimpleTarget<File>() {
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str3);
                }

                public void onResourceReady(@NonNull final File file, @Nullable Transition<? super File> transition) {
                    Observable.just(Boolean.valueOf(true)).map(new Function<Boolean, Bitmap>() {
                        public Bitmap apply(Boolean bool) {
                            bool = GlideUtils.formatDecodeImage2File(file, str);
                            if (bool == null) {
                                return null;
                            }
                            return GlideUtils.formatAnimAvatarImg(ImageUtils.getBitmap(bool));
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Bitmap>() {
                        public void onComplete() {
                        }

                        public void onSubscribe(Disposable disposable) {
                        }

                        public void onNext(Bitmap bitmap) {
                            if (bitmap == null) {
                                bitmap = AnonymousClass28.this;
                                sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str3);
                                return;
                            }
                            AnonymousClass28 anonymousClass28 = AnonymousClass28.this;
                            sVGADynamicEntity.setDynamicImage(bitmap, str3);
                        }

                        public void onError(Throwable th) {
                            th = AnonymousClass28.this;
                            sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str3);
                        }
                    });
                }

                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str3);
                }
            });
            return sVGADynamicEntity;
        }
    }

    public static SVGADynamicEntity getNobilitySVGADynamicEntity(final Context context, final String str, String str2, int i) {
        i = new TextPaint();
        i.setTextSize(23.0f);
        i.setFakeBoldText(true);
        i.setColor(-1);
        final SVGADynamicEntity sVGADynamicEntity = new SVGADynamicEntity();
        sVGADynamicEntity.setDynamicText(AppUtils.formatUserNickName(str2), i, "name");
        i = "border2";
        if (isValidContextForGlide(context) == null) {
            sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), i);
            return sVGADynamicEntity;
        } else if (isEncryptionAvatarUrl(str) == null) {
            Glide.with(context).asBitmap().load(str).into(new SimpleTarget<Bitmap>() {
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), i);
                }

                public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
                    bitmap = GlideUtils.formatAnimAvatarImg(bitmap, 104, 104);
                    if (bitmap == null) {
                        sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), i);
                    } else {
                        sVGADynamicEntity.setDynamicImage(bitmap, i);
                    }
                }

                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), i);
                }
            });
            return sVGADynamicEntity;
        } else {
            Glide.with(context).asFile().load(str).into(new SimpleTarget<File>() {
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), i);
                }

                public void onResourceReady(@NonNull final File file, @Nullable Transition<? super File> transition) {
                    Observable.just(Boolean.valueOf(true)).map(new Function<Boolean, Bitmap>() {
                        public Bitmap apply(Boolean bool) {
                            bool = GlideUtils.formatDecodeImage2File(file, str);
                            if (bool == null) {
                                return null;
                            }
                            return GlideUtils.formatAnimAvatarImg(ImageUtils.getBitmap(bool), 104, 104);
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Bitmap>() {
                        public void onComplete() {
                        }

                        public void onError(Throwable th) {
                        }

                        public void onSubscribe(Disposable disposable) {
                        }

                        public void onNext(Bitmap bitmap) {
                            if (bitmap == null) {
                                bitmap = AnonymousClass30.this;
                                sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), i);
                                return;
                            }
                            AnonymousClass30 anonymousClass30 = AnonymousClass30.this;
                            sVGADynamicEntity.setDynamicImage(bitmap, i);
                        }
                    });
                }

                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), i);
                }
            });
            return sVGADynamicEntity;
        }
    }

    public static SVGADynamicEntity getFirstKillSVGADynamicEntity(final Context context, String str, final boolean z) {
        final SVGADynamicEntity sVGADynamicEntity = new SVGADynamicEntity();
        final String str2 = "img_14";
        if (!isValidContextForGlide(context)) {
            sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str2);
            return sVGADynamicEntity;
        } else if (isEncryptionAvatarUrl(str)) {
            final SVGADynamicEntity sVGADynamicEntity2 = sVGADynamicEntity;
            final Context context2 = context;
            final String str3 = str;
            final boolean z2 = z;
            Glide.with(context).asFile().load(str).into(new SimpleTarget<File>() {
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    sVGADynamicEntity2.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context2, R.drawable.fq_ic_placeholder_avatar)), str2);
                }

                public void onResourceReady(@NonNull final File file, @Nullable Transition<? super File> transition) {
                    Observable.just(Boolean.valueOf(true)).map(new Function<Boolean, Bitmap>() {
                        public Bitmap apply(Boolean bool) {
                            bool = GlideUtils.formatDecodeImage2File(file, str3);
                            if (bool == null) {
                                return null;
                            }
                            return GlideUtils.formatAnimAvatarImg(ImageUtils.getBitmap(bool), Color.parseColor(z2 ? "#FF5252" : "#527DFF"));
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Bitmap>() {
                        public void onComplete() {
                        }

                        public void onError(Throwable th) {
                        }

                        public void onSubscribe(Disposable disposable) {
                        }

                        public void onNext(Bitmap bitmap) {
                            if (bitmap == null) {
                                bitmap = AnonymousClass32.this;
                                sVGADynamicEntity2.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context2, R.drawable.fq_ic_placeholder_avatar)), str2);
                                return;
                            }
                            AnonymousClass32 anonymousClass32 = AnonymousClass32.this;
                            sVGADynamicEntity2.setDynamicImage(bitmap, str2);
                        }
                    });
                }

                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    sVGADynamicEntity2.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context2, R.drawable.fq_ic_placeholder_avatar)), str2);
                }
            });
            return sVGADynamicEntity;
        } else {
            Glide.with(context).asBitmap().load(str).into(new SimpleTarget<Bitmap>() {
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str2);
                }

                public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
                    bitmap = GlideUtils.formatAnimAvatarImg(bitmap, Color.parseColor(z != null ? "#FF5252" : "#527DFF"));
                    if (bitmap == null) {
                        sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str2);
                    } else {
                        sVGADynamicEntity.setDynamicImage(bitmap, str2);
                    }
                }

                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R.drawable.fq_ic_placeholder_avatar)), str2);
                }
            });
            return sVGADynamicEntity;
        }
    }

    public static Bitmap scaleImage(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        i = ((float) i) / ((float) width);
        i2 = ((float) i2) / ((float) height);
        Matrix matrix = new Matrix();
        matrix.postScale(i, i2);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public static Bitmap getBorderBitmap(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        float f = (float) min;
        RectF rectF = new RectF(0.0f, 0.0f, f, f);
        float f2 = (float) i;
        i = (float) (min - i);
        RectF rectF2 = new RectF(f2, f2, i, i);
        paint.setAntiAlias(1);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF2, rectF2.centerX(), rectF2.centerY(), paint);
        paint.setXfermode(new PorterDuffXfermode(Mode.SRC_IN));
        canvas.drawBitmap(bitmap, null, rectF2, paint);
        paint.setXfermode(new PorterDuffXfermode(Mode.DST_ATOP));
        paint.setColor(i2);
        canvas.drawRoundRect(rectF, f, f, paint);
        return createBitmap;
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Rect rect = new Rect(0, 0, min, min);
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        i = (float) i;
        canvas.drawRoundRect(rectF, i, i, paint);
        paint.setXfermode(new PorterDuffXfermode(Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    public static void downloadFile2Drawable(Context context, final String str, final OnGlideDownloadCallback<Drawable> onGlideDownloadCallback) {
        if (context != null) {
            Glide.with(context).asFile().load(str).into(new SimpleTarget<File>() {
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    OnGlideDownloadCallback onGlideDownloadCallback = onGlideDownloadCallback;
                    if (onGlideDownloadCallback != null) {
                        onGlideDownloadCallback.onLoadStarted(drawable);
                    }
                }

                public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                    GlideUtils.saveFileByLocalCache(str, file, onGlideDownloadCallback);
                }

                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    OnGlideDownloadCallback onGlideDownloadCallback = onGlideDownloadCallback;
                    if (onGlideDownloadCallback != null) {
                        onGlideDownloadCallback.onLoadFailed(drawable);
                    }
                }
            });
        }
    }

    public static Drawable getLocalCacheFile2Drawable(String str) {
        if (TextUtils.isEmpty(str) || !isLocalCachePath(str)) {
            return null;
        }
        str = cacheMapGet(str);
        if (FileUtils.isExist(str)) {
            return new BitmapDrawable(Utils.getApp().getResources(), str);
        }
        return null;
    }

    private static void saveFileByLocalCache(final String str, File file, final OnGlideDownloadCallback<Drawable> onGlideDownloadCallback) {
        Observable.just(formatDecodeImage2File(file, str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<File>() {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(File file) {
                if (file == null) {
                    file = onGlideDownloadCallback;
                    if (file != null) {
                        file.onLoadFailed(null);
                    }
                    return;
                }
                GlideUtils.cacheMapPut(str, file);
                if (onGlideDownloadCallback != null) {
                    onGlideDownloadCallback.onLoadSuccess(new BitmapDrawable(Utils.getApp().getResources(), file.getAbsolutePath()));
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                th = onGlideDownloadCallback;
                if (th != null) {
                    th.onLoadFailed(null);
                }
            }
        });
    }

    public static Drawable getDrawableByGlide(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (Drawable) Glide.with(context).asDrawable().load(formatDownUrl(str)).submit(80, 80).get();
        } catch (Context context2) {
            context2.printStackTrace();
            return null;
        } catch (Context context22) {
            context22.printStackTrace();
            return null;
        }
    }

    public static Bitmap getBitmapByGlide(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (Bitmap) Glide.with(context).asBitmap().load(formatDownUrl(str)).submit(80, 80).get();
        } catch (Context context2) {
            context2.printStackTrace();
            return null;
        } catch (Context context22) {
            context22.printStackTrace();
            return null;
        }
    }

    private static Bitmap formatAnimAvatarImg(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return getRoundedCornerBitmap(scaleImage(bitmap, 426, 426), 360);
    }

    private static Bitmap formatAnimAvatarImg(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        return getBorderBitmap(scaleImage(bitmap, 426, 426), ConvertUtils.dp2px(12.0f), i);
    }

    private static Bitmap formatAnimAvatarImg(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        return getRoundedCornerBitmap(scaleImage(bitmap, i, i2), 360);
    }

    public static void loadMatisseImage(Context context, ImageView imageView, Uri uri, int i, int i2) {
        Glide.with(context).asBitmap().load(uri).apply((RequestOptions) ((RequestOptions) ((RequestOptions) getBaseRequestOptions().fitCenter()).override(i, i2)).priority(Priority.HIGH)).into(imageView);
    }

    public static void loadMatisseGifImage(Context context, ImageView imageView, Uri uri, int i, int i2) {
        Glide.with(context).asGif().load(uri).apply((RequestOptions) ((RequestOptions) ((RequestOptions) getBaseRequestOptions().fitCenter()).override(i, i2)).priority(Priority.HIGH)).into(imageView);
    }

    private static RequestOptions getBaseRequestOptions() {
        return (RequestOptions) ((RequestOptions) new RequestOptions().skipMemoryCache(false)).diskCacheStrategy(DiskCacheStrategy.ALL);
    }

    private static RequestOptions getCircleImageOptions() {
        return (RequestOptions) ((RequestOptions) getBaseRequestOptions().centerCrop()).circleCrop();
    }

    private static RequestOptions getCircleImageOptions(@DrawableRes int i) {
        return (RequestOptions) getCircleImageOptions().placeholder(i);
    }

    private static RequestOptions getCircleImageOptions(float f, int i, @DrawableRes int i2) {
        return (RequestOptions) getCircleImageOptions(i2).transform(new GlideCircleBorderTransform(f, i));
    }

    private static RequestOptions getLoadImageOptions() {
        return (RequestOptions) getBaseRequestOptions().centerCrop();
    }

    private static RequestOptions getLoadImageOptions(@DrawableRes int i) {
        return (RequestOptions) getLoadImageOptions().placeholder(i);
    }

    private static RequestOptions getLoadImageOptions(int i, int i2) {
        return (RequestOptions) getLoadImageOptions().override(i, i2);
    }

    private static RequestOptions getLoadImageOptions(int i, int i2, Drawable drawable) {
        return (RequestOptions) ((RequestOptions) getLoadImageOptions(i, i2).override(i, i2)).placeholder(drawable);
    }

    private static RequestOptions getGrayImageOptions(@DrawableRes int i) {
        return (RequestOptions) ((RequestOptions) getBaseRequestOptions().transform(new GrayscaleTransformation())).placeholder(i);
    }

    private static RequestOptions getLoadImageBlurOptions() {
        return getLoadImageBlurOptions(25, 6);
    }

    private static RequestOptions getLoadImageBlurOptions(int i, int i2) {
        return (RequestOptions) getBaseRequestOptions().transform(new Transformation[]{new CenterCrop(), new BlurTransformation(i, i2)});
    }

    private static RequestOptions getLoadImageBlurOptions(@DrawableRes int i) {
        return getLoadImageBlurOptions(25, 6, i);
    }

    private static RequestOptions getLoadImageBlurOptions(int i, int i2, @DrawableRes int i3) {
        return (RequestOptions) getLoadImageBlurOptions(i, i2).placeholder(i3);
    }

    private static RequestOptions getLoadImageRoundedCornersOptions(CornerType cornerType, int i) {
        return (RequestOptions) getBaseRequestOptions().transform(new Transformation[]{new CenterCrop(), new RoundedCornersTransformation(ConvertUtils.dp2px((float) i), 0, cornerType)});
    }

    private static RequestOptions getLoadImageRoundedCornersOptions(CornerType cornerType, int i, @DrawableRes int i2) {
        return (RequestOptions) getLoadImageRoundedCornersOptions(cornerType, i).placeholder(i2);
    }

    private static RequestOptions geLoadWebpImageOptions(@DrawableRes int i) {
        Transformation centerCrop = new CenterCrop();
        return (RequestOptions) ((RequestOptions) ((RequestOptions) getBaseRequestOptions().optionalTransform(centerCrop)).optionalTransform(WebpDrawable.class, new WebpDrawableTransformation(centerCrop))).placeholder(i);
    }

    public static Drawable formatDrawableByResId(Context context, @DrawableRes int i) {
        return ContextCompat.getDrawable(context, i);
    }
}
