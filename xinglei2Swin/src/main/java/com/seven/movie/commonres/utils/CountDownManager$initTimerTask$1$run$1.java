package com.seven.movie.commonres.utils;

import com.seven.movie.commonres.utils.CountDownManager.TimeClickListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class CountDownManager$initTimerTask$1$run$1 implements Runnable {
    final /* synthetic */ CountDownManager$initTimerTask$1 this$0;

    CountDownManager$initTimerTask$1$run$1(CountDownManager$initTimerTask$1 countDownManager$initTimerTask$1) {
        this.this$0 = countDownManager$initTimerTask$1;
    }

    public final void run() {
        TimeClickListener timeClickListener = this.this$0.this$0.getTimeClickListener();
        if (timeClickListener != null) {
            timeClickListener.getTime(this.this$0.this$0.getTime());
        }
    }
}
