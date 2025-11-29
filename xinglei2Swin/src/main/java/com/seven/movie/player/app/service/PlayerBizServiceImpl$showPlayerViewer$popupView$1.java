package com.seven.movie.player.app.service;

import android.widget.ImageView;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.interfaces.OnSrcViewUpdateListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "popupView", "Lcom/lxj/xpopup/core/ImageViewerPopupView;", "position", "", "onSrcViewUpdate"}, k = 3, mv = {1, 4, 0})
final class PlayerBizServiceImpl$showPlayerViewer$popupView$1 implements OnSrcViewUpdateListener {
    final /* synthetic */ ImageView $coverView;

    PlayerBizServiceImpl$showPlayerViewer$popupView$1(ImageView imageView) {
        this.$coverView = imageView;
    }

    public final void onSrcViewUpdate(@NotNull ImageViewerPopupView imageViewerPopupView, int i) {
        Intrinsics.checkNotNullParameter(imageViewerPopupView, "popupView");
        imageViewerPopupView.updateSrcView(this.$coverView);
    }
}
