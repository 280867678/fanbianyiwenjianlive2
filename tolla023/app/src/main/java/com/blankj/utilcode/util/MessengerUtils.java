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
import com.blankj.utilcode.util.C3474o;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class MessengerUtils {

    /* renamed from: a */
    private static ConcurrentHashMap<String, AbstractC3424a> f13843a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private static Map<String, ?> f13844b = new HashMap();

    /* loaded from: classes.dex */
    public static class ServerService extends Service {

        /* renamed from: a */
        private final ConcurrentHashMap<Integer, Messenger> f13845a = new ConcurrentHashMap<>();
        @SuppressLint({"HandlerLeak"})

        /* renamed from: b */
        private final Handler f13846b;

        /* renamed from: c */
        private final Messenger f13847c;

        /* renamed from: com.blankj.utilcode.util.MessengerUtils$ServerService$a */
        /* loaded from: classes.dex */
        class HandlerC3423a extends Handler {
            HandlerC3423a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    ServerService.this.f13845a.put(Integer.valueOf(message.arg1), message.replyTo);
                } else if (i == 1) {
                    ServerService.this.f13845a.remove(Integer.valueOf(message.arg1));
                } else if (i != 2) {
                    super.handleMessage(message);
                } else {
                    ServerService.this.m15432e(message);
                    ServerService.this.m15433d(message);
                }
            }
        }

        public ServerService() {
            HandlerC3423a handlerC3423a = new HandlerC3423a();
            this.f13846b = handlerC3423a;
            this.f13847c = new Messenger(handlerC3423a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m15433d(Message message) {
            String string;
            AbstractC3424a abstractC3424a;
            Bundle data = message.getData();
            if (data == null || (string = data.getString("MESSENGER_UTILS")) == null || (abstractC3424a = (AbstractC3424a) MessengerUtils.f13843a.get(string)) == null) {
                return;
            }
            abstractC3424a.m15431a(data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public void m15432e(Message message) {
            for (Messenger messenger : this.f13845a.values()) {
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
            return this.f13847c.getBinder();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            Bundle extras;
            if (Build.VERSION.SDK_INT >= 26) {
                startForeground(1, C3449c0.m15318q(C3474o.C3475a.f13941a, null));
            }
            if (intent != null && (extras = intent.getExtras()) != null) {
                Message obtain = Message.obtain(this.f13846b, 2);
                obtain.replyTo = this.f13847c;
                obtain.setData(extras);
                m15432e(obtain);
                m15433d(obtain);
            }
            return 2;
        }
    }

    /* renamed from: com.blankj.utilcode.util.MessengerUtils$a */
    /* loaded from: classes.dex */
    public interface AbstractC3424a {
        /* renamed from: a */
        void m15431a(Bundle bundle);
    }
}
