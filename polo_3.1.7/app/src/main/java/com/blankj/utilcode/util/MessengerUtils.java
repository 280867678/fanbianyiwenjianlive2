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

    /* renamed from: a  reason: collision with root package name */
    public static ConcurrentHashMap<String, a> f148a = new ConcurrentHashMap<>();

    /* loaded from: classes.dex */
    public static class ServerService extends Service {

        /* renamed from: b  reason: collision with root package name */
        public final ConcurrentHashMap<Integer, Messenger> f149b = new ConcurrentHashMap<>();
        @SuppressLint({"HandlerLeak"})

        /* renamed from: c  reason: collision with root package name */
        public final Handler f150c = new a();

        /* renamed from: d  reason: collision with root package name */
        public final Messenger f151d = new Messenger(this.f150c);

        /* loaded from: classes.dex */
        public class a extends Handler {
            public a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i2 = message.what;
                if (i2 == 0) {
                    ServerService.this.f149b.put(Integer.valueOf(message.arg1), message.replyTo);
                } else if (i2 == 1) {
                    ServerService.this.f149b.remove(Integer.valueOf(message.arg1));
                } else if (i2 != 2) {
                    super.handleMessage(message);
                } else {
                    ServerService.this.b(message);
                    ServerService.this.a(message);
                }
            }
        }

        @Override // android.app.Service
        @Nullable
        public IBinder onBind(Intent intent) {
            return this.f151d.getBinder();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i2, int i3) {
            Bundle extras;
            if (!(intent == null || (extras = intent.getExtras()) == null)) {
                Message obtain = Message.obtain(this.f150c, 2);
                obtain.replyTo = this.f151d;
                obtain.setData(extras);
                b(obtain);
                a(obtain);
            }
            return 2;
        }

        public final void b(Message message) {
            for (Messenger messenger : this.f149b.values()) {
                if (messenger != null) {
                    try {
                        messenger.send(message);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }

        public final void a(Message message) {
            String string;
            a aVar;
            Bundle data = message.getData();
            if (data != null && (string = data.getString("MESSENGER_UTILS")) != null && (aVar = (a) MessengerUtils.f148a.get(string)) != null) {
                aVar.a(data);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface a {
        void a(Bundle bundle);
    }

    static {
        new HashMap();
    }
}
