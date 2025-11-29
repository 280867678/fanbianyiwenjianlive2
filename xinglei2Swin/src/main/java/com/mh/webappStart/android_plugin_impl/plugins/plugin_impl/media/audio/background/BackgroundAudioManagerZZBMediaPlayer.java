package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;
import com.mh.webappStart.util.NotificationUtil;
import com.mh.webappStart.util.NotificationUtil.OnNextLitener;

public class BackgroundAudioManagerZZBMediaPlayer extends ZZBMediaPlayer {
    private static final String TAG = "BackgroundAudioManagerZ";
    private static BackgroundAudioManagerZZBMediaPlayer instance = new BackgroundAudioManagerZZBMediaPlayer();

    private BackgroundAudioManagerZZBMediaPlayer() {
    }

    public static BackgroundAudioManagerZZBMediaPlayer getInstance() {
        return instance;
    }

    public void start() throws IllegalStateException {
        if (TextUtils.isEmpty(getTitle())) {
            Log.e(TAG, "start: 未设置播放的title");
            onCommonError();
        } else if (PlayerServiceMananger.getInstance().isStarted()) {
            super.start();
        } else if (VERSION.SDK_INT >= 19) {
            NotificationUtil.openNotificationSetting(this.webViewFragment.getActivity(), new OnNextLitener() {
                public void onNext() {
                    Toast.makeText(BackgroundAudioManagerZZBMediaPlayer.this.webViewFragment.getActivity(), "已开启通知权限", 0).show();
                    PlayerServiceMananger.getInstance().start(new PlayerServiceMananger$OnServiceStateListener() {
                        public void onServiceCreated() {
                            Log.e(BackgroundAudioManagerZZBMediaPlayer.TAG, "onServiceCreated: ");
                            super.start();
                        }
                    });
                }
            });
        } else {
            PlayerServiceMananger.getInstance().start(new PlayerServiceMananger$OnServiceStateListener() {
                public void onServiceCreated() {
                    Log.e(BackgroundAudioManagerZZBMediaPlayer.TAG, "onServiceCreated: ");
                    super.start();
                }
            });
        }
    }
}
