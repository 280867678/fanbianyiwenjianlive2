package com.seven.movie.player.mvp.ui.widget.player;

import com.common.use.util.ToastUtils;
import com.seven.movie.player.mvp.ui.widget.VideoSpeedPlayView.VideoSpeedPlayCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/player/mvp/ui/widget/player/LongVideoView$startSpeedUI$1", "Lcom/seven/movie/player/mvp/ui/widget/VideoSpeedPlayView$VideoSpeedPlayCallback;", "speedPlay", "", "", "speedDanmuPlay", "speedSign", "", "tip", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LongVideoView$startSpeedUI$1 implements VideoSpeedPlayCallback {
    final /* synthetic */ LongVideoView this$0;

    LongVideoView$startSpeedUI$1(LongVideoView longVideoView) {
        this.this$0 = longVideoView;
    }

    public void speedPlay(float f, float f2, @Nullable String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str2, "tip");
        this.this$0.onVideoSpeedPlay(f, f2, str);
        f = this.this$0.getPlayerDialogFrameLayout();
        Intrinsics.checkNotNull(f);
        f.dismissView();
        f = this.this$0.getLongVideoActionCallBack();
        if (f != null) {
            f.showReviewCtl(Float.MIN_VALUE);
        }
        ToastUtils.showShort(str2);
    }
}
