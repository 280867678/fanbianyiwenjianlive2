package com.seven.movie.dialog.view;

import com.common.use.util.TimerHandler;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/common/use/util/TimerHandler;", "invoke"}, k = 3, mv = {1, 4, 0})
final class CountDownView$oneMinuteTimerHandler$2 extends Lambda implements Function0<TimerHandler> {
    final /* synthetic */ CountDownView this$0;

    CountDownView$oneMinuteTimerHandler$2(CountDownView countDownView) {
        this.this$0 = countDownView;
        super(0);
    }

    @NotNull
    public final TimerHandler invoke() {
        return new TimerHandler(this.this$0.MAX, (long) 1000);
    }
}
