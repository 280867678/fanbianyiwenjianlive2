package com.seven.movie.commonres.utils;

import com.slzhibo.library.analytics.AopConstants;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\u0006\u0010\u001a\u001a\u00020\u0018R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, m104d2 = {"Lcom/seven/movie/commonres/utils/CountDownManager;", "", "()V", "mTimer", "Ljava/util/Timer;", "getMTimer", "()Ljava/util/Timer;", "mTimer$delegate", "Lkotlin/Lazy;", "mTimerTask", "Ljava/util/TimerTask;", AopConstants.TIME_KEY, "", "getTime", "()J", "setTime", "(J)V", "timeClickListener", "Lcom/seven/movie/commonres/utils/CountDownManager$TimeClickListener;", "getTimeClickListener", "()Lcom/seven/movie/commonres/utils/CountDownManager$TimeClickListener;", "setTimeClickListener", "(Lcom/seven/movie/commonres/utils/CountDownManager$TimeClickListener;)V", "destroyTimer", "", "initTimerTask", "startTimer", "TimeClickListener", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class CountDownManager {
    private final Lazy mTimer$delegate;
    private TimerTask mTimerTask;
    private long time;
    @Nullable
    private TimeClickListener timeClickListener;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/commonres/utils/CountDownManager$TimeClickListener;", "", "countDownCompelete", "", "getTime", AopConstants.TIME_KEY, "", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public interface TimeClickListener {
        void countDownCompelete();

        void getTime(long j);
    }

    private final Timer getMTimer() {
        return (Timer) this.mTimer$delegate.getValue();
    }

    public CountDownManager() {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(CountDownManager$mTimer$2.INSTANCE);
        this.mTimer$delegate = lazy;
    }

    public final long getTime() {
        return this.time;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    @Nullable
    public final TimeClickListener getTimeClickListener() {
        return this.timeClickListener;
    }

    public final void setTimeClickListener(@Nullable TimeClickListener timeClickListener) {
        this.timeClickListener = timeClickListener;
    }

    public final void startTimer() {
        initTimerTask();
        getMTimer().schedule(this.mTimerTask, 0L, 1000L);
    }

    public final void destroyTimer() {
        this.time = 0L;
        TimerTask timerTask = this.mTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        getMTimer().cancel();
    }

    private final void initTimerTask() {
        this.mTimerTask = new CountDownManager$initTimerTask$1(this);
    }
}
