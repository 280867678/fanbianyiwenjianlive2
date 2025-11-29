package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class MessengerUtils {

    /* renamed from: a */
    private static ConcurrentHashMap<String, AbstractC1879b> f12370a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private static Map<String, C1876a> f12371b = new HashMap();

    /* renamed from: c */
    private static C1876a f12372c = null;

    /* renamed from: d */
    private static final int f12373d = 0;

    /* renamed from: e */
    private static final int f12374e = 1;

    /* renamed from: f */
    private static final int f12375f = 2;

    /* renamed from: g */
    private static final String f12376g = "MESSENGER_UTILS";

    /* renamed from: com.blankj.utilcode.util.MessengerUtils$b */
    /* loaded from: classes.dex */
    public interface AbstractC1879b {
        /* renamed from: a */
        void m31316a(Bundle bundle);
    }

    /* renamed from: a */
    public static void m31335a() {
        if (UtilsBridge.m29852p()) {
            if (UtilsBridge.m29855n(ServerService.class.getName())) {
                Log.i("MessengerUtils", "Server service is running.");
                return;
            }
            C1973bg.m29992a().startService(new Intent(C1973bg.m29992a(), ServerService.class));
        } else if (f12372c == null) {
            C1876a aVar = new C1876a(null);
            if (aVar.m31322a()) {
                f12372c = aVar;
            } else {
                Log.e("MessengerUtils", "Bind service failed.");
            }
        } else {
            Log.i("MessengerUtils", "The client have been bind.");
        }
    }

    /* renamed from: b */
    public static void m31331b() {
        if (UtilsBridge.m29852p()) {
            if (!UtilsBridge.m29855n(ServerService.class.getName())) {
                Log.i("MessengerUtils", "Server service isn't running.");
                return;
            } else {
                C1973bg.m29992a().stopService(new Intent(C1973bg.m29992a(), ServerService.class));
            }
        }
        C1876a aVar = f12372c;
        if (aVar != null) {
            aVar.m31319b();
        }
    }

    /* renamed from: a */
    public static void m31334a(String str) {
        if (f12371b.containsKey(str)) {
            Log.i("MessengerUtils", "register: client registered: " + str);
            return;
        }
        C1876a aVar = new C1876a(str);
        if (aVar.m31322a()) {
            f12371b.put(str, aVar);
            return;
        }
        Log.e("MessengerUtils", "register: client bind failed: " + str);
    }

    /* renamed from: b */
    public static void m31330b(String str) {
        if (f12371b.containsKey(str)) {
            f12371b.remove(str);
            f12371b.get(str).m31319b();
            return;
        }
        Log.i("MessengerUtils", "unregister: client didn't register: " + str);
    }

    /* renamed from: a */
    public static void m31332a(@NonNull String str, @NonNull AbstractC1879b bVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (bVar != null) {
            f12370a.put(str, bVar);
        } else {
            throw new NullPointerException("Argument 'callback' of type MessageCallback (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: c */
    public static void m31328c(@NonNull String str) {
        if (str != null) {
            f12370a.remove(str);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m31333a(@NonNull String str, @NonNull Bundle bundle) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (bundle != null) {
            bundle.putString(f12376g, str);
            C1876a aVar = f12372c;
            if (aVar != null) {
                aVar.m31321a(bundle);
            } else {
                Intent intent = new Intent(C1973bg.m29992a(), ServerService.class);
                intent.putExtras(bundle);
                C1973bg.m29992a().startService(intent);
            }
            for (C1876a aVar2 : f12371b.values()) {
                aVar2.m31321a(bundle);
            }
        } else {
            throw new NullPointerException("Argument 'data' of type Bundle (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: com.blankj.utilcode.util.MessengerUtils$a */
    /* loaded from: classes.dex */
    static class C1876a {

        /* renamed from: a */
        String f12381a;

        /* renamed from: b */
        Messenger f12382b;

        /* renamed from: c */
        LinkedList<Bundle> f12383c = new LinkedList<>();
        @SuppressLint({"HandlerLeak"})

        /* renamed from: d */
        Handler f12384d = new Handler() { // from class: com.blankj.utilcode.util.MessengerUtils.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                String string;
                AbstractC1879b bVar;
                Bundle data = message.getData();
                if (data != null && (string = data.getString(MessengerUtils.f12376g)) != null && (bVar = (AbstractC1879b) MessengerUtils.f12370a.get(string)) != null) {
                    bVar.m31316a(data);
                }
            }
        };

        /* renamed from: e */
        Messenger f12385e = new Messenger(this.f12384d);

        /* renamed from: f */
        ServiceConnection f12386f = new ServiceConnection() { // from class: com.blankj.utilcode.util.MessengerUtils.a.2
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                Log.d("MessengerUtils", "client service connected " + componentName);
                C1876a.this.f12382b = new Messenger(iBinder);
                Message obtain = Message.obtain(C1876a.this.f12384d, 0, UtilsBridge.m29850r().hashCode(), 0);
                obtain.replyTo = C1876a.this.f12385e;
                try {
                    C1876a.this.f12382b.send(obtain);
                } catch (RemoteException e) {
                    Log.e("MessengerUtils", "onServiceConnected: ", e);
                }
                C1876a.this.m31317c();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                Log.w("MessengerUtils", "client service disconnected:" + componentName);
                C1876a aVar = C1876a.this;
                aVar.f12382b = null;
                if (!aVar.m31322a()) {
                    Log.e("MessengerUtils", "client service rebind failed: " + componentName);
                }
            }
        };

        C1876a(String str) {
            this.f12381a = str;
        }

        /* renamed from: a */
        boolean m31322a() {
            if (TextUtils.isEmpty(this.f12381a)) {
                return C1973bg.m29992a().bindService(new Intent(C1973bg.m29992a(), ServerService.class), this.f12386f, 1);
            } else if (!UtilsBridge.m29892c(this.f12381a)) {
                Log.e("MessengerUtils", "bind: the app is not installed -> " + this.f12381a);
                return false;
            } else if (UtilsBridge.m29899b(this.f12381a)) {
                Intent intent = new Intent(this.f12381a + ".messenger");
                intent.setPackage(this.f12381a);
                return C1973bg.m29992a().bindService(intent, this.f12386f, 1);
            } else {
                Log.e("MessengerUtils", "bind: the app is not running -> " + this.f12381a);
                return false;
            }
        }

        /* renamed from: b */
        void m31319b() {
            Message obtain = Message.obtain(this.f12384d, 1, UtilsBridge.m29850r().hashCode(), 0);
            obtain.replyTo = this.f12385e;
            try {
                this.f12382b.send(obtain);
            } catch (RemoteException e) {
                Log.e("MessengerUtils", "unbind: ", e);
            }
            try {
                C1973bg.m29992a().unbindService(this.f12386f);
            } catch (Exception unused) {
            }
        }

        /* renamed from: a */
        void m31321a(Bundle bundle) {
            if (this.f12382b == null) {
                this.f12383c.addFirst(bundle);
                Log.i("MessengerUtils", "save the bundle " + bundle);
                return;
            }
            m31317c();
            if (!m31318b(bundle)) {
                this.f12383c.addFirst(bundle);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m31317c() {
            if (!this.f12383c.isEmpty()) {
                for (int size = this.f12383c.size() - 1; size >= 0; size--) {
                    if (m31318b(this.f12383c.get(size))) {
                        this.f12383c.remove(size);
                    }
                }
            }
        }

        /* renamed from: b */
        private boolean m31318b(Bundle bundle) {
            Message obtain = Message.obtain(this.f12384d, 2);
            obtain.setData(bundle);
            obtain.replyTo = this.f12385e;
            try {
                this.f12382b.send(obtain);
                return true;
            } catch (RemoteException e) {
                Log.e("MessengerUtils", "send2Server: ", e);
                return false;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class ServerService extends Service {

        /* renamed from: a */
        private final ConcurrentHashMap<Integer, Messenger> f12377a = new ConcurrentHashMap<>();
        @SuppressLint({"HandlerLeak"})

        /* renamed from: b */
        private final Handler f12378b = new Handler() { // from class: com.blankj.utilcode.util.MessengerUtils.ServerService.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 0:
                        ServerService.this.f12377a.put(Integer.valueOf(message.arg1), message.replyTo);
                        return;
                    case 1:
                        ServerService.this.f12377a.remove(Integer.valueOf(message.arg1));
                        return;
                    case 2:
                        ServerService.this.m31327a(message);
                        ServerService.this.m31324b(message);
                        return;
                    default:
                        super.handleMessage(message);
                        return;
                }
            }
        };

        /* renamed from: c */
        private final Messenger f12379c = new Messenger(this.f12378b);

        @Override // android.app.Service
        @Nullable
        public IBinder onBind(Intent intent) {
            return this.f12379c.getBinder();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            Bundle extras;
            if (!(intent == null || (extras = intent.getExtras()) == null)) {
                Message obtain = Message.obtain(this.f12378b, 2);
                obtain.replyTo = this.f12379c;
                obtain.setData(extras);
                m31327a(obtain);
                m31324b(obtain);
            }
            return 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m31327a(Message message) {
            for (Messenger messenger : this.f12377a.values()) {
                if (messenger != null) {
                    try {
                        messenger.send(message);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m31324b(Message message) {
            String string;
            AbstractC1879b bVar;
            Bundle data = message.getData();
            if (data != null && (string = data.getString(MessengerUtils.f12376g)) != null && (bVar = (AbstractC1879b) MessengerUtils.f12370a.get(string)) != null) {
                bVar.m31316a(data);
            }
        }
    }
}
