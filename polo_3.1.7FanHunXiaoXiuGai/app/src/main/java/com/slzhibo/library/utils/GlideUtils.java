package com.slzhibo.library.utils;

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
import android.net.Uri;
import android.support.annotation.DrawableRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;
import android.support.p001v4.content.ContextCompat;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.ImageView;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.integration.webp.decoder.WebpDrawable;
import com.bumptech.glide.integration.webp.decoder.WebpDrawableTransformation;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.luban.Checker;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.blankj.utilcode.util.FileUtils;
import p067e.blankj.utilcode.util.ImageUtils;
import p067e.blankj.utilcode.util.PathUtils;
import p067e.blankj.utilcode.util.RegexUtils;
import p067e.slzhibo.library.ui.p325d.OnGlideDownloadCallback;
import p067e.slzhibo.library.ui.view.widget.p357b0.SVGADynamicEntity;
import p067e.slzhibo.library.utils.C5970b0;
import p067e.slzhibo.library.utils.C6014k;
import p067e.slzhibo.library.utils.GlideCircleBorderTransform;
import p067e.slzhibo.library.utils.MD5Utils;
import p067e.slzhibo.library.utils.p447p0.BlurTransformation;
import p067e.slzhibo.library.utils.p447p0.GrayscaleTransformation;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public class GlideUtils {
    public static final int BLUR_RADIUS = 25;
    public static final int BLUR_SAMPLING = 6;
    public static Map<String, String> cacheMap = new HashMap();

    /* renamed from: com.slzhibo.library.utils.GlideUtils$a */
    /* loaded from: classes2.dex */
    public static class C3077a implements Function<Boolean, File> {

        /* renamed from: b */
        public final /* synthetic */ File f9594b;

        /* renamed from: c */
        public final /* synthetic */ String f9595c;

        public C3077a(File file, String str) {
            this.f9594b = file;
            this.f9595c = str;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f9594b, this.f9595c);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$a0 */
    /* loaded from: classes2.dex */
    public static class C3078a0 extends SimpleRxObserver<File> {

        /* renamed from: b */
        public final /* synthetic */ OnGlideDownloadCallback f9596b;

        /* renamed from: c */
        public final /* synthetic */ String f9597c;

        public C3078a0(OnGlideDownloadCallback cVar, String str) {
            this.f9596b = cVar;
            this.f9597c = str;
        }

        /* renamed from: a */
        public void accept(File file) {
            if (file == null) {
                OnGlideDownloadCallback cVar = this.f9596b;
                if (cVar != null) {
                    cVar.onLoadFailed(null);
                    return;
                }
                return;
            }
            GlideUtils.cacheMapPut(this.f9597c, file);
            if (this.f9596b != null) {
                this.f9596b.mo2946a(new BitmapDrawable(Utils.m21318c().getResources(), file.getAbsolutePath()));
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            OnGlideDownloadCallback cVar = this.f9596b;
            if (cVar != null) {
                cVar.onLoadFailed(null);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$b */
    /* loaded from: classes2.dex */
    public static class C3079b implements Observer<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9598b;

        /* renamed from: c */
        public final /* synthetic */ int f9599c;

        /* renamed from: d */
        public final /* synthetic */ String f9600d;

        /* renamed from: e */
        public final /* synthetic */ Context f9601e;

        public C3079b(ImageView imageView, int i, String str, Context context) {
            this.f9598b = imageView;
            this.f9599c = i;
            this.f9600d = str;
            this.f9601e = context;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f9598b.setImageResource(this.f9599c);
                return;
            }
            GlideUtils.cacheMapPut(this.f9600d, file);
            GlideUtils.loadTargetToImage(this.f9601e, this.f9598b, file.getAbsolutePath(), this.f9599c);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$b0 */
    /* loaded from: classes2.dex */
    public static class C3080b0 extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9602b;

        /* renamed from: c */
        public final /* synthetic */ int f9603c;

        /* renamed from: d */
        public final /* synthetic */ Fragment f9604d;

        /* renamed from: e */
        public final /* synthetic */ String f9605e;

        public C3080b0(ImageView imageView, int i, Fragment fragment, String str) {
            this.f9602b = imageView;
            this.f9603c = i;
            this.f9604d = fragment;
            this.f9605e = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadImageByObservable(this.f9604d, this.f9602b, file, this.f9603c, this.f9605e);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9602b.setImageResource(this.f9603c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9602b.setImageResource(this.f9603c);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$c */
    /* loaded from: classes2.dex */
    public static class C3081c implements Function<Boolean, File> {

        /* renamed from: b */
        public final /* synthetic */ File f9606b;

        /* renamed from: c */
        public final /* synthetic */ String f9607c;

        /* renamed from: d */
        public final /* synthetic */ boolean f9608d;

        public C3081c(File file, String str, boolean z) {
            this.f9606b = file;
            this.f9607c = str;
            this.f9608d = z;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f9606b, this.f9607c, this.f9608d);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$c0 */
    /* loaded from: classes2.dex */
    public static class C3082c0 extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9609b;

        /* renamed from: c */
        public final /* synthetic */ int f9610c;

        /* renamed from: d */
        public final /* synthetic */ Context f9611d;

        /* renamed from: e */
        public final /* synthetic */ String f9612e;

        /* renamed from: f */
        public final /* synthetic */ boolean f9613f;

        public C3082c0(ImageView imageView, int i, Context context, String str, boolean z) {
            this.f9609b = imageView;
            this.f9610c = i;
            this.f9611d = context;
            this.f9612e = str;
            this.f9613f = z;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadImgByObservable(this.f9611d, this.f9609b, file, this.f9610c, this.f9612e, this.f9613f);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9609b.setImageResource(this.f9610c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9609b.setImageResource(this.f9610c);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$d */
    /* loaded from: classes2.dex */
    public static class C3083d implements Observer<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9614b;

        /* renamed from: c */
        public final /* synthetic */ int f9615c;

        /* renamed from: d */
        public final /* synthetic */ String f9616d;

        /* renamed from: e */
        public final /* synthetic */ Context f9617e;

        public C3083d(ImageView imageView, int i, String str, Context context) {
            this.f9614b = imageView;
            this.f9615c = i;
            this.f9616d = str;
            this.f9617e = context;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f9614b.setImageResource(this.f9615c);
                return;
            }
            GlideUtils.cacheMapPut(this.f9616d, file);
            GlideUtils.loadTargetToImageByGray(this.f9617e, this.f9614b, file.getAbsolutePath(), this.f9615c);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$d0 */
    /* loaded from: classes2.dex */
    public static class C3084d0 extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9618b;

        /* renamed from: c */
        public final /* synthetic */ int f9619c;

        /* renamed from: d */
        public final /* synthetic */ Context f9620d;

        /* renamed from: e */
        public final /* synthetic */ String f9621e;

        public C3084d0(ImageView imageView, int i, Context context, String str) {
            this.f9618b = imageView;
            this.f9619c = i;
            this.f9620d = context;
            this.f9621e = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadGrayImgByObservable(this.f9620d, this.f9618b, file, this.f9619c, this.f9621e);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9618b.setImageResource(this.f9619c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9618b.setImageResource(this.f9619c);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$e */
    /* loaded from: classes2.dex */
    public static class C3085e implements Function<Boolean, File> {

        /* renamed from: b */
        public final /* synthetic */ File f9622b;

        /* renamed from: c */
        public final /* synthetic */ String f9623c;

        public C3085e(File file, String str) {
            this.f9622b = file;
            this.f9623c = str;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f9622b, this.f9623c);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$e0 */
    /* loaded from: classes2.dex */
    public static class C3086e0 extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9624b;

        /* renamed from: c */
        public final /* synthetic */ int f9625c;

        /* renamed from: d */
        public final /* synthetic */ Context f9626d;

        /* renamed from: e */
        public final /* synthetic */ String f9627e;

        public C3086e0(ImageView imageView, int i, Context context, String str) {
            this.f9624b = imageView;
            this.f9625c = i;
            this.f9626d = context;
            this.f9627e = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadImageBlurByObservable(this.f9626d, this.f9624b, file, this.f9625c, this.f9627e);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9624b.setImageResource(this.f9625c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9624b.setImageResource(this.f9625c);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$f */
    /* loaded from: classes2.dex */
    public static class C3087f implements Observer<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9628b;

        /* renamed from: c */
        public final /* synthetic */ int f9629c;

        /* renamed from: d */
        public final /* synthetic */ String f9630d;

        /* renamed from: e */
        public final /* synthetic */ Context f9631e;

        public C3087f(ImageView imageView, int i, String str, Context context) {
            this.f9628b = imageView;
            this.f9629c = i;
            this.f9630d = str;
            this.f9631e = context;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f9628b.setImageResource(this.f9629c);
                return;
            }
            GlideUtils.cacheMapPut(this.f9630d, file);
            GlideUtils.loadTargetToGifImage(this.f9631e, this.f9628b, file.getAbsolutePath(), this.f9629c);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$f0 */
    /* loaded from: classes2.dex */
    public static class C3088f0 extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9632b;

        /* renamed from: c */
        public final /* synthetic */ int f9633c;

        /* renamed from: d */
        public final /* synthetic */ Context f9634d;

        /* renamed from: e */
        public final /* synthetic */ int f9635e;

        /* renamed from: f */
        public final /* synthetic */ String f9636f;

        /* renamed from: g */
        public final /* synthetic */ RoundedCornersTransformation.CornerType f9637g;

        /* renamed from: h */
        public final /* synthetic */ boolean f9638h;

        public C3088f0(ImageView imageView, int i, Context context, int i2, String str, RoundedCornersTransformation.CornerType cornerType, boolean z) {
            this.f9632b = imageView;
            this.f9633c = i;
            this.f9634d = context;
            this.f9635e = i2;
            this.f9636f = str;
            this.f9637g = cornerType;
            this.f9638h = z;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadRoundCornersImgByObservable(this.f9634d, this.f9632b, file, this.f9635e, this.f9633c, this.f9636f, this.f9637g, this.f9638h);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9632b.setImageResource(this.f9633c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9632b.setImageResource(this.f9633c);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$g */
    /* loaded from: classes2.dex */
    public static class C3089g implements Function<Boolean, File> {

        /* renamed from: b */
        public final /* synthetic */ File f9639b;

        /* renamed from: c */
        public final /* synthetic */ String f9640c;

        public C3089g(File file, String str) {
            this.f9639b = file;
            this.f9640c = str;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f9639b, this.f9640c);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$g0 */
    /* loaded from: classes2.dex */
    public static class C3090g0 extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9641b;

        /* renamed from: c */
        public final /* synthetic */ int f9642c;

        /* renamed from: d */
        public final /* synthetic */ Context f9643d;

        /* renamed from: e */
        public final /* synthetic */ String f9644e;

        public C3090g0(ImageView imageView, int i, Context context, String str) {
            this.f9641b = imageView;
            this.f9642c = i;
            this.f9643d = context;
            this.f9644e = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadGifImgByObservable(this.f9643d, this.f9641b, file, this.f9642c, this.f9644e);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9641b.setImageResource(this.f9642c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9641b.setImageResource(this.f9642c);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$h */
    /* loaded from: classes2.dex */
    public static class C3091h implements Observer<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9645b;

        /* renamed from: c */
        public final /* synthetic */ int f9646c;

        /* renamed from: d */
        public final /* synthetic */ String f9647d;

        /* renamed from: e */
        public final /* synthetic */ Context f9648e;

        public C3091h(ImageView imageView, int i, String str, Context context) {
            this.f9645b = imageView;
            this.f9646c = i;
            this.f9647d = str;
            this.f9648e = context;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f9645b.setImageResource(this.f9646c);
                return;
            }
            GlideUtils.cacheMapPut(this.f9647d, file);
            GlideUtils.loadTargetToImageByCircle(this.f9648e, this.f9645b, file.getAbsolutePath(), this.f9646c);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$h0 */
    /* loaded from: classes2.dex */
    public static class C3092h0 implements Observer<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9649b;

        /* renamed from: c */
        public final /* synthetic */ int f9650c;

        /* renamed from: d */
        public final /* synthetic */ String f9651d;

        /* renamed from: e */
        public final /* synthetic */ Fragment f9652e;

        public C3092h0(ImageView imageView, int i, String str, Fragment fragment) {
            this.f9649b = imageView;
            this.f9650c = i;
            this.f9651d = str;
            this.f9652e = fragment;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f9649b.setImageResource(this.f9650c);
                return;
            }
            GlideUtils.cacheMapPut(this.f9651d, file);
            GlideUtils.loadTargetToImage(this.f9652e, this.f9649b, file.getAbsolutePath(), this.f9650c);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$i */
    /* loaded from: classes2.dex */
    public static class C3093i implements Function<Boolean, File> {

        /* renamed from: b */
        public final /* synthetic */ File f9653b;

        /* renamed from: c */
        public final /* synthetic */ String f9654c;

        public C3093i(File file, String str) {
            this.f9653b = file;
            this.f9654c = str;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f9653b, this.f9654c);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$j */
    /* loaded from: classes2.dex */
    public static class C3094j implements Observer<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9655b;

        /* renamed from: c */
        public final /* synthetic */ int f9656c;

        /* renamed from: d */
        public final /* synthetic */ String f9657d;

        /* renamed from: e */
        public final /* synthetic */ Context f9658e;

        /* renamed from: f */
        public final /* synthetic */ int f9659f;

        /* renamed from: g */
        public final /* synthetic */ int f9660g;

        public C3094j(ImageView imageView, int i, String str, Context context, int i2, int i3) {
            this.f9655b = imageView;
            this.f9656c = i;
            this.f9657d = str;
            this.f9658e = context;
            this.f9659f = i2;
            this.f9660g = i3;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f9655b.setImageResource(this.f9656c);
                return;
            }
            GlideUtils.cacheMapPut(this.f9657d, file);
            GlideUtils.loadTargetToImageByCircle(this.f9658e, this.f9655b, file.getAbsolutePath(), this.f9659f, this.f9660g, R$drawable.fq_ic_placeholder_avatar_white);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$k */
    /* loaded from: classes2.dex */
    public static class C3095k extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9661b;

        /* renamed from: c */
        public final /* synthetic */ int f9662c;

        /* renamed from: d */
        public final /* synthetic */ Context f9663d;

        /* renamed from: e */
        public final /* synthetic */ String f9664e;

        public C3095k(ImageView imageView, int i, Context context, String str) {
            this.f9661b = imageView;
            this.f9662c = i;
            this.f9663d = context;
            this.f9664e = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadAvatarByObservable(this.f9663d, this.f9661b, file, this.f9662c, this.f9664e);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9661b.setImageResource(this.f9662c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9661b.setImageResource(this.f9662c);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$l */
    /* loaded from: classes2.dex */
    public static class C3096l implements Observer<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9665b;

        /* renamed from: c */
        public final /* synthetic */ int f9666c;

        /* renamed from: d */
        public final /* synthetic */ String f9667d;

        /* renamed from: e */
        public final /* synthetic */ Context f9668e;

        /* renamed from: f */
        public final /* synthetic */ int f9669f;

        /* renamed from: g */
        public final /* synthetic */ RoundedCornersTransformation.CornerType f9670g;

        public C3096l(ImageView imageView, int i, String str, Context context, int i2, RoundedCornersTransformation.CornerType cornerType) {
            this.f9665b = imageView;
            this.f9666c = i;
            this.f9667d = str;
            this.f9668e = context;
            this.f9669f = i2;
            this.f9670g = cornerType;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f9665b.setImageResource(this.f9666c);
                return;
            }
            GlideUtils.cacheMapPut(this.f9667d, file);
            GlideUtils.loadTargetToImageByRoundCorners(this.f9668e, this.f9665b, file.getAbsolutePath(), this.f9669f, this.f9666c, this.f9670g);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$m */
    /* loaded from: classes2.dex */
    public static class C3097m implements Function<Boolean, File> {

        /* renamed from: b */
        public final /* synthetic */ File f9671b;

        /* renamed from: c */
        public final /* synthetic */ String f9672c;

        /* renamed from: d */
        public final /* synthetic */ boolean f9673d;

        public C3097m(File file, String str, boolean z) {
            this.f9671b = file;
            this.f9672c = str;
            this.f9673d = z;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f9671b, this.f9672c, this.f9673d);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$n */
    /* loaded from: classes2.dex */
    public static class C3098n implements Observer<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9674b;

        /* renamed from: c */
        public final /* synthetic */ int f9675c;

        /* renamed from: d */
        public final /* synthetic */ String f9676d;

        /* renamed from: e */
        public final /* synthetic */ Context f9677e;

        public C3098n(ImageView imageView, int i, String str, Context context) {
            this.f9674b = imageView;
            this.f9675c = i;
            this.f9676d = str;
            this.f9677e = context;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f9674b.setImageResource(this.f9675c);
                return;
            }
            GlideUtils.cacheMapPut(this.f9676d, file);
            GlideUtils.loadTargetToImageByBlur(this.f9677e, this.f9674b, file.getAbsolutePath(), this.f9675c);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$o */
    /* loaded from: classes2.dex */
    public static class C3099o implements Function<Boolean, File> {

        /* renamed from: b */
        public final /* synthetic */ File f9678b;

        /* renamed from: c */
        public final /* synthetic */ String f9679c;

        public C3099o(File file, String str) {
            this.f9678b = file;
            this.f9679c = str;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f9678b, this.f9679c);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$p */
    /* loaded from: classes2.dex */
    public static class C3100p implements RequestListener<Bitmap> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9680b;

        /* renamed from: c */
        public final /* synthetic */ int f9681c;

        public C3100p(ImageView imageView, int i) {
            this.f9680b = imageView;
            this.f9681c = i;
        }

        /* renamed from: a */
        public boolean onResourceReady(Bitmap bitmap, Object obj, Target<Bitmap> target, DataSource dataSource, boolean z) {
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Bitmap> target, boolean z) {
            this.f9680b.setImageResource(this.f9681c);
            return true;
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$q */
    /* loaded from: classes2.dex */
    public static class C3101q extends SimpleTarget<Bitmap> {

        /* renamed from: b */
        public final /* synthetic */ SVGADynamicEntity f9682b;

        /* renamed from: c */
        public final /* synthetic */ Context f9683c;

        /* renamed from: d */
        public final /* synthetic */ String f9684d;

        public C3101q(SVGADynamicEntity eVar, Context context, String str) {
            this.f9682b = eVar;
            this.f9683c = context;
            this.f9684d = str;
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9682b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9683c, R$drawable.fq_ic_placeholder_avatar)), this.f9684d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9682b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9683c, R$drawable.fq_ic_placeholder_avatar)), this.f9684d);
        }

        @Override // com.bumptech.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
            onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
        }

        public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
            Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap);
            if (formatAnimAvatarImg == null) {
                this.f9682b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9683c, R$drawable.fq_ic_placeholder_avatar)), this.f9684d);
            } else {
                this.f9682b.m2821a(formatAnimAvatarImg, this.f9684d);
            }
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$r */
    /* loaded from: classes2.dex */
    public static class C3102r extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ SVGADynamicEntity f9685b;

        /* renamed from: c */
        public final /* synthetic */ Context f9686c;

        /* renamed from: d */
        public final /* synthetic */ String f9687d;

        /* renamed from: e */
        public final /* synthetic */ String f9688e;

        /* renamed from: com.slzhibo.library.utils.GlideUtils$r$a */
        /* loaded from: classes2.dex */
        public class C3103a implements Observer<Bitmap> {
            public C3103a() {
            }

            /* renamed from: a */
            public void onNext(Bitmap bitmap) {
                if (bitmap == null) {
                    C3102r rVar = C3102r.this;
                    rVar.f9685b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(rVar.f9686c, R$drawable.fq_ic_placeholder_avatar)), C3102r.this.f9687d);
                    return;
                }
                C3102r rVar2 = C3102r.this;
                rVar2.f9685b.m2821a(bitmap, rVar2.f9687d);
            }

            @Override // p481f.p482a.Observer
            public void onComplete() {
            }

            @Override // p481f.p482a.Observer
            public void onError(Throwable th) {
            }

            @Override // p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
            }
        }

        /* renamed from: com.slzhibo.library.utils.GlideUtils$r$b */
        /* loaded from: classes2.dex */
        public class C3104b implements Function<Boolean, Bitmap> {

            /* renamed from: b */
            public final /* synthetic */ File f9690b;

            public C3104b(File file) {
                this.f9690b = file;
            }

            /* renamed from: a */
            public Bitmap apply(Boolean bool) {
                File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(this.f9690b, C3102r.this.f9688e);
                if (formatDecodeImage2File == null) {
                    return null;
                }
                return GlideUtils.formatAnimAvatarImg(ImageUtils.m10333c(formatDecodeImage2File));
            }
        }

        public C3102r(SVGADynamicEntity eVar, Context context, String str, String str2) {
            this.f9685b = eVar;
            this.f9686c = context;
            this.f9687d = str;
            this.f9688e = str2;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            Observable.m503a(true).m484c(new C3104b(file)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3103a());
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9685b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9686c, R$drawable.fq_ic_placeholder_avatar)), this.f9687d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9685b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9686c, R$drawable.fq_ic_placeholder_avatar)), this.f9687d);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$s */
    /* loaded from: classes2.dex */
    public static class C3105s extends SimpleTarget<Bitmap> {

        /* renamed from: b */
        public final /* synthetic */ SVGADynamicEntity f9692b;

        /* renamed from: c */
        public final /* synthetic */ Context f9693c;

        /* renamed from: d */
        public final /* synthetic */ String f9694d;

        public C3105s(SVGADynamicEntity eVar, Context context, String str) {
            this.f9692b = eVar;
            this.f9693c = context;
            this.f9694d = str;
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9692b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9693c, R$drawable.fq_ic_placeholder_avatar)), this.f9694d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9692b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9693c, R$drawable.fq_ic_placeholder_avatar)), this.f9694d);
        }

        @Override // com.bumptech.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
            onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
        }

        public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
            Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap);
            if (formatAnimAvatarImg == null) {
                this.f9692b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9693c, R$drawable.fq_ic_placeholder_avatar)), this.f9694d);
            } else {
                this.f9692b.m2821a(formatAnimAvatarImg, this.f9694d);
            }
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$t */
    /* loaded from: classes2.dex */
    public static class C3106t extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ SVGADynamicEntity f9695b;

        /* renamed from: c */
        public final /* synthetic */ Context f9696c;

        /* renamed from: d */
        public final /* synthetic */ String f9697d;

        /* renamed from: e */
        public final /* synthetic */ String f9698e;

        /* renamed from: com.slzhibo.library.utils.GlideUtils$t$a */
        /* loaded from: classes2.dex */
        public class C3107a implements Observer<Bitmap> {
            public C3107a() {
            }

            /* renamed from: a */
            public void onNext(Bitmap bitmap) {
                if (bitmap == null) {
                    C3106t tVar = C3106t.this;
                    tVar.f9695b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(tVar.f9696c, R$drawable.fq_ic_placeholder_avatar)), C3106t.this.f9697d);
                    return;
                }
                C3106t tVar2 = C3106t.this;
                tVar2.f9695b.m2821a(bitmap, tVar2.f9697d);
            }

            @Override // p481f.p482a.Observer
            public void onComplete() {
            }

            @Override // p481f.p482a.Observer
            public void onError(Throwable th) {
                C3106t tVar = C3106t.this;
                tVar.f9695b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(tVar.f9696c, R$drawable.fq_ic_placeholder_avatar)), C3106t.this.f9697d);
            }

            @Override // p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
            }
        }

        /* renamed from: com.slzhibo.library.utils.GlideUtils$t$b */
        /* loaded from: classes2.dex */
        public class C3108b implements Function<Boolean, Bitmap> {

            /* renamed from: b */
            public final /* synthetic */ File f9700b;

            public C3108b(File file) {
                this.f9700b = file;
            }

            /* renamed from: a */
            public Bitmap apply(Boolean bool) {
                File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(this.f9700b, C3106t.this.f9698e);
                if (formatDecodeImage2File == null) {
                    return null;
                }
                return GlideUtils.formatAnimAvatarImg(ImageUtils.m10333c(formatDecodeImage2File));
            }
        }

        public C3106t(SVGADynamicEntity eVar, Context context, String str, String str2) {
            this.f9695b = eVar;
            this.f9696c = context;
            this.f9697d = str;
            this.f9698e = str2;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            Observable.m503a(true).m484c(new C3108b(file)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3107a());
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9695b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9696c, R$drawable.fq_ic_placeholder_avatar)), this.f9697d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9695b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9696c, R$drawable.fq_ic_placeholder_avatar)), this.f9697d);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$u */
    /* loaded from: classes2.dex */
    public static class C3109u extends SimpleTarget<Bitmap> {

        /* renamed from: b */
        public final /* synthetic */ SVGADynamicEntity f9702b;

        /* renamed from: c */
        public final /* synthetic */ Context f9703c;

        /* renamed from: d */
        public final /* synthetic */ String f9704d;

        public C3109u(SVGADynamicEntity eVar, Context context, String str) {
            this.f9702b = eVar;
            this.f9703c = context;
            this.f9704d = str;
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9702b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9703c, R$drawable.fq_ic_placeholder_avatar)), this.f9704d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9702b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9703c, R$drawable.fq_ic_placeholder_avatar)), this.f9704d);
        }

        @Override // com.bumptech.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
            onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
        }

        public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
            Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap, 104, 104);
            if (formatAnimAvatarImg == null) {
                this.f9702b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9703c, R$drawable.fq_ic_placeholder_avatar)), this.f9704d);
            } else {
                this.f9702b.m2821a(formatAnimAvatarImg, this.f9704d);
            }
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$v */
    /* loaded from: classes2.dex */
    public static class C3110v extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ ImageView f9705b;

        /* renamed from: c */
        public final /* synthetic */ Context f9706c;

        /* renamed from: d */
        public final /* synthetic */ int f9707d;

        /* renamed from: e */
        public final /* synthetic */ int f9708e;

        /* renamed from: f */
        public final /* synthetic */ String f9709f;

        public C3110v(ImageView imageView, Context context, int i, int i2, String str) {
            this.f9705b = imageView;
            this.f9706c = context;
            this.f9707d = i;
            this.f9708e = i2;
            this.f9709f = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadAvatarByObservable(this.f9706c, this.f9705b, file, R$drawable.fq_ic_placeholder_avatar_white, this.f9707d, this.f9708e, this.f9709f);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9705b.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9705b.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$w */
    /* loaded from: classes2.dex */
    public static class C3111w extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ SVGADynamicEntity f9710b;

        /* renamed from: c */
        public final /* synthetic */ Context f9711c;

        /* renamed from: d */
        public final /* synthetic */ String f9712d;

        /* renamed from: e */
        public final /* synthetic */ String f9713e;

        /* renamed from: com.slzhibo.library.utils.GlideUtils$w$a */
        /* loaded from: classes2.dex */
        public class C3112a implements Observer<Bitmap> {
            public C3112a() {
            }

            /* renamed from: a */
            public void onNext(Bitmap bitmap) {
                if (bitmap == null) {
                    C3111w wVar = C3111w.this;
                    wVar.f9710b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(wVar.f9711c, R$drawable.fq_ic_placeholder_avatar)), C3111w.this.f9712d);
                    return;
                }
                C3111w wVar2 = C3111w.this;
                wVar2.f9710b.m2821a(bitmap, wVar2.f9712d);
            }

            @Override // p481f.p482a.Observer
            public void onComplete() {
            }

            @Override // p481f.p482a.Observer
            public void onError(Throwable th) {
            }

            @Override // p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
            }
        }

        /* renamed from: com.slzhibo.library.utils.GlideUtils$w$b */
        /* loaded from: classes2.dex */
        public class C3113b implements Function<Boolean, Bitmap> {

            /* renamed from: b */
            public final /* synthetic */ File f9715b;

            public C3113b(File file) {
                this.f9715b = file;
            }

            /* renamed from: a */
            public Bitmap apply(Boolean bool) {
                File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(this.f9715b, C3111w.this.f9713e);
                if (formatDecodeImage2File == null) {
                    return null;
                }
                return GlideUtils.formatAnimAvatarImg(ImageUtils.m10333c(formatDecodeImage2File), 104, 104);
            }
        }

        public C3111w(SVGADynamicEntity eVar, Context context, String str, String str2) {
            this.f9710b = eVar;
            this.f9711c = context;
            this.f9712d = str;
            this.f9713e = str2;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            Observable.m503a(true).m484c(new C3113b(file)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3112a());
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9710b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9711c, R$drawable.fq_ic_placeholder_avatar)), this.f9712d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9710b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9711c, R$drawable.fq_ic_placeholder_avatar)), this.f9712d);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$x */
    /* loaded from: classes2.dex */
    public static class C3114x extends SimpleTarget<Bitmap> {

        /* renamed from: b */
        public final /* synthetic */ SVGADynamicEntity f9717b;

        /* renamed from: c */
        public final /* synthetic */ Context f9718c;

        /* renamed from: d */
        public final /* synthetic */ String f9719d;

        /* renamed from: e */
        public final /* synthetic */ boolean f9720e;

        public C3114x(SVGADynamicEntity eVar, Context context, String str, boolean z) {
            this.f9717b = eVar;
            this.f9718c = context;
            this.f9719d = str;
            this.f9720e = z;
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9717b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9718c, R$drawable.fq_ic_placeholder_avatar)), this.f9719d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9717b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9718c, R$drawable.fq_ic_placeholder_avatar)), this.f9719d);
        }

        @Override // com.bumptech.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
            onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
        }

        public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
            Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap, Color.parseColor(this.f9720e ? "#FF5252" : "#527DFF"));
            if (formatAnimAvatarImg == null) {
                this.f9717b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9718c, R$drawable.fq_ic_placeholder_avatar)), this.f9719d);
            } else {
                this.f9717b.m2821a(formatAnimAvatarImg, this.f9719d);
            }
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$y */
    /* loaded from: classes2.dex */
    public static class C3115y extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ SVGADynamicEntity f9721b;

        /* renamed from: c */
        public final /* synthetic */ Context f9722c;

        /* renamed from: d */
        public final /* synthetic */ String f9723d;

        /* renamed from: e */
        public final /* synthetic */ String f9724e;

        /* renamed from: f */
        public final /* synthetic */ boolean f9725f;

        /* renamed from: com.slzhibo.library.utils.GlideUtils$y$a */
        /* loaded from: classes2.dex */
        public class C3116a implements Observer<Bitmap> {
            public C3116a() {
            }

            /* renamed from: a */
            public void onNext(Bitmap bitmap) {
                if (bitmap == null) {
                    C3115y yVar = C3115y.this;
                    yVar.f9721b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(yVar.f9722c, R$drawable.fq_ic_placeholder_avatar)), C3115y.this.f9723d);
                    return;
                }
                C3115y yVar2 = C3115y.this;
                yVar2.f9721b.m2821a(bitmap, yVar2.f9723d);
            }

            @Override // p481f.p482a.Observer
            public void onComplete() {
            }

            @Override // p481f.p482a.Observer
            public void onError(Throwable th) {
            }

            @Override // p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
            }
        }

        /* renamed from: com.slzhibo.library.utils.GlideUtils$y$b */
        /* loaded from: classes2.dex */
        public class C3117b implements Function<Boolean, Bitmap> {

            /* renamed from: b */
            public final /* synthetic */ File f9727b;

            public C3117b(File file) {
                this.f9727b = file;
            }

            /* renamed from: a */
            public Bitmap apply(Boolean bool) {
                File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(this.f9727b, C3115y.this.f9724e);
                if (formatDecodeImage2File == null) {
                    return null;
                }
                return GlideUtils.formatAnimAvatarImg(ImageUtils.m10333c(formatDecodeImage2File), Color.parseColor(C3115y.this.f9725f ? "#FF5252" : "#527DFF"));
            }
        }

        public C3115y(SVGADynamicEntity eVar, Context context, String str, String str2, boolean z) {
            this.f9721b = eVar;
            this.f9722c = context;
            this.f9723d = str;
            this.f9724e = str2;
            this.f9725f = z;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            Observable.m503a(true).m484c(new C3117b(file)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3116a());
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f9721b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9722c, R$drawable.fq_ic_placeholder_avatar)), this.f9723d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f9721b.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(this.f9722c, R$drawable.fq_ic_placeholder_avatar)), this.f9723d);
        }
    }

    /* renamed from: com.slzhibo.library.utils.GlideUtils$z */
    /* loaded from: classes2.dex */
    public static class C3118z extends SimpleTarget<File> {

        /* renamed from: b */
        public final /* synthetic */ OnGlideDownloadCallback f9729b;

        /* renamed from: c */
        public final /* synthetic */ String f9730c;

        public C3118z(OnGlideDownloadCallback cVar, String str) {
            this.f9729b = cVar;
            this.f9730c = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.saveFileByLocalCache(this.f9730c, file, this.f9729b);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            OnGlideDownloadCallback cVar = this.f9729b;
            if (cVar != null) {
                cVar.onLoadFailed(drawable);
            }
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            OnGlideDownloadCallback cVar = this.f9729b;
            if (cVar != null) {
                cVar.onLoadStarted(drawable);
            }
        }
    }

    public static String cacheMapGet(String str) {
        return cacheMap.get(formatImgUrlMD5(str));
    }

    public static void cacheMapPut(String str, File file) {
        cacheMap.put(formatImgUrlMD5(str), file.getAbsolutePath());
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
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x0036, Exception -> 0x003a
            r1.<init>(r5)     // Catch: all -> 0x0036, Exception -> 0x003a
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: all -> 0x0030, Exception -> 0x0033
            r5.<init>(r6)     // Catch: all -> 0x0030, Exception -> 0x0033
            r2 = 5000(0x1388, float:7.006E-42)
            byte[] r2 = new byte[r2]     // Catch: Exception -> 0x002e, all -> 0x0055
        L_0x000f:
            int r3 = r1.read(r2)     // Catch: Exception -> 0x002e, all -> 0x0055
            r4 = -1
            if (r3 == r4) goto L_0x001a
            r5.write(r2)     // Catch: Exception -> 0x002e, all -> 0x0055
            goto L_0x000f
        L_0x001a:
            r5.flush()     // Catch: Exception -> 0x002e, all -> 0x0055
            r1.close()     // Catch: Exception -> 0x0021
            goto L_0x0025
        L_0x0021:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0025:
            r5.close()     // Catch: Exception -> 0x0029
            goto L_0x002d
        L_0x0029:
            r5 = move-exception
            r5.printStackTrace()
        L_0x002d:
            return r6
        L_0x002e:
            r6 = move-exception
            goto L_0x003d
        L_0x0030:
            r6 = move-exception
            r5 = r0
            goto L_0x0056
        L_0x0033:
            r6 = move-exception
            r5 = r0
            goto L_0x003d
        L_0x0036:
            r6 = move-exception
            r5 = r0
            r1 = r5
            goto L_0x0056
        L_0x003a:
            r6 = move-exception
            r5 = r0
            r1 = r5
        L_0x003d:
            r6.printStackTrace()     // Catch: all -> 0x0055
            if (r1 == 0) goto L_0x004a
            r1.close()     // Catch: Exception -> 0x0046
            goto L_0x004a
        L_0x0046:
            r6 = move-exception
            r6.printStackTrace()
        L_0x004a:
            if (r5 == 0) goto L_0x0054
            r5.close()     // Catch: Exception -> 0x0050
            goto L_0x0054
        L_0x0050:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0054:
            return r0
        L_0x0055:
            r6 = move-exception
        L_0x0056:
            if (r1 == 0) goto L_0x0060
            r1.close()     // Catch: Exception -> 0x005c
            goto L_0x0060
        L_0x005c:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0060:
            if (r5 == 0) goto L_0x006a
            r5.close()     // Catch: Exception -> 0x0066
            goto L_0x006a
        L_0x0066:
            r5 = move-exception
            r5.printStackTrace()
        L_0x006a:
            goto L_0x006c
        L_0x006b:
            throw r6
        L_0x006c:
            goto L_0x006b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.decodeImageFile(java.io.File, java.io.File):java.io.File");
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
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x0040, Exception -> 0x0044
            r1.<init>(r7)     // Catch: all -> 0x0040, Exception -> 0x0044
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: all -> 0x003a, Exception -> 0x003d
            r7.<init>(r8)     // Catch: all -> 0x003a, Exception -> 0x003d
            r2 = 5000(0x1388, float:7.006E-42)
            byte[] r2 = new byte[r2]     // Catch: Exception -> 0x0038, all -> 0x005f
        L_0x000f:
            int r3 = r1.read(r2)     // Catch: Exception -> 0x0038, all -> 0x005f
            r4 = -1
            if (r3 == r4) goto L_0x0024
            r3 = 0
            r4 = r2[r3]     // Catch: Exception -> 0x0038, all -> 0x005f
            r5 = 1
            r6 = r2[r5]     // Catch: Exception -> 0x0038, all -> 0x005f
            r2[r3] = r6     // Catch: Exception -> 0x0038, all -> 0x005f
            r2[r5] = r4     // Catch: Exception -> 0x0038, all -> 0x005f
            r7.write(r2)     // Catch: Exception -> 0x0038, all -> 0x005f
            goto L_0x000f
        L_0x0024:
            r7.flush()     // Catch: Exception -> 0x0038, all -> 0x005f
            r1.close()     // Catch: Exception -> 0x002b
            goto L_0x002f
        L_0x002b:
            r0 = move-exception
            r0.printStackTrace()
        L_0x002f:
            r7.close()     // Catch: Exception -> 0x0033
            goto L_0x0037
        L_0x0033:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0037:
            return r8
        L_0x0038:
            r8 = move-exception
            goto L_0x0047
        L_0x003a:
            r8 = move-exception
            r7 = r0
            goto L_0x0060
        L_0x003d:
            r8 = move-exception
            r7 = r0
            goto L_0x0047
        L_0x0040:
            r8 = move-exception
            r7 = r0
            r1 = r7
            goto L_0x0060
        L_0x0044:
            r8 = move-exception
            r7 = r0
            r1 = r7
        L_0x0047:
            r8.printStackTrace()     // Catch: all -> 0x005f
            if (r1 == 0) goto L_0x0054
            r1.close()     // Catch: Exception -> 0x0050
            goto L_0x0054
        L_0x0050:
            r8 = move-exception
            r8.printStackTrace()
        L_0x0054:
            if (r7 == 0) goto L_0x005e
            r7.close()     // Catch: Exception -> 0x005a
            goto L_0x005e
        L_0x005a:
            r7 = move-exception
            r7.printStackTrace()
        L_0x005e:
            return r0
        L_0x005f:
            r8 = move-exception
        L_0x0060:
            if (r1 == 0) goto L_0x006a
            r1.close()     // Catch: Exception -> 0x0066
            goto L_0x006a
        L_0x0066:
            r0 = move-exception
            r0.printStackTrace()
        L_0x006a:
            if (r7 == 0) goto L_0x0074
            r7.close()     // Catch: Exception -> 0x0070
            goto L_0x0074
        L_0x0070:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0074:
            goto L_0x0076
        L_0x0075:
            throw r8
        L_0x0076:
            goto L_0x0075
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.decodeImageS1File(java.io.File, java.io.File):java.io.File");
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
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x004d, Exception -> 0x0051
            r1.<init>(r9)     // Catch: all -> 0x004d, Exception -> 0x0051
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: all -> 0x0047, Exception -> 0x004a
            r9.<init>(r10)     // Catch: all -> 0x0047, Exception -> 0x004a
            r2 = 1
            byte[] r2 = new byte[r2]     // Catch: Exception -> 0x0045, all -> 0x006c
            r3 = -1
            r4 = -1
        L_0x0010:
            int r5 = r1.read(r2)     // Catch: Exception -> 0x0045, all -> 0x006c
            if (r5 == r3) goto L_0x0031
            r6 = 0
            if (r4 != r3) goto L_0x0020
            r4 = r2[r6]     // Catch: Exception -> 0x0045, all -> 0x006c
            r2 = 4096(0x1000, float:5.74E-42)
            byte[] r2 = new byte[r2]     // Catch: Exception -> 0x0045, all -> 0x006c
            goto L_0x0010
        L_0x0020:
            byte[] r7 = new byte[r5]     // Catch: Exception -> 0x0045, all -> 0x006c
        L_0x0022:
            if (r6 >= r5) goto L_0x002d
            r8 = r2[r6]     // Catch: Exception -> 0x0045, all -> 0x006c
            r8 = r8 ^ r4
            byte r8 = (byte) r8     // Catch: Exception -> 0x0045, all -> 0x006c
            r7[r6] = r8     // Catch: Exception -> 0x0045, all -> 0x006c
            int r6 = r6 + 1
            goto L_0x0022
        L_0x002d:
            r9.write(r7)     // Catch: Exception -> 0x0045, all -> 0x006c
            goto L_0x0010
        L_0x0031:
            r9.flush()     // Catch: Exception -> 0x0045, all -> 0x006c
            r1.close()     // Catch: Exception -> 0x0038
            goto L_0x003c
        L_0x0038:
            r0 = move-exception
            r0.printStackTrace()
        L_0x003c:
            r9.close()     // Catch: Exception -> 0x0040
            goto L_0x0044
        L_0x0040:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0044:
            return r10
        L_0x0045:
            r10 = move-exception
            goto L_0x0054
        L_0x0047:
            r10 = move-exception
            r9 = r0
            goto L_0x006d
        L_0x004a:
            r10 = move-exception
            r9 = r0
            goto L_0x0054
        L_0x004d:
            r10 = move-exception
            r9 = r0
            r1 = r9
            goto L_0x006d
        L_0x0051:
            r10 = move-exception
            r9 = r0
            r1 = r9
        L_0x0054:
            r10.printStackTrace()     // Catch: all -> 0x006c
            if (r1 == 0) goto L_0x0061
            r1.close()     // Catch: Exception -> 0x005d
            goto L_0x0061
        L_0x005d:
            r10 = move-exception
            r10.printStackTrace()
        L_0x0061:
            if (r9 == 0) goto L_0x006b
            r9.close()     // Catch: Exception -> 0x0067
            goto L_0x006b
        L_0x0067:
            r9 = move-exception
            r9.printStackTrace()
        L_0x006b:
            return r0
        L_0x006c:
            r10 = move-exception
        L_0x006d:
            if (r1 == 0) goto L_0x0077
            r1.close()     // Catch: Exception -> 0x0073
            goto L_0x0077
        L_0x0073:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0077:
            if (r9 == 0) goto L_0x0081
            r9.close()     // Catch: Exception -> 0x007d
            goto L_0x0081
        L_0x007d:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0081:
            goto L_0x0083
        L_0x0082:
            throw r10
        L_0x0083:
            goto L_0x0082
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.decodeImageS3File(java.io.File, java.io.File):java.io.File");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File decodeVideoFile(java.io.File r11, java.io.File r12) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x0066, Exception -> 0x006a
            r1.<init>(r11)     // Catch: all -> 0x0066, Exception -> 0x006a
            java.io.FileOutputStream r11 = new java.io.FileOutputStream     // Catch: all -> 0x0060, Exception -> 0x0063
            r11.<init>(r12)     // Catch: all -> 0x0060, Exception -> 0x0063
            int r2 = r1.available()     // Catch: Exception -> 0x005e, all -> 0x0085
            byte[] r2 = new byte[r2]     // Catch: Exception -> 0x005e, all -> 0x0085
            r3 = -1
            r4 = -1
        L_0x0013:
            int r5 = r2.length     // Catch: Exception -> 0x005e, all -> 0x0085
            r6 = 0
            int r5 = r1.read(r2, r6, r5)     // Catch: Exception -> 0x005e, all -> 0x0085
            if (r5 == r3) goto L_0x004a
            if (r4 != r3) goto L_0x0036
            int r4 = r2.length     // Catch: Exception -> 0x005e, all -> 0x0085
            r5 = 1
            int r4 = r4 - r5
            byte[] r7 = new byte[r4]     // Catch: Exception -> 0x005e, all -> 0x0085
            r8 = r2[r6]     // Catch: Exception -> 0x005e, all -> 0x0085
        L_0x0024:
            if (r5 >= r4) goto L_0x0031
            int r9 = r5 + (-1)
            r10 = r2[r5]     // Catch: Exception -> 0x005e, all -> 0x0085
            r10 = r10 ^ r8
            byte r10 = (byte) r10     // Catch: Exception -> 0x005e, all -> 0x0085
            r7[r9] = r10     // Catch: Exception -> 0x005e, all -> 0x0085
            int r5 = r5 + 1
            goto L_0x0024
        L_0x0031:
            r11.write(r7, r6, r4)     // Catch: Exception -> 0x005e, all -> 0x0085
            r4 = r8
            goto L_0x0013
        L_0x0036:
            int r7 = r2.length     // Catch: Exception -> 0x005e, all -> 0x0085
            byte[] r7 = new byte[r7]     // Catch: Exception -> 0x005e, all -> 0x0085
            r8 = 0
        L_0x003a:
            int r9 = r2.length     // Catch: Exception -> 0x005e, all -> 0x0085
            if (r8 >= r9) goto L_0x0046
            r9 = r2[r8]     // Catch: Exception -> 0x005e, all -> 0x0085
            r9 = r9 ^ r4
            byte r9 = (byte) r9     // Catch: Exception -> 0x005e, all -> 0x0085
            r7[r8] = r9     // Catch: Exception -> 0x005e, all -> 0x0085
            int r8 = r8 + 1
            goto L_0x003a
        L_0x0046:
            r11.write(r7, r6, r5)     // Catch: Exception -> 0x005e, all -> 0x0085
            goto L_0x0013
        L_0x004a:
            r11.flush()     // Catch: Exception -> 0x005e, all -> 0x0085
            r1.close()     // Catch: Exception -> 0x0051
            goto L_0x0055
        L_0x0051:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0055:
            r11.close()     // Catch: Exception -> 0x0059
            goto L_0x005d
        L_0x0059:
            r11 = move-exception
            r11.printStackTrace()
        L_0x005d:
            return r12
        L_0x005e:
            r12 = move-exception
            goto L_0x006d
        L_0x0060:
            r12 = move-exception
            r11 = r0
            goto L_0x0086
        L_0x0063:
            r12 = move-exception
            r11 = r0
            goto L_0x006d
        L_0x0066:
            r12 = move-exception
            r11 = r0
            r1 = r11
            goto L_0x0086
        L_0x006a:
            r12 = move-exception
            r11 = r0
            r1 = r11
        L_0x006d:
            r12.printStackTrace()     // Catch: all -> 0x0085
            if (r1 == 0) goto L_0x007a
            r1.close()     // Catch: Exception -> 0x0076
            goto L_0x007a
        L_0x0076:
            r12 = move-exception
            r12.printStackTrace()
        L_0x007a:
            if (r11 == 0) goto L_0x0084
            r11.close()     // Catch: Exception -> 0x0080
            goto L_0x0084
        L_0x0080:
            r11 = move-exception
            r11.printStackTrace()
        L_0x0084:
            return r0
        L_0x0085:
            r12 = move-exception
        L_0x0086:
            if (r1 == 0) goto L_0x0090
            r1.close()     // Catch: Exception -> 0x008c
            goto L_0x0090
        L_0x008c:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0090:
            if (r11 == 0) goto L_0x009a
            r11.close()     // Catch: Exception -> 0x0096
            goto L_0x009a
        L_0x0096:
            r11 = move-exception
            r11.printStackTrace()
        L_0x009a:
            goto L_0x009c
        L_0x009b:
            throw r12
        L_0x009c:
            goto L_0x009b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.decodeVideoFile(java.io.File, java.io.File):java.io.File");
    }

    public static void downloadFile2Drawable(Context context, String str, OnGlideDownloadCallback<Drawable> cVar) {
        if (context != null) {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new C3118z(cVar, str));
        }
    }

    public static Bitmap formatAnimAvatarImg(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return getRoundedCornerBitmap(scaleImage(bitmap, 426, 426), 360);
    }

    public static File formatDecodeImage2File(File file, String str) {
        return formatDecodeImage2File(file, str, false);
    }

    public static String formatDownUrl(String str) {
        if (RegexUtils.m10254a(str)) {
            return str;
        }
        return AppUtils.getImgDownloadURl() + str;
    }

    public static String formatImageName(String str) {
        String str2 = System.currentTimeMillis() + "";
        if (!TextUtils.isEmpty(str)) {
            str2 = MD5Utils.m1145a(str);
        }
        return str2 + Checker.WEBP;
    }

    public static String formatImgUrlMD5(String str) {
        return MD5Utils.m1145a(str);
    }

    public static RequestOptions geLoadWebpImageOptions(@DrawableRes int i) {
        CenterCrop centerCrop = new CenterCrop();
        return getBaseRequestOptions().optionalTransform(centerCrop).optionalTransform(WebpDrawable.class, new WebpDrawableTransformation(centerCrop)).placeholder(i);
    }

    public static RequestOptions getBaseRequestOptions() {
        return new RequestOptions().skipMemoryCache(false).diskCacheStrategy(DiskCacheStrategy.ALL);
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

    public static SVGADynamicEntity getCarSVGADynamicEntity(Context context, String str, String str2, String str3, String str4) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(30.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setTextSize(30.0f);
        textPaint2.setColor(-1);
        textPaint2.setFakeBoldText(true);
        SVGADynamicEntity eVar = new SVGADynamicEntity();
        Bitmap a = ImageUtils.m10339a(ContextCompat.getDrawable(context, AppUtils.getUserGradeBgDrawableRes(str3)));
        Bitmap a2 = ImageUtils.m10339a(ContextCompat.getDrawable(context, AppUtils.getUserGradeIconResource(true, NumberUtils.string2int(str3))));
        eVar.m2820a(context.getString(R$string.fq_car_anim_enter_tips, AppUtils.formatUserNickName(str2), str4), textPaint, "img_19");
        eVar.m2820a(str3, textPaint2, "img_146");
        eVar.m2821a(a, "img_144");
        eVar.m2821a(a2, "img_159");
        if (!isValidContextForGlide(context)) {
            eVar.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), "img_21");
            return eVar;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new C3105s(eVar, context, "img_21"));
            return eVar;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new C3106t(eVar, context, "img_21", str));
            return eVar;
        }
    }

    public static RequestOptions getCircleImageOptions() {
        return getBaseRequestOptions().centerCrop().circleCrop();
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

    public static SVGADynamicEntity getFirstKillSVGADynamicEntity(Context context, String str, boolean z) {
        SVGADynamicEntity eVar = new SVGADynamicEntity();
        if (!isValidContextForGlide(context)) {
            eVar.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), "img_14");
            return eVar;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new C3114x(eVar, context, "img_14", z));
            return eVar;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new C3115y(eVar, context, "img_14", str, z));
            return eVar;
        }
    }

    public static RequestOptions getGrayImageOptions(@DrawableRes int i) {
        return getBaseRequestOptions().transform(new GrayscaleTransformation()).placeholder(i);
    }

    public static SVGADynamicEntity getGuardSVGADynamicEntity(Context context, String str, String str2, String str3, String str4) {
        String str5 = TextUtils.equals(str4, "3") ? "#FFD171" : "#8AEEFF";
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(30.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(Color.parseColor(str5));
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setTextSize(30.0f);
        textPaint2.setColor(-1);
        textPaint2.setFakeBoldText(true);
        SVGADynamicEntity eVar = new SVGADynamicEntity();
        Bitmap a = ImageUtils.m10339a(ContextCompat.getDrawable(context, AppUtils.getUserGradeBgDrawableRes(str3)));
        Bitmap a2 = ImageUtils.m10339a(ContextCompat.getDrawable(context, AppUtils.getUserGradeIconResource(true, NumberUtils.string2int(str3))));
        Bitmap a3 = ImageUtils.m10339a(ContextCompat.getDrawable(context, TextUtils.equals(str4, "3") ? R$drawable.fq_ic_live_msg_year_guard : R$drawable.fq_ic_live_msg_mouth_guard));
        eVar.m2820a(C5970b0.m1622a(str2, 5), textPaint, "img_1410");
        eVar.m2820a(context.getString(R$string.fq_go_to_index), textPaint2, "img_1409");
        eVar.m2820a(str3, textPaint2, "img_1088");
        eVar.m2821a(a, "img_1076");
        if (TextUtils.equals(str4, "3")) {
            eVar.m2821a(a2, "img_1607");
        } else {
            eVar.m2821a(a2, "img_1474");
        }
        eVar.m2821a(a3, "img_1077");
        if (!isValidContextForGlide(context)) {
            eVar.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), "img_68");
            return eVar;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new C3101q(eVar, context, "img_68"));
            return eVar;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new C3102r(eVar, context, "img_68", str));
            return eVar;
        }
    }

    public static RequestOptions getLoadImageBlurOptions() {
        return getBaseRequestOptions().transform(new CenterCrop(), new BlurTransformation(25, 6));
    }

    public static RequestOptions getLoadImageOptions() {
        return getBaseRequestOptions().centerCrop();
    }

    public static RequestOptions getLoadImageRoundedCornersOptions(RoundedCornersTransformation.CornerType cornerType, int i) {
        return getBaseRequestOptions().transform(new CenterCrop(), new RoundedCornersTransformation(ConvertUtils.m10356a(i), 0, cornerType));
    }

    public static Drawable getLocalCacheFile2Drawable(String str) {
        if (TextUtils.isEmpty(str) || !isLocalCachePath(str)) {
            return null;
        }
        String cacheMapGet = cacheMapGet(str);
        if (!C6014k.m1338h(cacheMapGet)) {
            return null;
        }
        return new BitmapDrawable(Utils.m21318c().getResources(), cacheMapGet);
    }

    public static SVGADynamicEntity getNobilitySVGADynamicEntity(Context context, String str, String str2, int i) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(23.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(-1);
        SVGADynamicEntity eVar = new SVGADynamicEntity();
        eVar.m2820a(AppUtils.formatUserNickName(str2), textPaint, "name");
        if (!isValidContextForGlide(context)) {
            eVar.m2821a(ImageUtils.m10339a(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), "border2");
            return eVar;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new C3109u(eVar, context, "border2"));
            return eVar;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new C3111w(eVar, context, "border2", str));
            return eVar;
        }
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

    public static boolean isEncryptionAvatarUrl(String str) {
        return !TextUtils.isEmpty(str) && (str.contains("_s1") || str.contains("_s3") || str.contains("mback"));
    }

    public static boolean isLocalCachePath(String str) {
        Map<String, String> map = cacheMap;
        if (map == null) {
            return false;
        }
        String str2 = map.get(formatImgUrlMD5(str));
        return !TextUtils.isEmpty(str2) && str2.contains(formatImageName(str));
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

    public static void loadAdBannerImageForRoundView(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (!TextUtils.isEmpty(str)) {
            String f = C6014k.m1340f(str);
            if (f.contains("gif")) {
                loadGifImage(context, imageView, str, i);
            } else if (f.contains("webp")) {
                loadWebpImage(context, imageView, str, i);
            } else {
                loadImage(context, imageView, str, i);
            }
        } else {
            imageView.setImageResource(i);
        }
    }

    public static void loadAvatar(Context context, ImageView imageView, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(Integer.valueOf(i)).apply((BaseRequestOptions<?>) getCircleImageOptions()).into(imageView);
        }
    }

    public static void loadAvatarByObservable(Context context, ImageView imageView, File file, @DrawableRes int i, String str) {
        if (isValidContextForGlide(context)) {
            Observable.m503a(true).m484c(new C3093i(file, str)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3091h(imageView, i, str, context));
        }
    }

    public static void loadGifImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToGifImage(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToGifImage(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new C3090g0(imageView, i, context, formatDownUrl));
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadGifImgByObservable(Context context, ImageView imageView, File file, @DrawableRes int i, String str) {
        if (isValidContextForGlide(context)) {
            Observable.m503a(true).m484c(new C3089g(file, str)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3087f(imageView, i, str, context));
        }
    }

    public static void loadGrayImgByObservable(Context context, ImageView imageView, File file, @DrawableRes int i, String str) {
        if (isValidContextForGlide(context)) {
            Observable.m503a(true).m484c(new C3085e(file, str)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3083d(imageView, i, str, context));
        }
    }

    public static void loadImage(Context context, ImageView imageView, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(Integer.valueOf(i)).centerCrop().into(imageView);
        }
    }

    public static void loadImageBlur(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByBlur(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByBlur(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new C3086e0(imageView, i, context, formatDownUrl));
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadImageBlurByObservable(Context context, ImageView imageView, File file, @DrawableRes int i, String str) {
        if (!isValidContextForGlide(context)) {
            imageView.setImageResource(i);
        } else {
            Observable.m503a(true).m484c(new C3099o(file, str)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3098n(imageView, i, str, context));
        }
    }

    public static void loadImageByGray(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByGray(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByGray(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new C3084d0(imageView, i, context, formatDownUrl));
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadImageByObservable(Fragment fragment, ImageView imageView, File file, @DrawableRes int i, String str) {
        if (isValidContextForGlide(fragment)) {
            Observable.m503a(true).m484c(new C3077a(file, str)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3092h0(imageView, i, str, fragment));
        }
    }

    public static void loadImageNormal(Context context, ImageView imageView, String str) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply((BaseRequestOptions<?>) getBaseRequestOptions()).into(imageView);
        }
    }

    public static void loadImgByObservable(Context context, ImageView imageView, File file, @DrawableRes int i, String str) {
        loadImgByObservable(context, imageView, file, i, str, false);
    }

    public static void loadLivingGif(Context context, ImageView imageView) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asGif().load(Integer.valueOf(R$drawable.fq_ic_living_icon_circle_gif_2)).placeholder(R$drawable.fq_ic_living_icon_circle).into(imageView);
        }
    }

    public static void loadLocalImage(Context context, ImageView imageView, Object obj, int i, @DrawableRes int i2) {
        Glide.with(context).load(obj).apply((BaseRequestOptions<?>) getBaseRequestOptions().format(DecodeFormat.PREFER_RGB_565).override(imageView.getWidth()).transform(new CenterCrop(), new RoundedCornersTransformation(ConvertUtils.m10356a(i), 0)).placeholder(i2)).into(imageView);
    }

    public static void loadMatisseGifImage(Context context, ImageView imageView, Uri uri, int i, int i2) {
        Glide.with(context).asGif().load(uri).apply((BaseRequestOptions<?>) getBaseRequestOptions().fitCenter().override(i, i2).priority(Priority.HIGH)).into(imageView);
    }

    public static void loadMatisseImage(Context context, ImageView imageView, Uri uri, int i, int i2) {
        Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions<?>) getBaseRequestOptions().fitCenter().override(i, i2).priority(Priority.HIGH)).into(imageView);
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, String str, int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply((BaseRequestOptions<?>) getLoadImageRoundedCornersOptions(RoundedCornersTransformation.CornerType.ALL, i)).into(imageView);
        }
    }

    public static void loadRoundCornersImgByObservable(Context context, ImageView imageView, File file, int i, @DrawableRes int i2, String str) {
        loadRoundCornersImgByObservable(context, imageView, file, i, i2, str, RoundedCornersTransformation.CornerType.ALL, false);
    }

    public static void loadTargetToGifImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(context).asGif().load(str).apply((BaseRequestOptions<?>) getBaseRequestOptions().centerCrop().placeholder(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImage(Context context, ImageView imageView, @DrawableRes int i) {
        try {
            Glide.with(context).asBitmap().load(Integer.valueOf(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImageByBlur(Context context, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getLoadImageBlurOptions(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImageByCircle(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
            } else {
                Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getCircleImageOptions(i)).into(imageView);
            }
        }
    }

    public static void loadTargetToImageByGray(Context context, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getGrayImageOptions(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImageByRoundCorners(Context context, ImageView imageView, String str, int i, @DrawableRes int i2, RoundedCornersTransformation.CornerType cornerType) {
        try {
            Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getLoadImageRoundedCornersOptions(cornerType, i, i2)).listener(new C3100p(imageView, i2)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i2);
        }
    }

    public static void loadWebpImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            Glide.with(context).load(formatDownUrl(str)).apply((BaseRequestOptions<?>) geLoadWebpImageOptions(i)).into(imageView);
        }
    }

    public static void saveFileByLocalCache(String str, File file, OnGlideDownloadCallback<Drawable> cVar) {
        Observable.m503a(formatDecodeImage2File(file, str)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3078a0(cVar, str));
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

    public static File formatDecodeImage2File(File file, String str, boolean z) {
        String str2 = PathUtils.m10258a() + File.separator + "imgCache";
        FileUtils.m10348a(str2);
        File file2 = new File(str2, formatImageName(str));
        if (file2.exists()) {
            return file2;
        }
        if (z) {
            return decodeVideoFile(file, file2);
        }
        return decodeImage(str, file, file2);
    }

    public static RequestOptions getCircleImageOptions(@DrawableRes int i) {
        return getCircleImageOptions().placeholder(i);
    }

    public static void loadImgByObservable(Context context, ImageView imageView, File file, @DrawableRes int i, String str, boolean z) {
        if (isValidContextForGlide(context)) {
            Observable.m503a(true).m484c(new C3081c(file, str, z)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3079b(imageView, i, str, context));
        }
    }

    public static void loadRoundCornersImgByObservable(Context context, ImageView imageView, File file, int i, @DrawableRes int i2, String str, RoundedCornersTransformation.CornerType cornerType, boolean z) {
        if (!isValidContextForGlide(context)) {
            imageView.setImageResource(i2);
        } else {
            Observable.m503a(true).m484c(new C3097m(file, str, z)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3096l(imageView, i2, str, context, i, cornerType));
        }
    }

    public static Bitmap formatAnimAvatarImg(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        return getBorderBitmap(scaleImage(bitmap, 426, 426), ConvertUtils.m10356a(12.0f), i);
    }

    public static RequestOptions getCircleImageOptions(float f, int i, @DrawableRes int i2) {
        return getCircleImageOptions(i2).transform(new GlideCircleBorderTransform(f, i));
    }

    public static RequestOptions getLoadImageBlurOptions(@DrawableRes int i) {
        return getLoadImageBlurOptions().placeholder(i);
    }

    public static RequestOptions getLoadImageOptions(@DrawableRes int i) {
        return getLoadImageOptions().placeholder(i);
    }

    public static RequestOptions getLoadImageRoundedCornersOptions(RoundedCornersTransformation.CornerType cornerType, int i, @DrawableRes int i2) {
        return getLoadImageRoundedCornersOptions(cornerType, i).placeholder(i2);
    }

    public static boolean isValidContextForGlide(Fragment fragment) {
        return (fragment == null || fragment.getActivity() == null || fragment.getActivity().isFinishing()) ? false : true;
    }

    public static Bitmap formatAnimAvatarImg(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        return getRoundedCornerBitmap(scaleImage(bitmap, i, i2), 360);
    }

    public static RequestOptions getLoadImageOptions(int i, int i2) {
        return getLoadImageOptions().override(i, i2);
    }

    public static void loadAvatar(Fragment fragment, ImageView imageView, String str) {
        loadAvatar(fragment, imageView, str, R$drawable.fq_ic_placeholder_avatar);
    }

    public static void loadAvatarByObservable(Context context, ImageView imageView, final File file, @DrawableRes int i, int i2, int i3, final String str) {
        if (!isValidContextForGlide(context)) {
            imageView.setImageResource(i);
        } else {
            Observable.m503a(true).m484c(new Function() { // from class: e.t.a.i.a
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    File formatDecodeImage2File;
                    Boolean bool = (Boolean) obj;
                    formatDecodeImage2File = GlideUtils.formatDecodeImage2File(file, str);
                    return formatDecodeImage2File;
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C3094j(imageView, i, str, context, i2, i3));
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        loadImage(context, imageView, str, i, false);
    }

    public static RequestOptions getLoadImageOptions(int i, int i2, Drawable drawable) {
        return getLoadImageOptions(i, i2).override(i, i2).placeholder(drawable);
    }

    public static void loadAvatar(Context context, ImageView imageView, String str) {
        loadAvatar(context, imageView, str, R$drawable.fq_ic_placeholder_avatar);
    }

    public static void loadImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        if (isValidContextForGlide(fragment)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImage(fragment, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImage(fragment, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(fragment).asFile().load(formatDownUrl).into((RequestBuilder<File>) new C3080b0(imageView, i, fragment, formatDownUrl));
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadTargetToImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getLoadImageOptions(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadAvatar(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        loadAvatar(fragment.getContext(), imageView, str, i);
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, File file, int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(file).apply((BaseRequestOptions<?>) getLoadImageRoundedCornersOptions(RoundedCornersTransformation.CornerType.ALL, i)).into(imageView);
        }
    }

    public static void loadAdBannerImageForRoundView(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        if (!TextUtils.isEmpty(str)) {
            String f = C6014k.m1340f(str);
            if (f.contains("gif")) {
                loadGifImage(fragment, imageView, str, i);
            } else if (f.contains("webp")) {
                loadWebpImage(fragment, imageView, str, i);
            } else {
                loadImage(fragment, imageView, str, i);
            }
        } else {
            imageView.setImageResource(i);
        }
    }

    public static void loadAvatar(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            imageView.setImageResource(i);
            String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByCircle(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByCircle(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new C3095k(imageView, i, context, formatDownUrl));
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadTargetToImageByCircle(Context context, ImageView imageView, String str, int i, int i2, @DrawableRes int i3) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i3);
            } else {
                Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getCircleImageOptions(i, i2, i3)).into(imageView);
            }
        }
    }

    public static void loadWebpImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        if (isValidContextForGlide(fragment)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            Glide.with(fragment).load(formatDownUrl(str)).apply((BaseRequestOptions<?>) geLoadWebpImageOptions(i)).into(imageView);
        }
    }

    public static void loadLocalImage(Context context, ImageView imageView, Object obj) {
        Glide.with(context).load(obj).apply((BaseRequestOptions<?>) getBaseRequestOptions().format(DecodeFormat.PREFER_RGB_565).override(imageView.getWidth()).transform(new CenterCrop())).into(imageView);
    }

    public static void loadRoundCornersImage(Fragment fragment, ImageView imageView, String str, int i, @DrawableRes int i2) {
        loadRoundCornersImage(fragment.getContext(), imageView, str, i, i2);
    }

    public static void loadTargetToImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(fragment).asBitmap().load(str).apply((BaseRequestOptions<?>) getLoadImageOptions(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadGifImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        loadGifImage(fragment.getContext(), imageView, str, i);
    }

    public static void loadImageBlur(Context context, ImageView imageView, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(Integer.valueOf(i)).apply((BaseRequestOptions<?>) getLoadImageBlurOptions()).into(imageView);
        }
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, String str, int i, @DrawableRes int i2) {
        loadRoundCornersImage(context, imageView, str, i, i2, RoundedCornersTransformation.CornerType.ALL, false);
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, String str, int i, @DrawableRes int i2, RoundedCornersTransformation.CornerType cornerType, boolean z) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
                return;
            }
            imageView.setImageResource(i2);
            String formatDownUrl = formatDownUrl(str);
            if (!z && !isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByRoundCorners(context, imageView, formatDownUrl, i, i2, cornerType);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByRoundCorners(context, imageView, cacheMapGet(formatDownUrl), i, i2, cornerType);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new C3088f0(imageView, i2, context, i, formatDownUrl, cornerType, z));
                } catch (Exception unused) {
                    imageView.setImageResource(i2);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i2);
                }
            }
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str, @DrawableRes int i, boolean z) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            String formatDownUrl = formatDownUrl(str);
            if (!z && !isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImage(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImage(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new C3082c0(imageView, i, context, formatDownUrl, z));
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadAvatar(Context context, ImageView imageView, String str, int i, int i2) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
            } else if (!isEncryptionAvatarUrl(str)) {
                loadTargetToImageByCircle(context, imageView, str, i, i2, R$drawable.fq_ic_placeholder_avatar_white);
            } else if (isLocalCachePath(str)) {
                loadTargetToImageByCircle(context, imageView, cacheMapGet(str), i, i2, R$drawable.fq_ic_placeholder_avatar_white);
            } else {
                try {
                    Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new C3110v(imageView, context, i, i2, str));
                } catch (Exception unused) {
                    imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
                }
            }
        }
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, @DrawableRes int i, int i2, RoundedCornersTransformation.CornerType cornerType) {
        Glide.with(context).asBitmap().load(Integer.valueOf(i)).apply((BaseRequestOptions<?>) getLoadImageRoundedCornersOptions(cornerType, i2)).into(imageView);
    }

    public static void loadImage(Context context, ImageView imageView, String str) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply((BaseRequestOptions<?>) getLoadImageOptions()).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str, int i, int i2) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply((BaseRequestOptions<?>) getLoadImageOptions(i, i2)).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, Uri uri, Drawable drawable, int i, int i2) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions<?>) getLoadImageOptions(i, i2, drawable)).into(imageView);
        }
    }
}
