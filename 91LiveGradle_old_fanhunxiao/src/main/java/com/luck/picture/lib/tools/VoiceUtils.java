package com.luck.picture.lib.tools;

import android.content.Context;
import android.media.SoundPool;
import android.os.Handler;
import com.luck.picture.lib.R$raw;

public class VoiceUtils {
    private static int soundID;
    private static SoundPool soundPool;

    public static void playVoice(Context context, final boolean z) {
        if (soundPool == null) {
            soundPool = new SoundPool(1, 4, 0);
            soundID = soundPool.load(context, R$raw.music, 1);
        }
        new Handler().postDelayed(new Runnable() {
            /* class com.luck.picture.lib.tools.VoiceUtils.RunnableC22041 */

            public void run() {
                VoiceUtils.play(z, VoiceUtils.soundPool);
            }
        }, 20);
    }

    public static void play(boolean z, SoundPool soundPool2) {
        if (z) {
            soundPool2.play(soundID, 0.1f, 0.5f, 0, 1, 1.0f);
        }
    }
}
