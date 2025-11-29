package com.seven.movie.commonres.utils;

import android.app.Activity;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.CountDownManager;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m104d2 = {"com/seven/movie/commonres/utils/CountDownManager$initTimerTask$1", "Ljava/util/TimerTask;", "run", "", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class CountDownManager$initTimerTask$1 extends TimerTask {
    final /* synthetic */ CountDownManager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CountDownManager$initTimerTask$1(CountDownManager countDownManager) {
        this.this$0 = countDownManager;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        CountDownManager countDownManager = this.this$0;
        countDownManager.setTime(countDownManager.getTime() - 1000);
        if (this.this$0.getTime() <= 0) {
            CountDownManager.TimeClickListener timeClickListener = this.this$0.getTimeClickListener();
            if (timeClickListener != null) {
                timeClickListener.countDownCompelete();
            }
            this.this$0.destroyTimer();
            return;
        }
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        if (topActivity != null) {
            topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.commonres.utils.CountDownManager$initTimerTask$1$run$1
                @Override // java.lang.Runnable
                public final void run() {
                    CountDownManager.TimeClickListener timeClickListener2 = CountDownManager$initTimerTask$1.this.this$0.getTimeClickListener();
                    if (timeClickListener2 != null) {
                        timeClickListener2.getTime(CountDownManager$initTimerTask$1.this.this$0.getTime());
                    }
                }
            });
        }
    }
}
