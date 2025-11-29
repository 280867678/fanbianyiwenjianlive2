package com.slzhibo.library.ui.fragment.ml;

import android.media.MediaPlayer;
import com.slzhibo.library.utils.MediaManager;

/* renamed from: com.slzhibo.library.ui.fragment.ml.-$$Lambda$MLVideoCallInOutFragment$DQdjmpq84pzda6p0opJctiuHw3I  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$MLVideoCallInOutFragment$DQdjmpq84pzda6p0opJctiuHw3I implements MediaPlayer.OnErrorListener {
    public static final /* synthetic */ $$Lambda$MLVideoCallInOutFragment$DQdjmpq84pzda6p0opJctiuHw3I INSTANCE = new $$Lambda$MLVideoCallInOutFragment$DQdjmpq84pzda6p0opJctiuHw3I();

    private /* synthetic */ $$Lambda$MLVideoCallInOutFragment$DQdjmpq84pzda6p0opJctiuHw3I() {
    }

    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return MediaManager.getInstance().closeMedia(mediaPlayer);
    }
}
