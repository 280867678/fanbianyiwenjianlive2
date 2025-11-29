package com.mh.webappStart.test.audio;

import android.media.MediaPlayer;
import android.media.MediaPlayer.OnCompletionListener;
import android.util.Log;

class SingleAudioPlayActivity$1 implements OnCompletionListener {
    final /* synthetic */ SingleAudioPlayActivity this$0;

    SingleAudioPlayActivity$1(SingleAudioPlayActivity singleAudioPlayActivity) {
        this.this$0 = singleAudioPlayActivity;
    }

    public void onCompletion(MediaPlayer mediaPlayer) {
        Log.e("SingleAudioPlayActivity", "onCompletion: ");
    }
}
