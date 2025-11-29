package com.seven.movie.dialog.mvp.adapter;

import com.jess.arms.http.imageloader.glide.ProgressListener;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.widget.PagerImgLoadingView;
import com.seven.movie.commonres.R$mipmap;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\r"}, d2 = {"com/seven/movie/dialog/mvp/adapter/XPopupImgLoader$loadImage$1", "Lcom/jess/arms/http/imageloader/glide/ProgressListener;", "isObtainTotalLength", "", "show", "", "isFirstRead", "onLoadFailed", "onProgress", "progress", "", "isSetProgress", "onSuccess", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class XPopupImgLoader$loadImage$1 implements ProgressListener {
    final /* synthetic */ PagerImgLoadingView $pagerImgLoadingView;

    XPopupImgLoader$loadImage$1(PagerImgLoadingView pagerImgLoadingView) {
        this.$pagerImgLoadingView = pagerImgLoadingView;
    }

    public void onProgress(int i, boolean z) {
        this.$pagerImgLoadingView.showLoading(Boolean.valueOf(true));
        if (z) {
            this.$pagerImgLoadingView.setProgress(i);
        }
    }

    public void onSuccess() {
        this.$pagerImgLoadingView.showLoading(Boolean.valueOf(false));
    }

    public void onLoadFailed() {
        this.$pagerImgLoadingView.showLoading(Boolean.valueOf(false));
        PhotoView pvImg = this.$pagerImgLoadingView.getPvImg();
        if (pvImg != null) {
            pvImg.setImageResource(R$mipmap.plh_failure_pic);
        }
    }

    public void isObtainTotalLength(boolean z, boolean z2) {
        if (z && z2) {
            this.$pagerImgLoadingView.cancelAnimation();
        }
    }
}
