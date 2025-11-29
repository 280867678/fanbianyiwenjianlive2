package com.seven.movie.dialog.mvp.adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.DrawableImageViewTarget;
import com.bumptech.glide.request.transition.Transition;
import com.jess.arms.HGlideUrl;
import com.jess.arms.http.imageloader.glide.GlideApp;
import com.jess.arms.http.imageloader.glide.GlideRequest;
import com.jess.arms.http.imageloader.glide.ProgressInterceptor;
import com.jess.arms.http.imageloader.glide.ProgressListener;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.interfaces.XPopupImageLoader;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.widget.PagerImgLoadingView;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonsdk.imgaEngine.config.CommonImageConfigImpl;
import com.slzhibo.library.p115ui.view.widget.matisse.internal.loader.AlbumLoader;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/dialog/mvp/adapter/XPopupImgLoader;", "Lcom/lxj/xpopup/interfaces/XPopupImageLoader;", "()V", "cleanCache", "", "context", "Landroid/content/Context;", "view", "Landroid/widget/ImageView;", "getImageFile", "Ljava/io/File;", AlbumLoader.COLUMN_URI, "", "loadImage", "position", "", "pagerImgLoadingView", "Lcom/lxj/xpopup/widget/PagerImgLoadingView;", "releaseMemory", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class XPopupImgLoader implements XPopupImageLoader {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [T, java.lang.String] */
    @Override // com.lxj.xpopup.interfaces.XPopupImageLoader
    public void loadImage(int i, @NotNull Object uri, @NotNull final PagerImgLoadingView pagerImgLoadingView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(pagerImgLoadingView, "pagerImgLoadingView");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String imgUrlOutside = HImageConfig.getImgUrlOutside(uri.toString());
        T t = imgUrlOutside;
        if (imgUrlOutside == null) {
            t = "";
        }
        objectRef.element = t;
        objectRef.element = ((String) objectRef.element) + "#progress";
        HGlideUrl hGlideUrl = new HGlideUrl((String) objectRef.element);
        ProgressInterceptor.addListener((String) objectRef.element, new ProgressListener() { // from class: com.seven.movie.dialog.mvp.adapter.XPopupImgLoader$loadImage$1
            @Override // com.jess.arms.http.imageloader.glide.ProgressListener
            public void onProgress(int i2, boolean z) {
                PagerImgLoadingView.this.showLoading(true);
                if (z) {
                    PagerImgLoadingView.this.setProgress(i2);
                }
            }

            @Override // com.jess.arms.http.imageloader.glide.ProgressListener
            public void onSuccess() {
                PagerImgLoadingView.this.showLoading(false);
            }

            @Override // com.jess.arms.http.imageloader.glide.ProgressListener
            public void onLoadFailed() {
                PagerImgLoadingView.this.showLoading(false);
                PhotoView pvImg = PagerImgLoadingView.this.getPvImg();
                if (pvImg != null) {
                    pvImg.setImageResource(C4053R.mipmap.plh_failure_pic);
                }
            }

            @Override // com.jess.arms.http.imageloader.glide.ProgressListener
            public void isObtainTotalLength(boolean z, boolean z2) {
                if (z && z2) {
                    PagerImgLoadingView.this.cancelAnimation();
                }
            }
        });
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        Intrinsics.checkNotNull(topActivity);
        Intrinsics.checkNotNullExpressionValue(topActivity, "AppManager.getAppManager().topActivity!!");
        AppManager appManager2 = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager2, "AppManager.getAppManager()");
        Activity topActivity2 = appManager2.getTopActivity();
        Intrinsics.checkNotNull(topActivity2);
        GlideRequest<Drawable> apply = GlideApp.with(topActivity2).load((Object) hGlideUrl).thumbnail(new RequestBuilder[0]).apply((BaseRequestOptions<?>) new RequestOptions().override((int) DeviceUtils.getScreenWidth(topActivity)).format(DecodeFormat.PREFER_RGB_565));
        final PhotoView pvImg = pagerImgLoadingView.getPvImg();
        apply.into((GlideRequest<Drawable>) new DrawableImageViewTarget(pvImg) { // from class: com.seven.movie.dialog.mvp.adapter.XPopupImgLoader$loadImage$2
            @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
            public void onLoadFailed(@Nullable Drawable drawable) {
                super.onLoadFailed(drawable);
                ProgressListener progressListener = ProgressInterceptor.LISTENER_MAP.get((String) Ref.ObjectRef.this.element);
                if (progressListener != null) {
                    progressListener.onLoadFailed();
                }
                ProgressInterceptor.removeListener((String) Ref.ObjectRef.this.element);
            }

            @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.ViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
            public void onLoadStarted(@Nullable Drawable drawable) {
                super.onLoadStarted(drawable);
                pagerImgLoadingView.showLoading(true);
                pagerImgLoadingView.showSpinLoading();
            }

            public void onResourceReady(@NotNull Drawable resource, @Nullable Transition<? super Drawable> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                super.onResourceReady((XPopupImgLoader$loadImage$2) resource, (Transition<? super XPopupImgLoader$loadImage$2>) transition);
                ProgressListener progressListener = ProgressInterceptor.LISTENER_MAP.get((String) Ref.ObjectRef.this.element);
                if (progressListener != null) {
                    progressListener.onSuccess();
                }
                ProgressInterceptor.removeListener((String) Ref.ObjectRef.this.element);
            }
        });
    }

    @Override // com.lxj.xpopup.interfaces.XPopupImageLoader
    @Nullable
    public File getImageFile(@NotNull Context context, @NotNull Object uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            return Glide.with(context).downloadOnly().load(uri).submit().get();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.lxj.xpopup.interfaces.XPopupImageLoader
    public void cleanCache(@NotNull Context context, @NotNull ImageView view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        XPopupImageLoader.CC.$default$cleanCache(this, context, view);
        ArmsUtils.obtainAppComponentFromContext(context).imageLoader().clear(context, CommonImageConfigImpl.builder().imageView(view).isClearMemory(true).build());
    }

    @Override // com.lxj.xpopup.interfaces.XPopupImageLoader
    public void releaseMemory(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        XPopupImageLoader.CC.$default$releaseMemory(this, context);
        Observable.just(0).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Integer>() { // from class: com.seven.movie.dialog.mvp.adapter.XPopupImgLoader$releaseMemory$1
            public final void accept(Integer num) {
                Glide.get(context).clearMemory();
            }
        });
    }
}
