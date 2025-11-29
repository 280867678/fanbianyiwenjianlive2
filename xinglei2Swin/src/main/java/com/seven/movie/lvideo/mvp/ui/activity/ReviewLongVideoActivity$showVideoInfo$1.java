package com.seven.movie.lvideo.mvp.ui.activity;

import com.common.use.util.TimerHandler.ExecTimerListener;
import com.common.use.util.TimerHandler.ExecTimerListener.-CC;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/lvideo/mvp/ui/activity/ReviewLongVideoActivity$showVideoInfo$1", "Lcom/common/use/util/TimerHandler$ExecTimerListener;", "execInterval", "", "time", "", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ReviewLongVideoActivity$showVideoInfo$1 implements ExecTimerListener {
    final /* synthetic */ int $watchTime;
    final /* synthetic */ ReviewLongVideoActivity this$0;

    public /* synthetic */ void autoFinish() {
        -CC.$default$autoFinish(this);
    }

    ReviewLongVideoActivity$showVideoInfo$1(ReviewLongVideoActivity reviewLongVideoActivity, int i) {
        this.this$0 = reviewLongVideoActivity;
        this.$watchTime = i;
    }

    public void execInterval(int i) {
        if (i == this.$watchTime) {
            this.this$0.canReview = true;
        }
    }
}
