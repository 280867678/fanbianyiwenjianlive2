package com.slzhibo.library.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.slzhibo.library.slwebsocket.SLWsTool;
import com.slzhibo.library.slwebsocket.WsConfig;
import com.slzhibo.library.slwebsocket.WsConfig.Builder;
import com.slzhibo.library.slwebsocket.impl.SLWebSocketImpl;
import com.slzhibo.library.slwebsocket.protocol.EventListener;
import com.slzhibo.library.utils.LogManager;

@Deprecated
public class SLWsService extends Service {
    private WsConfig config;

    static /* synthetic */ long lambda$init$0(long j) {
        return j < 2 ? 0 : j < 5 ? DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS : 10000;
    }

    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onCreate() {
    }

    public int onStartCommand(Intent intent, int i, int i2) {
        LogManager.t("ws service onStartCommand...");
        return 2;
    }

    private void init(String str) {
        this.config = new Builder().setUrl(str).setWebSocket(SLWebSocketImpl.create()).setConnectTimeout(10000).setPingInterval(10000).setRetryStrategy(-$$Lambda$SLWsService$yAJ2_lyXTQ7zrMVIiJ8dE8GtQME.INSTANCE).setEventListener(new EventListener() {
            public void onReconnect(long j, long j2) {
            }

            public void onConnect() {
                LogManager.t("ml socket connect success..");
            }

            public void onDisConnect(Throwable th) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ml socket  onDisConnect:");
                stringBuilder.append(th.getLocalizedMessage());
                LogManager.t(stringBuilder.toString());
            }

            public void onClose(int i, String str) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ml socket  onClose ==> code = ");
                stringBuilder.append(i);
                stringBuilder.append(",reason = ");
                stringBuilder.append(str);
                LogManager.t(stringBuilder.toString());
            }

            public void onMessage(String str) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ml socket onMessage ==> text = ");
                stringBuilder.append(str);
                LogManager.t(stringBuilder.toString());
            }
        }).build();
        SLWsTool.init(this.config);
    }

    public void onDestroy() {
        super.onDestroy();
        LogManager.t("ws service onDestroy...");
    }
}
