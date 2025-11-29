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
import com.blankj.utilcode.util.C3401o;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class MessengerUtils {

    /* renamed from: a */
    private static ConcurrentHashMap<String, AbstractC3351a> f13670a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private static Map<String, ?> f13671b = new HashMap();

    /* loaded from: classes.dex */
    public static class ServerService extends Service {

        /* renamed from: a */
        private final ConcurrentHashMap<Integer, Messenger> f13672a = new ConcurrentHashMap<>();
        @SuppressLint({"HandlerLeak"})

        /* renamed from: b */
        private final Handler f13673b;

        /* renamed from: c */
        private final Messenger f13674c;

        /* renamed from: com.blankj.utilcode.util.MessengerUtils$ServerService$a */
        /* loaded from: classes.dex */
        class HandlerC3350a extends Handler {
            HandlerC3350a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    ServerService.this.f13672a.put(Integer.valueOf(message.arg1), message.replyTo);
                } else if (i == 1) {
                    ServerService.this.f13672a.remove(Integer.valueOf(message.arg1));
                } else if (i != 2) {
                    super.handleMessage(message);
                } else {
                    ServerService.this.m14521e(message);
                    ServerService.this.m14522d(message);
                }
            }
        }

        public ServerService() {
            HandlerC3350a handlerC3350a = new HandlerC3350a();
            this.f13673b = handlerC3350a;
            this.f13674c = new Messenger(handlerC3350a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m14522d(Message message) {
            String string;
            AbstractC3351a abstractC3351a;
            Bundle data = message.getData();
            if (data == null || (string = data.getString("MESSENGER_UTILS")) == null || (abstractC3351a = (AbstractC3351a) MessengerUtils.f13670a.get(string)) == null) {
                return;
            }
            abstractC3351a.m14520a(data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public void m14521e(Message message) {
            for (Messenger messenger : this.f13672a.values()) {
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
            return this.f13674c.getBinder();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            Bundle extras;
            if (Build.VERSION.SDK_INT >= 26) {
                startForeground(1, C3376c0.m14409q(C3401o.C3402a.f13768a, null));
            }
            if (intent != null && (extras = intent.getExtras()) != null) {
                Message obtain = Message.obtain(this.f13673b, 2);
                obtain.replyTo = this.f13674c;
                obtain.setData(extras);
                m14521e(obtain);
                m14522d(obtain);
            }
            return 2;
        }
    }

    /* renamed from: com.blankj.utilcode.util.MessengerUtils$a */
    /* loaded from: classes.dex */
    public interface AbstractC3351a {
        /* renamed from: a */
        void m14520a(Bundle bundle);
    }
}
