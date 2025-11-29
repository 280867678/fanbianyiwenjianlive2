package com.seven.movie.community.mvp.ui.widget;

import com.common.use.util.TimerHandler.ExecTimerListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/community/mvp/ui/widget/ApplyMovieMoneyView$oneMinuteTimerHandler$1", "Lcom/common/use/util/TimerHandler$ExecTimerListener;", "autoFinish", "", "execInterval", "intervalTime", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ApplyMovieMoneyView$oneMinuteTimerHandler$1 implements ExecTimerListener {
    final /* synthetic */ int $timer;
    final /* synthetic */ ApplyMovieMoneyView this$0;

    ApplyMovieMoneyView$oneMinuteTimerHandler$1(ApplyMovieMoneyView applyMovieMoneyView, int i) {
        this.this$0 = applyMovieMoneyView;
        this.$timer = i;
    }

    public void execInterval(int i) {
        this.this$0.showTime(this.$timer - ((i * 1000) * 60));
    }

    public void autoFinish() {
        this.this$0.showEndTime();
    }
}
