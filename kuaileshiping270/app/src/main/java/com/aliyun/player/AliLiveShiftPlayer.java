package com.aliyun.player;

import com.aliyun.player.source.LiveShift;

/* loaded from: classes3.dex */
public interface AliLiveShiftPlayer extends IPlayer {

    /* loaded from: classes3.dex */
    public interface OnSeekLiveCompletionListener {
        void onSeekLiveCompletion(long j);
    }

    /* loaded from: classes3.dex */
    public interface OnTimeShiftUpdaterListener {
        void onUpdater(long j, long j2, long j3);
    }

    long getCurrentLiveTime();

    long getCurrentTime();

    void seekToLiveTime(long j);

    void setDataSource(LiveShift liveShift);

    void setOnSeekLiveCompletionListener(OnSeekLiveCompletionListener onSeekLiveCompletionListener);

    void setOnTimeShiftUpdaterListener(OnTimeShiftUpdaterListener onTimeShiftUpdaterListener);
}
