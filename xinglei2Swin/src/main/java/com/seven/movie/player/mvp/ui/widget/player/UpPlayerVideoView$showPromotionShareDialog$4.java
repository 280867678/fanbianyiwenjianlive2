package com.seven.movie.player.mvp.ui.widget.player;

import android.content.DialogInterface;
import android.content.DialogInterface.OnCancelListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onCancel"}, k = 3, mv = {1, 4, 0})
final class UpPlayerVideoView$showPromotionShareDialog$4 implements OnCancelListener {
    final /* synthetic */ UpPlayerVideoView this$0;

    UpPlayerVideoView$showPromotionShareDialog$4(UpPlayerVideoView upPlayerVideoView) {
        this.this$0 = upPlayerVideoView;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface = this.this$0;
        if (!dialogInterface.isPaused) {
            dialogInterface.onVideoResume();
        }
    }
}
