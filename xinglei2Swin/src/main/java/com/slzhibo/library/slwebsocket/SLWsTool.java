package com.slzhibo.library.slwebsocket;

import androidx.core.app.NotificationCompat;
import com.slzhibo.library.slwebsocket.constants.Const;
import com.slzhibo.library.slwebsocket.dispatch.dispatcher.Dispatcher;
import com.slzhibo.library.slwebsocket.dispatch.message.command.Command;
import com.slzhibo.library.slwebsocket.dispatch.message.command.ConnectCmd;
import com.slzhibo.library.slwebsocket.dispatch.message.command.DisconnectCmd;
import com.slzhibo.library.slwebsocket.dispatch.message.command.SendCmd;
import com.slzhibo.library.slwebsocket.dispatch.message.event.Event;
import com.slzhibo.library.slwebsocket.dispatch.resolver.CommandResolver;
import com.slzhibo.library.slwebsocket.dispatch.resolver.EventResolver;
import com.slzhibo.library.slwebsocket.dispatch.resolver.Resolver;
import com.slzhibo.library.utils.LogManager;

public class SLWsTool {
    private static volatile SLWsTool sInstance;
    private Dispatcher<Command> commandDispatcher = new Dispatcher();
    private WsConfig config;
    private Dispatcher<Event> eventDispatcher = new Dispatcher();

    private SLWsTool(WsConfig wsConfig) {
        this.config = wsConfig;
        Resolver commandResolver = new CommandResolver(this.eventDispatcher);
        Resolver eventResolver = new EventResolver(wsConfig.eventListener, this.commandDispatcher);
        this.commandDispatcher.loop("command", commandResolver);
        this.eventDispatcher.loop(NotificationCompat.CATEGORY_EVENT, eventResolver);
        LogManager.t("WsGo init success");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void init(com.slzhibo.library.slwebsocket.WsConfig r2) {
        /*
        r0 = com.slzhibo.library.slwebsocket.SLWsTool.class;
        monitor-enter(r0);
        if (r2 != 0) goto L_0x000c;
    L_0x0005:
        r2 = "WsGo init failed: config can not be null";
        com.slzhibo.library.utils.LogManager.t(r2);	 Catch:{ all -> 0x0019 }
        monitor-exit(r0);
        return;
    L_0x000c:
        r1 = sInstance;	 Catch:{ all -> 0x0019 }
        if (r1 != 0) goto L_0x0017;
    L_0x0010:
        r1 = new com.slzhibo.library.slwebsocket.SLWsTool;	 Catch:{ all -> 0x0019 }
        r1.<init>(r2);	 Catch:{ all -> 0x0019 }
        sInstance = r1;	 Catch:{ all -> 0x0019 }
    L_0x0017:
        monitor-exit(r0);
        return;
    L_0x0019:
        r2 = move-exception;
        monitor-exit(r0);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.slwebsocket.SLWsTool.init(com.slzhibo.library.slwebsocket.WsConfig):void");
    }

    public static SLWsTool getInstance() {
        if (sInstance != null) {
            return sInstance;
        }
        throw new IllegalStateException("WsGo must call init() first.");
    }

    public void destroyInstance() {
        String str = "WsGo destroy";
        disconnectNormal(str);
        this.commandDispatcher.stop();
        this.eventDispatcher.stop();
        sInstance = null;
        LogManager.t(str);
    }

    public void connect() {
        WsConfig wsConfig = this.config;
        if (wsConfig != null) {
            this.commandDispatcher.sendMessage(new ConnectCmd(wsConfig));
        }
    }

    public void disconnect(int i, String str) {
        if (i < 1000) {
            return;
        }
        if (i <= Const.CODE_VALID_MAX) {
            this.commandDispatcher.sendMessage(new DisconnectCmd(i, str));
        }
    }

    public void disconnectNormal(String str) {
        disconnect(1000, str);
    }

    public void send(String str) {
        this.commandDispatcher.sendMessage(new SendCmd(str));
    }
}
