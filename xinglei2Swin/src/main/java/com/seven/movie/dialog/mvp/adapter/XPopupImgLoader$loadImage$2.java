package com.seven.movie.dialog.mvp.adapter;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.request.target.DrawableImageViewTarget;
import com.bumptech.glide.request.transition.Transition;
import com.jess.arms.http.imageloader.glide.ProgressInterceptor;
import com.jess.arms.http.imageloader.glide.ProgressListener;
import com.lxj.xpopup.widget.PagerImgLoadingView;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue.MetaData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0010\u0010\n\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0005\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"com/seven/movie/dialog/mvp/adapter/XPopupImgLoader$loadImage$2", "Lcom/bumptech/glide/request/target/DrawableImageViewTarget;", "onLoadFailed", "", "errorDrawable", "Landroid/graphics/drawable/Drawable;", "onLoadStarted", "placeholder", "onResourceReady", "resource", "transition", "Lcom/bumptech/glide/request/transition/Transition;", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class XPopupImgLoader$loadImage$2 extends DrawableImageViewTarget {
    final /* synthetic */ PagerImgLoadingView $pagerImgLoadingView;
    final /* synthetic */ ObjectRef $url;

    XPopupImgLoader$loadImage$2(ObjectRef objectRef, PagerImgLoadingView pagerImgLoadingView, ImageView imageView) {
        this.$url = objectRef;
        this.$pagerImgLoadingView = pagerImgLoadingView;
        super(imageView);
    }

    public void onLoadFailed(@Nullable Drawable drawable) {
        super.onLoadFailed(drawable);
        ProgressListener progressListener = (ProgressListener) ProgressInterceptor.LISTENER_MAP.get((String) this.$url.element);
        if (progressListener != null) {
            progressListener.onLoadFailed();
        }
        ProgressInterceptor.removeListener((String) this.$url.element);
    }

    public void onLoadStarted(@Nullable Drawable drawable) {
        super.onLoadStarted(drawable);
        this.$pagerImgLoadingView.showLoading(Boolean.valueOf(true));
        this.$pagerImgLoadingView.showSpinLoading();
    }

    public void onResourceReady(@NotNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
        Intrinsics.checkNotNullParameter(drawable, MetaData.RESOURCE);
        super.onResourceReady(drawable, transition);
        ProgressListener progressListener = (ProgressListener) ProgressInterceptor.LISTENER_MAP.get((String) this.$url.element);
        if (progressListener != null) {
            progressListener.onSuccess();
        }
        ProgressInterceptor.removeListener((String) this.$url.element);
    }
}
