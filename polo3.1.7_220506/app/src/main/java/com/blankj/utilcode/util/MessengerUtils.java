package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class MessengerUtils {

    /* renamed from: a */
    public static ConcurrentHashMap<String, AbstractC0576a> f306a = new ConcurrentHashMap<>();

    /* loaded from: classes.dex */
    public static class ServerService extends Service {

        /* renamed from: b */
        public final ConcurrentHashMap<Integer, Messenger> f307b = new ConcurrentHashMap<>();
        @SuppressLint({"HandlerLeak"})

        /* renamed from: c */
        public final Handler f308c = new HandlerC0575a();

        /* renamed from: d */
        public final Messenger f309d = new Messenger(this.f308c);

        /* renamed from: com.blankj.utilcode.util.MessengerUtils$ServerService$a */
        /* loaded from: classes.dex */
        public class HandlerC0575a extends Handler {
            public HandlerC0575a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    ServerService.this.f307b.put(Integer.valueOf(message.arg1), message.replyTo);
                } else if (i == 1) {
                    ServerService.this.f307b.remove(Integer.valueOf(message.arg1));
                } else if (i != 2) {
                    super.handleMessage(message);
                } else {
                    ServerService.this.m21370b(message);
                    ServerService.this.m21373a(message);
                }
            }
        }

        @Override // android.app.Service
        @Nullable
        public IBinder onBind(Intent intent) {
            return this.f309d.getBinder();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            Bundle extras;
            if (!(intent == null || (extras = intent.getExtras()) == null)) {
                Message obtain = Message.obtain(this.f308c, 2);
                obtain.replyTo = this.f309d;
                obtain.setData(extras);
                m21370b(obtain);
                m21373a(obtain);
            }
            return 2;
        }

        /* renamed from: b */
        public final void m21370b(Message message) {
            for (Messenger messenger : this.f307b.values()) {
                if (messenger != null) {
                    try {
                        messenger.send(message);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        /* renamed from: a */
        public final void m21373a(Message message) {
            String string;
            AbstractC0576a aVar;
            Bundle data = message.getData();
            if (data != null && (string = data.getString("MESSENGER_UTILS")) != null && (aVar = (AbstractC0576a) MessengerUtils.f306a.get(string)) != null) {
                aVar.m21368a(data);
            }
        }
    }

    /* renamed from: com.blankj.utilcode.util.MessengerUtils$a */
    /* loaded from: classes.dex */
    public interface AbstractC0576a {
        /* renamed from: a */
        void m21368a(Bundle bundle);
    }

    static {
        new HashMap();
    }
}
