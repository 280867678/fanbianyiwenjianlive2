package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger;
import com.p262mh.webappStart.util.C8256k;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.BackgroundAudioManagerZZBMediaPlayer */
/* loaded from: classes4.dex */
public class BackgroundAudioManagerZZBMediaPlayer extends ZZBMediaPlayer {
    private static final String TAG = "BackgroundAudioManagerZ";
    private static BackgroundAudioManagerZZBMediaPlayer instance = new BackgroundAudioManagerZZBMediaPlayer();

    private BackgroundAudioManagerZZBMediaPlayer() {
    }

    public static BackgroundAudioManagerZZBMediaPlayer getInstance() {
        return instance;
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer, android.media.MediaPlayer
    public void start() throws IllegalStateException {
        if (TextUtils.isEmpty(getTitle())) {
            Log.e(TAG, "start: 未设置播放的title");
            onCommonError();
        } else if (PlayerServiceMananger.getInstance().isStarted()) {
            super.start();
        } else if (Build.VERSION.SDK_INT >= 19) {
            C8256k.m43327a(this.webViewFragment.getActivity(), new C8256k.AbstractC8259a() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.BackgroundAudioManagerZZBMediaPlayer.1
                @Override // com.p262mh.webappStart.util.C8256k.AbstractC8259a
                public void onNext() {
                    Toast.makeText(BackgroundAudioManagerZZBMediaPlayer.this.webViewFragment.getActivity(), "已开启通知权限", 0).show();
                    PlayerServiceMananger.getInstance().start(new PlayerServiceMananger.OnServiceStateListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.BackgroundAudioManagerZZBMediaPlayer.1.1
                        @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger.OnServiceStateListener
                        public void onServiceCreated() {
                            Log.e(BackgroundAudioManagerZZBMediaPlayer.TAG, "onServiceCreated: ");
                            C82001.super.start();
                        }
                    });
                }
            });
        } else {
            PlayerServiceMananger.getInstance().start(new PlayerServiceMananger.OnServiceStateListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.BackgroundAudioManagerZZBMediaPlayer.2
                @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger.OnServiceStateListener
                public void onServiceCreated() {
                    Log.e(BackgroundAudioManagerZZBMediaPlayer.TAG, "onServiceCreated: ");
                    BackgroundAudioManagerZZBMediaPlayer.super.start();
                }
            });
        }
    }
}
