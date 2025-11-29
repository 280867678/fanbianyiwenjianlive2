package com.one.tomato.mvp.p080ui.cinema.controll;

import android.graphics.Rect;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.one.tomato.R$id;
import com.one.tomato.utils.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoController$setPlayState$1 */
/* compiled from: CinemaVideoController.kt */
final class CinemaVideoController$setPlayState$1 implements Runnable {
    final /* synthetic */ CinemaVideoController this$0;

    CinemaVideoController$setPlayState$1(CinemaVideoController cinemaVideoController) {
        this.this$0 = cinemaVideoController;
    }

    public final void run() {
        boolean globalVisibleRect = this.this$0.getGlobalVisibleRect(new Rect());
        if (this.this$0.isShown() || !globalVisibleRect) {
            LogUtil.m2060i("STATE_PLAYING");
            CinemaVideoController cinemaVideoController = this.this$0;
            cinemaVideoController.post(CinemaVideoController.access$getMShowProgress$p(cinemaVideoController));
            ImageView imageView = (ImageView) this.this$0._$_findCachedViewById(R$id.start_play);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "start_play");
            imageView.setSelected(true);
            ProgressBar progressBar = (ProgressBar) this.this$0._$_findCachedViewById(R$id.loading);
            Intrinsics.checkExpressionValueIsNotNull(progressBar, "loading");
            progressBar.setVisibility(8);
            LinearLayout linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R$id.complete_container);
            Intrinsics.checkExpressionValueIsNotNull(linearLayout, "complete_container");
            linearLayout.setVisibility(8);
            ImageView imageView2 = (ImageView) this.this$0._$_findCachedViewById(R$id.iv_compelte_back);
            Intrinsics.checkExpressionValueIsNotNull(imageView2, "iv_compelte_back");
            imageView2.setVisibility(8);
            ImageView imageView3 = (ImageView) this.this$0._$_findCachedViewById(R$id.thumb);
            Intrinsics.checkExpressionValueIsNotNull(imageView3, "thumb");
            imageView3.setVisibility(8);
            ImageView imageView4 = (ImageView) this.this$0._$_findCachedViewById(R$id.start_play);
            Intrinsics.checkExpressionValueIsNotNull(imageView4, "start_play");
            imageView4.setVisibility(8);
            LinearLayout linearLayout2 = (LinearLayout) this.this$0._$_findCachedViewById(R$id.bottom_container);
            Intrinsics.checkExpressionValueIsNotNull(linearLayout2, "bottom_container");
            linearLayout2.setVisibility(8);
            ImageView imageView5 = (ImageView) this.this$0._$_findCachedViewById(R$id.image_play_pause);
            if (imageView5 != null) {
                imageView5.setSelected(true);
            }
        } else if (CinemaVideoController.access$getMMediaPlayer$p(this.this$0) != null) {
            CinemaVideoController.access$getMMediaPlayer$p(this.this$0).pause();
        }
    }
}
