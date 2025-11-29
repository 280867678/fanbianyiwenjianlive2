package com.hex.wanshiwu.v2.widget.dsp;

import android.content.Context;
import com.google.android.exoplayer2.source.MediaSource;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;

/* renamed from: com.hex.wanshiwu.v2.widget.dsp.DKDSPExoMediaPlayer */
/* loaded from: classes2.dex */
public class DKDSPExoMediaPlayer extends ExoMediaPlayer {
    public DKDSPExoMediaPlayer(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void m8802a(MediaSource mediaSource) {
        this.mMediaSource = mediaSource;
    }
}
