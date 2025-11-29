package com.seven.movie.common.sys;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import androidx.annotation.NonNull;
import com.common.use.util.NetworkUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

/* loaded from: classes10.dex */
public final class SystemDetector {
    public static final String EXTRA_VOLUME_STREAM_TYPE = "android.media.EXTRA_VOLUME_STREAM_TYPE";
    public static final String VOLUME_CHANGED_ACTION = "android.media.VOLUME_CHANGED_ACTION";
    private BroadcastReceiver broadcastReceiver;
    private AudioManager mAudioManager;

    private SystemDetector() {
        this.broadcastReceiver = new BroadcastReceiver() { // from class: com.seven.movie.common.sys.SystemDetector.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                char c;
                String action = intent.getAction();
                int hashCode = action.hashCode();
                if (hashCode != -1940635523) {
                    if (hashCode == -1172645946 && action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                        c = 0;
                    }
                    c = 65535;
                } else {
                    if (action.equals(SystemDetector.VOLUME_CHANGED_ACTION)) {
                        c = 1;
                    }
                    c = 65535;
                }
                if (c == 0) {
                    SystemDetector.this.notifyObservers(NetworkUtils.getNetworkType());
                } else if (c == 1 && intent.getIntExtra(SystemDetector.EXTRA_VOLUME_STREAM_TYPE, -1) == 3) {
                    SystemDetector.this.notifyObservers(SystemDetector.this.getCurrentMusicVolume());
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentMusicVolume() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return -1;
    }

    public static SystemDetector getInstance() {
        return InstanceHolder.Instance;
    }

    public void init(@NonNull Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction(VOLUME_CHANGED_ACTION);
        context.registerReceiver(this.broadcastReceiver, intentFilter);
        this.mAudioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        Timber.tag("TTT").mo18i("SystemDetector init", new Object[0]);
    }

    public void deInit(@NonNull Context context) {
        if (context != null) {
            context.unregisterReceiver(this.broadcastReceiver);
            Timber.tag("TTT").mo18i("deInit deInit", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyObservers(int i) {
        EventBus.getDefault().post(Integer.valueOf(i), EventBusHub.SYS_MSG.MUSIC_VOLUME_CHANGED);
        Timber.Tree tag = Timber.tag("TTT");
        tag.mo18i("send MUSIC_VOLUME_CHANGED:" + i, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyObservers(NetworkUtils.NetworkType networkType) {
        if (networkType == NetworkUtils.NetworkType.NETWORK_NO || networkType == NetworkUtils.NetworkType.NETWORK_UNKNOWN) {
            EventBus.getDefault().post(networkType, EventBusHub.SYS_MSG.NET_ON_DISCONNECTED);
            Timber.tag("TTT").mo18i("send NET_ON_DISCONNECTED", new Object[0]);
            return;
        }
        EventBus.getDefault().post(networkType, EventBusHub.SYS_MSG.NET_ON_CONNECTED);
        Timber.tag("TTT").mo18i("send NET_ON_CONNECTED", new Object[0]);
        if (networkType == NetworkUtils.NetworkType.NETWORK_WIFI || networkType == NetworkUtils.NetworkType.NETWORK_ETHERNET) {
            EventBus.getDefault().post(networkType, EventBusHub.SYS_MSG.NET_WIFI_CONNECTED);
        } else {
            EventBus.getDefault().post(networkType, EventBusHub.SYS_MSG.NET_MOBILE_CONNECTED);
        }
    }

    /* loaded from: classes10.dex */
    private static class InstanceHolder {
        private static final SystemDetector Instance = new SystemDetector();

        private InstanceHolder() {
        }
    }
}
