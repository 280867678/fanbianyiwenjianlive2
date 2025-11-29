package com.slzhibo.library.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.slzhibo.library.slwebsocket.SLWsTool;
import com.slzhibo.library.slwebsocket.WsConfig;
import com.slzhibo.library.slwebsocket.impl.SLWebSocketImpl;
import com.slzhibo.library.slwebsocket.protocol.EventListener;
import com.slzhibo.library.utils.LogManager;

public class SLWsService extends Service {
    private WsConfig config;

    static /* synthetic */ long lambda$init$0(long j) {
        if (j < 2) {
            return 0;
        }
        if (j < 5) {
            return DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        }
        return 10000;
    }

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
        this.config = new WsConfig.Builder().setUrl(str).setWebSocket(SLWebSocketImpl.create()).setConnectTimeout(10000).setPingInterval(10000).setRetryStrategy($$Lambda$SLWsService$yAJ2_lyXTQ7zrMVIiJ8dE8GtQME.INSTANCE).setEventListener(new EventListener() {
            /* class com.slzhibo.library.service.SLWsService.AnonymousClass1 */

            @Override // com.slzhibo.library.slwebsocket.protocol.EventListener
            public void onReconnect(long j, long j2) {
            }

            @Override // com.slzhibo.library.slwebsocket.protocol.EventListener
            public void onConnect() {
                LogManager.t("ml socket connect success..");
            }

            @Override // com.slzhibo.library.slwebsocket.protocol.EventListener
            public void onDisConnect(Throwable th) {
                LogManager.t("ml socket  onDisConnect:" + th.getLocalizedMessage());
            }

            @Override // com.slzhibo.library.slwebsocket.protocol.EventListener
            public void onClose(int i, String str) {
                LogManager.t("ml socket  onClose ==> code = " + i + ",reason = " + str);
            }

            @Override // com.slzhibo.library.slwebsocket.protocol.EventListener
            public void onMessage(String str) {
                LogManager.t("ml socket onMessage ==> text = " + str);
            }
        }).build();
        SLWsTool.init(this.config);
    }

    public void onDestroy() {
        super.onDestroy();
        LogManager.t("ws service onDestroy...");
    }
}
