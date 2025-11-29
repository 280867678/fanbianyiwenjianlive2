package com.seven.movie.lvideo.mvp.ui.activity;

import android.widget.LinearLayout;
import com.seven.movie.lvideo.R;
import com.seven.movie.player.mvp.ui.widget.player.LongVideoView$LongVideoActionCallBack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/lvideo/mvp/ui/activity/ReviewLongVideoActivity$initPlayer$1", "Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView$LongVideoActionCallBack;", "onBackClick", "", "showReviewCtl", "isCtlShow", "", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ReviewLongVideoActivity$initPlayer$1 implements LongVideoView$LongVideoActionCallBack {
    final /* synthetic */ ReviewLongVideoActivity this$0;

    ReviewLongVideoActivity$initPlayer$1(ReviewLongVideoActivity reviewLongVideoActivity) {
        this.this$0 = reviewLongVideoActivity;
    }

    public void onBackClick() {
        this.this$0.finish();
    }

    public void showReviewCtl(boolean z) {
        String str = "ll_lv_review_ctl_container";
        if (z) {
            LinearLayout linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R.id.ll_lv_review_ctl_container);
            Intrinsics.checkNotNullExpressionValue(linearLayout, str);
            linearLayout.setVisibility(0);
            return;
        }
        linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R.id.ll_lv_review_ctl_container);
        Intrinsics.checkNotNullExpressionValue(linearLayout, str);
        linearLayout.setVisibility(8);
    }
}
