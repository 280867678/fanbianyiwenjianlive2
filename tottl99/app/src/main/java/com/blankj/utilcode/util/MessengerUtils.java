package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.blankj.utilcode.util.C3383o;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class MessengerUtils {

    /* renamed from: a */
    private static ConcurrentHashMap<String, AbstractC3333a> f13664a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private static Map<String, ?> f13665b = new HashMap();

    /* loaded from: classes.dex */
    public static class ServerService extends Service {

        /* renamed from: a */
        private final ConcurrentHashMap<Integer, Messenger> f13666a = new ConcurrentHashMap<>();
        @SuppressLint({"HandlerLeak"})

        /* renamed from: b */
        private final Handler f13667b;

        /* renamed from: c */
        private final Messenger f13668c;

        /* renamed from: com.blankj.utilcode.util.MessengerUtils$ServerService$a */
        /* loaded from: classes.dex */
        class HandlerC3332a extends Handler {
            HandlerC3332a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    ServerService.this.f13666a.put(Integer.valueOf(message.arg1), message.replyTo);
                } else if (i == 1) {
                    ServerService.this.f13666a.remove(Integer.valueOf(message.arg1));
                } else if (i != 2) {
                    super.handleMessage(message);
                } else {
                    ServerService.this.m15291e(message);
                    ServerService.this.m15290d(message);
                }
            }
        }

        public ServerService() {
            HandlerC3332a handlerC3332a = new HandlerC3332a();
            this.f13667b = handlerC3332a;
            this.f13668c = new Messenger(handlerC3332a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m15290d(Message message) {
            String string;
            AbstractC3333a abstractC3333a;
            Bundle data = message.getData();
            if (data == null || (string = data.getString("MESSENGER_UTILS")) == null || (abstractC3333a = (AbstractC3333a) MessengerUtils.f13664a.get(string)) == null) {
                return;
            }
            abstractC3333a.mo12582a(data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public void m15291e(Message message) {
            for (Messenger messenger : this.f13666a.values()) {
                if (messenger != null) {
                    try {
                        messenger.send(message);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return this.f13668c.getBinder();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            Bundle extras;
            if (Build.VERSION.SDK_INT >= 26) {
                startForeground(1, C3358c0.m15415q(C3383o.C3384a.f13762a, null));
            }
            if (intent != null && (extras = intent.getExtras()) != null) {
                Message obtain = Message.obtain(this.f13667b, 2);
                obtain.replyTo = this.f13668c;
                obtain.setData(extras);
                m15291e(obtain);
                m15290d(obtain);
            }
            return 2;
        }
    }

    /* renamed from: com.blankj.utilcode.util.MessengerUtils$a */
    /* loaded from: classes.dex */
    public interface AbstractC3333a {
        /* renamed from: a */
        void mo12582a(Bundle bundle);
    }
}
