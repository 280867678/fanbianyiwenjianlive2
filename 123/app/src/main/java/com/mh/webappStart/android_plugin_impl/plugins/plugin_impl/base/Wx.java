package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base;

import com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BaseUnity;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.BackgroundAudioManagerZZBMediaPlayer;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner.InnerAudioContextZZBMediaPlayer;

/* loaded from: classes7.dex */
public class Wx {
    public static InnerAudioContextZZBMediaPlayer createInnerAudioContext() {
        return new InnerAudioContextZZBMediaPlayer();
    }

    public static InnerAudioContextZZBMediaPlayer createInnerAudioContext(BaseUnity baseUnity) {
        return new InnerAudioContextZZBMediaPlayer(baseUnity);
    }

    public static BackgroundAudioManagerZZBMediaPlayer getBackgroundAudioManager() {
        return BackgroundAudioManagerZZBMediaPlayer.getInstance();
    }
}
