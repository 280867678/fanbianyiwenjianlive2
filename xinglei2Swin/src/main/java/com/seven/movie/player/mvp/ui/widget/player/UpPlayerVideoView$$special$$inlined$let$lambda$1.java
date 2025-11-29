package com.seven.movie.player.mvp.ui.widget.player;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView$2$1"}, k = 3, mv = {1, 4, 0})
final class UpPlayerVideoView$$special$$inlined$let$lambda$1 implements OnClickListener {
    final /* synthetic */ Context $context$inlined;
    final /* synthetic */ UpPlayerVideoView this$0;

    UpPlayerVideoView$$special$$inlined$let$lambda$1(UpPlayerVideoView upPlayerVideoView, Context context) {
        this.this$0 = upPlayerVideoView;
        this.$context$inlined = context;
    }

    public final void onClick(View view) {
        if (UpPlayerVideoView.access$getMCurrentState$p(this.this$0) == 6) {
            this.this$0.startPlayLogic();
            return;
        }
        Intrinsics.checkNotNullExpressionValue(view, "it");
        if (view.isSelected() != null) {
            this.this$0.onVideoPause();
        } else {
            this.this$0.onVideoResume();
        }
    }
}
